package X;

import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983790bbC {
    public static Pair LIZ(String module, InterfaceC983780bbB interfaceC983780bbB) {
        C980850bWS c980850bWS;
        C978060bRx c978060bRxTa;
        C978060bRx c978060bRxTa2;
        Intrinsics.checkNotNullParameter(module, "module");
        if (interfaceC983780bbB == null) {
            return new Pair(Boolean.FALSE, null);
        }
        NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
        NearbyPageType pageType = interfaceC983780bbB.getPageType();
        nearbyExtensionUtils.getClass();
        boolean z = true;
        if (NearbyExtensionUtils.LJIILJJIL(pageType)) {
            InterfaceC980900bWX interfaceC980900bWXQy = interfaceC983780bbB.LIZJ().Qy();
            if (interfaceC980900bWXQy != null && (c978060bRxTa2 = interfaceC980900bWXQy.ta()) != null) {
                if (c978060bRxTa2.LIZJ() != 0) {
                    z = false;
                }
                return new Pair(Boolean.valueOf(z), c978060bRxTa2.LIZIZ());
            }
        } else if (Intrinsics.areEqual(module, "life_feed")) {
            InterfaceC980900bWX interfaceC980900bWXQy2 = interfaceC983780bbB.LIZJ().Qy();
            if (interfaceC980900bWXQy2 != null && (c978060bRxTa = interfaceC980900bWXQy2.ta()) != null) {
                if (c978060bRxTa.LIZJ() != 0) {
                    z = false;
                }
                return new Pair(Boolean.valueOf(z), c978060bRxTa.LIZIZ());
            }
        } else {
            NearbySettingResponse value = C976240bP1.LIZ(interfaceC983780bbB.getFragment()).f.getValue();
            if (value != null && (c980850bWS = value.diamondControlInfo) != null) {
                if (c980850bWS.LIZLLL() != 0) {
                    z = false;
                }
                return new Pair(Boolean.valueOf(z), c980850bWS.LIZJ());
            }
        }
        return new Pair(Boolean.FALSE, null);
    }
}
