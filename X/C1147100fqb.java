package X;

import android.R;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.CustomPopup;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupV2Processor;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147100fqb {
    public static boolean LIZ;
    public static final IGoldBoosterDialog LIZIZ = GoldBoosterDialogDowngradeImpl.LIZ();
    public static final C0WJ2 LIZJ = new C0WJ2(PopType.POP_TYPE_DYNAMIC, "jianying_excitation", -1);

    public static void LIZ(FragmentActivity fragmentActivity, C1147290fqu c1147290fqu) {
        PopupStruct popupStructLJI;
        IGoldBoosterDialog iGoldBoosterDialog = LIZIZ;
        C0WJ2 c0wj2 = LIZJ;
        iGoldBoosterDialog.mobTriggerEvent("CapCutExcitationAfterPublish", c0wj2, false);
        PopupStruct popupStructLJI2 = null;
        if (fragmentActivity != null && c1147290fqu != null && c1147290fqu.LJI() != null) {
            if (LIZ) {
                ALog.d("CapCutExcitationAfterPublish", "dialog is already showing");
                iGoldBoosterDialog.mobShowFailureEvent("Dialog is already showing", c0wj2, false);
                return;
            } else {
                PopupStruct popupStructLJI3 = c1147290fqu.LJI();
                Intrinsics.checkNotNull(popupStructLJI3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct");
                new PopupV2Processor(fragmentActivity, popupStructLJI3, new CustomPopup(fragmentActivity, R.style.Theme.Translucent.NoTitleBar), AFLambdaS323S0000000_25.get$arr$(569), AFLambdaS323S0000000_25.get$arr$(570), false).LIZ();
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showVideoRedPacketDialog failed: activity=");
        sb.append(fragmentActivity);
        sb.append(", data?.popupV2=");
        if (c1147290fqu != null) {
            popupStructLJI = c1147290fqu.LJI();
        } else {
            popupStructLJI = null;
        }
        sb.append(popupStructLJI);
        ALog.w("CapCutExcitationAfterPublish", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showVideoRedPacketDialog failed: activity=");
        sb2.append(fragmentActivity);
        sb2.append(", data?.popupV2=");
        if (c1147290fqu != null) {
            popupStructLJI2 = c1147290fqu.LJI();
        }
        sb2.append(popupStructLJI2);
        iGoldBoosterDialog.mobShowFailureEvent(StringBuilderCache.release(sb2), c0wj2, false);
    }
}
