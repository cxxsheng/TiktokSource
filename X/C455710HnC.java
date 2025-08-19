package X;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SubscriptionInfoEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HnC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455710HnC {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Context context) {
        UGPermissionsCert.LIZ.getClass();
        TokenCert tokenCert = UGPermissionsCert.LIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        return NetworkUtils.isMobileWithCert(context, tokenCert);
    }

    public static String LIZ(SubscriptionInfo subscriptionInfo, TokenCert tokenCert) {
        String iccId;
        String string;
        if (Build.VERSION.SDK_INT >= 30) {
            TelephonyManagerEntry.Companion companion = TelephonyManagerEntry.Companion;
            Object systemService = ActivityStack.getTopActivity().getSystemService("phone");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            Integer subscriptionId = companion.getSubscriptionId((TelephonyManager) systemService, tokenCert);
            if (subscriptionId != null && (string = subscriptionId.toString()) != null) {
                return string;
            }
        } else if (subscriptionInfo != null && (iccId = SubscriptionInfoEntry.Companion.getIccId(subscriptionInfo, tokenCert)) != null) {
            return iccId;
        }
        return "";
    }
}
