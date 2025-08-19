package Y;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1478810oTc;
import X.C1486680ogJ;
import X.C1621630sBy;
import X.C170G;
import X.C176Z;
import X.C20867916eY;
import X.C20878916gK;
import X.C20901916k2;
import X.C20936016pX;
import X.C210148175j;
import X.C21198317qk;
import X.C270180Abd;
import X.C317130COm;
import X.InterfaceC20867216eR;
import X.InterfaceC20905216kZ;
import X.InterfaceC20919816mv;
import X.InterfaceC20941316qO;
import X.InterfaceC210069172i;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalInviteButton;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ACListenerS6S0401000_43 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0157, code lost:
    
        if (r9.getLinkMap().containsKey("7") != false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$1(Y.ACListenerS6S0401000_43 r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS6S0401000_43.onClick$1(Y.ACListenerS6S0401000_43, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$0(ACListenerS6S0401000_43 aCListenerS6S0401000_43, View view) {
        String str;
        int i;
        String tagDesc;
        List<IBattleRivalTag> semiFriendTags;
        IBattleRivalTag iBattleRivalTag;
        int iLIZ;
        boolean z;
        C317130COm c317130COmUQ0;
        C176Z c176z = (C176Z) aCListenerS6S0401000_43.l0;
        C210148175j c210148175j = (C210148175j) aCListenerS6S0401000_43.l1;
        IRivalExtraInfo iRivalExtraInfo = (IRivalExtraInfo) aCListenerS6S0401000_43.l2;
        int i2 = aCListenerS6S0401000_43.i4;
        IBattleRivalInviteButton iBattleRivalInviteButton = (IBattleRivalInviteButton) aCListenerS6S0401000_43.l3;
        IRoom iRoom = c210148175j.LIZIZ;
        String str2 = c210148175j.LJII;
        IBattleRival iBattleRival = c210148175j.LIZ;
        boolean z2 = c210148175j.LJIIJJI;
        c176z.getClass();
        HashMap map = new HashMap();
        map.put("list_type", UserListInviteType.LIZ(c176z.D, null));
        if (iBattleRivalInviteButton != null) {
            map.put("right_user_status", String.valueOf(iBattleRivalInviteButton.getType()));
        } else {
            map.put("right_user_status", "2");
        }
        if (c176z.d) {
            str = "season_rank";
        } else {
            str = "pk";
        }
        map.put("source", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_invitee_banner_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            if (iBattleRivalInviteButton != null && iBattleRivalInviteButton.getForbidden()) {
                if (iBattleRivalInviteButton.getDescription() != null && iBattleRivalInviteButton.getDescription().length() != 0) {
                    C21198317qk.LIZIZ(iBattleRivalInviteButton.getDescription(), 0);
                    return;
                } else {
                    C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f119c0b), 0);
                    return;
                }
            }
            Intrinsics.checkNotNull(iRoom);
            if (((IRoomLinkExt) iRoom.castTo(IRoomLinkExt.class)).getLinkMicInfo() == null) {
                Intrinsics.checkNotNull(iRoom);
                if (iRoom.getLinkMap() == null || !iRoom.getLinkMap().containsKey("8") || ((c317130COmUQ0 = ((InterfaceC20905216kZ) C1486680ogJ.LIZ(InterfaceC20905216kZ.class)).UQ0()) != null && c317130COmUQ0.LIZIZ())) {
                    Intrinsics.checkNotNull(iRoom);
                    if (iRoom.getLinkMap() == null || !iRoom.getLinkMap().containsKey("7")) {
                        if (iRivalExtraInfo != null && iRivalExtraInfo.getAnchorBattleSetting() != null) {
                            IAnchorBattleUserSettings anchorBattleSetting = iRivalExtraInfo.getAnchorBattleSetting();
                            Intrinsics.checkNotNull(anchorBattleSetting);
                            if (anchorBattleSetting.isTurnOn()) {
                                if (c176z.b != null && !c176z.c) {
                                    C20867916eY c20867916eYLJIJ = C20901916k2.LJIJ();
                                    if (c20867916eYLJIJ != null) {
                                        iLIZ = c20867916eYLJIJ.LIZ();
                                    } else {
                                        iLIZ = 0;
                                    }
                                    if (C270180Abd.LIZ(iLIZ, 4)) {
                                        C21198317qk.LIZ(R.string.__res_0x7f119b64, 0);
                                        return;
                                    }
                                    C317130COm c317130COmUQ02 = ((InterfaceC20905216kZ) C1486680ogJ.LIZ(InterfaceC20905216kZ.class)).UQ0();
                                    boolean zLIZ = C270180Abd.LIZ(iLIZ, 32);
                                    if (c317130COmUQ02 != null && c317130COmUQ02.LIZIZ()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if ((zLIZ && !z) || C270180Abd.LIZ(iLIZ, 8)) {
                                        C21198317qk.LIZ(R.string.__res_0x7f119c84, 0);
                                        return;
                                    }
                                }
                                InterfaceC20919816mv interfaceC20919816mvLJFF = C20901916k2.LJFF();
                                if (interfaceC20919816mvLJFF != null) {
                                    interfaceC20919816mvLJFF.setRequestId(str2);
                                }
                                if (!z2 && !c176z.h2(iRoom.getOwner())) {
                                    C20878916gK.LJ("ttlive_pk", "PKUserViewHolderBtnClickInvite");
                                    InterfaceC210069172i interfaceC210069172i = c176z.e;
                                    if (interfaceC210069172i != null && interfaceC210069172i.getLinkUserCenter() != null) {
                                        InterfaceC20941316qO linkUserCenter = c176z.e.getLinkUserCenter();
                                        Intrinsics.checkNotNull(linkUserCenter);
                                        if (linkUserCenter.LJIIIIZZ().size() < C170G.LIZIZ - 1) {
                                            HashMap map2 = new HashMap();
                                            if (iBattleRival == null || (semiFriendTags = iBattleRival.getSemiFriendTags()) == null || (iBattleRivalTag = (IBattleRivalTag) CollectionsKt___CollectionsKt.getOrNull(semiFriendTags, 0)) == null || (tagDesc = iBattleRivalTag.getTagDesc()) == null) {
                                                tagDesc = "none";
                                            }
                                            map2.put("relationship_tag_type", tagDesc);
                                            c176z.a.onInvite(iRoom, c176z.D, iRivalExtraInfo, i2, iBattleRival, c176z.M, c176z.getLayoutPosition(), c176z.f4384O, c176z.I, map2, Boolean.valueOf(c176z.d));
                                            return;
                                        }
                                    }
                                    Context contextLJI = C1621630sBy.LJI();
                                    if (C170G.LIZ) {
                                        i = R.string.__res_0x7f118f1b;
                                    } else {
                                        i = R.string.__res_0x7f118f19;
                                    }
                                    C1478810oTc.LIZIZ(contextLJI, C1621630sBy.LJJIII(i));
                                    return;
                                }
                                c176z.a.onCancel(iRoom);
                                return;
                            }
                        }
                        C20878916gK.LJ("ttlive_pk", "PKUserViewHolderBtnClickReturnSettingOff");
                        C21198317qk.LIZ(R.string.__res_0x7f119c77, 0);
                        return;
                    }
                }
            }
            C20878916gK.LJ("ttlive_pk", "PKUserViewHolderBtnClickReturnInLink");
            C21198317qk.LIZ(R.string.__res_0x7f119c6e, 0);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public ACListenerS6S0401000_43(Object obj, Object obj2, Object obj3, int i, Object obj4, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i4 = i;
        this.l3 = obj4;
    }
}
