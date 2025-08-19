package com.bytedance.android.live.revlink.impl;

import X.AnonymousClass0610;
import X.AnonymousClass1703;
import X.C07VH;
import X.C0QHP;
import X.C1486800ogV;
import X.C15979067i;
import X.C17CX;
import X.C17G4;
import X.C17M1;
import X.C17O1;
import X.C20865216e7;
import X.C20868716eg;
import X.C20868816eh;
import X.C20869216el;
import X.C20887616hj;
import X.C20896716jC;
import X.C20897116jG;
import X.C20898916jY;
import X.C20901916k2;
import X.C20902516k8;
import X.C20903716kK;
import X.C20936816pf;
import X.C20962816tr;
import X.C20970816v9;
import X.C20972616vR;
import X.C20991216yR;
import X.C20992216yb;
import X.C20993716yq;
import X.C21028417Ap;
import X.C21028717As;
import X.C21041117Fm;
import X.C21041517Fq;
import X.C21044917Gy;
import X.C21234017wV;
import X.C270180Abd;
import X.C316830CNi;
import X.C630860Oi1;
import X.C658270Pl8;
import X.InterfaceC1430640nDv;
import X.InterfaceC1456830nuA;
import X.InterfaceC15980067j;
import X.InterfaceC1607106Aw;
import X.InterfaceC1610706Cg;
import X.InterfaceC1641120shP;
import X.InterfaceC1642330sjM;
import X.InterfaceC1650830sx4;
import X.InterfaceC1702406ep;
import X.InterfaceC20862416df;
import X.InterfaceC20862716di;
import X.InterfaceC20865516eA;
import X.InterfaceC20869316em;
import X.InterfaceC20871816fB;
import X.InterfaceC20887716hk;
import X.InterfaceC20888916hw;
import X.InterfaceC20896516jA;
import X.InterfaceC20897016jF;
import X.InterfaceC20897216jH;
import X.InterfaceC20897316jI;
import X.InterfaceC20901816k1;
import X.InterfaceC20902416k7;
import X.InterfaceC20906416kl;
import X.InterfaceC20908616l7;
import X.InterfaceC20920216mz;
import X.InterfaceC20932116ou;
import X.InterfaceC20946216rB;
import X.InterfaceC20963116tu;
import X.InterfaceC20989816yD;
import X.InterfaceC20992016yZ;
import X.InterfaceC21036817Dv;
import X.InterfaceC21057717Lw;
import X.InterfaceC21058917Mi;
import X.InterfaceC406280Fpf;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.audience.LinkCheckLoadUtils;
import com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.pk.team.TeamStatus;
import com.bytedance.android.live.revlink.impl.multianchor.presenter.MultiLinkAudienceControlPresenter;
import com.bytedance.android.live.revlink.impl.multianchor.profit.ProfitInteractionDataWidget;
import com.bytedance.android.live.revlink.impl.pk.feedview.RevPkFullFeedView;
import com.bytedance.android.live.revlink.impl.pk.linkout.PkAudienceLoadDataContext;
import com.bytedance.android.live.revlink.impl.ui.GiftAnchorTicketWidget;
import com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent;
import com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;

/* loaded from: classes39.dex */
public class RevLinkService implements ILinkService, InterfaceC1610706Cg, C07VH {
    public final C20962816tr pkService = new C20962816tr();
    public final C20902516k8 multiAnchorService = new C20902516k8();
    public final C20903716kK revenueLinkDataHolder = new C20903716kK();
    public final C20887616hj revLinkControlService = new InterfaceC21058917Mi() { // from class: X.16hj
        public static final ReadOnlyProperty<Object, Boolean> LIZIZ;
        public static final boolean LIZJ;
        public int LIZ;

        @Override // X.InterfaceC21058917Mi
        public final String LIZIZ() {
            return C210139175a.LIZ().LJIIIZ();
        }

        @Override // X.InterfaceC21058917Mi
        public final boolean LJ() {
            C20982316x0 c20982316x0LJI = C20901916k2.LJI();
            if (c20982316x0LJI == null || !c20982316x0LJI.LJI) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC21058917Mi
        public final NextLiveData LJIIIZ() {
            InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
            if (interfaceC20896516jALIZ != null) {
                return interfaceC20896516jALIZ.ZT();
            }
            return null;
        }

        @Override // X.InterfaceC21058917Mi
        public final String LJIIJ() {
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                return c20903316kGLJJJJIZL.LIZLLL();
            }
            return null;
        }

        @Override // X.InterfaceC21058917Mi
        public final void LJIILL() {
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                interfaceC20887716hkLJIILIIL.LJIILL();
            }
        }

