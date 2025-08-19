package Y;

import X.AbstractC1582200rAN;
import X.AbstractC1607590rpK;
import X.AnonymousClass1768;
import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486690ogK;
import X.C1486800ogV;
import X.C1578250r40;
import X.C1581730r9c;
import X.C1581830r9m;
import X.C1581850r9o;
import X.C1583660rCj;
import X.C1583750rCs;
import X.C1583830rD0;
import X.C1604150rjm;
import X.C1604560rkR;
import X.C1607600rpL;
import X.C1607610rpM;
import X.C1607620rpN;
import X.C1611370rvQ;
import X.C1628070sMM;
import X.C1634890sXM;
import X.C1644490smq;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1647940ssP;
import X.C1648240sst;
import X.C1648290ssy;
import X.C1648510stK;
import X.C1648520stL;
import X.C1648620stV;
import X.C20924216nd;
import X.C20936016pX;
import X.C658270Pl8;
import X.InterfaceC1581860r9p;
import X.InterfaceC1583770rCu;
import X.InterfaceC1628090sMO;
import X.InterfaceC1635730sYi;
import X.InterfaceC1642330sjM;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC824070WEg;
import X.ViewOnClickListenerC1648200ssp;
import X.ViewOnClickListenerC1648480stH;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTopTipView;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.gift.fastgift.PopupGiftDialogFragment;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.TrayPostEffect;
import com.bytedance.android.livesdk.gift.model.TrayPreEffect;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider;
import com.bytedance.android.livesdk.interactivity.comment.view.BarrageView;
import com.bytedance.android.livesdk.interactivity.common.business.quickcomment.QuickCommentView;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType;
import com.bytedance.android.livesdk.link.model.IBattleBanUserInfo;
import com.bytedance.android.livesdk.link.model.ITopTip;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes27.dex */
public class ACListenerS44S0200000_32 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
        }
    }

    public static final void onClick$13(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        C1583660rCj c1583660rCj = (C1583660rCj) aCListenerS44S0200000_32.l0;
        IActivityEmoji iActivityEmoji = (IActivityEmoji) aCListenerS44S0200000_32.l1;
        InterfaceC1583770rCu interfaceC1583770rCu = c1583660rCj.c;
        if (interfaceC1583770rCu != null) {
            interfaceC1583770rCu.LLIZLLLIL(iActivityEmoji);
        }
    }

    public static final void onClick$14(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        C1583830rD0 c1583830rD0 = (C1583830rD0) aCListenerS44S0200000_32.l0;
        BaseEmoji baseEmoji = (BaseEmoji) aCListenerS44S0200000_32.l1;
        InterfaceC1583770rCu interfaceC1583770rCu = c1583830rD0.b;
        if (interfaceC1583770rCu != null) {
            interfaceC1583770rCu.H0(baseEmoji);
        }
    }

    public static final void onClick$15(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        C1583750rCs c1583750rCs = (C1583750rCs) aCListenerS44S0200000_32.l0;
        FusionEmoji fusionEmoji = (FusionEmoji) aCListenerS44S0200000_32.l1;
        InterfaceC1583770rCu interfaceC1583770rCu = c1583750rCs.b;
        if (interfaceC1583770rCu != null) {
            interfaceC1583770rCu.LLJLILLLLZIIL(fusionEmoji);
        }
    }

    public static final void onClick$0(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS44S0200000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0200000_32.class.getName());
            LIZ$0(aCListenerS44S0200000_32, view);
        }
    }

    public static final void onClick$1(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS44S0200000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0200000_32.class.getName());
            LIZ$1(aCListenerS44S0200000_32, view);
        }
    }

    public static final void onClick$11(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        C1628070sMM c1628070sMM = (C1628070sMM) aCListenerS44S0200000_32.l0;
        IBattleBanUserInfo iBattleBanUserInfo = (IBattleBanUserInfo) aCListenerS44S0200000_32.l1;
        InterfaceC1628090sMO interfaceC1628090sMO = c1628070sMM.a;
        if (interfaceC1628090sMO != null) {
            interfaceC1628090sMO.uw(c1628070sMM.getAdapterPosition(), iBattleBanUserInfo);
        }
    }

    public static final void onClick$2(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS44S0200000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0200000_32.class.getName());
            LIZ$2(aCListenerS44S0200000_32, view);
        }
    }

    public static final void onClick$3(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS44S0200000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0200000_32.class.getName());
            LIZ$3(aCListenerS44S0200000_32, view);
        }
    }

    public static final void onClick$4(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS44S0200000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0200000_32.class.getName());
            LIZ$4(aCListenerS44S0200000_32, view);
        }
    }

    public static final void onClick$5(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS44S0200000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0200000_32.class.getName());
            LIZ$5(aCListenerS44S0200000_32, view);
        }
    }

    public static final void onClick$6(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS44S0200000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0200000_32.class.getName());
            LIZ$6(aCListenerS44S0200000_32, view);
        }
    }

    public static final void onClick$7(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS44S0200000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0200000_32.class.getName());
            LIZ$7(aCListenerS44S0200000_32, view);
        }
    }

    public static final void onClick$8(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        View.OnClickListener onClickListener;
        C1604150rjm c1604150rjm = (C1604150rjm) aCListenerS44S0200000_32.l0;
        BaseEnterUserMessage baseEnterUserMessage = (BaseEnterUserMessage) aCListenerS44S0200000_32.l1;
        if (c1604150rjm != null && (onClickListener = c1604150rjm.LIZJ) != null) {
            onClickListener.onClick(view);
        }
        C1604560rkR.LJFF(baseEnterUserMessage);
    }

    public static final void onClick$9(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS44S0200000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS44S0200000_32.class.getName());
            LIZ$8(aCListenerS44S0200000_32, view);
        }
    }

    public static final void onClick$10(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        C1581830r9m c1581830r9m = (C1581830r9m) aCListenerS44S0200000_32.l0;
        InterfaceC1581860r9p interfaceC1581860r9p = (InterfaceC1581860r9p) aCListenerS44S0200000_32.l1;
        if (interfaceC1581860r9p != null) {
            IQuickCommentShowWord iQuickCommentShowWord = (IQuickCommentShowWord) c1581830r9m.a.getTag();
            QuickCommentView quickCommentView = ((C1581850r9o) interfaceC1581860r9p).LIZ;
            if (quickCommentView.c != null && iQuickCommentShowWord != null && !TextUtils.isEmpty(iQuickCommentShowWord.getContent())) {
                quickCommentView.c.LIZIZ(iQuickCommentShowWord);
                return;
            }
            return;
        }
        c1581830r9m.getClass();
    }

    public static void LIZ$3(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        IRoom iRoom;
        int i = ((C1648620stV) aCListenerS44S0200000_32.l0).LIZIZ;
        int iLIZJ = C1648520stL.LIZJ();
        C1644670sn8.LJFF(new C1648510stK(false, i, false, true, true));
        DataCenter dataCenter = ((ViewOnClickListenerC1648480stH) aCListenerS44S0200000_32.l1).dataCenter;
        String idString = C1648520stL.LJIIL().getIdString();
        C1647940ssP c1647940ssP = ((ViewOnClickListenerC1648480stH) aCListenerS44S0200000_32.l1).a;
        String simpleName = null;
        if (c1647940ssP != null) {
            iRoom = c1647940ssP.b;
        } else {
            iRoom = null;
        }
        C1645650soi.LJJJJJ(i, iLIZJ, "click", dataCenter, idString, iRoom);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0200000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.for.pa.v.v2.FormatGiftBottomWidget$LiveGiftTabViewHolder$bindView$1", "com_bytedance_android_livesdk_gift_platform_format_panel_view_v2_FormatGiftBottomWidget$LiveGiftTabViewHolder$bindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        IRoom iRoom;
        int i = ((C1648240sst) aCListenerS44S0200000_32.l0).LIZIZ;
        int iLJFF = C1648290ssy.LJFF();
        C1644670sn8.LJFF(new C1648510stK(false, i, false, true, true));
        DataCenter dataCenter = ((ViewOnClickListenerC1648200ssp) aCListenerS44S0200000_32.l1).dataCenter;
        String idString = C1648290ssy.LJIIZILJ().getIdString();
        C1647940ssP c1647940ssP = ((ViewOnClickListenerC1648200ssp) aCListenerS44S0200000_32.l1).a;
        String simpleName = null;
        if (c1647940ssP != null) {
            iRoom = c1647940ssP.b;
        } else {
            iRoom = null;
        }
        C1645650soi.LJJJJJ(i, iLJFF, "click", dataCenter, idString, iRoom);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0200000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.pa.v.v2.LiveGiftBottomWidgetKt$LiveGiftTabViewHolder$bindView$1", "com_bytedance_android_livesdk_gift_vs_panel_view_v2_LiveGiftBottomWidgetKt$LiveGiftTabViewHolder$bindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        String str;
        String simpleName;
        if (((C1581730r9c) aCListenerS44S0200000_32.l0).b) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        C1578250r40.LIZIZ(-1, str, true);
        C1581730r9c c1581730r9c = (C1581730r9c) aCListenerS44S0200000_32.l0;
        c1581730r9c.e = 0;
        c1581730r9c.a.LIZ((ITabItem) aCListenerS44S0200000_32.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0200000_32.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.inp.DanmakuTabAdapter$onBindViewHolder$2", "com_bytedance_android_livesdk_interactivity_comment_input_DanmakuTabAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        String simpleName;
        AbstractC1582200rAN abstractC1582200rAN = ((ContentSectionProvider) aCListenerS44S0200000_32.l0).LIZ;
        if (abstractC1582200rAN != null) {
            abstractC1582200rAN.LJJZZIII();
        }
        if (((ContentSectionProvider.ContentSectionController) aCListenerS44S0200000_32.l1).LJIIIIZZ() && ((ContentSectionProvider.ContentSectionController) aCListenerS44S0200000_32.l1).LJIIJJI()) {
            ((ContentSectionProvider.ContentSectionController) aCListenerS44S0200000_32.l1).LJII();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0200000_32.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.pro4.ContentSectionProvider$ContentSectionController$init$2", "com_bytedance_android_livesdk_interactivity_comment_newinput_provider_ContentSectionProvider$ContentSectionController$init$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        String simpleName;
        C1578250r40.LIZIZ(-2, "portrait", ((ContentSectionProvider.ContentSectionController) aCListenerS44S0200000_32.l0).LJIILIIL());
        ContentSectionProvider.ContentSectionController contentSectionController = (ContentSectionProvider.ContentSectionController) aCListenerS44S0200000_32.l0;
        if (!contentSectionController.j) {
            if (contentSectionController.LJIIJJI()) {
                AbstractC1582200rAN abstractC1582200rAN = ((ContentSectionProvider) aCListenerS44S0200000_32.l1).LIZ;
                if (abstractC1582200rAN != null) {
                    abstractC1582200rAN.LJIJ();
                }
            } else {
                ContentSectionProvider.ContentSectionController contentSectionController2 = (ContentSectionProvider.ContentSectionController) aCListenerS44S0200000_32.l0;
                BarrageView barrageView = contentSectionController2.d;
                if (barrageView != null) {
                    barrageView.LIZJ(true);
                    barrageView.LIZIZ(true);
                }
                contentSectionController2.j = true;
                InterfaceC1635730sYi interfaceC1635730sYi = contentSectionController2.i;
                if (interfaceC1635730sYi != null) {
                    interfaceC1635730sYi.ya0();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0200000_32.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.pro4.ContentSectionProvider$ContentSectionController$initBarrageView$5", "com_bytedance_android_livesdk_interactivity_comment_newinput_provider_ContentSectionProvider$ContentSectionController$initBarrageView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        VSInputSectionType vSInputSectionTypeLJIILJJIL;
        boolean z;
        Map<String, String> mapLJIIJJI;
        Map<String, String> mapLJIIJJI2;
        AbstractC1607590rpK abstractC1607590rpK = ((C1607600rpL) aCListenerS44S0200000_32.l0).LIZ;
        String simpleName = null;
        if (abstractC1607590rpK != null) {
            vSInputSectionTypeLJIILJJIL = abstractC1607590rpK.LJIILJJIL();
        } else {
            vSInputSectionTypeLJIILJJIL = null;
        }
        boolean z2 = true;
        if (vSInputSectionTypeLJIILJJIL == VSInputSectionType.PAID_LIVE_PACKAGE) {
            AbstractC1607590rpK abstractC1607590rpK2 = ((C1607600rpL) aCListenerS44S0200000_32.l0).LIZ;
            if (abstractC1607590rpK2 != null) {
                abstractC1607590rpK2.LJJIFFI();
            }
            ImageView imageView = ((C1607610rpM) aCListenerS44S0200000_32.l1).LJI;
            if (imageView == null || imageView.getVisibility() != 0) {
                z2 = false;
            }
            AbstractC1607590rpK abstractC1607590rpK3 = ((C1607600rpL) aCListenerS44S0200000_32.l0).LIZ;
            if (abstractC1607590rpK3 != null) {
                mapLJIIJJI2 = abstractC1607590rpK3.LJIIJJI();
            } else {
                mapLJIIJJI2 = null;
            }
            C1607620rpN.LIZ(false, z2, mapLJIIJJI2);
        } else {
            AbstractC1607590rpK abstractC1607590rpK4 = ((C1607600rpL) aCListenerS44S0200000_32.l0).LIZ;
            if (abstractC1607590rpK4 != null) {
                abstractC1607590rpK4.LJJII();
            }
            ImageView imageView2 = ((C1607610rpM) aCListenerS44S0200000_32.l1).LJI;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            AbstractC1607590rpK abstractC1607590rpK5 = ((C1607600rpL) aCListenerS44S0200000_32.l0).LIZ;
            if (abstractC1607590rpK5 != null) {
                mapLJIIJJI = abstractC1607590rpK5.LJIIJJI();
            } else {
                mapLJIIJJI = null;
            }
            C1607620rpN.LIZ(true, z, mapLJIIJJI);
        }
        ImageView imageView3 = ((C1607610rpM) aCListenerS44S0200000_32.l1).LJI;
        if (imageView3 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(imageView3, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS44S0200000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.pro4.VSMsgBoardPortraitControlSectionProvider$ControlSectionController$init$4", "com_bytedance_android_livesdk_interactivity_interactive_dialog_provider_VSMsgBoardPortraitControlSectionProvider$ControlSectionController$init$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$12(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        PkTopTipView pkTopTipView = (PkTopTipView) aCListenerS44S0200000_32.l0;
        ITopTip iTopTip = (ITopTip) aCListenerS44S0200000_32.l1;
        boolean z = true;
        pkTopTipView.c = true;
        pkTopTipView.D1(R.id.wi6).setVisibility(8);
        if (iTopTip == null || iTopTip.getTopTipType() != ITopTip.TopTipType.TopTipTeamTask.ordinal()) {
            z = false;
        }
        Integer numValueOf = null;
        if (z) {
            AnonymousClass1768.LJJLIL.setValue(null, AnonymousClass1768.LIZ[67], Boolean.TRUE);
        }
        HashMap map = new HashMap();
        if (iTopTip != null) {
            numValueOf = Integer.valueOf(iTopTip.getTopTipType());
        }
        map.put(MiPushMessage.KEY_CONTENT, String.valueOf(numValueOf));
        map.put("action_type", "click");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_invite_yellow_bar", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZ$0(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        String str;
        boolean z;
        String str2;
        String simpleName;
        Context contextRequireContext = ((PopupGiftDialogFragment) aCListenerS44S0200000_32.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C1644490smq c1644490smq = (C1644490smq) aCListenerS44S0200000_32.l1;
        if (c1644490smq == null || (str = c1644490smq.LIZLLL) == null) {
            str = "";
        }
        C1486690ogK.LIZIZ(contextRequireContext, str);
        if (((PopupGiftDialogFragment) aCListenerS44S0200000_32.l0).getViewModel().dl1() == 2) {
            z = true;
        } else {
            z = false;
        }
        GiftManagerKt.LIZ.getClass();
        long jLJIILJJIL = GiftManagerKt.LJIILJJIL();
        String clickSource = ((PopupGiftDialogFragment) aCListenerS44S0200000_32.l0).getViewModel().x;
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        HashMap map = new HashMap();
        map.put("gift_id", String.valueOf(jLJIILJJIL));
        map.put("click_source", clickSource);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_charged", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_norecharge_gift_guide_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            ((PopupGiftDialogFragment) aCListenerS44S0200000_32.l0).dismissAllowingStateLoss();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS44S0200000_32.toString());
                    sb.append(',');
                    if (view == null) {
                        simpleName = null;
                    } else {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.fas2.PopupGiftDialogFragment$initViews$2$1", "com_bytedance_android_livesdk_gift_fastgift_PopupGiftDialogFragment$initViews$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZ$1(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        IBaseUser owner;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        TrayPreEffect trayPreEffect;
        IRoom room;
        IGiftMessage iGiftMessageLJIILLIIL2;
        GiftTrayInfo trayInfo2;
        TrayPreEffect trayPreEffect2;
        String preSchema;
        NormalGiftMessage normalGiftMessage = ((NormalGiftCombViewV2) aCListenerS44S0200000_32.l0).h;
        String simpleName = null;
        int preEffectSource = 0;
        if (normalGiftMessage != null && (iGiftMessageLJIILLIIL2 = normalGiftMessage.LJIILLIIL()) != null && (trayInfo2 = iGiftMessageLJIILLIIL2.getTrayInfo()) != null && (trayPreEffect2 = trayInfo2.getTrayPreEffect()) != null && (preSchema = trayPreEffect2.getPreSchema()) != null && preSchema.length() > 0) {
            NormalGiftCombViewV2 normalGiftCombViewV2 = (NormalGiftCombViewV2) aCListenerS44S0200000_32.l0;
            Context context = (Context) aCListenerS44S0200000_32.l1;
            if (StringsKt__StringsJVMKt.equals$default(Uri.parse(preSchema).getHost(), "webcast_profile", false, 2, null)) {
                C1634890sXM.LIZ(normalGiftCombViewV2.h);
            }
            ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context, preSchema);
        }
        NormalGiftMessage normalGiftMessage2 = ((NormalGiftCombViewV2) aCListenerS44S0200000_32.l0).h;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1642330sjM interfaceC1642330sjMLJI = C1645650soi.LJI();
        if (interfaceC1642330sjMLJI != null && (room = interfaceC1642330sjMLJI.k6()) != null) {
            owner = room.getOwner();
        } else {
            owner = null;
        }
        linkedHashMap.putAll(C1645650soi.LJJIJIIJI(owner, normalGiftMessage2));
        if (normalGiftMessage2 != null && (iGiftMessageLJIILLIIL = normalGiftMessage2.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && (trayPreEffect = trayInfo.getTrayPreEffect()) != null) {
            preEffectSource = trayPreEffect.getPreEffectSource();
        }
        linkedHashMap.put("effect_type", String.valueOf(preEffectSource));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_tray_pre_effect_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS44S0200000_32.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.NormalGiftCombViewV2$4", "com_bytedance_android_livesdk_gift_platform_business_normal_view_v2_NormalGiftCombViewV2$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZ$2(ACListenerS44S0200000_32 aCListenerS44S0200000_32, View view) {
        IBaseUser owner;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        TrayPostEffect trayPostEffect;
        Map<String, String> eventTrackingMap;
        IGiftMessage iGiftMessageLJIILLIIL2;
        GiftTrayInfo trayInfo2;
        TrayPostEffect trayPostEffect2;
        IRoom room;
        String postSchema;
        TrayPostEffect trayPostEffect3 = ((NormalGiftCombViewV2) aCListenerS44S0200000_32.l0).C;
        String simpleName = null;
        int postEffectSource = 0;
        if (trayPostEffect3 != null && (postSchema = trayPostEffect3.getPostSchema()) != null && postSchema.length() > 0) {
            ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S((Context) aCListenerS44S0200000_32.l1, postSchema);
        }
        NormalGiftMessage normalGiftMessage = ((NormalGiftCombViewV2) aCListenerS44S0200000_32.l0).h;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1642330sjM interfaceC1642330sjMLJI = C1645650soi.LJI();
        if (interfaceC1642330sjMLJI != null && (room = interfaceC1642330sjMLJI.k6()) != null) {
            owner = room.getOwner();
        } else {
            owner = null;
        }
        linkedHashMap.putAll(C1645650soi.LJJIJIIJI(owner, normalGiftMessage));
        if (normalGiftMessage != null && (iGiftMessageLJIILLIIL2 = normalGiftMessage.LJIILLIIL()) != null && (trayInfo2 = iGiftMessageLJIILLIIL2.getTrayInfo()) != null && (trayPostEffect2 = trayInfo2.getTrayPostEffect()) != null) {
            postEffectSource = trayPostEffect2.getPostEffectSource();
        }
        linkedHashMap.put("effect_type", String.valueOf(postEffectSource));
        if (normalGiftMessage != null && (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && (trayPostEffect = trayInfo.getTrayPostEffect()) != null && (eventTrackingMap = trayPostEffect.getEventTrackingMap()) != null) {
            linkedHashMap.putAll(eventTrackingMap);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_tray_post_effect_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS44S0200000_32.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.NormalGiftCombViewV2$clickPostEffectAreaListener$1", "com_bytedance_android_livesdk_gift_platform_business_normal_view_v2_NormalGiftCombViewV2$clickPostEffectAreaListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public ACListenerS44S0200000_32(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS44S0200000_32(com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider.ContentSectionController r2, com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 6 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS44S0200000_32.<init>(com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider$ContentSectionController, com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider, int):void");
    }
}
