package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity;
import com.ss.android.ugc.aweme.face2face.event.Face2FaceAdvertisementActivityInfo;
import com.ss.android.ugc.aweme.face2face.setting.F2fFollowNoticeAnimExpiredDuration;
import com.ss.android.ugc.aweme.face2face.v2.F2FActivityV2;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel;
import com.ss.android.ugc.aweme.face2face.v2.VideoReceivingState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381840lxD {
    public static final C1381840lxD LIZ = new C1381840lxD();

    public final long LIZ() {
        return ((Number) F2fFollowNoticeAnimExpiredDuration.LIZ.getValue()).longValue();
    }

    public final boolean LIZJ(FragmentActivity fragmentActivity) {
        if (!(fragmentActivity instanceof Face2FaceAddFriendActivity) && !(fragmentActivity instanceof F2FActivityV2)) {
            return false;
        }
        return true;
    }

    public final void LJ(Context context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = (Activity) context;
        try {
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            intent.setFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 65281);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fac1.f2f2", "opgpsset", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1865boximpl(objCreateFailure);
    }

    public final boolean LIZLLL(Activity activity) {
        if (!(activity instanceof F2FActivityV2)) {
            return false;
        }
        F2FUserViewModel f2FUserViewModel = (F2FUserViewModel) ((F2FActivityV2) activity).b.getValue();
        f2FUserViewModel.getClass();
        VideoReceivingState[] videoReceivingStateArr = {VideoReceivingState.SHOWING, VideoReceivingState.RECEIVED};
        LinkedHashMap<String, VideoReceivingState> linkedHashMap = f2FUserViewModel.u;
        if (linkedHashMap.isEmpty()) {
            return false;
        }
        Iterator<Map.Entry<String, VideoReceivingState>> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (ArraysKt___ArraysKt.contains(videoReceivingStateArr, it.next().getValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final String LIZIZ(Context context, String type) {
        C1381850lxE c1381850lxELJJZZI;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo = C679360Qe3.LIZ;
        C1381850lxE c1381850lxELIZ = c1381850lxE;
        C1381850lxE c1381850lxE = new C1381850lxE(context.getResources().getString(R.string.__res_0x7f11314f), context.getResources().getString(R.string.__res_0x7f1132a2), context.getResources().getString(R.string.__res_0x7f1133b9), context.getResources().getString(R.string.__res_0x7f1125b7), context.getResources().getString(R.string.__res_0x7f113291), context.getResources().getString(R.string.__res_0x7f1133b2), context.getResources().getString(R.string.__res_0x7f1133b3), context.getResources().getString(R.string.__res_0x7f1125b7));
        if (face2FaceAdvertisementActivityInfo != null) {
            c1381850lxELJJZZI = face2FaceAdvertisementActivityInfo.LJJZZI();
            if (c1381850lxELJJZZI != null) {
                c1381850lxELIZ = C1381860lxF.LIZ(c1381850lxELJJZZI, c1381850lxE);
            }
        } else {
            c1381850lxELJJZZI = null;
        }
        switch (type.hashCode()) {
            case -1814810468:
                if (type.equals("btnTxtsNorelation")) {
                    return c1381850lxELIZ.LJII();
                }
                return "";
            case -934146441:
                if (type.equals("btnTxtsAcceptFollowRequest")) {
                    return c1381850lxELIZ.LIZ();
                }
                return "";
            case -695516974:
                if (type.equals("btnTxtsFollowing")) {
                    return c1381850lxELIZ.LJI();
                }
                return "";
            case -375450947:
                if (type.equals("localTextsDoubleFollow")) {
                    return c1381850lxE.LIZIZ();
                }
                return "";
            case -333878462:
                if (type.equals("remoteTextsDoubleFollow")) {
                    if (c1381850lxELJJZZI == null) {
                        return null;
                    }
                    return c1381850lxELJJZZI.LIZIZ();
                }
                return "";
            case -299530833:
                if (type.equals("btnTxtsFollowed")) {
                    return c1381850lxELIZ.LJFF();
                }
                return "";
            case 244816199:
                if (type.equals("btnTxtsFollowRequestAccept")) {
                    return c1381850lxELIZ.LIZLLL();
                }
                return "";
            case 396127156:
                if (type.equals("localTextsEachother")) {
                    return c1381850lxE.LIZJ();
                }
                return "";
            case 631990607:
                if (type.equals("remoteTextsEachother")) {
                    if (c1381850lxELJJZZI == null) {
                        return null;
                    }
                    return c1381850lxELJJZZI.LIZJ();
                }
                return "";
            case 1532095550:
                if (type.equals("btnTxtsFollowRequested")) {
                    return c1381850lxELIZ.LJ();
                }
                return "";
            default:
                return "";
        }
    }
}
