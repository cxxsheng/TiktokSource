package Y;

import X.AnonymousClass1768;
import X.C1148580fsz;
import X.C1148680ft9;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInLinkSettingDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS2S0010000_43 implements Function1 {
    public final int $t;
    public boolean z0;

    public static final Object invoke$0(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        return AnchorInLinkSettingDialog.updateShowExtScoreSetting$lambda$33(aObjectS2S0010000_43.z0, (ExtraResponse) obj);
    }

    public static final Object invoke$1(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        return AnchorInLinkSettingDialog.updateShowExtScoreSetting$lambda$35(aObjectS2S0010000_43.z0, (Throwable) obj);
    }

    public static final Object invoke$2(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        return AnchorInLinkSettingDialog.onViewCreated$lambda$17$lambda$11(aObjectS2S0010000_43.z0, (ExtraResponse) obj);
    }

    public static final Object invoke$3(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        return AnchorInLinkSettingDialog.onViewCreated$lambda$32$lambda$26(aObjectS2S0010000_43.z0, (ExtraResponse) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$10(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJJIII(aObjectS2S0010000_43.z0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$16(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJJIFFI(aObjectS2S0010000_43.z0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJIILLIIL(aObjectS2S0010000_43.z0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJJ(aObjectS2S0010000_43.z0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJJI(aObjectS2S0010000_43.z0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJIJ(aObjectS2S0010000_43.z0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJIIZILJ(aObjectS2S0010000_43.z0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJJII(aObjectS2S0010000_43.z0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJIJI(aObjectS2S0010000_43.z0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJIJJ(aObjectS2S0010000_43.z0);
        return Unit.INSTANCE;
    }

    public AObjectS2S0010000_43(boolean z, int i) {
        this.$t = i;
        this.z0 = z;
    }

    public static final Object invoke$13(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        boolean z = aObjectS2S0010000_43.z0;
        AnonymousClass1768.LJJIIJ(z);
        if (z) {
            ToastUtil.centerToast(R.string.__res_0x7f119f83);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        boolean z = aObjectS2S0010000_43.z0;
        AnonymousClass1768.LJJIJIIJI(z);
        if (!z) {
            ToastUtil.centerToast(R.string.__res_0x7f119548);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$11(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJLLLL.setValue(null, AnonymousClass1768.LIZ[92], Boolean.valueOf(aObjectS2S0010000_43.z0));
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJII.setValue(null, AnonymousClass1768.LIZ[6], Boolean.valueOf(aObjectS2S0010000_43.z0));
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        AnonymousClass1768.LJIIIIZZ.setValue(null, AnonymousClass1768.LIZ[7], Boolean.valueOf(aObjectS2S0010000_43.z0));
        return Unit.INSTANCE;
    }

    public static final Object invoke$19(AObjectS2S0010000_43 aObjectS2S0010000_43, Object obj) {
        String str;
        boolean z = aObjectS2S0010000_43.z0;
        C1148580fsz onPkEnd = (C1148580fsz) obj;
        Intrinsics.checkNotNullParameter(onPkEnd, "$this$onPkEnd");
        C1148680ft9 c1148680ft9 = new C1148680ft9(onPkEnd.LIZ);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1148680ft9.LIZ("is_still_standing", str);
        return Unit.INSTANCE;
    }
}
