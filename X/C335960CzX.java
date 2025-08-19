package X;

import android.app.Activity;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.host.IECBdTuringCallback;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335960CzX {
    public static final C335960CzX LIZ = new C335960CzX();

    public static void LIZ(String str, final ECLogExtraData logExtraData, String riskInfo, final DialogFragment dialogFragment, final boolean z, final Function0 requestPromotion) {
        final Activity currentActivity;
        final String ecomGroupType = str;
        Intrinsics.checkNotNullParameter(ecomGroupType, "ecomGroupType");
        Intrinsics.checkNotNullParameter(logExtraData, "logExtraData");
        Intrinsics.checkNotNullParameter(riskInfo, "riskInfo");
        Intrinsics.checkNotNullParameter(requestPromotion, "requestPromotion");
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDouyinAndDefault() && (currentActivity = eCAppInfoService.getCurrentActivity()) != null) {
            C2399551Ipq.LIZIZ.showVerifyDialog(currentActivity, riskInfo, new IECBdTuringCallback() { // from class: X.0CzW
                @Override // com.bytedance.android.shopping.api.host.IECBdTuringCallback
                public final void onClose() {
                    C335400Cyd c335400Cyd = C335400Cyd.LIZ;
                    String enterFrom = logExtraData.getEnterFrom();
                    String strLIZ = C335550Cys.LIZ(logExtraData);
                    String str2 = ecomGroupType;
                    if (str2.length() == 0) {
                        str2 = UGCMonitor.TYPE_VIDEO;
                    }
                    c335400Cyd.getClass();
                    C335400Cyd.LJI("risk_popup_close", enterFrom, strLIZ, str2);
                }

                @Override // com.bytedance.android.shopping.api.host.IECBdTuringCallback
                public final void onSuccess() {
                    requestPromotion.invoke();
                    C335400Cyd c335400Cyd = C335400Cyd.LIZ;
                    String enterFrom = logExtraData.getEnterFrom();
                    String strLIZ = C335550Cys.LIZ(logExtraData);
                    String str2 = ecomGroupType;
                    if (str2.length() == 0) {
                        str2 = UGCMonitor.TYPE_VIDEO;
                    }
                    c335400Cyd.getClass();
                    C335400Cyd.LJI("risk_popup_pass", enterFrom, strLIZ, str2);
                }

                @Override // com.bytedance.android.shopping.api.host.IECBdTuringCallback
                public final void onError(Integer num, String str2) {
                    AnchorV4Activity anchorV4Activity;
                    DialogFragment dialogFragment2 = dialogFragment;
                    String str3 = "full_screen";
                    if (dialogFragment2 != null) {
                        boolean z2 = z;
                        Activity activity = currentActivity;
                        if (!z2) {
                            str3 = "half_screen";
                        }
                        C335400Cyd.LIZ.getClass();
                        C335400Cyd.LIZLLL(activity, str3);
                        dialogFragment2.dismissAllowingStateLoss();
                        return;
                    }
                    Activity activity2 = currentActivity;
                    C335400Cyd.LIZ.getClass();
                    C335400Cyd.LIZLLL(activity2, "full_screen");
                    if (activity2 instanceof C0D0D) {
                        activity2.finish();
                    } else {
                        if (!(activity2 instanceof AnchorV4Activity) || (anchorV4Activity = (AnchorV4Activity) activity2) == null) {
                            return;
                        }
                        anchorV4Activity.finish();
                    }
                }
            });
            C335400Cyd c335400Cyd = C335400Cyd.LIZ;
            String enterFrom = logExtraData.getEnterFrom();
            String strLIZIZ = C335550Cys.LIZIZ(logExtraData);
            if (ecomGroupType.length() == 0) {
                ecomGroupType = UGCMonitor.TYPE_VIDEO;
            }
            c335400Cyd.getClass();
            C335400Cyd.LJI("risk_popup_show", enterFrom, strLIZIZ, ecomGroupType);
        }
    }
}
