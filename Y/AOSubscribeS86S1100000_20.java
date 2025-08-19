package Y;

import X.C0IQ9;
import X.C0WY6;
import X.C0WYL;
import X.C0XEV;
import X.C0XEY;
import X.C0XP2;
import X.C0XP6;
import X.C0XPC;
import X.C1BQX;
import X.C831060Wc9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarFragmentV2;
import com.ss.android.ugc.aweme.sidebar.ProfileSideBarFragment;
import com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarLogicManager;
import com.ss.android.ugc.aweme.sidebar.component.assetinfo.AssetInfoComponent;
import com.ss.android.ugc.aweme.sidebar.component.collect.MyCollectComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.viewmodel.ProfileSideBarViewModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes14.dex */
public class AOSubscribeS86S1100000_20 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS86S1100000_20 aOSubscribeS86S1100000_20, ObservableEmitter emitter) {
        String strString;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Request.Builder builder = new Request.Builder();
        builder.url(aOSubscribeS86S1100000_20.s0);
        try {
            Response responseExecute = ((OkHttpClient) aOSubscribeS86S1100000_20.l1).newCall(builder.build()).execute();
            if (responseExecute.isSuccessful()) {
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody != null && (strString = responseBodyBody.string()) != null) {
                    emitter.onNext(strString);
                }
                emitter.onComplete();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HTTP error code: ");
            sb.append(responseExecute.code());
            emitter.onError(new Throwable(StringBuilderCache.release(sb)));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.OfflineActiveDownloadManager$requestFallbackApi$1", "sub1", "java/io/IOException", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }

    public static final void subscribe$1(AOSubscribeS86S1100000_20 aOSubscribeS86S1100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = ((HomeSideBarLogicManager) aOSubscribeS86S1100000_20.l1).d;
        if (homeSideBarContainerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            homeSideBarContainerViewModel = null;
        }
        C0XPC c0xpcBl1 = homeSideBarContainerViewModel.bl1();
        if (c0xpcBl1 != null) {
            HomeSideBarLogicManager homeSideBarLogicManager = (HomeSideBarLogicManager) aOSubscribeS86S1100000_20.l1;
            String str = aOSubscribeS86S1100000_20.s0;
            boolean zLJIIZILJ = homeSideBarLogicManager.LJIIZILJ(c0xpcBl1);
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadView initComponentsManager:");
            sb.append(zLJIIZILJ);
            sb.append(" from:");
            sb.append(str);
            c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
        }
        it.onNext(Boolean.TRUE);
    }

    public static final void subscribe$2(AOSubscribeS86S1100000_20 aOSubscribeS86S1100000_20, ObservableEmitter it) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C0WYL c0wyl = (C0WYL) GsonProvider.CC.get().getGson().fromJson(aOSubscribeS86S1100000_20.s0, ((AssetInfoComponent) aOSubscribeS86S1100000_20.l1).LJJLIIIJILLIZJL());
            List<C0WY6> listLIZ = c0wyl.LIZ();
            if (listLIZ == null) {
                listLIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            if (AssetInfoComponent.LJJJLZIJ(listLIZ)) {
                it.onNext(new C0IQ9(c0wyl));
            } else {
                it.onNext(new C0IQ9(null));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.com3.ass29.AssetInfoComponent$handleModuleData$disposable$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            it.onError(thM1869exceptionOrNullimpl);
        }
    }

    public static final void subscribe$5(AOSubscribeS86S1100000_20 aOSubscribeS86S1100000_20, ObservableEmitter it) {
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileSideBarViewModel profileSideBarViewModel = ((ProfileSideBarFragment) aOSubscribeS86S1100000_20.l1).l;
        if (profileSideBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            profileSideBarViewModel = null;
        }
        Pair<C0XP2, C0XP2> pairYk1 = profileSideBarViewModel.Yk1();
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadView from:");
        sb.append(aOSubscribeS86S1100000_20.s0);
        sb.append(" dataEmpty:");
        if (pairYk1 == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c0xp6.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb));
        it.onNext(Boolean.TRUE);
    }

    public static final void subscribe$6(AOSubscribeS86S1100000_20 aOSubscribeS86S1100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = ((HomeSideBarFragmentV2) aOSubscribeS86S1100000_20.l1).z;
        if (homeSideBarContainerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            homeSideBarContainerViewModel = null;
        }
        C0XPC c0xpcBl1 = homeSideBarContainerViewModel.bl1();
        if (c0xpcBl1 != null) {
            HomeSideBarFragmentV2 homeSideBarFragmentV2 = (HomeSideBarFragmentV2) aOSubscribeS86S1100000_20.l1;
            String str = aOSubscribeS86S1100000_20.s0;
            boolean zBV = homeSideBarFragmentV2.BV(c0xpcBl1);
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadView initComponentsManager:");
            sb.append(zBV);
            sb.append(" from:");
            sb.append(str);
            c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
        }
        it.onNext(Boolean.TRUE);
    }

    public static final void subscribe$3(AOSubscribeS86S1100000_20 aOSubscribeS86S1100000_20, ObservableEmitter it) {
        List arrayList;
        Intrinsics.checkNotNullParameter(it, "it");
        List arrayList2 = new ArrayList();
        try {
            List listLIZ = ((C0XEV) GsonProvider.CC.get().getGson().fromJson(aOSubscribeS86S1100000_20.s0, new TypeToken<C0XEV<C831060Wc9>>() { // from class: X.0XEM
            }.getType())).LIZ();
            if (listLIZ == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ)) == null) {
                arrayList = new ArrayList();
            }
            arrayList2 = arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.col.MyCollectComponent$updateData$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("MyCollectComponent", "updateData e:" + e);
        }
        int size = arrayList2.size();
        int i = ((MyCollectComponent) aOSubscribeS86S1100000_20.l1).z;
        if (size > i) {
            arrayList2 = arrayList2.subList(0, i);
        } else if (arrayList2.size() < ((MyCollectComponent) aOSubscribeS86S1100000_20.l1).y) {
            it.onNext(new C0IQ9(null));
            return;
        }
        it.onNext(new C0IQ9(arrayList2));
    }

    public static final void subscribe$4(AOSubscribeS86S1100000_20 aOSubscribeS86S1100000_20, ObservableEmitter it) {
        Collection collectionSubList;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        try {
            List listLIZ = ((C0XEV) GsonProvider.CC.get().getGson().fromJson(aOSubscribeS86S1100000_20.s0, new TypeToken<C0XEV<C0XEY>>() { // from class: X.0XEF
            }.getType())).LIZ();
            if (listLIZ != null) {
                Iterator it2 = listLIZ.iterator();
                while (it2.hasNext()) {
                    arrayList.add((C0XEY) it2.next());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.recentgame.RecommendGameComponent$updateDataV2$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("RecommendGameComponent", "updateData e:" + e);
        }
        if (arrayList.size() > 3) {
            collectionSubList = arrayList.subList(0, 3);
        } else {
            int size = arrayList.size();
            collectionSubList = arrayList;
            if (size < ((RecommendGameComponent) aOSubscribeS86S1100000_20.l1).y) {
                it.onNext(new C0IQ9(null));
                return;
            }
        }
        it.onNext(new C0IQ9(collectionSubList));
    }

    public AOSubscribeS86S1100000_20(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
