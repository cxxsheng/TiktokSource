package X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.model.GoogleDialogPredictResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* renamed from: X.1Imn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397661Imn extends C2397651Imm {
    @Override // X.C2397651Imm, X.AbstractC452850Hia
    public final String LJIIIZ() {
        return "MagicOs7CustomPermissionDialogAbility";
    }

    @Override // X.C2397651Imm
    public final int LJIILLIIL(LinearLayout linearLayout) {
        return 0;
    }

    @Override // X.C2397651Imm, X.AbstractC452850Hia
    public final String LJIIJJI(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isAvailable]mAvailable:");
        sb.append(this.h);
        C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", StringBuilderCache.release(sb));
        try {
            String strLJIILJJIL = LJIILJJIL(context);
            if (!TextUtils.equals(strLJIILJJIL, ProfileManager.VERSION)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[isAvailable]return false because superAvailable:");
                sb2.append(strLJIILJJIL);
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", StringBuilderCache.release(sb2));
                this.h = strLJIILJJIL;
                return strLJIILJJIL;
            }
            C2397691Imq c2397691Imq = (C2397691Imq) C0HW1.LIZ(C2397691Imq.class, this.f.LJJIJIIJI);
            this.L = c2397691Imq;
            if (c2397691Imq == null) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mMagicOsExtraConfig is null");
                this.h = "mMagicOsExtraConfig is null";
                return "mMagicOsExtraConfig is null";
            }
            String string = this.k.obtainStyledAttributes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "GrantPermissions.FilterTouches", "style", this.j), new int[]{R.attr.windowAnimationStyle}).getString(0);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[isAvailable]activityAnim:");
            sb3.append(string);
            C0HZA.LJI("MagicOs7CustomPermissionDialogAbility", StringBuilderCache.release(sb3));
            if (!TextUtils.isEmpty(string)) {
                C0HZA.LJI("MagicOs7CustomPermissionDialogAbility", "[isAvailable]configLongAnimTime:17694722");
                C452230Hha c452230Hha = this.f;
                if (17694722 < c452230Hha.LJII) {
                    c452230Hha.LJII = 17694722L;
                    C0HZA.LJI("MagicOs7CustomPermissionDialogAbility", "[isAvailable]update sysDialogEnterAnimDuration to 17694722");
                }
            }
            this.i.LIZ = C837690Wmq.LIZIZ(this.k, "magic_dimens_dialog_bottom", this.j);
            C452870Hic c452870Hic = this.i;
            if (c452870Hic.LIZ == -1.0f) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogButtonBottomY is -1");
                this.h = "mSysDialogButtonBottomY is -1";
                return "mSysDialogButtonBottomY is -1";
            }
            c452870Hic.LJII = C837690Wmq.LIZJ(this.k, this.j);
            C452870Hic c452870Hic2 = this.i;
            if (c452870Hic2.LJII == null) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because dialogBackgroundDrawable is null");
                this.h = "dialogBackgroundDrawable is null";
                return "dialogBackgroundDrawable is null";
            }
            c452870Hic2.LJI = C837690Wmq.LIZIZ(this.k, "magic_corner_radius_dialog", this.j);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[isAvailable]dialogCornerRadius:");
            sb4.append(this.i.LJI);
            C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", StringBuilderCache.release(sb4));
            if (this.i.LJI == -1) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because dialogCornerRadius is -1");
                this.h = "dialogCornerRadius is -1";
                return "dialogCornerRadius is -1";
            }
            TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "PermissionGrantButtonList", "style", this.j), new int[]{R.attr.paddingTop, R.attr.paddingBottom, R.attr.layout_marginStart, R.attr.layout_marginEnd});
            this.i.LJIJJ = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
            this.i.LJIJJLI = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
            this.i.LJIJ = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
            this.i.LJIJI = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
            C452870Hic c452870Hic3 = this.i;
            if (c452870Hic3.LJIJJLI == -1) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mButtonListPaddingBottom is -1");
                this.h = "mButtonListPaddingBottom is -1";
                return "mButtonListPaddingBottom is -1";
            }
            if (c452870Hic3.LJIJJ == -1) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mButtonListPaddingTop is -1");
                this.h = "mButtonListPaddingTop is -1";
                return "mButtonListPaddingTop is -1";
            }
            if (c452870Hic3.LJIJ == -1) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mButtonListMarginStart is -1");
                this.h = "mButtonListMarginStart is -1";
                return "mButtonListMarginStart is -1";
            }
            if (c452870Hic3.LJIJI == -1) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mButtonListMarginEnd is -1");
                this.h = "mButtonListMarginEnd is -1";
                return "mButtonListMarginEnd is -1";
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "PermissionGrantButtonDeny", "style", this.j);
            this.f1595m = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mRejectButtonStyleId<0");
                this.h = "mRejectButtonStyleId<0";
                return "mRejectButtonStyleId<0";
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "PermissionGrantButtonAllow", "style", this.j);
            this.l = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2;
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 <= 0) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mGrantButtonStyleId<0");
                this.h = "mGrantButtonStyleId<0";
                return "mGrantButtonStyleId<0";
            }
            this.i.LJIL = this.k.obtainStyledAttributes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "PermissionGrantButton", "style", this.j), new int[]{R.attr.layout_marginTop}).getDimensionPixelSize(0, -1);
            if (this.i.LJIL <= 0) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mButtonMarginTop<0");
                this.h = "mButtonMarginTop<0";
                return "mButtonMarginTop<0";
            }
            this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "parentPanel", "id", "android");
            this.f5043J = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "button1", "id", "android");
            this.K = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "button2", "id", "android");
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "androidhnext:style/Theme.Magic.Dialog", null, null);
            this.H = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3;
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3 <= 0) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogStyleId<0");
                this.h = "mSysDialogStyleId<0";
                return "mSysDialogStyleId<0";
            }
            int i = Integer.parseInt(this.k.obtainStyledAttributes(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3, new int[]{R.attr.buttonBarButtonStyle}).getString(0).substring(1));
            this.z = i;
            if (i <= 0) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogButtonStyleId<0");
                this.h = "mSysDialogButtonStyleId<0";
                return "mSysDialogButtonStyleId<0";
            }
            if (!TextUtils.isEmpty(this.L.LIZ) && this.L.LIZ.endsWith("px")) {
                this.A = Integer.parseInt(this.L.LIZ.substring(0, 1));
            } else {
                this.A = C837690Wmq.LIZIZ(this.k, this.L.LIZ, this.j);
            }
            if (this.A < 0) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mSpaceBetweenButton<0");
                this.h = "mSpaceBetweenButton<0";
                return "mSpaceBetweenButton<0";
            }
            if (!TextUtils.isEmpty(this.L.LIZIZ)) {
                int iLIZIZ = C837690Wmq.LIZIZ(this.k, this.L.LIZIZ, this.j);
                this.B = iLIZIZ;
                if (iLIZIZ < 0) {
                    C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mSpaceBetweenButtonHeight<0");
                    this.h = "mSpaceBetweenButtonHeight<0";
                    return "mSpaceBetweenButtonHeight<0";
                }
            }
            if (!TextUtils.isEmpty(this.L.LIZJ)) {
                int iLIZIZ2 = C837690Wmq.LIZIZ(this.k, this.L.LIZJ, this.j);
                this.C = iLIZIZ2;
                if (iLIZIZ2 < 0) {
                    C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mSpaceBetweenButtonMarginHor<0");
                    this.h = "mSpaceBetweenButtonMarginHor<0";
                    return "mSpaceBetweenButtonMarginHor<0";
                }
            }
            if (!TextUtils.isEmpty(this.L.LIZLLL)) {
                int iLIZIZ3 = C837690Wmq.LIZIZ(this.k, this.L.LIZLLL, this.j);
                this.D = iLIZIZ3;
                if (iLIZIZ3 < 0) {
                    C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mSpaceBetweenButtonMarginBottom<0");
                    this.h = "mSpaceBetweenButtonMarginBottom<0";
                    return "mSpaceBetweenButtonMarginBottom<0";
                }
            }
            if (!TextUtils.isEmpty(this.L.LJ)) {
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), this.L.LJ, "color", this.j);
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier4 < 0) {
                    C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mSpaceBetweenButtonBackgroundColorId<0");
                    this.h = "mSpaceBetweenButtonBackgroundColorId<0";
                    return "mSpaceBetweenButtonBackgroundColorId<0";
                }
                this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.k.getResources(), iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier4);
            }
            if (!TextUtils.isEmpty(this.L.LJFF)) {
                int iLIZIZ4 = C837690Wmq.LIZIZ(this.k, this.L.LJFF, this.j);
                this.E = iLIZIZ4;
                if (iLIZIZ4 < 0) {
                    C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mHorButtonListPaddingHor<0");
                    this.h = "mHorButtonListPaddingHor<0";
                    return "mHorButtonListPaddingHor<0";
                }
            }
            if (!TextUtils.isEmpty(this.L.LJI)) {
                int iLIZIZ5 = C837690Wmq.LIZIZ(this.k, this.L.LJI, this.j);
                this.F = iLIZIZ5;
                if (iLIZIZ5 < 0) {
                    C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mVerButtonListPaddingHor<0");
                    this.h = "mVerButtonListPaddingHor<0";
                    return "mVerButtonListPaddingHor<0";
                }
            }
            int i2 = Integer.parseInt(this.k.obtainStyledAttributes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.k.getResources(), "Theme.PermissionGrantDialog", "style", this.j), new int[]{R.attr.buttonBarButtonStyle}).getString(0).substring(1));
            this.z = i2;
            if (i2 <= 0) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because mSysDialogButtonStyleId<0");
                this.h = "mSysDialogButtonStyleId<0";
                return "mSysDialogButtonStyleId<0";
            }
            Map<String, String> map = this.f.LJIIZILJ;
            if (map == null) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because agreeButtonText for orientation map is null");
                this.h = "agreeButtonText for orientation is null";
                return "agreeButtonText for orientation is null";
            }
            GoogleDialogPredictResult googleDialogPredictResult = GoogleDialogPredictResult.FIRST_SHOW;
            if (TextUtils.isEmpty(map.get(googleDialogPredictResult.showType))) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because first agree button text for orientation is null");
                this.h = "first agree button text for orientation is null";
                return "first agree button text for orientation is null";
            }
            GoogleDialogPredictResult googleDialogPredictResult2 = GoogleDialogPredictResult.SECOND_SHOW;
            if (TextUtils.isEmpty(map.get(googleDialogPredictResult2.showType))) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because second agree button text for orientation is null");
                this.h = "second agree button text for orientation is null";
                return "second agree button text for orientation is null";
            }
            Map<String, String> map2 = this.f.LJIJ;
            if (map2 == null) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because rejectButtonText map for orientation is null");
                this.h = "rejectButtonText for orientation is null";
                return "rejectButtonText for orientation is null";
            }
            if (TextUtils.isEmpty(map2.get(googleDialogPredictResult.showType))) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because first reject button text for orientation is null");
                this.h = "first reject text for orientation is null";
                return "first reject text for orientation is null";
            }
            if (TextUtils.isEmpty(map2.get(googleDialogPredictResult2.showType))) {
                C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", "[isAvailable]return false because second reject button text for orientation is null");
                this.h = "second reject text for orientation is null";
                return "second reject text for orientation is null";
            }
            this.h = ProfileManager.VERSION;
            return ProfileManager.VERSION;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.cus2.di.MagicOs7CustomPermissionDialogAbility", "isAvailable", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[isAvailable]return false because exception:");
            sb5.append(th.getLocalizedMessage());
            C0HZA.LIZIZ("MagicOs7CustomPermissionDialogAbility", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("exception:");
            sb6.append(th.getLocalizedMessage());
            String strRelease = StringBuilderCache.release(sb6);
            this.h = strRelease;
            return strRelease;
        }
    }
}
