package X;

import android.os.Bundle;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.formatapi.FormatUtil;
import com.bytedance.android.formatapi.experiment.EnableFoldPadShowFormat;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.format.FormatMyProfileAvatarExitConfigSettings;
import com.ss.android.ugc.aweme.profile.format.FormatMyProfileAvatarStatus;
import com.ss.android.ugc.aweme.profile.model.FormatData;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19aM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21606319aM {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJ(com.ss.android.ugc.aweme.profile.model.User r3) {
        /*
            r2 = 1
            if (r3 == 0) goto L29
            com.ss.android.ugc.aweme.profile.model.FormatData r0 = r3.getNowFormatData()
            X.19aQ r1 = com.ss.android.ugc.aweme.profile.format.FormatMyProfileAvatarStatus.Companion
            if (r0 == 0) goto L5e
            int r0 = r0.getFormatStatus()
        Lf:
            r1.getClass()
            com.ss.android.ugc.aweme.profile.format.FormatMyProfileAvatarStatus r0 = X.C21606719aQ.LIZ(r0)
            int[] r1 = X.C21606419aN.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L2b
            r0 = 2
            if (r1 == r0) goto L2b
            r0 = 3
            if (r1 == r0) goto L41
            r0 = 4
            if (r1 == r0) goto L41
        L29:
            r2 = 0
        L2a:
            return r2
        L2b:
            int r1 = X.C10RI.LJIIIZ(r3)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.profile.format.EnableFormatCreateExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L29
            int r0 = X.C00EN.LIZ
            if (r1 < r0) goto L29
        L41:
            kotlin.Lazy r0 = com.bytedance.android.formatapi.FormatUtil.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2a
            kotlin.Lazy r0 = com.bytedance.android.formatapi.experiment.EnableFoldPadShowFormat.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L29
            return r2
        L5e:
            r0 = -1
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21606319aM.LJ(com.ss.android.ugc.aweme.profile.model.User):boolean");
    }

    @JvmStatic
    public static final boolean LJI(User user, Bundle bundle) {
        FormatData nowFormatData;
        if ((bundle == null || bundle.getInt("hide_format_entrance", -1) != 1) && user != null && (nowFormatData = user.getNowFormatData()) != null && nowFormatData.getFormatStatus() > 0) {
            if (!((Boolean) FormatUtil.LIZ.getValue()).booleanValue() || ((Boolean) EnableFoldPadShowFormat.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJFF(SmartImageView view, boolean z, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (z) {
            FormatMyProfileAvatarStatus.Companion.getClass();
            int i2 = C21606419aN.LIZ[C21606719aQ.LIZ(i).ordinal()];
            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
                return;
            }
            view.setActualImageResource(R.drawable.__res_0x7f0827c6);
            return;
        }
        view.setActualImageResource(R.drawable.__res_0x7f0827c7);
    }

    @JvmStatic
    public static final Pair LIZLLL(Bundle bundle, User user, String source) {
        FormatData nowFormatData;
        Intrinsics.checkNotNullParameter(source, "source");
        int formatStatus = -1;
        if (bundle != null && bundle.getInt("hide_format_entrance", -1) == 1) {
            return new Pair(Boolean.FALSE, FormatMyProfileAvatarStatus.INVALID);
        }
        C21606719aQ c21606719aQ = FormatMyProfileAvatarStatus.Companion;
        if (user != null && (nowFormatData = user.getNowFormatData()) != null) {
            formatStatus = nowFormatData.getFormatStatus();
        }
        c21606719aQ.getClass();
        FormatMyProfileAvatarStatus formatMyProfileAvatarStatusLIZ = C21606719aQ.LIZ(formatStatus);
        boolean zLJ = LJ(user);
        if (zLJ && (formatMyProfileAvatarStatusLIZ == FormatMyProfileAvatarStatus.INACTIVE || formatMyProfileAvatarStatusLIZ == FormatMyProfileAvatarStatus.INVALID)) {
            boolean z = C11AY.LJI;
            if (!z) {
                Keva keva = C11AY.LJ;
                int i = keva.getInt(C11AY.LIZJ, 0);
                int i2 = keva.getInt(C11AY.LIZLLL, 0);
                C775950UPe c775950UPe = (C775950UPe) FormatMyProfileAvatarExitConfigSettings.LIZIZ.getValue();
                if (i >= c775950UPe.LIZJ() || i2 >= c775950UPe.LIZ()) {
                    C11AY.LJI = true;
                }
                z = C11AY.LJI;
            }
            zLJ = !z;
        }
        return new Pair(Boolean.valueOf(zLJ), formatMyProfileAvatarStatusLIZ);
    }

    @JvmStatic
    public static final void LIZ(FragmentActivity context, long j, long j2, Bundle extraParams, Bundle mobParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        C2202681B2p c2202681B2p = new C2202681B2p(context, j, j2);
        c2202681B2p.LIZLLL = extraParams;
        c2202681B2p.LJ = mobParams;
        c2202681B2p.LJFF = Long.valueOf(System.currentTimeMillis());
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        if (iFormatOuterServiceLJIIIIZZ == null) {
            DuxToast.showText(context, "暂时无法访问，请稍后再试");
        } else {
            iFormatOuterServiceLJIIIIZZ.LJI();
            C2202641B2l.LIZ.LIZ(c2202681B2p);
        }
    }

    @JvmStatic
    public static final void LIZIZ(User user, String str, String str2, FormatMyProfileAvatarStatus status, String str3) {
        String str4;
        Intrinsics.checkNotNullParameter(status, "status");
        if (user == null) {
            return;
        }
        FormatData nowFormatData = user.getNowFormatData();
        if ((nowFormatData != null && nowFormatData.getTeamType() == 0) || status != FormatMyProfileAvatarStatus.ACTIVE) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
            String uid = user.getUid();
            if (uid == null) {
                uid = "0L";
            }
            eventMapBuilderNewBuilder.appendParam("format_owner_id", uid);
            eventMapBuilderNewBuilder.appendParam("avatar_activate_status", C21606619aP.LIZ(status));
            FormatData nowFormatData2 = user.getNowFormatData();
            if (nowFormatData2 != null && nowFormatData2.isShow()) {
                str4 = "open";
            } else {
                str4 = "private";
            }
            eventMapBuilderNewBuilder.appendParam("avatar_status", str4);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("format_detail_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.format.ProfileFormatUtils", "com.ss.android.ugc.aweme.profile.format.ProfileFormatUtils", "logMyFormatEntranceShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/format/FormatMyProfileAvatarStatus;Ljava/lang/String;)V", ProfileManager.VERSION);
            return;
        }
        LIZJ(user, str, str2, str3, null);
    }

    @JvmStatic
    public static final void LIZJ(User user, String str, String str2, String str3, String str4) {
        long formatId;
        long botId;
        FormatData data;
        FormatData data2;
        FormatData data3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        long ownerUid = 0;
        if (user != null && (data3 = user.formatData()) != null) {
            formatId = data3.getFormatId();
        } else {
            formatId = 0;
        }
        eventMapBuilderNewBuilder.appendParam("format_id", formatId);
        if (user != null && (data2 = user.formatData()) != null) {
            botId = data2.getBotId();
        } else {
            botId = 0;
        }
        eventMapBuilderNewBuilder.appendParam("format_digital_human_id", botId);
        if (user != null && (data = user.formatData()) != null) {
            ownerUid = data.getOwnerUid();
        }
        eventMapBuilderNewBuilder.appendParam("format_owner_id", ownerUid);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str3);
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("format_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.format.ProfileFormatUtils", "com.ss.android.ugc.aweme.profile.format.ProfileFormatUtils", "logUserFormatEntranceShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
