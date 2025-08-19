package X;

import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfoKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16pk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20937316pk {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public C20937516pm LIZJ;
    public IPreRtcInfo LIZLLL;
    public IMultiChannelInfo LJ;
    public IMultiRtcInfoBridge LJFF;
    public IMultiLiveCoreInfo LJI;

    public final String toString() {
        String strLIZ;
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = StringBuilderCache.get();
        C20937516pm c20937516pm = this.LIZJ;
        String strSimpleString = null;
        if (c20937516pm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcConnectModel");
            c20937516pm = null;
        }
        sb2.append(c20937516pm.bl1().getValue());
        sb2.append(", ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        IMultiChannelInfo iMultiChannelInfo = this.LJ;
        if (iMultiChannelInfo != null) {
            strLIZ = C263050ACm.LIZ(iMultiChannelInfo);
        } else {
            strLIZ = null;
        }
        sb3.append(strLIZ);
        sb3.append(", ");
        sb.append(StringBuilderCache.release(sb3));
        IPreRtcInfo iPreRtcInfo = this.LIZLLL;
        if (iPreRtcInfo != null) {
            strSimpleString = IPreRtcInfoKt.simpleString(iPreRtcInfo);
        }
        sb.append(String.valueOf(strSimpleString));
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZIZ(IPreRtcInfo iPreRtcInfo) {
        Map<Long, IPreRTCLinkUserInfo> preRtcUserInfo;
        C20937516pm c20937516pm = this.LIZJ;
        Map<Long, IPreRTCLinkUserInfo> map = null;
        if (c20937516pm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcConnectModel");
            c20937516pm = null;
        }
        InterfaceC1162704Zy<Map<Long, IPreRTCLinkUserInfo>> interfaceC1162704ZyAl1 = c20937516pm.al1();
        if (iPreRtcInfo != null && (preRtcUserInfo = iPreRtcInfo.getPreRtcUserInfo()) != null) {
            map = MapsKt__MapsKt.toMap(preRtcUserInfo);
        }
        interfaceC1162704ZyAl1.setValue(map);
        this.LIZLLL = iPreRtcInfo;
    }

    public C20937316pk(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = interfaceC20901816k1;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdk.link.model.IMultiChannelInfo r16, com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo r17, java.lang.String r18, java.util.Map<java.lang.String, java.lang.Boolean> r19) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20937316pk.LIZ(com.bytedance.android.livesdk.link.model.IMultiChannelInfo, com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo, java.lang.String, java.util.Map):void");
    }
}