        @Override // X.InterfaceC21058917Mi
        public final boolean LJIIZILJ() {
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                return interfaceC20887716hkLJIILIIL.LJIIZILJ();
            }
            return true;
        }

        @Override // X.InterfaceC21058917Mi
        public final boolean LJIJI() {
            return C270180Abd.LIZ(LIZJ(), 4);
        }

        @Override // X.InterfaceC21058917Mi
        public final long LJJJJLL() {
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                return c20903316kGLJJJJIZL.LJIIJJI();
            }
            return 0L;
        }

        @Override // X.InterfaceC21058917Mi
        public final String LJJL() {
            String strLJJL;
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL == null || (strLJJL = interfaceC20887716hkLJIILIIL.LJJL()) == null) {
                return "";
            }
            return strLJJL;
        }

        @Override // X.InterfaceC21058917Mi
        public final boolean LJLILLLLZI() {
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                return interfaceC20887716hkLJIILIIL.LJLILLLLZI();
            }
            return false;
        }

        @Override // X.InterfaceC21058917Mi
        public final int getMixStreamType() {
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                return interfaceC20887716hkLJIILIIL.getMixStreamType();
            }
            return 0;
        }

        @Override // X.InterfaceC21058917Mi
        public final int LIZJ() {
            if (LIZJ) {
                return this.LIZ;
            }
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                return interfaceC20887716hkLJIILIIL.LIZJ();
            }
            return 0;
        }

        @Override // X.InterfaceC21058917Mi
        public final boolean LJIJ() {
            C20906116ki c20906116kiLJLLLL;
            InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
            if (interfaceC20907116ksLJIJI != null && (c20906116kiLJLLLL = interfaceC20907116ksLJIJI.LJLLLL()) != null) {
                return c20906116kiLJLLLL.LJ;
            }
            return false;
        }

        static {
            C0T6R c0t6r = new C0T6R();
            C0Q60 c0q60 = new C0Q60("rev_link_current_mode_cost_time_opt", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
            KProperty<?>[] kPropertyArr = C0T6R.LIZ;
            ReadOnlyProperty<Object, Boolean> readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
            LIZIZ = readOnlyPropertyLIZ;
            LIZJ = readOnlyPropertyLIZ.getValue(c0t6r, kPropertyArr[0]).booleanValue();
        }

        @Override // X.InterfaceC21058917Mi
        public final boolean LJIIIIZZ() {
            C20887316hg c20887316hg = C20887316hg.LIZ;
            c20887316hg.getClass();
            if (!((Boolean) C20887316hg.LIZLLL.getValue(c20887316hg, C20887316hg.LIZIZ[1])).booleanValue()) {
                return true;
            }
            InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
            ClientABTestKey<Boolean> LIVE_PRE_REQUEST_OTHER_ANCHORS_PROFILE = InterfaceC1456830nuA.LJFF;
            Intrinsics.checkNotNullExpressionValue(LIVE_PRE_REQUEST_OTHER_ANCHORS_PROFILE, "LIVE_PRE_REQUEST_OTHER_ANCHORS_PROFILE");
            Object clientABValue = interfaceC20992016yZ.getClientABValue(LIVE_PRE_REQUEST_OTHER_ANCHORS_PROFILE);
            Intrinsics.checkNotNullExpressionValue(clientABValue, "getClientABValue(...)");
            return ((Boolean) clientABValue).booleanValue();
        }

        @Override // X.InterfaceC21058917Mi
        public final String getConnectionType() {
            AbstractC20930616of abstractC20930616ofLJIIJ;
            int iLIZJ = LIZJ();
            ILinkService iLinkService = (ILinkService) C1486800ogV.LIZ(ILinkService.class);
            if (C270180Abd.LIZ(iLIZJ, 4)) {
                InterfaceC1647280srL pkService = iLinkService.getPkService();
                if (pkService != null) {
                    abstractC20930616ofLJIIJ = pkService.LJIIJ();
                } else {
                    abstractC20930616ofLJIIJ = null;
                }
                if (Intrinsics.areEqual(abstractC20930616ofLJIIJ, C20931016oj.LIZIZ)) {
                    return "link";
                }
                return "pk";
            }
            if (C270180Abd.LIZ(iLIZJ, 64)) {
                return "link";
            }
            return "";
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
        @Override // X.InterfaceC21058917Mi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.Map<java.lang.String, java.lang.String> LIZLLL() {
            /*
                r5 = this;
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                X.16jj r0 = X.C20901916k2.LJJJJZI()
                java.lang.String r3 = ""
                if (r0 == 0) goto Lf9
                java.lang.String r1 = r0.LJFF()
            L11:
                java.lang.String r0 = "invite_mode"
                r4.put(r0, r1)
                X.16jj r0 = X.C20901916k2.LJJJJZI()
                if (r0 == 0) goto Lf6
                java.lang.String r0 = r0.LJIIZILJ()
            L20:
                java.lang.String r2 = "room_status"
                r4.put(r2, r0)
                X.16jj r1 = X.C20901916k2.LJJJJZI()
                if (r1 == 0) goto L41
                X.16kb r0 = X.C20901916k2.LJJJJL()
                if (r0 == 0) goto Lf3
                X.16kg r0 = r0.LJII()
                if (r0 == 0) goto Lf3
                int r0 = r0.getInviteType()
            L3b:
                java.lang.String r1 = r1.LJIILJJIL(r0)
                if (r1 != 0) goto L42
            L41:
                r1 = r3
            L42:
                java.lang.String r0 = "invitee_list"
                r4.put(r0, r1)
                X.16jj r0 = X.C20901916k2.LJJJJZI()
                if (r0 == 0) goto Lf0
                java.lang.String r1 = r0.LJI()
            L51:
                java.lang.String r0 = "is_oncemore"
                r4.put(r0, r1)
                X.16jj r0 = X.C20901916k2.LJJJJZI()
                if (r0 == 0) goto L60
                java.lang.String r3 = r0.LJIILIIL()
            L60:
                java.lang.String r0 = "is_manager"
                r4.put(r0, r3)
                X.16kG r0 = X.C20901916k2.LJJJJIZL()
                r3 = 0
                if (r0 == 0) goto Lee
                long r0 = r0.LJIIJJI()
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
            L74:
                java.lang.String r1 = java.lang.String.valueOf(r0)
                java.lang.String r0 = "pk_id"
                r4.put(r0, r1)
                X.16kL r0 = X.C20901916k2.LJIIIZ()
                if (r0 == 0) goto L8b
                long r0 = r0.LIZJ()
                java.lang.Long r3 = java.lang.Long.valueOf(r0)
            L8b:
                java.lang.String r1 = java.lang.String.valueOf(r3)
                java.lang.String r0 = "channel_id"
                r4.put(r0, r1)
                java.lang.Class<X.16ps> r0 = X.InterfaceC20938116ps.class
                X.0P7M r0 = X.C658270Pl8.LIZ(r0)
                X.16ps r0 = (X.InterfaceC20938116ps) r0
                X.174y r0 = r0.nj()
                if (r0 == 0) goto Lb9
                int r0 = r0.LJIIJJI()
                if (r0 <= 0) goto Lb9
                java.lang.Object r1 = r4.get(r2)
                java.lang.String r0 = "live"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto Lb9
                java.lang.String r0 = "audience_connection"
                r4.put(r2, r0)
            Lb9:
                java.lang.String r3 = "is_game_connection"
                java.lang.String r0 = "0"
                r4.put(r3, r0)
                X.16k1 r0 = X.C20901916k2.LJIIJ()
                if (r0 == 0) goto Le4
                X.16fk r2 = r0.E0()
                if (r2 == 0) goto Le4
                int r1 = r2.fW()
                com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage$GameStatus r0 = com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage.GameStatus.BizStart
                int r0 = r0.ordinal()
                if (r1 != r0) goto Le4
                java.lang.String r0 = "1"
                r4.put(r3, r0)
                java.util.Map r0 = r2.GV()
                r4.putAll(r0)
            Le4:
                X.16jj r0 = X.C20901916k2.LJJJJZI()
                if (r0 == 0) goto Led
                r0.LJIILLIIL(r4)
            Led:
                return r4
            Lee:
                r0 = r3
                goto L74
            Lf0:
                r1 = r3
                goto L51
            Lf3:
                r0 = 0
                goto L3b
            Lf6:
                r0 = r3
                goto L20
            Lf9:
                r1 = r3
                goto L11
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C20887616hj.LIZLLL():java.util.Map");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0116  */
        @Override // X.InterfaceC21058917Mi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.Map<java.lang.String, java.lang.String> LJIILIIL() {
            /*
                Method dump skipped, instructions count: 284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C20887616hj.LJIILIIL():java.util.Map");
        }

        @Override // X.InterfaceC21058917Mi
        public final void LJI(int i) {
            this.LIZ = i;
        }

        @Override // X.InterfaceC21058917Mi
        public final void LJIIJJI(C0BZR callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                interfaceC20887716hkLJIILIIL.w1(callback);
            }
        }

        @Override // X.InterfaceC21058917Mi
        public final void LJIIL(int i) {
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                interfaceC20887716hkLJIILIIL.LJIIL(i);
            }
        }

        @Override // X.InterfaceC21058917Mi
        public final void unLoadOtherWidget(int i) {
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                interfaceC20887716hkLJIILIIL.unLoadOtherWidget(i);
            }
        }

        @Override // X.InterfaceC21058917Mi
        public final void LJFF(boolean z) {
            C20875916fq c20875916fqJ2;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
            InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
            if (interfaceC20901816k1LJIIJ != null && (c20875916fqJ2 = interfaceC20901816k1LJIIJ.j2()) != null && (interfaceC1162204ZtCl1 = c20875916fqJ2.cl1()) != null) {
                interfaceC1162204ZtCl1.setValue(Boolean.valueOf(z));
            }
        }

        @Override // X.InterfaceC21058917Mi
        public final void LIZ(String event, HashMap<String, String> map) {
            Map<String, String> mapEmptyMap;
            String strLJ;
            String idString;
            C17G4 roomContext;
            IRoomBase iRoomBaseSF0;
            IBaseUser owner;
            Intrinsics.checkNotNullParameter(event, "event");
            C20921316nA c20921316nALJIL = C20901916k2.LJIL();
            if (c20921316nALJIL != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(map);
                C20900016jj c20900016jjLJIIJJI = c20921316nALJIL.LJIIJJI();
                if (c20900016jjLJIIJJI != null) {
                    mapEmptyMap = c20900016jjLJIIJJI.LJIIIIZZ();
                } else {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.putAll(mapEmptyMap);
                C20880916ge c20880916geLJIIJ = c20921316nALJIL.LJIIJ();
                if (c20880916geLJIIJ != null) {
                    strLJ = c20880916geLJIIJ.LJ();
                } else {
                    strLJ = null;
                }
                linkedHashMap.put("user_id", String.valueOf(strLJ));
                InterfaceC1487320ohL interfaceC1487320ohL = c20921316nALJIL.LIZIZ;
                if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || (iRoomBaseSF0 = roomContext.sF0()) == null || (owner = iRoomBaseSF0.getOwner()) == null || (idString = owner.getIdString()) == null) {
                    idString = "";
                }
                linkedHashMap.put("anchor_id", idString);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(event, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }

        @Override // X.InterfaceC21058917Mi
        public final boolean LJII(String guideType, Integer num, String toUserGroup, String page) {
            Intrinsics.checkNotNullParameter(guideType, "guideType");
            Intrinsics.checkNotNullParameter(toUserGroup, "toUserGroup");
            Intrinsics.checkNotNullParameter(page, "page");
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                return interfaceC20887716hkLJIILIIL.ob(num, guideType, toUserGroup, page);
            }
            return false;
        }
    };
    public final C20972616vR revLinkAudioDetectExternal = new InterfaceC1607106Aw() { // from class: X.16vR
        @Override // X.InterfaceC1607106Aw
        public final int getAbnormalAudioReviewCheckWindow() {
            return C21000516zw.LIZ.LJ().getAbnormalAudioReviewCheckWindow();
        }

        @Override // X.InterfaceC1607106Aw
        public final int getAbnormalAudioReviewThreshold() {
            return C21000516zw.LIZ.LJ().getAbnormalAudioReviewThreshold();
        }

        @Override // X.InterfaceC1607106Aw
        public final boolean getActiveDetectAbnormalReasonEnable() {
            return C21000516zw.LIZ.LJ().getActiveDetectAbnormalReasonEnable();
        }

        @Override // X.InterfaceC1607106Aw
        public final boolean getEnable() {
            return C21000516zw.LIZ.LJ().getEnable();
        }

        @Override // X.InterfaceC1607106Aw
        public final List<String> getExcludeStrList() {
            return C21000516zw.LIZ.LJ().getExcludeStrList();
        }

        @Override // X.InterfaceC1607106Aw
        public final List<String> getNoVolumeStrList() {
            return C21000516zw.LIZ.LJ().getNoVolumeStrList();
        }

        @Override // X.InterfaceC1607106Aw
        public final List<String> getVolumeLowStrList() {
            return C21000516zw.LIZ.LJ().getVolumeLowStrList();
        }
    };
    public final C21044917Gy perfManager = new C21044917Gy();
    public final C20865216e7 panelServiceExternal = new InterfaceC1430640nDv() { // from class: X.16e7
        @Override // X.InterfaceC1430640nDv
        public final void LIZJ() {
            RxBus.LIZJ().LIZ(new C1417070ms2(""));
        }

        @Override // X.InterfaceC1430640nDv
        public final void LIZLLL(boolean z) {
            RxBus.LIZJ().LIZ(new C20863916du(true));
        }

        @Override // X.InterfaceC1430640nDv
        public final void LIZ(String pos) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            RxBus.LIZJ().LIZ(new C20863216dn(pos));
        }

        @Override // X.InterfaceC1430640nDv
        public final void LIZIZ(int i, int i2) {
            RxBus.LIZJ().LIZ(new C20865316e8(i, i2));
        }
    };

    @Override // X.C07VH
    public void onStart() {
    }

    @Override // X.C07VH
    public void onStop() {
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC20897416jJ
    public Class<? extends Widget> getAnchorTicketWidgetClass() {
        return GiftAnchorTicketWidget.class;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public C20902516k8 getMultiAnchorService() {
        return this.multiAnchorService;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public C20865216e7 getPanelServiceExternal() {
        return this.panelServiceExternal;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public C21044917Gy getPerfManager() {
        return this.perfManager;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public C20962816tr getPkService() {
        return this.pkService;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC20897416jJ
    public Class<? extends Widget> getProfitInteractionWidgetClass() {
        return ProfitInteractionDataWidget.class;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public C20972616vR getRevLinkAudioDetectExternal() {
        return this.revLinkAudioDetectExternal;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public C20887616hj getRevLinkControlService() {
        return this.revLinkControlService;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public C20903716kK getRevenueLinkDataHolder() {
        return this.revenueLinkDataHolder;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public InterfaceC20920216mz getConnectService() {
        return C20901916k2.LIZ();
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public InterfaceC20862716di getRtcService() {
        return C20901916k2.LIZLLL();
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService
    public C0QHP getLinkRegionService() {
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null) {
            return interfaceC20901816k1LJIIJ.LLLLLIL();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public InterfaceC1641120shP getLinkRegionServiceExternal() {
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null) {
            return interfaceC20901816k1LJIIJ.LLLLLIL();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public C316830CNi createRevRtcData() {
        C20991216yR c20991216yRLJLJLJ;
        C316830CNi c316830CNiCreateRtcData;
        InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
        if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null && (c316830CNiCreateRtcData = c20991216yRLJLJLJ.createRtcData()) != null) {
            return c316830CNiCreateRtcData;
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService
    public String getConnectionType() {
        InterfaceC20897216jH interfaceC20897216jHKf0 = ((InterfaceC20897016jF) C1486800ogV.LIZ(InterfaceC20897016jF.class)).kf0();
        if (interfaceC20897216jHKf0 != null) {
            return interfaceC20897216jHKf0.getConnectionType();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService
    public int getCurrentAudienceCount() {
        NextLiveData<Integer> memberCount;
        Integer value;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (memberCount = interfaceC20896516jALIZ.getMemberCount()) != null && (value = memberCount.getValue()) != null) {
            return value.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public int getEnterRoomLinkmicScene() {
        NextLiveData<Integer> enterRoomLinkmicScene;
        Integer value;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (enterRoomLinkmicScene = interfaceC20896516jALIZ.getEnterRoomLinkmicScene()) != null && (value = enterRoomLinkmicScene.getValue()) != null) {
            return value.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public List<InterfaceC21057717Lw> getInteractFeedViewImCaches() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C20936816pf());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public String getLinkAnchorCount() {
        String linkAnchorCount;
        InterfaceC20897216jH interfaceC20897216jHKf0 = ((InterfaceC20897016jF) C1486800ogV.LIZ(InterfaceC20897016jF.class)).kf0();
        if (interfaceC20897216jHKf0 == null || (linkAnchorCount = interfaceC20897216jHKf0.getLinkAnchorCount()) == null) {
            return "";
        }
        return linkAnchorCount;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService
    public IMultiAnchorEvent getMultiAnchorStatus() {
        NextLiveData<IMultiAnchorEvent> nextLiveDataQj1;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataQj1 = interfaceC20896516jALIZ.qj1()) != null) {
            return nextLiveDataQj1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public long getRevLinkControlLoadTs() {
        NextLiveData<Long> revLinkControlLoadTs;
        Long value;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (revLinkControlLoadTs = interfaceC20896516jALIZ.getRevLinkControlLoadTs()) != null && (value = revLinkControlLoadTs.getValue()) != null) {
            return value.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService
    public Map<String, String> getUidToStreamRegionKeyMap() {
        Map<String, String> uidToStreamRegionKeyMap;
        C0QHP linkRegionService = getLinkRegionService();
        if (linkRegionService == null || (uidToStreamRegionKeyMap = linkRegionService.getUidToStreamRegionKeyMap()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return uidToStreamRegionKeyMap;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC20897416jJ
    public void notifyAudienceEngineEvent() {
        NextLiveData<Boolean> nextLiveDataRz0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataRz0 = interfaceC20896516jALIZ.Rz0()) != null) {
            nextLiveDataRz0.setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyAudienceSelfLeave() {
        NextLiveData<Unit> nextLiveDataNw0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataNw0 = interfaceC20896516jALIZ.nw0()) != null) {
            nextLiveDataNw0.setValue(Unit.INSTANCE);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyStartAudioDiagnosis() {
        NextLiveData<Unit> nextLiveDataVK;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataVK = interfaceC20896516jALIZ.vK()) != null) {
            nextLiveDataVK.setValue(Unit.INSTANCE);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyUserClose() {
        NextLiveData<Unit> nextLiveDataD8;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataD8 = interfaceC20896516jALIZ.D8()) != null) {
            nextLiveDataD8.setValue(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.16hj] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.16vR] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.16e7] */
    public RevLinkService() {
        C20970816v9 c20970816v9 = C20970816v9.LIZIZ;
        c20970816v9.getClass();
        ScopeManager.LIZ.registerModule(c20970816v9);
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyPkAudienceUnload() {
        NextLiveData<C21041517Fq> nextLiveDataCm0;
        NextLiveData<Unit> nextLiveDataPO;
        C21041517Fq c21041517Fq = new C21041517Fq(1);
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataPO = interfaceC20896516jALIZ.pO()) != null) {
            nextLiveDataPO.setValue(Unit.INSTANCE);
        }
        InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ2 != null && (nextLiveDataCm0 = interfaceC20896516jALIZ2.cm0()) != null) {
            nextLiveDataCm0.setValue(c21041517Fq);
        }
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.Lo(c21041517Fq);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService
    public String getInviteModeStatus() {
        int iLIZJ;
        String inviteModeStatus;
        InterfaceC20908616l7 interfaceC20908616l7LIZ;
        String inviteModeStatus2;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (C270180Abd.LIZ(iLIZJ, 64)) {
            getMultiAnchorService().getClass();
            C20898916jY c20898916jYLJJIJLIJ = C20901916k2.LJJIJLIJ();
            if (c20898916jYLJJIJLIJ == null || (interfaceC20908616l7LIZ = c20898916jYLJJIJLIJ.LIZ()) == null || (inviteModeStatus2 = interfaceC20908616l7LIZ.getInviteModeStatus()) == null) {
                return "";
            }
            return inviteModeStatus2;
        }
        if (C270180Abd.LIZ(iLIZJ, 4)) {
            getPkService().getClass();
            InterfaceC20963116tu interfaceC20963116tuLJLLLLLL = ((InterfaceC20897016jF) C1486800ogV.LIZ(InterfaceC20897016jF.class)).LJLLLLLL();
            if (interfaceC20963116tuLJLLLLLL != null && (inviteModeStatus = interfaceC20963116tuLJLLLLLL.getInviteModeStatus()) != null) {
                return inviteModeStatus;
            }
        }
        return "";
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService
    public InterfaceC20989816yD getLiveCore() {
        C20991216yR c20991216yRLJLJLJ;
        C20993716yq liveCore;
        InterfaceC1702406ep<InterfaceC20946216rB> liveStream;
        InterfaceC20946216rB value;
        C630860Oi1 c630860Oi1LJII;
        C17G4 c17g4Sn0 = ((C17O1) C658270Pl8.LIZ(C17O1.class)).Sn0();
        if (c17g4Sn0 == null || (liveStream = c17g4Sn0.getLiveStream()) == null || (value = liveStream.getValue()) == null || (c630860Oi1LJII = value.LJII()) == null) {
            InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
            Object obj = null;
            if (interfaceC20862716diLIZLLL == null || (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) == null || (liveCore = c20991216yRLJLJLJ.getLiveCore()) == null) {
                return null;
            }
            Object obj2 = liveCore.LIZ;
            if (obj2 instanceof InterfaceC406280Fpf) {
                if (obj2 instanceof InterfaceC20989816yD) {
                    obj = obj2;
                }
                return (InterfaceC20989816yD) obj;
            }
            Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20989816yD.class), liveCore.LIZIZ);
            if (objLJ instanceof InterfaceC20989816yD) {
                obj = objLJ;
            }
            return (InterfaceC20989816yD) obj;
        }
        return c630860Oi1LJII;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void leaveLivePlay(LivePlayScope livePlayScope) {
        if (livePlayScope != null) {
            C21234017wV.LIZJ(livePlayScope);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyRtcData(String str) {
        NextLiveData<String> nextLiveDataLJ;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataLJ = interfaceC20896516jALIZ.LJ()) != null) {
            nextLiveDataLJ.setValue(str);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void onMultiAnchorStateChange(int i) {
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            interfaceC20887716hkLJIILIIL.onMultiAnchorStateChange(i);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateFirstFrameSei(String str) {
        NextLiveData<String> nextLiveDataAr;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataAr = interfaceC20896516jALIZ.Ar()) != null) {
            nextLiveDataAr.setValue(str);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateInteractAnchorParam(String str) {
        NextLiveData<String> nextLiveDataMv;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataMv = interfaceC20896516jALIZ.Mv()) != null) {
            nextLiveDataMv.setValue(str);
        }
    }

    private final RevenueDataScope getAudienceRevenueDataScope(LivePlayScope livePlayScope) {
        if (livePlayScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1650830sx4 interfaceC1650830sx4 = (InterfaceC1650830sx4) ScopeManager.LJFF(livePlayScope, InterfaceC1650830sx4.class);
            if (interfaceC1650830sx4 != null) {
                return interfaceC1650830sx4.d4();
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public boolean isSpatialAudioEnable(int i) {
        C20992216yb c20992216ybD0;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20992216ybD0 = interfaceC20901816k1LJIIJ.D0()) != null && c20992216ybD0.LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyAudienceSelfJoin(boolean z) {
        NextLiveData<Boolean> nextLiveDataMf0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataMf0 = interfaceC20896516jALIZ.mf0()) != null) {
            nextLiveDataMf0.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyCleanModeChanged(int i) {
        NextLiveData<Integer> cleanMode;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (cleanMode = interfaceC20896516jALIZ.getCleanMode()) != null) {
            cleanMode.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyIsCleanModeChanged(boolean z) {
        NextLiveData<Boolean> nextLiveDataLJI;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataLJI = interfaceC20896516jALIZ.LJI()) != null) {
            nextLiveDataLJI.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyPauseStatus(int i) {
        NextLiveData<Integer> nextLiveDataON;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataON = interfaceC20896516jALIZ.ON()) != null) {
            nextLiveDataON.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyPkAnchorSilenceStatus(boolean z) {
        NextLiveData<Boolean> nextLiveDataYK0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataYK0 = interfaceC20896516jALIZ.YK0()) != null) {
            nextLiveDataYK0.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyPkRenderWidth(int i) {
        NextLiveData<Integer> nextLiveDataEq;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataEq = interfaceC20896516jALIZ.eq()) != null) {
            nextLiveDataEq.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyStopLive(int i) {
        NextLiveData<Integer> nextLiveDataS11;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataS11 = interfaceC20896516jALIZ.s11()) != null) {
            nextLiveDataS11.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void onAudienceJoinGuestLink(boolean z) {
        NextLiveData<Boolean> nextLiveDataIF0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataIF0 = interfaceC20896516jALIZ.IF0()) != null) {
            nextLiveDataIF0.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void onAudienceJoinSelfLink(boolean z) {
        NextLiveData<Boolean> nextLiveDataZN0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataZN0 = interfaceC20896516jALIZ.zN0()) != null) {
            nextLiveDataZN0.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService
    public void registerPkStateChangeObserver(Observer<C21041517Fq> observer) {
        NextLiveData<C21041517Fq> nextLiveDataCm0;
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataCm0 = interfaceC20896516jALIZ.cm0()) != null) {
            nextLiveDataCm0.observeForever(observer);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void setEnterRoomTime(long j) {
        NextLiveData<Long> nextLiveDataLJJIJ;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataLJJIJ = interfaceC20896516jALIZ.LJJIJ()) != null) {
            nextLiveDataLJJIJ.setValue(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void setSkipRoomStatsSync(boolean z) {
        NextLiveData<Boolean> nextLiveDataBb;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataBb = interfaceC20896516jALIZ.Bb()) != null) {
            nextLiveDataBb.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService
    public void unRegisterPkStateChangeObserver(Observer<C21041517Fq> observer) {
        NextLiveData<C21041517Fq> nextLiveDataCm0;
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataCm0 = interfaceC20896516jALIZ.cm0()) != null) {
            nextLiveDataCm0.removeObserver(observer);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateAudienceMemberCount(long j) {
        NextLiveData<Integer> memberCount;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (memberCount = interfaceC20896516jALIZ.getMemberCount()) != null) {
            memberCount.setValue(Integer.valueOf((int) j));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateEnterRoomViewMock(boolean z) {
        NextLiveData<Boolean> nextLiveDataQK0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataQK0 = interfaceC20896516jALIZ.qK0()) != null) {
            nextLiveDataQK0.setValue(Boolean.valueOf(z));
        }
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.E51(z);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateInteractLayoutShow(boolean z) {
        NextLiveData<Boolean> nextLiveDataXS0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataXS0 = interfaceC20896516jALIZ.XS0()) != null) {
            nextLiveDataXS0.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateKeyboardStatus(boolean z) {
        NextLiveData<Boolean> nextLiveDataTd0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataTd0 = interfaceC20896516jALIZ.Td0()) != null) {
            nextLiveDataTd0.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateLiveMode(LiveMode liveMode) {
        NextLiveData<LiveMode> liveMode2;
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (liveMode2 = interfaceC20896516jALIZ.getLiveMode()) != null) {
            liveMode2.setValue(liveMode);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateLoad0Ts(long j) {
        NextLiveData<Long> nextLiveDataIQ;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataIQ = interfaceC20896516jALIZ.IQ()) != null) {
            nextLiveDataIQ.setValue(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateLoad1Ts(long j) {
        NextLiveData<Long> nextLiveDataSq0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataSq0 = interfaceC20896516jALIZ.sq0()) != null) {
            nextLiveDataSq0.setValue(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateMicRoomAnchorStatus(int i) {
        NextLiveData<Integer> nextLiveDataUU;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataUU = interfaceC20896516jALIZ.uU()) != null) {
            nextLiveDataUU.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updatePortrait(boolean z) {
        NextLiveData<Boolean> nextLiveDataIsPortrait;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataIsPortrait = interfaceC20896516jALIZ.isPortrait()) != null) {
            nextLiveDataIsPortrait.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateStableMode(boolean z) {
        NextLiveData<Boolean> nextLiveDataMi1;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataMi1 = interfaceC20896516jALIZ.mi1()) != null) {
            nextLiveDataMi1.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public LivePlayScope enterLivePlay(C21041117Fm dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ScopeManager.LIZ.getClass();
        LivePlayScope.__ScopeImpl __scopeimpl = new LivePlayScope.__ScopeImpl(ScopeManager.LJ);
        C20897116jG c20897116jG = new C20897116jG();
        c20897116jG.LIZ = dataCenter;
        __scopeimpl.setLivePlayScopeInstance(c20897116jG);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        return __scopeimpl;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void receiveChorusMessage(IChorusMessageBridge iChorusMessageBridge) {
        int iLIZJ;
        InterfaceC20902416k7 interfaceC20902416k7LJJ;
        InterfaceC20932116ou interfaceC20932116ouLJJJJJ;
        if (iChorusMessageBridge == null) {
            return;
        }
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (C270180Abd.LIZ(iLIZJ, 4) && (interfaceC20932116ouLJJJJJ = C20901916k2.LJJJJJ()) != null) {
            interfaceC20932116ouLJJJJJ.receiveChorusMessage(iChorusMessageBridge);
        }
        if (C270180Abd.LIZ(iLIZJ, 64) && (interfaceC20902416k7LJJ = C20901916k2.LJJ()) != null) {
            interfaceC20902416k7LJJ.receiveChorusMessage(iChorusMessageBridge);
        }
        InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
        if (interfaceC20906416klLJJIFFI != null) {
            interfaceC20906416klLJJIFFI.Ue(iChorusMessageBridge.getMsgType());
        }
    }

    private final TeamStatus getTeamStatus(String str) {
        IRoom iRoomK6;
        IBaseUser owner;
        String idString;
        C20898916jY c20898916jYLJJIJLIJ;
        InterfaceC20908616l7 interfaceC20908616l7LIZ;
        Map<String, Long> mapJ0;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null && (owner = iRoomK6.getOwner()) != null && (idString = owner.getIdString()) != null && str != null && (c20898916jYLJJIJLIJ = C20901916k2.LJJIJLIJ()) != null && (interfaceC20908616l7LIZ = c20898916jYLJJIJLIJ.LIZ()) != null && (mapJ0 = interfaceC20908616l7LIZ.j0()) != null) {
            Long l = mapJ0.get(idString);
            Long l2 = mapJ0.get(str);
            if (l != null && l.longValue() != 0 && l2 != null && l2.longValue() != 0) {
                if (Intrinsics.areEqual(l2, l)) {
                    return TeamStatus.LEFT;
                }
                return TeamStatus.RIGHT;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x035b  */
    @Override // com.bytedance.android.live.revlink.api.ILinkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setFeatureParams(org.json.JSONObject r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 937
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.RevLinkService.setFeatureParams(org.json.JSONObject):void");
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void notifyRenderSizeChanged(int i, int i2) {
        NextLiveData<Pair<Integer, Integer>> nextLiveDataI40;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataI40 = interfaceC20896516jALIZ.i40()) != null) {
            nextLiveDataI40.setValue(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void markAddPkBackground(LivePlayScope livePlayScope, boolean z) {
        NextLiveData<Boolean> nextLiveDataZk0;
        RevenueDataScope audienceRevenueDataScope = getAudienceRevenueDataScope(livePlayScope);
        if (audienceRevenueDataScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC20896516jA interfaceC20896516jA = (InterfaceC20896516jA) ScopeManager.LJFF(audienceRevenueDataScope, InterfaceC20896516jA.class);
            ScopeManager.LIZ.getClass();
            InterfaceC20888916hw interfaceC20888916hw = (InterfaceC20888916hw) ScopeManager.LJFF(audienceRevenueDataScope, InterfaceC20888916hw.class);
            if (interfaceC20896516jA != null && (nextLiveDataZk0 = interfaceC20896516jA.Zk0()) != null) {
                nextLiveDataZk0.setValue(Boolean.valueOf(z));
            }
            if (interfaceC20888916hw != null) {
                interfaceC20888916hw.Ai0(z);
            }
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateEnterParams(LivePlayScope livePlayScope, long j) {
        NextLiveData<Long> nextLiveDataXh1;
        RevenueDataScope audienceRevenueDataScope = getAudienceRevenueDataScope(livePlayScope);
        if (audienceRevenueDataScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC20896516jA interfaceC20896516jA = (InterfaceC20896516jA) ScopeManager.LJFF(audienceRevenueDataScope, InterfaceC20896516jA.class);
            if (interfaceC20896516jA != null && (nextLiveDataXh1 = interfaceC20896516jA.xh1()) != null) {
                nextLiveDataXh1.setValue(Long.valueOf(j));
            }
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateInteractMarginTop(LivePlayScope livePlayScope, int i) {
        NextLiveData<Integer> nextLiveDataDB;
        RevenueDataScope audienceRevenueDataScope = getAudienceRevenueDataScope(livePlayScope);
        if (audienceRevenueDataScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC20896516jA interfaceC20896516jA = (InterfaceC20896516jA) ScopeManager.LJFF(audienceRevenueDataScope, InterfaceC20896516jA.class);
            if (interfaceC20896516jA != null && (nextLiveDataDB = interfaceC20896516jA.DB()) != null) {
                nextLiveDataDB.setValue(Integer.valueOf(i));
            }
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updatePkLeftMargin(LivePlayScope livePlayScope, int i) {
        NextLiveData<Integer> nextLiveDataOm0;
        RevenueDataScope audienceRevenueDataScope = getAudienceRevenueDataScope(livePlayScope);
        if (audienceRevenueDataScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC20896516jA interfaceC20896516jA = (InterfaceC20896516jA) ScopeManager.LJFF(audienceRevenueDataScope, InterfaceC20896516jA.class);
            ScopeManager.LIZ.getClass();
            InterfaceC20888916hw interfaceC20888916hw = (InterfaceC20888916hw) ScopeManager.LJFF(audienceRevenueDataScope, InterfaceC20888916hw.class);
            if (interfaceC20896516jA != null && (nextLiveDataOm0 = interfaceC20896516jA.om0()) != null) {
                nextLiveDataOm0.setValue(Integer.valueOf(i));
            }
            if (interfaceC20888916hw != null) {
                interfaceC20888916hw.r60(i);
            }
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updatePkMovedMarginTop(LivePlayScope livePlayScope, int i) {
        NextLiveData<Integer> nextLiveDataQN;
        RevenueDataScope audienceRevenueDataScope = getAudienceRevenueDataScope(livePlayScope);
        if (audienceRevenueDataScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC20896516jA interfaceC20896516jA = (InterfaceC20896516jA) ScopeManager.LJFF(audienceRevenueDataScope, InterfaceC20896516jA.class);
            if (interfaceC20896516jA != null && (nextLiveDataQN = interfaceC20896516jA.QN()) != null) {
                nextLiveDataQN.setValue(Integer.valueOf(i));
            }
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updatePushStreamInfo(double d, double d2, double d3) {
        InterfaceC20869316em.d2.getClass();
        InterfaceC20869316em interfaceC20869316emLIZ = C20869216el.LIZ();
        if (interfaceC20869316emLIZ != null) {
            interfaceC20869316emLIZ.updatePushStreamInfo(d, d2, d3);
        }
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateVideoHeight(LivePlayScope livePlayScope, int i, int i2) {
        NextLiveData<C20896716jC> videoHeight;
        RevenueDataScope audienceRevenueDataScope = getAudienceRevenueDataScope(livePlayScope);
        if (audienceRevenueDataScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC20896516jA interfaceC20896516jA = (InterfaceC20896516jA) ScopeManager.LJFF(audienceRevenueDataScope, InterfaceC20896516jA.class);
            if (interfaceC20896516jA != null && (videoHeight = interfaceC20896516jA.getVideoHeight()) != null) {
                videoHeight.setValue(new C20896716jC());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.16e9] */
    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC20897416jJ
    public AnonymousClass0610 createRevMultiControlWidget(final InterfaceC20865516eA callback, ViewGroup viewGroup, Boolean bool, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ?? r0 = new InterfaceC20862416df() { // from class: X.16e9
            @Override // X.InterfaceC20862416df
            public final InterfaceC20938716py getLiveVideoClientFactory() {
                C20993716yq liveVideoClientFactory = callback.getLiveVideoClientFactory();
                Object obj = null;
                if (liveVideoClientFactory == null) {
                    return null;
                }
                Object obj2 = liveVideoClientFactory.LIZ;
                if (obj2 instanceof InterfaceC406280Fpf) {
                    if (obj2 instanceof InterfaceC20938716py) {
                        obj = obj2;
                    }
                    return (InterfaceC20938716py) obj;
                }
                Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20938716py.class), liveVideoClientFactory.LIZIZ);
                if (objLJ instanceof InterfaceC20938716py) {
                    obj = objLJ;
                }
                return (InterfaceC20938716py) obj;
            }

            @Override // X.InterfaceC20862416df
            public final void LIZ(LiveWidget liveWidget) {
                callback.LIZ(liveWidget);
            }

            @Override // X.InterfaceC20862416df
            public final void LIZIZ(LiveWidget liveWidget) {
                callback.LIZIZ(liveWidget);
            }
        };
        if (bool != null) {
            bool.booleanValue();
        }
        final LinkRevControlWidget linkRevControlWidget = new LinkRevControlWidget(r0, viewGroup, z);
        return new AnonymousClass0610() { // from class: X.16e4
            @Override // X.AnonymousClass0610
            public final LinkRevControlWidget getWidget() {
                return linkRevControlWidget;
            }

            @Override // X.AnonymousClass0610
            public final void onSei(String sei) throws JSONException {
                Intrinsics.checkNotNullParameter(sei, "sei");
                linkRevControlWidget.onSei(sei);
            }

            @Override // X.AnonymousClass0610
            public final void LLLF(C20993716yq liveCoreVariable) {
                AnchorRtcConnectManager anchorRtcConnectManager;
                InterfaceC20938716py interfaceC20938716py;
                Intrinsics.checkNotNullParameter(liveCoreVariable, "liveCoreVariable");
                LinkRevControlWidget linkRevControlWidget2 = linkRevControlWidget;
                linkRevControlWidget2.getClass();
                C20925116nm c20925116nm = linkRevControlWidget2.h;
                if (c20925116nm != null && (anchorRtcConnectManager = c20925116nm.j) != null && anchorRtcConnectManager.LIZ == null) {
                    Object obj = liveCoreVariable.LIZ;
                    Object obj2 = null;
                    if (obj instanceof InterfaceC406280Fpf) {
                        if (!(obj instanceof InterfaceC20938716py)) {
                            obj = null;
                        }
                        interfaceC20938716py = (InterfaceC20938716py) obj;
                    } else {
                        Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20938716py.class), liveCoreVariable.LIZIZ);
                        if (objLJ instanceof InterfaceC20938716py) {
                            obj2 = objLJ;
                        }
                        interfaceC20938716py = (InterfaceC20938716py) obj2;
                    }
                    anchorRtcConnectManager.LIZ = interfaceC20938716py;
                }
            }

            @Override // X.AnonymousClass0610
            public final void notifySeiForMonitor(String str) {
                C20994716z0 c20994716z0;
                C20994716z0 c20994716z02;
                C20995016z3 c20995016z3;
                C20974816vn c20974816vn;
                NextLiveData<String> nextLiveDataTa0;
                LinkRevControlWidget linkRevControlWidget2 = linkRevControlWidget;
                C20994716z0 c20994716z03 = linkRevControlWidget2.l;
                if (c20994716z03 != null && (c20995016z3 = c20994716z03.h) != null && (c20974816vn = c20995016z3.LJIILJJIL) != null && (nextLiveDataTa0 = c20974816vn.Ta0()) != null) {
                    nextLiveDataTa0.setValue(str);
                }
                if (C270180Abd.LIZ(linkRevControlWidget2.o, 4) && C20951916s6.LIZ.LIZJ() && (c20994716z02 = linkRevControlWidget2.l) != null) {
                    c20994716z02.Ig();
                }
                if (C270180Abd.LIZ(linkRevControlWidget2.o, 64) && C20951916s6.LIZ.LIZJ() && (c20994716z0 = linkRevControlWidget2.l) != null) {
                    c20994716z0.Ig();
                }
            }

            @Override // X.AnonymousClass0610
            public final void LLL(IRoom room) {
                C0AWA c0awaLIZ;
                C0AWA c0awaLIZ2;
                C20870616ez c20870616ezLIZIZ;
                C20870616ez c20870616ezLIZIZ2;
                InterfaceC20896516jA interfaceC20896516jA;
                NextLiveData<IRoom> nextLiveDataE21;
                Intrinsics.checkNotNullParameter(room, "room");
                LinkRevControlWidget linkRevControlWidget2 = linkRevControlWidget;
                linkRevControlWidget2.getClass();
                linkRevControlWidget2.F = room;
                C20862916dk c20862916dk = linkRevControlWidget2.p;
                if (c20862916dk != null && !c20862916dk.d && (interfaceC20896516jA = c20862916dk.f) != null && (nextLiveDataE21 = interfaceC20896516jA.E21()) != null) {
                    nextLiveDataE21.setValue(room);
                }
                if (!linkRevControlWidget2.I && linkRevControlWidget2.c) {
                    C20888216hp c20888216hp = C20888216hp.LIZ;
                    c20888216hp.getClass();
                    int iIntValue = ((Number) C20888216hp.LIZJ.getValue(c20888216hp, C20888216hp.LIZIZ[0])).intValue();
                    if (iIntValue != 1 && iIntValue != 2) {
                        return;
                    }
                    LinkCheckLoadUtils linkCheckLoadUtils = linkRevControlWidget2.r;
                    if (linkCheckLoadUtils != null) {
                        linkCheckLoadUtils.b = room;
                    }
                    IRoom iRoom = linkRevControlWidget2.F;
                    if (iRoom == null || (!C270180Abd.LIZ(linkRevControlWidget2.o, 4) ? !C270180Abd.LIZ(linkRevControlWidget2.o, 64) || (c0awaLIZ = C0AW9.LIZ(iRoom)) == null || (c0awaLIZ2 = C0AW9.LIZ(room)) == null || c0awaLIZ.LIZ != c0awaLIZ2.LIZ : (c20870616ezLIZIZ = C0AW9.LIZIZ(iRoom)) == null || (c20870616ezLIZIZ2 = C0AW9.LIZIZ(room)) == null || c20870616ezLIZIZ.LIZIZ != c20870616ezLIZIZ2.LIZIZ || !Intrinsics.areEqual(c20870616ezLIZIZ.LIZ, c20870616ezLIZIZ2.LIZ))) {
                        if (C270180Abd.LIZ(linkRevControlWidget2.o, 4)) {
                            linkRevControlWidget2.o4(4, true, false);
                        } else if (C270180Abd.LIZ(linkRevControlWidget2.o, 64)) {
                            linkRevControlWidget2.o4(64, true, false);
                        }
                    }
                    C20869816er c20869816er = linkRevControlWidget2.g;
                    if (c20869816er != null) {
                        c20869816er.c = room;
                        PkAudienceLoadDataContext pkAudienceLoadDataContext = c20869816er.b;
                        if (pkAudienceLoadDataContext != null) {
                            pkAudienceLoadDataContext.d = room;
                            pkAudienceLoadDataContext.bl1(true);
                        }
                    }
                    C20871716fA c20871716fA = linkRevControlWidget2.i;
                    if (c20871716fA == null) {
                        return;
                    }
                    c20871716fA.a = room;
                    MultiLinkAudienceControlPresenter multiLinkAudienceControlPresenter = c20871716fA.b;
                    if (multiLinkAudienceControlPresenter == null) {
                        return;
                    }
                    multiLinkAudienceControlPresenter.b = room;
                    multiLinkAudienceControlPresenter.LIZJ(true);
                }
            }

            @Override // X.AnonymousClass0610
            public void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
                linkRevControlWidget.onRoomRootViewTouchEvent(view, motionEvent);
            }
        };
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC20897416jJ
    public C17M1 getInteractFeedView(Context context, C17CX seiAppData, int i, InterfaceC21036817Dv interfaceC21036817Dv) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
        int version = seiAppData.getVersion();
        if (version == 6) {
            AnonymousClass1703 anonymousClass1703 = AnonymousClass1703.LIZ;
            anonymousClass1703.getClass();
            if (!((Boolean) AnonymousClass1703.LJIIIZ.getValue(anonymousClass1703, AnonymousClass1703.LIZIZ[7])).booleanValue() && !((InterfaceC20897316jI) C658270Pl8.LIZ(InterfaceC20897316jI.class)).KP(i)) {
                InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
                ClientABTestKey<Boolean> LIVE_FEED_REV_MULTI_VIEW_ENABLE = InterfaceC1456830nuA.LIZ;
                Intrinsics.checkNotNullExpressionValue(LIVE_FEED_REV_MULTI_VIEW_ENABLE, "LIVE_FEED_REV_MULTI_VIEW_ENABLE");
                if (!((Boolean) interfaceC20992016yZ.getClientABValue(LIVE_FEED_REV_MULTI_VIEW_ENABLE)).booleanValue()) {
                    return new C21028717As(context, i);
                }
            }
            return new C21028417Ap(context, i, interfaceC21036817Dv);
        }
        if (version == 2 && AnonymousClass1703.LIZ.LIZIZ()) {
            return new RevPkFullFeedView(context, i, interfaceC21036817Dv);
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.api.ILinkService, X.InterfaceC21047317Hw
    public void updateFeedParams(LivePlayScope livePlayScope, int i, int i2, int i3, long j) {
        RevenueDataScope audienceRevenueDataScope = getAudienceRevenueDataScope(livePlayScope);
        if (audienceRevenueDataScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC20896516jA interfaceC20896516jA = (InterfaceC20896516jA) ScopeManager.LJFF(audienceRevenueDataScope, InterfaceC20896516jA.class);
            if (interfaceC20896516jA != null) {
                NextLiveData<Integer> nextLiveDataOp0 = interfaceC20896516jA.op0();
                if (nextLiveDataOp0 != null) {
                    nextLiveDataOp0.setValue(Integer.valueOf(i));
                }
                NextLiveData<Integer> nextLiveDataCn0 = interfaceC20896516jA.cn0();
                if (nextLiveDataCn0 != null) {
                    nextLiveDataCn0.setValue(Integer.valueOf(i2));
                }
                NextLiveData<Integer> nextLiveDataG91 = interfaceC20896516jA.G91();
                if (nextLiveDataG91 != null) {
                    nextLiveDataG91.setValue(Integer.valueOf(i3));
                }
                NextLiveData<Long> nextLiveDataSd1 = interfaceC20896516jA.sd1();
                if (nextLiveDataSd1 != null) {
                    nextLiveDataSd1.setValue(Long.valueOf(j));
                }
            }
        }
    }
}
