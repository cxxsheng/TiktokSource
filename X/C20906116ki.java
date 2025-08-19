package X;

import com.bytedance.android.live.revlink.impl.multianchor.AnchorLinkInitType;
import com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IMultiAnchorExtra;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20906116ki {
    public final InterfaceC20901816k1 LIZ;
    public final AnchorLinkInitType LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final C20906216kj LJIILIIL;
    public final IMultiLiveCoreInfo LJIILJJIL;
    public final IMultiRtcInfoBridge LJIILL;
    public final C20944116qq LJIILLIIL;
    public final long LJIIZILJ;
    public final IAnchorLayoutInfo LJIJ;
    public final boolean LJIJI;

    public final boolean LIZIZ() {
        if (LIZ() && this.LJIILIIL.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        AnchorLinkInitType anchorLinkInitType = this.LIZIZ;
        if (anchorLinkInitType != AnchorLinkInitType.REPLY_AGREE_API && anchorLinkInitType != AnchorLinkInitType.REPLY_AGREE_MSG && anchorLinkInitType != AnchorLinkInitType.PERMIT_AGREE_MSG) {
            return false;
        }
        return true;
    }

    public final String toString() {
        String strLIZ;
        String strRelease;
        StringBuilder sb = new StringBuilder("AnchorConnectionContext{Type=");
        sb.append(this.LIZIZ);
        sb.append(", connectionRoleType=");
        sb.append(this.LJIIJ);
        sb.append(", matchType=");
        sb.append(this.LIZJ);
        sb.append(", inviteeList=");
        sb.append(this.LIZLLL);
        sb.append(", pkSwitchToLink=");
        sb.append(this.LJ);
        sb.append(", switchChannel=");
        sb.append(this.LJIIIIZZ);
        sb.append(", multiToMulti=");
        sb.append(this.LJIIIZ);
        sb.append(", linkFromPkMultiInvite=");
        sb.append(this.LJI);
        sb.append(", connectionType=");
        sb.append(this.LJIIJJI);
        sb.append(", uiLayout=");
        IAnchorLayoutInfo iAnchorLayoutInfo = this.LJIJ;
        String strLIZ2 = null;
        if (iAnchorLayoutInfo != null) {
            strLIZ = C0PH7.LIZ(iAnchorLayoutInfo);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(", extra={, multiPkMode=");
        sb.append(this.LJIILIIL.LIZ);
        sb.append(", multiAnchorExtra=");
        IMultiAnchorExtra iMultiAnchorExtra = this.LJIILIIL.LJ;
        if (iMultiAnchorExtra != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MultiAnchorExtra{inviteRole=");
            sb2.append(iMultiAnchorExtra.getInviteRole());
            sb2.append(", matchType=");
            sb2.append(iMultiAnchorExtra.getMatchType());
            sb2.append(", roleMap=");
            sb2.append(iMultiAnchorExtra.getRoleLinkMicMap());
            sb2.append('}');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        sb.append(", inviterFromScene=");
        sb.append(this.LJIILIIL.LIZLLL);
        sb.append(", battleSetting=");
        IBattleConfigSetting iBattleConfigSetting = this.LJIILIIL.LIZJ;
        if (iBattleConfigSetting != null) {
            strLIZ2 = C0PH7.LIZ(iBattleConfigSetting);
        }
        sb.append(strLIZ2);
        sb.append("}}");
        return sb.toString();
    }

    public C20906116ki(InterfaceC20901816k1 interfaceC20901816k1, AnchorLinkInitType anchorLinkInitType, int i, boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i2, String str2, String str3, C20906216kj c20906216kj, IMultiLiveCoreInfo iMultiLiveCoreInfo, IMultiRtcInfoBridge iMultiRtcInfoBridge, C20944116qq c20944116qq, long j, IAnchorLayoutInfo iAnchorLayoutInfo, int i3) {
        C20926216nx c20926216nxLLLIILIL;
        boolean z8 = z;
        int i4 = i;
        AnchorLinkInitType initType = anchorLinkInitType;
        long j2 = j;
        C20944116qq c20944116qq2 = c20944116qq;
        IMultiRtcInfoBridge iMultiRtcInfoBridge2 = iMultiRtcInfoBridge;
        C20906216kj extra = c20906216kj;
        String panelSource = str3;
        String linkConnectionType = str2;
        boolean z9 = z7;
        boolean z10 = z6;
        boolean z11 = z5;
        boolean z12 = z4;
        boolean z13 = z3;
        boolean z14 = z2;
        IMultiLiveCoreInfo iMultiLiveCoreInfo2 = iMultiLiveCoreInfo;
        String str4 = str;
        initType = (i3 & 2) != 0 ? AnchorLinkInitType.NONE : initType;
        i4 = (i3 & 4) != 0 ? 0 : i4;
        z8 = (i3 & 8) != 0 ? true : z8;
        str4 = (i3 & 16) != 0 ? "" : str4;
        z14 = (i3 & 32) != 0 ? false : z14;
        z13 = (i3 & 64) != 0 ? false : z13;
        z12 = (i3 & 128) != 0 ? false : z12;
        z11 = (i3 & 256) != 0 ? false : z11;
        z10 = (i3 & 512) != 0 ? false : z10;
        z9 = (i3 & 1024) != 0 ? false : z9;
        int i5 = (i3 & 2048) == 0 ? i2 : 0;
        linkConnectionType = (i3 & 4096) != 0 ? "manual_link" : linkConnectionType;
        if ((i3 & 8192) != 0 && (interfaceC20901816k1 == null || (c20926216nxLLLIILIL = interfaceC20901816k1.LLLIILIL()) == null || (panelSource = c20926216nxLLLIILIL.LIZIZ) == null)) {
            panelSource = "";
        }
        extra = (i3 & 16384) != 0 ? new C20906216kj(0, false, null, 0, null, null, 63) : extra;
        iMultiLiveCoreInfo2 = (i3 & 32768) != 0 ? null : iMultiLiveCoreInfo2;
        iMultiRtcInfoBridge2 = (65536 & i3) != 0 ? null : iMultiRtcInfoBridge2;
        c20944116qq2 = (131072 & i3) != 0 ? null : c20944116qq2;
        j2 = (262144 & i3) != 0 ? 0L : j2;
        IAnchorLayoutInfo iAnchorLayoutInfo2 = (i3 & 524288) == 0 ? iAnchorLayoutInfo : null;
        Intrinsics.checkNotNullParameter(initType, "initType");
        String inviteeList = str4;
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        Intrinsics.checkNotNullParameter(linkConnectionType, "linkConnectionType");
        Intrinsics.checkNotNullParameter(panelSource, "panelSource");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = initType;
        this.LIZJ = i4;
        this.LIZLLL = str4;
        this.LJ = z14;
        this.LJFF = z13;
        this.LJI = z12;
        this.LJII = z11;
        this.LJIIIIZZ = z10;
        this.LJIIIZ = z9;
        this.LJIIJ = i5;
        this.LJIIJJI = linkConnectionType;
        this.LJIIL = panelSource;
        this.LJIILIIL = extra;
        this.LJIILJJIL = iMultiLiveCoreInfo2;
        this.LJIILL = iMultiRtcInfoBridge2;
        this.LJIILLIIL = c20944116qq2;
        this.LJIIZILJ = j2;
        this.LJIJ = iAnchorLayoutInfo2;
        this.LJIJI = z8;
    }
}
