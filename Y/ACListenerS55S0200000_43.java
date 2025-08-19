package Y;

import X.AnonymousClass1765;
import X.AnonymousClass1768;
import X.AnonymousClass1794;
import X.AnonymousClass1796;
import X.C04YG;
import X.C07E4;
import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1478810oTc;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1639270seQ;
import X.C1641610siC;
import X.C170U;
import X.C175G;
import X.C179B;
import X.C179F;
import X.C179S;
import X.C179T;
import X.C17A0;
import X.C17AI;
import X.C17J1;
import X.C17KB;
import X.C17N1;
import X.C20868816eh;
import X.C20893516ig;
import X.C20900016jj;
import X.C20901916k2;
import X.C20903816kL;
import X.C20922616nN;
import X.C20936016pX;
import X.C20962016tj;
import X.C210017170i;
import X.C210116174d;
import X.C210169176e;
import X.C210206177p;
import X.C210208177r;
import X.C210220178d;
import X.C210223178g;
import X.C210224178h;
import X.C21044317Gs;
import X.C21047817Ib;
import X.C21102917bM;
import X.C21103017bN;
import X.C21177617nP;
import X.C2359291HGy;
import X.C267270ASs;
import X.C270180Abd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1636440sZr;
import X.InterfaceC20867216eR;
import X.InterfaceC20867616eV;
import X.InterfaceC20887716hk;
import X.InterfaceC20888916hw;
import X.InterfaceC20907116ks;
import X.InterfaceC20961816th;
import X.InterfaceC210069172i;
import X.InterfaceC210254179l;
import X.InterfaceC21044417Gt;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.incentive.exchange.ui.IncomeExchangePopupDialog;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.ui.TeamPkMatchView;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog;
import com.bytedance.android.live.revlink.impl.pk.ui.PKRankRandomMatchView;
import com.bytedance.android.live.revlink.impl.pk.ui.PKRankUnlockView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkerInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.RivalsSearchAnchorInfo;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.ILinkRecord;
import com.bytedance.android.livesdk.link.model.IPKIconBubble;
import com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.popup.LiveBasePopup;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.service.datacenter.UserProfileClickPos;
import com.bytedance.android.livesdk.revenue.service.datacenter.UserProfileReportType;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public class ACListenerS55S0200000_43 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onClick$25(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        IncomeExchangePopupDialog.bindData$lambda$1((C21177617nP) aCListenerS55S0200000_43.l0, (IncomeExchangePopupDialog) aCListenerS55S0200000_43.l1, view);
    }

    public static final void onClick$5(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        PkUserBanSettingDialog.onViewCreated$lambda$0((PkUserBanSettingDialog) aCListenerS55S0200000_43.l0, (IBattleRecord) aCListenerS55S0200000_43.l1, view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
        }
    }

    public static final void onClick$1(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS55S0200000_43, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0200000_43.class.getName());
            LIZ$0(aCListenerS55S0200000_43, view);
        }
    }

    public static final void onClick$24(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        C20922616nN c20922616nN = (C20922616nN) aCListenerS55S0200000_43.l0;
        C170U c170u = (C170U) aCListenerS55S0200000_43.l1;
        Function1<? super C210017170i, Unit> function1 = c20922616nN.LIZ;
        if (function1 != null) {
            function1.invoke(new C210017170i(new AObjectS521S0100000_43(c170u, 207)));
        }
    }

    public static final void onClick$26(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        C17A0 c17a0 = (C17A0) aCListenerS55S0200000_43.l0;
        LiveBasePopup liveBasePopup = (LiveBasePopup) aCListenerS55S0200000_43.l1;
        c17a0.getClass();
        if (liveBasePopup != null) {
            liveBasePopup.LIZLLL();
        }
    }

    public static final void onClick$10(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        InterfaceC210254179l interfaceC210254179l;
        C179S c179s = (C179S) aCListenerS55S0200000_43.l0;
        AnonymousClass1796 anonymousClass1796 = (AnonymousClass1796) aCListenerS55S0200000_43.l1;
        AnonymousClass1796 anonymousClass17962 = c179s.a;
        if (anonymousClass17962 != null && (interfaceC210254179l = anonymousClass17962.LIZJ) != null) {
            int i = anonymousClass17962.LIZIZ;
            String str = anonymousClass1796.LIZ;
            if (str == null) {
                str = "";
            }
            interfaceC210254179l.LJIILL(i, str);
        }
        TextView textView = c179s.b;
        if (textView != null) {
            textView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086ffd));
        }
        TextView textView2 = c179s.b;
        if (textView2 != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0603d9));
        }
    }

    public static final void onClick$11(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        String idString;
        C210224178h c210224178h = (C210224178h) aCListenerS55S0200000_43.l0;
        IBaseUser user = ((ILinkRecord) aCListenerS55S0200000_43.l1).getUser();
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        c210224178h.getClass();
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.Vg0(idString, UserProfileClickPos.POSITION_PK_HISTORY_RECORD, "pk", UserProfileReportType.DATA_TYPE_CARD_PK_ANCHOR, 1);
        }
    }

    public static final void onClick$12(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        InterfaceC210254179l interfaceC210254179l;
        C179T c179t = (C179T) aCListenerS55S0200000_43.l0;
        AnonymousClass1794 anonymousClass1794 = (AnonymousClass1794) aCListenerS55S0200000_43.l1;
        AnonymousClass1794 anonymousClass17942 = c179t.a;
        if (anonymousClass17942 != null && (interfaceC210254179l = anonymousClass17942.LIZJ) != null) {
            int i = anonymousClass17942.LIZIZ;
            String str = anonymousClass1794.LIZ;
            if (str == null) {
                str = "";
            }
            interfaceC210254179l.LJIILL(i, str);
        }
        TextView textView = c179t.b;
        if (textView != null) {
            textView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086ffd));
        }
        TextView textView2 = c179t.b;
        if (textView2 != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0603d9));
        }
    }

    public static final void onClick$14(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        String userId;
        IBaseUserInfo userInfo;
        C210223178g c210223178g = (C210223178g) aCListenerS55S0200000_43.l0;
        IBattleUserInfo battleUserInfo = ((IBattleRecord) aCListenerS55S0200000_43.l1).getBattleUserInfo();
        if (battleUserInfo != null && (userInfo = battleUserInfo.getUserInfo()) != null) {
            userId = userInfo.getUserId();
        } else {
            userId = null;
        }
        c210223178g.getClass();
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.Vg0(userId, UserProfileClickPos.POSITION_PK_HISTORY_RECORD, "pk", UserProfileReportType.DATA_TYPE_CARD_PK_ANCHOR, 1);
        }
    }

    public static final void onClick$16(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        String userId;
        IBaseUserInfo userInfo;
        C210220178d c210220178d = (C210220178d) aCListenerS55S0200000_43.l0;
        IBattleUserInfo battleUserInfo = ((IBattleRecord) aCListenerS55S0200000_43.l1).getBattleUserInfo();
        if (battleUserInfo != null && (userInfo = battleUserInfo.getUserInfo()) != null) {
            userId = userInfo.getUserId();
        } else {
            userId = null;
        }
        c210220178d.getClass();
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.Vg0(userId, UserProfileClickPos.POSITION_PK_HISTORY_RECORD, "pk", UserProfileReportType.DATA_TYPE_CARD_PK_ANCHOR, 1);
        }
    }

    public static final void onClick$20(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        C210206177p c210206177p = (C210206177p) aCListenerS55S0200000_43.l0;
        Runnable runnable = (Runnable) aCListenerS55S0200000_43.l1;
        if (System.currentTimeMillis() - c210206177p.LJJIJIIJI > 500) {
            c210206177p.LJJIJIIJI = System.currentTimeMillis();
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public static final void onClick$21(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        C210208177r c210208177r = (C210208177r) aCListenerS55S0200000_43.l0;
        Runnable runnable = (Runnable) aCListenerS55S0200000_43.l1;
        if (System.currentTimeMillis() - c210208177r.LJJIIZ > 500) {
            c210208177r.LJJIIZ = System.currentTimeMillis();
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public static final void onClick$27(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        C17A0 c17a0 = (C17A0) aCListenerS55S0200000_43.l0;
        IPKIconBubble iPKIconBubble = (IPKIconBubble) aCListenerS55S0200000_43.l1;
        InterfaceC1636440sZr interfaceC1636440sZr = (InterfaceC1636440sZr) C1486680ogJ.LIZ(InterfaceC1636440sZr.class);
        Context context = c17a0.f;
        Intrinsics.checkNotNull(context);
        Uri uri = Uri.parse(iPKIconBubble.getSchema());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        interfaceC1636440sZr.vp(context, uri);
    }

    public static final void onClick$3(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) throws Resources.NotFoundException {
        TabLayout.Tab tabAt;
        ViewGroup viewGroup = (ViewGroup) aCListenerS55S0200000_43.l0;
        C210169176e c210169176e = (C210169176e) aCListenerS55S0200000_43.l1;
        TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
        if (tabLayout != null && (tabAt = tabLayout.getTabAt(0)) != null) {
            tabAt.select();
        }
        c210169176e.EV(0);
    }

    public static final void onClick$4(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) throws Resources.NotFoundException {
        TabLayout.Tab tabAt;
        ViewGroup viewGroup = (ViewGroup) aCListenerS55S0200000_43.l0;
        C210169176e c210169176e = (C210169176e) aCListenerS55S0200000_43.l1;
        TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0tf_res_0x7f0aae86);
        if (tabLayout != null && (tabAt = tabLayout.getTabAt(1)) != null) {
            tabAt.select();
        }
        c210169176e.EV(1);
    }

    public static final void onClick$8(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        C179B c179b = (C179B) aCListenerS55S0200000_43.l0;
        C179F c179f = (C179F) aCListenerS55S0200000_43.l1;
        AnonymousClass1765 anonymousClass1765 = c179b.b;
        String queryWord = c179f.e;
        anonymousClass1765.getClass();
        Intrinsics.checkNotNullParameter(queryWord, "queryWord");
        anonymousClass1765.LJIIJ.remove(queryWord);
        Map<String, List<String>> mapLJFF = anonymousClass1765.LJFF();
        mapLJFF.put(String.valueOf(anonymousClass1765.LJJII), anonymousClass1765.LJIIJ);
        AnonymousClass1768.LJJIJIIJIL(mapLJFF);
        anonymousClass1765.LJ.postValue(anonymousClass1765.LJIIJ);
    }

    public static final void onClick$13(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        C210223178g c210223178g = (C210223178g) aCListenerS55S0200000_43.l0;
        IBattleRecord iBattleRecord = (IBattleRecord) aCListenerS55S0200000_43.l1;
        InterfaceC20867616eV interfaceC20867616eV = c210223178g.c;
        if (interfaceC20867616eV != null) {
            interfaceC20867616eV.OB(iBattleRecord);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_start_feedback_icon_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onClick$15(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        C210220178d c210220178d = (C210220178d) aCListenerS55S0200000_43.l0;
        IBattleRecord iBattleRecord = (IBattleRecord) aCListenerS55S0200000_43.l1;
        InterfaceC20867616eV interfaceC20867616eV = c210220178d.d;
        if (interfaceC20867616eV != null) {
            interfaceC20867616eV.OB(iBattleRecord);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_start_feedback_icon_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$17(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        C21102917bM c21102917bM = (C21102917bM) aCListenerS55S0200000_43.l0;
        C21103017bN c21103017bN = (C21103017bN) aCListenerS55S0200000_43.l1;
        Preference preference = C17N1.LIZIZ;
        KProperty<?>[] kPropertyArr = C17N1.LIZ;
        HashMap map = (HashMap) preference.getValue(null, kPropertyArr[0]);
        map.put("sp_panel_last_open_date_long_key", Long.valueOf(new Date().getTime()));
        map.put("sp_notice_show_times_int_key", Long.valueOf(c21103017bN.LIZ()));
        preference.setValue(null, kPropertyArr[0], map);
        c21102917bM.a.l.onNext(Unit.INSTANCE);
    }

    public static final void onClick$19(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        int iLIZJ;
        InterfaceC210069172i interfaceC210069172iLJJIZ;
        InterfaceC20961816th interfaceC20961816thB9;
        InterfaceC20961816th interfaceC20961816thB92;
        TeamPkMatchView teamPkMatchView = (TeamPkMatchView) aCListenerS55S0200000_43.l0;
        C210116174d c210116174d = (C210116174d) aCListenerS55S0200000_43.l1;
        int i = TeamPkMatchView.l;
        IBaseUser iBaseUser = c210116174d.LJII;
        teamPkMatchView.getClass();
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        long jLIZJ = 0;
        if (C270180Abd.LIZ(iLIZJ, 64)) {
            InterfaceC20907116ks interfaceC20907116ks = teamPkMatchView.a;
            if (interfaceC20907116ks != null && (interfaceC20961816thB92 = interfaceC20907116ks.B9()) != null) {
                C20893516ig c20893516igLJIJJLI = C20901916k2.LJIJJLI();
                if (c20893516igLJIJJLI != null) {
                    jLIZJ = c20893516igLJIJJLI.LIZ();
                }
                interfaceC20961816thB92.LJFF(new C20962016tj(7, C1639270seQ.LIZ(iBaseUser), jLIZJ, iBaseUser.getSecUid(), iBaseUser.getLiveRoomId(), 0, "ceiling_view_canel_individual"), null);
                return;
            }
            return;
        }
        if (!C270180Abd.LIZ(iLIZJ, 4) || (interfaceC210069172iLJJIZ = C20901916k2.LJJIZ()) == null || (interfaceC20961816thB9 = interfaceC210069172iLJJIZ.B9()) == null) {
            return;
        }
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            jLIZJ = c20903816kLLJIIIZ.LIZJ();
        }
        interfaceC20961816thB9.LJFF(new C20962016tj(1, C1639270seQ.LIZ(iBaseUser), jLIZJ, iBaseUser.getSecUid(), iBaseUser.getLiveRoomId(), 0, "ceiling_view_canel_individual"), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$2(Y.ACListenerS55S0200000_43 r5, android.view.View r6) {
        /*
            java.lang.Object r1 = r5.l0
            android.view.View r1 = (android.view.View) r1
            java.lang.Object r5 = r5.l1
            com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment r5 = (com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment) r5
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r0 = 2131406470(0x7f0aae86, float:1.8433964E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.google.android.material.tabs.TabLayout r0 = (com.google.android.material.tabs.TabLayout) r0
            r4 = 1
            if (r0 == 0) goto L9e
            int r1 = r0.getSelectedTabPosition()
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C17AO.LIZ
            if (r1 != 0) goto L9e
            java.lang.String r1 = "connection"
        L23:
            java.lang.String r0 = "panel_type"
            r2.put(r0, r1)
            java.lang.String r1 = "pk_description"
            java.lang.String r0 = "routine"
            r2.put(r1, r0)
            java.lang.String r1 = "pk_activity_type"
            java.lang.String r0 = ""
            r2.put(r1, r0)
            X.16kG r0 = X.C20901916k2.LJJJJIZL()
            if (r0 == 0) goto L99
            java.util.Map r0 = r0.LJI()
        L40:
            r2.putAll(r0)
            X.0fsz r6 = new X.0fsz
            r6.<init>()
            X.0ft9 r1 = new X.0ft9
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.LIZ
            r1.<init>(r0)
            r1.LIZIZ(r2)
            X.16pX r2 = new X.16pX
            r2.<init>()
            com.bytedance.android.livesdk.revenue.log.LogCommon r0 = com.bytedance.android.livesdk.revenue.log.LogCommon.ROOM
            r2.LIZIZ(r0)
            java.util.List<java.lang.Object> r1 = r6.LIZIZ
            java.util.List<java.lang.Object> r0 = r2.LIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.addAll(r0)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto La1
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r6.LIZ
            java.util.List<java.lang.Object> r1 = r6.LIZIZ
            java.lang.String r0 = "livesdk_pk_set_click"
            r3.LLIZLLLIL(r0, r1, r2)
            X.174x r3 = r5.c
            boolean r2 = r5.z
            X.176D r1 = new X.176D
            r1.<init>()
            X.1769 r0 = new X.1769
            r0.<init>(r1)
            r1.e = r0
            r1.c = r3
            r1.P = r2
            r1.R = r4
            r3.goToFragment(r1)
            return
        L99:
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            goto L40
        L9e:
            java.lang.String r1 = "routine_pk"
            goto L23
        La1:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS55S0200000_43.onClick$2(Y.ACListenerS55S0200000_43, android.view.View):void");
    }

    public static final void onClick$22(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        String rankSchema;
        IRivalRankSeasonInfo iRivalRankSeasonInfo = (IRivalRankSeasonInfo) aCListenerS55S0200000_43.l0;
        PKRankRandomMatchView pKRankRandomMatchView = (PKRankRandomMatchView) aCListenerS55S0200000_43.l1;
        if (iRivalRankSeasonInfo != null && (rankSchema = iRivalRankSeasonInfo.getRankSchema()) != null && rankSchema.length() != 0) {
            C1641610siC c1641610siC = new C1641610siC(rankSchema);
            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
            Context context = pKRankRandomMatchView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            pKRankRandomMatchView.a = c17ai.W7(context, c1641610siC.LIZJ(), pKRankRandomMatchView.f6117m);
            HashMap map = new HashMap();
            map.put("btn_type", "level");
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_season_rank_detail_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public static final void onClick$23(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        String ruleSchema;
        IRivalRankSeasonInfo iRivalRankSeasonInfo = (IRivalRankSeasonInfo) aCListenerS55S0200000_43.l0;
        PKRankUnlockView pKRankUnlockView = (PKRankUnlockView) aCListenerS55S0200000_43.l1;
        if (iRivalRankSeasonInfo != null && (ruleSchema = iRivalRankSeasonInfo.getRuleSchema()) != null && ruleSchema.length() != 0) {
            C1641610siC c1641610siC = new C1641610siC(ruleSchema);
            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
            Context context = pKRankUnlockView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            pKRankUnlockView.i = c17ai.W7(context, c1641610siC.LIZJ(), pKRankUnlockView.l);
            HashMap map = new HashMap();
            map.put("btn_type", "level");
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_season_rank_detail_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public static final void onClick$28(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        int iLIZJ;
        InterfaceC210069172i interfaceC210069172iLJJIZ;
        InterfaceC20961816th interfaceC20961816thB9;
        InterfaceC20961816th interfaceC20961816thB92;
        IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) aCListenerS55S0200000_43.l0;
        C175G c175g = (C175G) aCListenerS55S0200000_43.l1;
        IBaseUser user = iAnchorLinkUser.getUser();
        Intrinsics.checkNotNull(user);
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        long jLIZJ = 0;
        if (C270180Abd.LIZ(iLIZJ, 64)) {
            InterfaceC20907116ks interfaceC20907116ks = c175g.h;
            if (interfaceC20907116ks != null && (interfaceC20961816thB92 = interfaceC20907116ks.B9()) != null) {
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    jLIZJ = c20903816kLLJIIIZ.LIZJ();
                }
                interfaceC20961816thB92.LJFF(new C20962016tj(jLIZJ, user.getLiveRoomId(), 7, C1639270seQ.LIZ(user), user.getSecUid(), "ceiling_view_canel_individual", "", 0), null);
                return;
            }
            return;
        }
        if (!C270180Abd.LIZ(iLIZJ, 4) || (interfaceC210069172iLJJIZ = C20901916k2.LJJIZ()) == null || (interfaceC20961816thB9 = interfaceC210069172iLJJIZ.B9()) == null) {
            return;
        }
        C20903816kL c20903816kLLJIIIZ2 = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ2 != null) {
            jLIZJ = c20903816kLLJIIIZ2.LIZJ();
        }
        interfaceC20961816thB9.LJFF(new C20962016tj(jLIZJ, user.getLiveRoomId(), 1, C1639270seQ.LIZ(user), user.getSecUid(), "ceiling_view_canel_individual", "", 0), null);
    }

    public static final void onClick$6(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        String str;
        String str2;
        String strLIZ;
        C179B c179b = (C179B) aCListenerS55S0200000_43.l0;
        C179F c179f = (C179F) aCListenerS55S0200000_43.l1;
        boolean z = false;
        c179b.b.LJIIIZ(0, 20, c179f.e, "", c179b.h, true);
        c179b.c.J(c179f.e);
        HashMap map = new HashMap();
        map.put("pksearch_type", "2");
        if (c179b.h.length() > 0) {
            str = "activity";
        } else {
            str = "routine";
        }
        map.put("pk_description", str);
        if (c179b.h.length() > 0) {
            z = true;
        }
        String strLJIIZILJ = "";
        if (!z) {
            str2 = "";
        } else {
            str2 = c179b.h;
        }
        map.put("pk_activity_type", str2);
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ = "";
        }
        map.put("anchor_connect_status", strLIZ);
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 != null) {
            strLJIIZILJ = c20900016jjLJJJJZI2.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        map.put("source", c179b.d.LIZIZ);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pksearch_launch", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onClick$7(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        String str;
        String str2;
        String strLIZ;
        C179B c179b = (C179B) aCListenerS55S0200000_43.l0;
        C179F c179f = (C179F) aCListenerS55S0200000_43.l1;
        boolean z = false;
        c179b.b.LJIIIZ(0, 20, c179f.e, "", c179b.h, true);
        c179b.c.J(c179f.e);
        HashMap map = new HashMap();
        map.put("pksearch_type", "2");
        if (c179b.h.length() > 0) {
            str = "activity";
        } else {
            str = "routine";
        }
        map.put("pk_description", str);
        if (c179b.h.length() > 0) {
            z = true;
        }
        String strLJIIZILJ = "";
        if (!z) {
            str2 = "";
        } else {
            str2 = c179b.h;
        }
        map.put("pk_activity_type", str2);
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ = "";
        }
        map.put("anchor_connect_status", strLIZ);
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 != null) {
            strLJIIZILJ = c20900016jjLJJJJZI2.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        map.put("source", c179b.d.LIZIZ);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pksearch_launch", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void onClick$9(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        String str;
        String str2;
        String strLIZ;
        C179B c179b = (C179B) aCListenerS55S0200000_43.l0;
        C179F c179f = (C179F) aCListenerS55S0200000_43.l1;
        boolean z = false;
        c179b.b.LJIIIZ(0, 20, c179f.e, "", c179b.h, true);
        c179b.c.J(c179f.e);
        HashMap map = new HashMap();
        map.put("pksearch_type", ProfileManager.VERSION);
        if (c179b.h.length() > 0) {
            str = "activity";
        } else {
            str = "routine";
        }
        map.put("pk_description", str);
        if (c179b.h.length() > 0) {
            z = true;
        }
        String strLJIIZILJ = "";
        if (!z) {
            str2 = "";
        } else {
            str2 = c179b.h;
        }
        map.put("pk_activity_type", str2);
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ = "";
        }
        map.put("anchor_connect_status", strLIZ);
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 != null) {
            strLJIIZILJ = c20900016jjLJJJJZI2.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        map.put("source", c179b.d.LIZIZ);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pksearch_launch", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZ$0(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        String idStr;
        RoomContext roomContextLIZLLL;
        String idStr2;
        InterfaceC1162204Zt<Integer> cleanMode;
        User user;
        AnchorLinkUser anchorLinkUser = ((MediaMultiAnchorWindowV2) aCListenerS55S0200000_43.l0).getAnchorLinkUser();
        String simpleName = null;
        if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
            idStr = user.getIdStr();
        } else {
            idStr = null;
        }
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        String str = "0";
        if ((companion.compareEqual(idStr, C267270ASs.LIZIZ()) && C21047817Ib.LJI() == 4) || (!companion.compareEqual(idStr, C267270ASs.LIZIZ()) && C21047817Ib.LJI() > 2)) {
            InterfaceC21044417Gt.X3.getClass();
            InterfaceC21044417Gt interfaceC21044417GtLIZ = C21044317Gs.LIZ();
            if (interfaceC21044417GtLIZ != null) {
                if (idStr == null) {
                    idStr = "0";
                }
                String interactId = ((MediaMultiAnchorWindowV2) aCListenerS55S0200000_43.l0).getInteractId();
                if (interactId == null) {
                    interactId = "";
                }
                interfaceC21044417GtLIZ.W9(((MediaMultiAnchorWindowV2) aCListenerS55S0200000_43.l0).r, idStr, interactId);
            }
        } else {
            MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = (MediaMultiAnchorWindowV2) aCListenerS55S0200000_43.l0;
            DataCenter dataCenter = (DataCenter) aCListenerS55S0200000_43.l1;
            AnchorLinkUser anchorLinkUser2 = mediaMultiAnchorWindowV2.b;
            if (anchorLinkUser2 != null && ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (cleanMode = roomContextLIZLLL.getCleanMode()) == null || cleanMode.getValue().intValue() != 2 || !CleanScreenABUtils.enableOptimize(Boolean.valueOf(mediaMultiAnchorWindowV2.f)))) {
                User user2 = anchorLinkUser2.getUser();
                if (user2 != null && (idStr2 = user2.getIdStr()) != null) {
                    str = idStr2;
                }
                UserProfileEvent userProfileEvent = new UserProfileEvent(str);
                userProfileEvent.setClickUserPosition("linked_anchor");
                userProfileEvent.interactLogLabel = "right_anchor";
                userProfileEvent.setReportSource("anchor_linkmic");
                userProfileEvent.setReportType("data_card_linked_anchor");
                dataCenter.lambda$put$1("cmd_show_user_profile", userProfileEvent);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0200000_43.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.MediaMultiAnchorWindowV2$10", "com_bytedance_android_livesdk_interactivity_medialink_ui_MediaMultiAnchorWindowV2$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$0(ACListenerS55S0200000_43 aCListenerS55S0200000_43, View view) {
        LinkerInfo linkerInfo;
        List<Long> list;
        C17KB c17kb = (C17KB) aCListenerS55S0200000_43.l0;
        RivalsSearchAnchorInfo rivalsSearchAnchorInfo = (RivalsSearchAnchorInfo) aCListenerS55S0200000_43.l1;
        c17kb.getClass();
        Room room = (Room) ModelXCastToKt.getFlexOriginInstance(rivalsSearchAnchorInfo.getRoom());
        if (room != null && c17kb.r != null && room.getLinkMicInfo() == null) {
            LinkerDetail linkerDetail = room.linkerDetail;
            if (linkerDetail != null && (list = linkerDetail.playModes) != null && list.contains(3L)) {
                return;
            }
            RivalExtraInfo rivalExtraInfo = rivalsSearchAnchorInfo.rivalExtraInfo;
            int i = rivalExtraInfo.anchorLayer;
            if (room.linkMap.containsKey(String.valueOf(14)) && (linkerInfo = rivalExtraInfo.linkerInfo) != null && linkerInfo.linkedUserInfos.size() < 2) {
                if (c17kb.i2(room.getOwner())) {
                    c17kb.l.gk(room, 1);
                    return;
                }
                if (room.linkMap.get(String.valueOf(14)).longValue() == C17J1.LIZ()) {
                    return;
                }
                if (!c17kb.h2().e.isEmpty()) {
                    C07E4 c07e4 = new C07E4(c17kb.q);
                    c07e4.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11912f);
                    c07e4.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11912d);
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118ee5);
                    c07e4.LIZLLL = new ACListenerS210S0000000_43(5);
                    c07e4.LJ = strLJJIII;
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee6);
                    c07e4.LJFF = new ACListenerS24S0301000_43(c17kb, room, rivalExtraInfo, i, 0);
                    c07e4.LJI = strLJJIII2;
                    c07e4.LIZ();
                } else if (!((CopyOnWriteArrayList) c17kb.h2().c).isEmpty() && c17kb.h2().f.isEmpty()) {
                    C07E4 c07e42 = new C07E4(c17kb.q);
                    c07e42.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11912f);
                    c07e42.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11912e);
                    String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee5);
                    c07e42.LIZLLL = new ACListenerS210S0000000_43(0);
                    c07e42.LJ = strLJJIII3;
                    String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee6);
                    c07e42.LJFF = new ACListenerS24S0301000_43(c17kb, room, rivalExtraInfo, i, 1);
                    c07e42.LJI = strLJJIII4;
                    c07e42.LIZ();
                } else if (c17kb.h2().f.isEmpty()) {
                    c17kb.l.UB(room, c17kb.f4427m, rivalExtraInfo, i);
                } else {
                    C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f11912c));
                }
                HashMap map = new HashMap();
                map.put("anchor_connect_status", String.valueOf(rivalExtraInfo.linkerInfo.linkedUserInfos.size()));
                C2359291HGy.LIZLLL().sendLog("livesdk_apply_icon_click", map, Room.class);
                return;
            }
            if (c17kb.j2(room.getOwner())) {
                c17kb.l.gk(room, 0);
                return;
            }
            if (!c17kb.h2().f.isEmpty()) {
                C07E4 c07e43 = new C07E4(c17kb.q);
                c07e43.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119132);
                c07e43.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f119131);
                String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee5);
                c07e43.LIZLLL = new ACListenerS210S0000000_43(1);
                c07e43.LJ = strLJJIII5;
                String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee6);
                c07e43.LJFF = new ACListenerS24S0301000_43(c17kb, room, rivalExtraInfo, i, 2);
                c07e43.LJI = strLJJIII6;
                c07e43.LIZ();
                return;
            }
            if (((CopyOnWriteArrayList) c17kb.h2().c).size() == 2) {
                C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f119136));
            } else if (c17kb.h2().LLILZIL().size() < 2) {
                c17kb.l.lN(room, c17kb.f4427m, rivalExtraInfo, i);
            } else {
                C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f119142));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x02a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$18(Y.ACListenerS55S0200000_43 r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS55S0200000_43.onClick$18(Y.ACListenerS55S0200000_43, android.view.View):void");
    }

    public ACListenerS55S0200000_43(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
