package Y;

import X.C1430760nE7;
import X.C1463490o4u;
import X.C1465310o7q;
import X.C19779112Kc;
import X.C19883012k5;
import X.C1EWD;
import X.C941030aUE;
import X.InterfaceC444310HNq;
import android.net.Uri;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceResponseV2;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.live.LiveMediaRecordActivity;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AOSubscribeS54S1200000_30 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Unit> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS54S1200000_30 aOSubscribeS54S1200000_30, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), (InteractEntranceResponseV2) aOSubscribeS54S1200000_30.l1);
        C1463490o4u c1463490o4u = (C1463490o4u) aOSubscribeS54S1200000_30.l2;
        Intrinsics.checkNotNull(json);
        String str = aOSubscribeS54S1200000_30.s0;
        c1463490o4u.getClass();
        C1463490o4u.LJIIJ(json, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("写入本地缓存，当前线程是否是主线程");
        sb.append(MainThreadPostUtils.LIZ());
        C1465310o7q.LJI(StringBuilderCache.release(sb), "");
        it.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS54S1200000_30 aOSubscribeS54S1200000_30, ObservableEmitter emitter) {
        C1430760nE7 c941030aUE;
        HttpResponse httpResponseLIZ;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        LiveMediaRecordActivity liveMediaRecordActivity = (LiveMediaRecordActivity) aOSubscribeS54S1200000_30.l1;
        String str = aOSubscribeS54S1200000_30.s0;
        File file = (File) aOSubscribeS54S1200000_30.l2;
        JSONObject jSONObject = liveMediaRecordActivity.o;
        C19883012k5 c19883012k5 = new C19883012k5();
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                builderBuildUpon.appendQueryParameter(next, jSONObject.opt(next).toString());
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        System.currentTimeMillis();
        try {
            httpResponseLIZ = ((C19779112Kc) c19883012k5.uploadLargeFile(-1, string, new ArrayList(1), file, new InterfaceC444310HNq() { // from class: X.0od3
                @Override // X.InterfaceC444310HNq
                public final void onProgress(long j, long j2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("process:");
                    sb.append((((int) ((j / j2) * 100)) / 2) + 50);
                    C1EWD.LIZJ(4, "LiveMediaRecordActivity", StringBuilderCache.release(sb));
                }
            })).LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.LiveMediaRecordActivity", "uplarfi", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (httpResponseLIZ == null) {
            c941030aUE = new C941030aUE();
        } else {
            byte[] bArr = httpResponseLIZ.LJ;
            Intrinsics.checkNotNullExpressionValue(bArr, "getBody(...)");
            String str2 = new String(bArr, Charsets.UTF_8);
            c941030aUE = (C1430760nE7) GsonProtectorUtils.fromJson(GsonHelper.get(), str2, new TypeToken<C941030aUE<UploadResult>>() { // from class: X.0od4
            }.getType());
            if (c941030aUE == null) {
                c941030aUE = new C941030aUE();
            } else {
                try {
                    if (c941030aUE.statusCode != 0) {
                        c941030aUE.error = (RequestError) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str2), "data")), RequestError.class);
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.LiveMediaRecordActivity", "uplarfi", "org/json/JSONException", ProfileManager.VERSION);
                    C1EWD.LIZLLL("LiveMediaRecordActivity", "uploadFile", e2);
                }
            }
        }
        emitter.onNext(new Pair(c941030aUE, (File) aOSubscribeS54S1200000_30.l2));
    }

    public AOSubscribeS54S1200000_30(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
