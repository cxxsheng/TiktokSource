package com.bytedance.android.live.revlink.impl.pk.ui;

import X.AnonymousClass1743;
import X.AnonymousClass1765;
import X.AnonymousClass1768;
import X.AnonymousClass1792;
import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1639270seQ;
import X.C173U;
import X.C174X;
import X.C174Y;
import X.C174Z;
import X.C20868716eg;
import X.C20877616g7;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903816kL;
import X.C20903916kM;
import X.C20922716nO;
import X.C20926216nx;
import X.C20928716oM;
import X.C20935816pV;
import X.C20936016pX;
import X.C20939916qA;
import X.C20940916qK;
import X.C20962016tj;
import X.C20986916xk;
import X.C20987616xr;
import X.C210181176q;
import X.C210257179o;
import X.C270180Abd;
import X.C658270Pl8;
import X.C849740XEz;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC20887716hk;
import X.InterfaceC20896516jA;
import X.InterfaceC20907116ks;
import X.InterfaceC20961816th;
import X.InterfaceC210069172i;
import X.InterfaceC210192177b;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.livesdk.link.model.ILinkedUserInfo;
import com.bytedance.android.livesdk.link.model.ILinkerInfo;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PKRivalsSearchRankListView extends FrameLayout implements InterfaceC210192177b {
    public Map<Integer, View> a;
    public View b;
    public PkItemExposeRecyclerView c;
    public AnonymousClass1792 d;
    public C849740XEz e;
    public DataCenter f;
    public AnonymousClass1765 g;
    public IGroupRivals.GroupType h;
    public SearchSourceFlag i;
    public boolean j;
    public boolean k;
    public IGroupRivals l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6119m;
    public boolean n;

    private final String getLogSource() {
        String str;
        int i = C210181176q.LIZIZ[this.i.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "pk_banner";
            }
            return "link_banner";
        }
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI != null && (str = c20926216nxLJIIJJI.LIZIZ) != null) {
            return str;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.ui.PKRivalsSearchRankListView.LJ():void");
    }

    public final View LIZLLL(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.PKRivalsSearchRankListView", "com_bytedance_android_live_revlink_impl_pk_ui_PKRivalsSearchRankListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.android.livesdk.link.model.IGroupRivals r12) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.ui.PKRivalsSearchRankListView.LJI(com.bytedance.android.livesdk.link.model.IGroupRivals):void");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PKRivalsSearchRankListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.i = SearchSourceFlag.UNDEFINE;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d42c0, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ssi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vdi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        PkItemExposeRecyclerView pkItemExposeRecyclerView = (PkItemExposeRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = pkItemExposeRecyclerView;
        if (pkItemExposeRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListView");
            pkItemExposeRecyclerView = null;
        }
        pkItemExposeRecyclerView.setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
        this.e = new C849740XEz();
    }

    @Override // X.InterfaceC210192177b
    public final void LIZIZ(int i, IBattleRival iBattleRival) {
        IRoom iRoomK6;
        String strLIZ;
        C173U c173uLJJJ;
        String strLIZ2;
        int iLIZJ;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        InterfaceC20961816th interfaceC20961816thB9;
        String idString;
        int iLJ;
        String strLIZ3;
        String idString2;
        String secUid;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
            C173U c173uLJJJ2 = C20901916k2.LJJJ();
            String secUid2 = null;
            IClientAttachedInfo iClientAttachedInfoLIZIZ2 = null;
            if (c173uLJJJ2 != null) {
                IBaseUser owner = iRoomK6.getOwner();
                if (owner != null) {
                    strLIZ = C1639270seQ.LIZ(owner);
                } else {
                    strLIZ = null;
                }
                if (c173uLJJJ2.LIZJ(i, 0, strLIZ) && (c173uLJJJ = C20901916k2.LJJJ()) != null) {
                    IBaseUser owner2 = iRoomK6.getOwner();
                    if (owner2 != null) {
                        strLIZ2 = C1639270seQ.LIZ(owner2);
                    } else {
                        strLIZ2 = null;
                    }
                    if (c173uLJJJ.LIZ(i, strLIZ2) && iBattleRival != null) {
                        AnonymousClass1765 anonymousClass1765 = this.g;
                        if (anonymousClass1765 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                            anonymousClass1765 = null;
                        }
                        long id = iRoomK6.getId();
                        anonymousClass1765.getClass();
                        if (!anonymousClass1765.LJJIFFI) {
                            anonymousClass1765.LJJIFFI = true;
                            if (iBattleRival.getRivalExtraInfo() != null) {
                                anonymousClass1765.LJIIL = iBattleRival.getRivalExtraInfo();
                            }
                            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
                            if (interfaceC20887716hkLJIILIIL != null) {
                                iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
                            } else {
                                iLIZJ = 0;
                            }
                            if (!C270180Abd.LIZ(iLIZJ, 64) && anonymousClass1765.LJIL != SearchSourceFlag.MAIN_LINK) {
                                if (C20901916k2.LJJJI() != null && iBattleRival.getRoom() != null) {
                                    AnonymousClass1743 anonymousClass1743 = C174Y.LIZJ;
                                    if (anonymousClass1765.LJIL == SearchSourceFlag.INVITE_LINKING) {
                                        anonymousClass1743 = C20922716nO.LIZJ;
                                    }
                                    IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
                                    Intrinsics.checkNotNull(iPKLinkBizDataServiceLJJJI);
                                    IRoom room = iBattleRival.getRoom();
                                    long id2 = iBattleRival.getRoom().getId();
                                    IBaseUser owner3 = iBattleRival.getRoom().getOwner();
                                    if (owner3 != null) {
                                        idString2 = owner3.getIdString();
                                    } else {
                                        idString2 = null;
                                    }
                                    IBaseUser owner4 = iBattleRival.getRoom().getOwner();
                                    if (owner4 != null) {
                                        secUid = owner4.getSecUid();
                                    } else {
                                        secUid = null;
                                    }
                                    String strLJIIJ = AnonymousClass1768.LJIIJ();
                                    int iLJII = AnonymousClass1768.LJII();
                                    int iLJI = anonymousClass1765.LJI();
                                    String battleAttachedInfo = iBattleRival.getBattleAttachedInfo();
                                    C20939916qA c20939916qALJII = C20901916k2.LJII();
                                    if (c20939916qALJII != null) {
                                        iClientAttachedInfoLIZIZ2 = C20939916qA.LIZIZ(c20939916qALJII, anonymousClass1743, null, null, null, null, null, 120);
                                    }
                                    iPKLinkBizDataServiceLJJJI.mK(room, id2, idString2, secUid, 0, i, new C20940916qK(null, strLJIIJ, iLJII, "", iLJI, null, battleAttachedInfo, 0, 0L, iClientAttachedInfoLIZIZ2, null, null, IMPicInlineSdkPayload.DEFAULT));
                                    return;
                                }
                                return;
                            }
                            AnonymousClass1743 anonymousClass17432 = C174X.LIZJ;
                            if (anonymousClass1765.LJIL == SearchSourceFlag.INVITE_LINKING) {
                                anonymousClass17432 = C20928716oM.LIZJ;
                            }
                            if (C20901916k2.LJIJI() == null || iBattleRival.getRoom() == null) {
                                return;
                            }
                            C20939916qA c20939916qALJII2 = C20901916k2.LJII();
                            if (c20939916qALJII2 != null) {
                                iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII2, anonymousClass17432, null, null, null, null, null, 124);
                            } else {
                                iClientAttachedInfoLIZIZ = null;
                            }
                            InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
                            if (interfaceC20907116ksLJIJI == null || (interfaceC20961816thB9 = interfaceC20907116ksLJIJI.B9()) == null) {
                                return;
                            }
                            long id3 = iBattleRival.getRoom().getId();
                            IBaseUser owner5 = iBattleRival.getRoom().getOwner();
                            if (owner5 != null) {
                                idString = owner5.getIdString();
                            } else {
                                idString = null;
                            }
                            IBaseUser owner6 = iBattleRival.getRoom().getOwner();
                            if (owner6 != null) {
                                secUid2 = owner6.getSecUid();
                            }
                            IRoom room2 = iBattleRival.getRoom();
                            int iOrdinal = BizType.AnchorLink.ordinal();
                            int iLJI2 = anonymousClass1765.LJI();
                            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                            if (c20903316kGLJJJJIZL != null) {
                                iLJ = c20903316kGLJJJJIZL.LJ();
                            } else {
                                iLJ = 0;
                            }
                            if (iClientAttachedInfoLIZIZ != null) {
                                strLIZ3 = C20877616g7.LIZ(iClientAttachedInfoLIZIZ);
                            } else {
                                strLIZ3 = "";
                            }
                            interfaceC20961816thB9.LJIIIIZZ(new C20986916xk(7, id, id3, i, 0, idString, secUid2, room2, iOrdinal, "", 0, "", 0L, iLJI2, null, 0, null, "", "", "", iLJ, 0, 0L, strLIZ3, "", null, null, null, 503316480), null);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC210192177b
    public final void LIZJ(int i, IBattleRival iBattleRival) {
        int iLIZJ;
        InterfaceC20896516jA interfaceC20896516jALIZ;
        NextLiveData<Integer> nextLiveDataES;
        long jLIZJ;
        int iLIZJ2;
        InterfaceC20907116ks interfaceC20907116ksLJIJI;
        InterfaceC20907116ks interfaceC20907116ksLJIJI2;
        InterfaceC20961816th interfaceC20961816thB9;
        String idString;
        String secUid;
        String idString2;
        String secUid2;
        if (iBattleRival != null) {
            AnonymousClass1765 anonymousClass1765 = this.g;
            if (anonymousClass1765 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                anonymousClass1765 = null;
            }
            anonymousClass1765.getClass();
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                jLIZJ = c20903816kLLJIIIZ.LIZJ();
            } else {
                jLIZJ = 0;
            }
            if (iBattleRival.getRoom() != null) {
                InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
                if (interfaceC20887716hkLJIILIIL != null) {
                    iLIZJ2 = interfaceC20887716hkLJIILIIL.LIZJ();
                } else {
                    iLIZJ2 = 0;
                }
                if (!C270180Abd.LIZ(iLIZJ2, 64) && anonymousClass1765.LJIL != SearchSourceFlag.MAIN_LINK) {
                    if (C20901916k2.LJJIZ() != null) {
                        InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
                        Intrinsics.checkNotNull(interfaceC210069172iLJJIZ);
                        if (interfaceC210069172iLJJIZ.B9() != null) {
                            InterfaceC210069172i interfaceC210069172iLJJIZ2 = C20901916k2.LJJIZ();
                            Intrinsics.checkNotNull(interfaceC210069172iLJJIZ2);
                            InterfaceC20961816th interfaceC20961816thB92 = interfaceC210069172iLJJIZ2.B9();
                            if (interfaceC20961816thB92 != null) {
                                long id = iBattleRival.getRoom().getId();
                                IBaseUser owner = iBattleRival.getRoom().getOwner();
                                if (owner != null) {
                                    idString2 = owner.getIdString();
                                } else {
                                    idString2 = null;
                                }
                                IBaseUser owner2 = iBattleRival.getRoom().getOwner();
                                if (owner2 != null) {
                                    secUid2 = owner2.getSecUid();
                                } else {
                                    secUid2 = null;
                                }
                                interfaceC20961816thB92.LJFF(new C20962016tj(jLIZJ, id, 1, idString2, secUid2, "click_item_cancel", "", 0), null);
                            }
                        }
                    }
                } else if (C20901916k2.LJIJI() != null && (interfaceC20907116ksLJIJI = C20901916k2.LJIJI()) != null && interfaceC20907116ksLJIJI.B9() != null && (interfaceC20907116ksLJIJI2 = C20901916k2.LJIJI()) != null && (interfaceC20961816thB9 = interfaceC20907116ksLJIJI2.B9()) != null) {
                    long id2 = iBattleRival.getRoom().getId();
                    IBaseUser owner3 = iBattleRival.getRoom().getOwner();
                    if (owner3 != null) {
                        idString = owner3.getIdString();
                    } else {
                        idString = null;
                    }
                    IBaseUser owner4 = iBattleRival.getRoom().getOwner();
                    if (owner4 != null) {
                        secUid = owner4.getSecUid();
                    } else {
                        secUid = null;
                    }
                    interfaceC20961816thB9.LJFF(new C20962016tj(jLIZJ, id2, 7, idString, secUid, "click_item_cancel", "", i), null);
                }
            }
        }
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL2 = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL2 != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL2.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (!C270180Abd.LIZ(iLIZJ, 64) && (interfaceC20896516jALIZ = C20868716eg.LIZ()) != null && (nextLiveDataES = interfaceC20896516jALIZ.ES()) != null) {
            nextLiveDataES.setValue(0);
        }
    }

    @Override // X.InterfaceC210192177b
    public final void LIZ(int i, IBattleRival iBattleRival) {
        long jLongValue;
        IRoom iRoomK6;
        String strLIZ;
        String strLIZ2;
        String string;
        ILinkerInfo linkerInfo;
        List<ILinkedUserInfo> linkedUserInfos;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        InterfaceC20961816th interfaceC20961816thB9;
        String secUid;
        String userId;
        String strLIZ3;
        String strLIZ4 = null;
        if (iBattleRival != null && iBattleRival.getRoom() != null && iBattleRival.getRoom().getLinkMap() != null) {
            Long l = iBattleRival.getRoom().getLinkMap().get("7");
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            AnonymousClass1765 anonymousClass1765 = this.g;
            if (anonymousClass1765 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                anonymousClass1765 = null;
            }
            anonymousClass1765.getClass();
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null) {
                iRoomK6 = interfaceC1642330sjM.k6();
            } else {
                iRoomK6 = null;
            }
            if (iBattleRival.getRivalExtraInfo() != null) {
                anonymousClass1765.LJIIL = iBattleRival.getRivalExtraInfo();
            }
            if (anonymousClass1765.LJIJJLI && C20901916k2.LJIJI() != null && iRoomK6 != null && iBattleRival.getRoom() != null) {
                C20939916qA c20939916qALJII = C20901916k2.LJII();
                if (c20939916qALJII != null) {
                    iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII, C174Z.LIZJ, null, null, null, null, null, 124);
                } else {
                    iClientAttachedInfoLIZIZ = null;
                }
                InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
                if (interfaceC20907116ksLJIJI != null && (interfaceC20961816thB9 = interfaceC20907116ksLJIJI.B9()) != null) {
                    long id = iRoomK6.getId();
                    long id2 = iBattleRival.getRoom().getId();
                    IBaseUser owner = iBattleRival.getRoom().getOwner();
                    if (owner == null || (secUid = owner.getSecUid()) == null) {
                        secUid = "";
                    }
                    IBaseUser owner2 = iBattleRival.getRoom().getOwner();
                    if (owner2 == null || (userId = owner2.getUserId()) == null) {
                        userId = "";
                    }
                    IRoom room = iBattleRival.getRoom();
                    if (iClientAttachedInfoLIZIZ == null) {
                        strLIZ3 = "";
                    } else {
                        strLIZ3 = C20877616g7.LIZ(iClientAttachedInfoLIZIZ);
                    }
                    interfaceC20961816thB9.LIZIZ(new C20987616xr(7, id, id2, i, secUid, userId, jLongValue, room, 0, strLIZ3), null);
                }
            }
            HashMap map = new HashMap();
            map.put("is_oncemore", "0");
            map.put("invitee_list", UserListInviteType.LIZ(i, null));
            map.put("is_recommend_list", "0");
            map.put("anchor_connection_type", "apply");
            map.put("connection_type", "manual_link");
            map.put("source", getLogSource());
            IBaseUser owner3 = iBattleRival.getRoom().getOwner();
            if (owner3 != null) {
                strLIZ4 = C1639270seQ.LIZ(owner3);
            }
            map.put("invitee_id", String.valueOf(strLIZ4));
            C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
            if (c20926216nxLJIIJJI == null) {
                strLIZ = "";
            } else {
                strLIZ = c20926216nxLJIIJJI.LIZ();
            }
            map.put("from_room_status", strLIZ);
            SearchSourceFlag searchSourceFlag = this.i;
            if (searchSourceFlag != SearchSourceFlag.INVITE_LINKING && searchSourceFlag != SearchSourceFlag.MAIN_LINK) {
                map.put("invite_mode", "routine_pk");
            } else {
                map.put("invite_mode", "connection");
            }
            map.put("room_status", "live");
            map.put("anchor_connect_status", "0");
            map.put("audience_connect_cnt", "0");
            map.put("invite_type", "anchor");
            IBaseUser owner4 = iBattleRival.getRoom().getOwner();
            if (owner4 == null || (strLIZ2 = C1639270seQ.LIZ(owner4)) == null) {
                strLIZ2 = "";
            }
            map.put("invitee_id", strLIZ2);
            map.put("invitee_room_status", "connection");
            IRivalExtraInfo rivalExtraInfo = iBattleRival.getRivalExtraInfo();
            if (rivalExtraInfo == null || (linkerInfo = rivalExtraInfo.getLinkerInfo()) == null || (linkedUserInfos = linkerInfo.getLinkedUserInfos()) == null || (string = Integer.valueOf(linkedUserInfos.size()).toString()) == null) {
                string = "2";
            }
            map.put("invitee_connect_cnt", string);
            map.put("connection_sub_type", "manual_nlink");
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
            new C20935816pV(c210257179oQR).LIZIZ(300);
            ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
            C20903916kM.LIZIZ(c20936016pX);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("connection_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.ies.sdk.widgets.DataCenter r9, com.bytedance.android.livesdk.link.model.IGroupRivals.GroupType r10, X.AnonymousClass1765 r11, com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag r12) {
        /*
            r8 = this;
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "groupType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "presenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "searchSourceFlag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r8.f = r9
            r8.h = r10
            r8.g = r11
            X.1792 r0 = new X.1792
            r0.<init>()
            r8.d = r0
            com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag r0 = com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag.INVITE_LINKING
            r8.i = r12
            X.0XEz r4 = r8.e
            java.lang.String r7 = "mAdapter"
            r5 = 0
            if (r4 != 0) goto L30
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r4 = r5
        L30:
            java.lang.Class<X.177B> r3 = X.C177B.class
            X.177C r2 = new X.177C
            X.1792 r1 = r8.d
            if (r1 != 0) goto L3e
            java.lang.String r0 = "mInviteListMonitor"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r5
        L3e:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r8.f
            if (r0 != 0) goto L48
            java.lang.String r0 = "mDataCenter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r5
        L48:
            r2.<init>(r1, r8, r0)
            r4.LLLLJI(r3, r2)
            r0 = 2131393509(0x7f0a7be5, float:1.8407676E38)
            android.view.View r6 = r8.LIZLLL(r0)
            android.widget.TextView r6 = (android.widget.TextView) r6
            java.lang.String r4 = ""
            r3 = 2
            r2 = 1
            if (r6 == 0) goto L7b
            com.bytedance.android.livesdk.link.model.IGroupRivals$GroupType r0 = r8.h
            if (r0 == 0) goto Lba
            int[] r1 = X.C210181176q.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r2) goto Lae
            if (r0 != r3) goto Lba
            android.content.res.Resources r1 = r8.getResources()
            r0 = 2131860533(0x7f119c35, float:1.9354913E38)
            java.lang.String r0 = r1.getString(r0)
        L78:
            r6.setText(r0)
        L7b:
            com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView r6 = r8.c
            java.lang.String r1 = "mListView"
            if (r6 != 0) goto L85
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r6 = r5
        L85:
            X.0XEz r0 = r8.e
            if (r0 != 0) goto L8d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r5
        L8d:
            r6.setAdapter(r0)
            com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView r0 = r8.c
            if (r0 != 0) goto Lac
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L97:
            int[] r1 = X.C210181176q.LIZ
            int r0 = r10.ordinal()
            r0 = r1[r0]
            if (r0 == r2) goto La9
            if (r0 != r3) goto La5
            java.lang.String r4 = "hourly_rank"
        La5:
            r5.setInviteIconPanelType(r4)
            return
        La9:
            java.lang.String r4 = "popularity_rank"
            goto La5
        Lac:
            r5 = r0
            goto L97
        Lae:
            android.content.res.Resources r1 = r8.getResources()
            r0 = 2131860534(0x7f119c36, float:1.9354915E38)
            java.lang.String r0 = r1.getString(r0)
            goto L78
        Lba:
            r0 = r4
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.ui.PKRivalsSearchRankListView.LJFF(com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.livesdk.link.model.IGroupRivals$GroupType, X.1765, com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag):void");
    }
}
