package Y;

import X.C08RA;
import X.C10W9;
import X.C116U;
import X.C19339510ec;
import X.C19358710hi;
import X.C19765312Eu;
import X.C412290FzM;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabAutoLandingExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabAutoLandingGlobalExperiment;
import com.ss.android.ugc.aweme.playlet.profiletab.api.PlayletTabApi;
import com.ss.android.ugc.aweme.playlet.profiletab.presenter.SeriesTabLoadCountSettings;
import com.ss.android.ugc.aweme.profile.PostSerialType;
import com.ss.android.ugc.aweme.profile.api.BlockApi;
import com.ss.android.ugc.aweme.profile.cover.VideoDownloadHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import com.ss.android.ugc.aweme.storage.util.LocalBasicUserStorage;
import com.ss.android.ugc.aweme.update.storage.UpdateApkInfoManager;
import com.ss.android.ugc.aweme.userservice.UserService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ACallableS425S0100000_38 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            default:
                return null;
        }
    }

    public static final Object call$7(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        Observable<?> observable = ((C116U) aCallableS425S0100000_38.l0).b;
        if (observable != null) {
            return observable.blockingSingle();
        }
        return null;
    }

    public static final Object call$8(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        return LocalBasicUserStorage.LIZ.LJ((SceneType) aCallableS425S0100000_38.l0);
    }

    public static final Object call$2(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        BlockApi.BlockRequestBean blockRequestBean = (BlockApi.BlockRequestBean) aCallableS425S0100000_38.l0;
        return BlockApi.LIZ(blockRequestBean.LIZJ, blockRequestBean.LIZLLL, blockRequestBean.LIZ, blockRequestBean.LIZIZ, blockRequestBean.LJFF);
    }

    public static final Object call$4(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        Keva.getRepo("keva_repo_profile_component").storeInt(C08RA.LIZ("post_tab_serial_type"), ((PostSerialType) aCallableS425S0100000_38.l0).getServerCode());
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        UpdateApkInfoManager.LIZIZ.storeString("update_info_data", GsonUtil.toJson((C19765312Eu) aCallableS425S0100000_38.l0));
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        int i;
        C19358710hi c19358710hi = (C19358710hi) aCallableS425S0100000_38.l0;
        int i2 = c19358710hi.LIZJ;
        if (i2 == 0) {
            i = 0;
        } else if (i2 == 1) {
            i = 1;
        } else {
            i = 2;
        }
        return UserService.LJJLIIIJ().LJJIIZI(new C19339510ec(c19358710hi.LIZ, i, c19358710hi.LIZLLL, Boolean.valueOf(c19358710hi.LJIILL), Integer.valueOf(c19358710hi.LJIILLIIL)));
    }

    public static final Object call$1(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        int i;
        C19358710hi c19358710hi = (C19358710hi) aCallableS425S0100000_38.l0;
        int i2 = c19358710hi.LIZJ;
        if (i2 == 0) {
            i = 0;
        } else if (i2 == 1) {
            i = 1;
        } else {
            i = 2;
        }
        return UserService.LJJLIIIJ().LJJIIZI(new C19339510ec(c19358710hi.LIZ, i, c19358710hi.LIZLLL, Boolean.valueOf(c19358710hi.LJIILL), Integer.valueOf(c19358710hi.LJIILLIIL)));
    }

    public static final Object call$3(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        try {
            VideoDownloadHelper videoDownloadHelper = (VideoDownloadHelper) aCallableS425S0100000_38.l0;
            AwemeCancelableProgressDialog awemeCancelableProgressDialog = videoDownloadHelper.b;
            if (awemeCancelableProgressDialog != null) {
                awemeCancelableProgressDialog.setProgress(videoDownloadHelper.f);
                return Unit.INSTANCE;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.cov.VideoDownloadHelper$onProgress$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return Unit.INSTANCE;
        }
    }

    public static final Object call$5(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        User user = ((C10W9) aCallableS425S0100000_38.l0).c;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_share_person", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreShareAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreShareAction$createCustomView$$inlined$callTaskInIO$1", "call", "()Ljava/lang/Object;", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((UserPandaFragment) aCallableS425S0100000_38.l0).N.LJFF);
        eventMapBuilderNewBuilder.appendParam("to_user_id", ((UserPandaFragment) aCallableS425S0100000_38.l0).N.LJJIIZI);
        eventMapBuilderNewBuilder.appendParam("is_preload", Boolean.valueOf(((UserPandaFragment) aCallableS425S0100000_38.l0).D));
        eventMapBuilderNewBuilder.appendParam("load_duration", SystemClock.elapsedRealtime() - ((UserPandaFragment) aCallableS425S0100000_38.l0).C);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("load_personal_detail_end", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", "com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment$onLoadUserSuccess$4", "call", "()Ljava/lang/Object;", "0");
        return null;
    }

    public static final Object call$10(ACallableS425S0100000_38 aCallableS425S0100000_38) {
        String str;
        String str2;
        String str3;
        Long l;
        if (!SeriesTabAutoLandingExperiment.LIZ() && !SeriesTabAutoLandingGlobalExperiment.LIZ()) {
            PlayletTabApi.LIZ.getClass();
            PlayletTabApi playletTabApiLIZ = C412290FzM.LIZ();
            int iLIZ = SeriesTabLoadCountSettings.LIZ();
            Object obj = ((Object[]) aCallableS425S0100000_38.l0)[1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = ((Object[]) aCallableS425S0100000_38.l0)[2];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            return playletTabApiLIZ.getPlayletTabList(0L, iLIZ, (String) obj, (String) obj2, null, null, null, null).get();
        }
        PlayletTabApi.LIZ.getClass();
        PlayletTabApi playletTabApiLIZ2 = C412290FzM.LIZ();
        int iLIZ2 = SeriesTabLoadCountSettings.LIZ();
        Object obj3 = ((Object[]) aCallableS425S0100000_38.l0)[1];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        String str4 = (String) obj3;
        Object obj4 = ((Object[]) aCallableS425S0100000_38.l0)[2];
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
        String str5 = (String) obj4;
        Object[] objArr = (Object[]) aCallableS425S0100000_38.l0;
        Object obj5 = objArr[3];
        if (obj5 instanceof String) {
            str = (String) obj5;
        } else {
            str = null;
        }
        Object obj6 = objArr[4];
        if (obj6 instanceof String) {
            str2 = (String) obj6;
        } else {
            str2 = null;
        }
        Object obj7 = objArr[5];
        if (obj7 instanceof String) {
            str3 = (String) obj7;
        } else {
            str3 = null;
        }
        Object obj8 = objArr[6];
        if (obj8 instanceof Long) {
            l = (Long) obj8;
        } else {
            l = null;
        }
        return playletTabApiLIZ2.getPlayletTabList(0L, iLIZ2, str4, str5, str, str2, str3, l).get();
    }

    public ACallableS425S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
