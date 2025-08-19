package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rRF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592660rRF {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(AbstractC1592780rRR abstractC1592780rRR) {
        if (Intrinsics.areEqual(abstractC1592780rRR, C1592870rRa.LIZ)) {
            return "14";
        }
        if (Intrinsics.areEqual(abstractC1592780rRR, C1592850rRY.LIZ)) {
            return "16";
        }
        if (Intrinsics.areEqual(abstractC1592780rRR, C1592860rRZ.LIZ)) {
            return "18";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static String LIZIZ(AbstractC1592790rRS abstractC1592790rRS) {
        if (Intrinsics.areEqual(abstractC1592790rRS, C1592890rRc.LIZ)) {
            return "standard";
        }
        if (Intrinsics.areEqual(abstractC1592790rRS, C1592900rRd.LIZ)) {
            return "middle";
        }
        if (Intrinsics.areEqual(abstractC1592790rRS, C1592880rRb.LIZ)) {
            return "high";
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    public static final void LIZJ(String source, AbstractC1592790rRS quitHeight, AbstractC1592780rRR quitFontSize) {
        int ageRange;
        String str;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(quitHeight, "quitHeight");
        Intrinsics.checkNotNullParameter(quitFontSize, "quitFontSize");
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
            ageRange = currentUser.getAgeRange();
        } else {
            ageRange = -1;
        }
        String str2 = "0";
        if (ageRange < 4) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("event_page", source);
        pairArr[1] = TuplesKt.to("is_elder", str);
        pairArr[2] = TuplesKt.to("height_setting_before", LIZIZ(C1592680rRH.LIZIZ.LIZIZ()));
        pairArr[3] = TuplesKt.to("height_setting_after", LIZIZ(quitHeight));
        String str3 = InterfaceC1584170rDY.LIZIZ.LIZ().get("public_screen_operate_freq");
        if (str3 != null) {
            str2 = str3;
        }
        pairArr[4] = TuplesKt.to("screen_consume_layer", str2);
        pairArr[5] = TuplesKt.to("font_size_before", LIZ(C1592700rRJ.LIZIZ.LIZIZ()));
        pairArr[6] = TuplesKt.to("font_size_after", LIZ(quitFontSize));
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_screen_message_setting_submit", MapsKt__MapsKt.mutableMapOf(pairArr), IRoom.class, C274780Aj3.class);
    }
}
