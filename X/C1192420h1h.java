package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.model.MixList;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0h1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1192420h1h extends AbstractC1506330pC0 {
    public final String a;
    public Disposable b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            disposableObservable();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void disposableObservable() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1192420h1h(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "loadMoreSearchVideoList";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("type");
        final int iOptInt = params.optInt("sessionid");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("params");
        if (Intrinsics.areEqual(strOptString, "mix")) {
            if (jSONObjectOptJSONObject == null) {
                iReturn.onFailed(-1, "params参数为空");
                return;
            }
            try {
                MixDetailApi.LIZ.getClass();
                MixDetailApi mixDetailApiLIZ = MixDetailApi.Companion.LIZ();
                String strOptString2 = jSONObjectOptJSONObject.optString("mix_id");
                if (strOptString2 == null) {
                    strOptString2 = "";
                }
                Single.fromObservable(mixDetailApiLIZ.getMixListAweme(strOptString2, jSONObjectOptJSONObject.optLong("cursor", 0L), jSONObjectOptJSONObject.optInt("count", 3), jSONObjectOptJSONObject.optInt("pull_type", 2), false, "app")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<MixList>() { // from class: X.0h1g
                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        this.a.b = d;
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(MixList mixList) {
                        DynamicPatch dynamicPatch;
                        List<Aweme> awemeList;
                        MixList t2 = mixList;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        C1192420h1h c1192420h1h = this.a;
                        int i = iOptInt;
                        List arrayList = t2.awemeList;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        c1192420h1h.getClass();
                        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
                        if (c0yd0LIZIZ != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                            HashSet hashSet = new HashSet();
                            Iterator<T> it = awemeList.iterator();
                            while (it.hasNext()) {
                                String aid = ((Aweme) it.next()).getAid();
                                if (aid == null) {
                                    aid = "";
                                }
                                hashSet.add(aid);
                            }
                            int i2 = 0;
                            while (i2 < arrayList.size()) {
                                if (CollectionsKt___CollectionsKt.contains(hashSet, ((Aweme) arrayList.get(i2)).getAid())) {
                                    arrayList.remove(i2);
                                } else {
                                    i2++;
                                }
                            }
                            awemeList.addAll(arrayList);
                        }
                        iReturn.onSuccess(GsonProtectorUtils.toJson(new Gson(), t2));
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.loa22", "lomormixvili", "java/lang/Exception", ProfileManager.VERSION);
                C1166420gLl.LIZ(e, "LoadMoreSearchVideoList");
                iReturn.onFailed(-1, e.getMessage());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
