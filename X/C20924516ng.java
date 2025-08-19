package X;

import com.bytedance.android.live.revlink.impl.multianchor.AnchorLinkInitType;
import com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.IMultiAnchorExtra;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleConfigSettingBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20924516ng {
    public final InterfaceC20901816k1 LIZ;

    public C20924516ng(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final String LIZ(int i, Integer num) {
        C20903816kL c20903816kLN;
        if (num != null) {
            if (num.intValue() == 21) {
                return "relink_player";
            }
            if (num.intValue() == 20) {
                return "relink_team";
            }
        }
        if (C20964416u7.LIZIZ(i)) {
            return "null";
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            return c20903816kLN.LJII();
        }
        return "";
    }

    public final C20906116ki LIZIZ(ISwitchSceneData switchSceneData, C20906116ki c20906116ki) {
        boolean z;
        String str;
        boolean z2;
        long jCurrentTimeMillis;
        String str2;
        Intrinsics.checkNotNullParameter(switchSceneData, "switchSceneData");
        IMultiAnchorExtra iMultiAnchorExtraLIZIZ = C20914816m7.LIZIZ(switchSceneData);
        if (iMultiAnchorExtraLIZIZ == null) {
            iMultiAnchorExtraLIZIZ = (IMultiAnchorExtra) ((FlexModel) C21248617yr.LIZLLL(IMultiAnchorExtra.class));
        }
        int matchType = (int) iMultiAnchorExtraLIZIZ.getMatchType();
        boolean zLIZJ = C20914816m7.LIZJ(switchSceneData);
        int inviterFromScene = switchSceneData.getInviterFromScene();
        if ((((int) iMultiAnchorExtraLIZIZ.getMatchType()) != 4 && ((int) iMultiAnchorExtraLIZIZ.getMatchType()) != 6) || c20906116ki == null || c20906116ki.LIZJ == 1) {
            z = false;
        } else {
            z = c20906116ki.LJIJI;
        }
        if (matchType != 20) {
            if (matchType != 21) {
                if (c20906116ki == null || (str = c20906116ki.LJIIJJI) == null) {
                    str = "";
                }
            } else {
                str = "relink_player";
            }
        } else {
            str = "relink_team";
        }
        if (!C20964416u7.LJFF(matchType) && (zLIZJ || C20933016p3.LIZIZ(matchType))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C20964416u7.LJFF(matchType)) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        AnchorLinkInitType anchorLinkInitType = AnchorLinkInitType.LINK_SWITCH_CHANNEL;
        int matchType2 = (int) iMultiAnchorExtraLIZIZ.getMatchType();
        String strLIZ = LIZ(iMultiAnchorExtraLIZIZ.getInviteRole(), Integer.valueOf(matchType));
        int inviteRole = iMultiAnchorExtraLIZIZ.getInviteRole();
        if (c20906116ki == null || (str2 = c20906116ki.LJIIL) == null) {
            str2 = "link_banner";
        }
        return new C20906116ki(interfaceC20901816k1, anchorLinkInitType, matchType2, z, strLIZ, false, false, false, false, zLIZJ, z2, inviteRole, str, str2, new C20906216kj(0, false, null, inviterFromScene, null, switchSceneData, 23), switchSceneData.getMultiLiveCoreInfo(), switchSceneData.getMultiRtcInfo(), null, jCurrentTimeMillis, switchSceneData.getLayoutInfo(), 1180128);
    }

    public final C20906116ki LIZLLL(C20987116xm params, ILinkReplyResult replyResult, C20941516qQ replyParams, C20944116qq c20944116qq, C20937516pm c20937516pm) {
        int iIntValue;
        IBattleConfigSetting iBattleConfigSetting;
        boolean z;
        String strRelease;
        String strLJII;
        String str;
        IMultiRtcInfoBridge iMultiRtcInfoBridge;
        boolean z2;
        C20903816kL c20903816kLN;
        String str2;
        String str3;
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        Integer num = params.LJIIIIZZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        IBattleConfigSettingBridge iBattleConfigSettingBridge = replyParams.LIZLLL;
        IMultiLiveCoreInfo iMultiLiveCoreInfo = null;
        if (iBattleConfigSettingBridge != null) {
            iBattleConfigSetting = (IBattleConfigSetting) iBattleConfigSettingBridge.castTo(IBattleConfigSetting.class);
        } else {
            iBattleConfigSetting = null;
        }
        if (c20937516pm != null && c20937516pm.o) {
            z = true;
        } else {
            z = false;
        }
        C20906216kj c20906216kj = new C20906216kj(iIntValue, z, iBattleConfigSetting, 0, null, null, 56);
        if (C20864816e3.LIZ()) {
            boolean zLIZIZ = C20891516iM.LIZIZ(replyResult.getToBizType());
            if (!C20964416u7.LIZLLL(replyParams.LIZ) && (i = replyParams.LIZ) != 1 && i != 3) {
                str2 = "manual";
            } else {
                str2 = "random";
            }
            if (zLIZIZ) {
                str3 = "pk";
            } else {
                str3 = "link";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('_');
            sb.append(str3);
            strRelease = StringBuilderCache.release(sb);
        } else if (C20964416u7.LIZJ(replyParams.LIZ)) {
            strRelease = "random_pk";
        } else if (C20964416u7.LIZLLL(replyParams.LIZ)) {
            strRelease = "random_link";
        } else {
            strRelease = "manual_link";
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        AnchorLinkInitType anchorLinkInitType = AnchorLinkInitType.REPLY_AGREE_API;
        int i2 = replyParams.LIZ;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            strLJII = c20903816kLN.LJII();
        } else {
            strLJII = "";
        }
        boolean z3 = replyParams.LJFF;
        if (replyParams.LIZJ > 0) {
            str = "pk_banner";
        } else {
            str = "link_banner";
        }
        if (c20937516pm != null) {
            iMultiRtcInfoBridge = c20937516pm.d.LJFF;
            iMultiLiveCoreInfo = c20937516pm.d.LJI;
        } else {
            iMultiRtcInfoBridge = null;
        }
        IAnchorLayoutInfo layoutInfo = replyResult.getLayoutInfo();
        if (params.LIZ == 1 && replyResult.getSwitchToScene() == 7) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new C20906116ki(interfaceC20901816k1, anchorLinkInitType, i2, false, strLJII, false, false, z2, false, false, z3, 3, strRelease, str, c20906216kj, iMultiLiveCoreInfo, iMultiRtcInfoBridge, c20944116qq, 0L, layoutInfo, 1311328);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20906116ki LIZJ(com.bytedance.android.livesdk.link.model.ILinkerMessage r32, int r33, com.bytedance.android.livesdk.link.model.IBattleConfigSetting r34, X.C20944116qq r35, X.C20937516pm r36, X.C20943216qh r37) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20924516ng.LIZJ(com.bytedance.android.livesdk.link.model.ILinkerMessage, int, com.bytedance.android.livesdk.link.model.IBattleConfigSetting, X.16qq, X.16pm, X.16qh):X.16ki");
    }
}
