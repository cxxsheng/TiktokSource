package X;

import Y.AObjectS46S0000000_43;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20940616qH {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(383));

    public static final boolean LJFF() {
        return C21000816zz.LIZ.LJFF();
    }

    public static final boolean LIZ(InterfaceC20901816k1 interfaceC20901816k1) {
        C20937516pm c20937516pmLLLLLZ;
        if (interfaceC20901816k1 == null || (c20937516pmLLLLLZ = interfaceC20901816k1.LLLLLZ()) == null || !c20937516pmLLLLLZ.o) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(IPreRTCLinkUserInfo iPreRTCLinkUserInfo) {
        Intrinsics.checkNotNullParameter(iPreRTCLinkUserInfo, "<this>");
        if (iPreRTCLinkUserInfo.getLinkStatus() == 2) {
            return true;
        }
        return false;
    }

    public static final String LIZIZ(IMultiRtcInfoBridge iMultiRtcInfoBridge, String str) {
        Map<Long, String> pushStreamModeRTCMap;
        String str2;
        IMultiAnchorLinkMicRtcInfoBridge multiAnchorLinkMicRtcInfo;
        if (iMultiRtcInfoBridge != null && (multiAnchorLinkMicRtcInfo = iMultiRtcInfoBridge.getMultiAnchorLinkMicRtcInfo()) != null) {
            pushStreamModeRTCMap = multiAnchorLinkMicRtcInfo.getPushStreamModeRTCMap();
        } else {
            pushStreamModeRTCMap = null;
        }
        if (pushStreamModeRTCMap != null && (str2 = pushStreamModeRTCMap.get(Long.valueOf(5))) != null && str2.length() > 0) {
            return str2;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final boolean LJ(IPreRtcInfo iPreRtcInfo, String linkmicId) {
        Collection<IPreRTCLinkUserInfo> collectionValues;
        Object next;
        Intrinsics.checkNotNullParameter(iPreRtcInfo, "<this>");
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Map<Long, IPreRTCLinkUserInfo> preRtcUserInfo = iPreRtcInfo.getPreRtcUserInfo();
        if (preRtcUserInfo != null && (collectionValues = preRtcUserInfo.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((IPreRTCLinkUserInfo) next).getLinkmicIdStr(), linkmicId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IPreRTCLinkUserInfo iPreRTCLinkUserInfo = (IPreRTCLinkUserInfo) next;
            if (iPreRTCLinkUserInfo != null) {
                return LIZLLL(iPreRTCLinkUserInfo);
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(X.InterfaceC20923716nY r7, X.InterfaceC20944716qw r8, com.bytedance.android.livesdkapi.depend.model.live.IRoom r9, kotlin.jvm.functions.Function0<? extends X.C0P7B> r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20940616qH.LIZJ(X.16nY, X.16qw, com.bytedance.android.livesdkapi.depend.model.live.IRoom, kotlin.jvm.functions.Function0):void");
    }
}
