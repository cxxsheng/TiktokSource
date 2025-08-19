package Y;

import X.AbstractC1707130uPs;
import X.C0FF8;
import X.C0MZQ;
import X.C0XNL;
import X.C1373505Ja;
import X.C1382170lxk;
import X.C1706680uP9;
import X.C1706710uPC;
import X.C1712150uXy;
import X.C1717520ugd;
import X.C1723450uqC;
import X.C1724620us5;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1739000vFH;
import X.C1739530vG8;
import X.C1741480vJH;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1744080vNT;
import X.C1866710yZG;
import X.C1AYN;
import X.C1AYO;
import X.C2185261AXp;
import X.C23435090c;
import X.C568800MCl;
import X.InterfaceC1709710uU2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.EmojiTipsTitleScence;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.BigEmojiPopHelper;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailUserViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.milestone.MileStoneViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ACListenerS21S0400000_34 implements View.OnClickListener {
    public final int $t;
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
        }
    }

    public static final void onClick$0(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS21S0400000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0400000_34.class.getName());
            LIZ$0(aCListenerS21S0400000_34, view);
        }
    }

    public static final void onClick$1(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS21S0400000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0400000_34.class.getName());
            LIZ$1(aCListenerS21S0400000_34, view);
        }
    }

    public static final void onClick$2(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS21S0400000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0400000_34.class.getName());
            LIZ$2(aCListenerS21S0400000_34, view);
        }
    }

    public static final void onClick$3(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS21S0400000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0400000_34.class.getName());
            LIZ$3(aCListenerS21S0400000_34, view);
        }
    }

    public static final void onClick$4(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS21S0400000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0400000_34.class.getName());
            LIZ$4(aCListenerS21S0400000_34, view);
        }
    }

    public static final void onClick$5(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS21S0400000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0400000_34.class.getName());
            LIZ$5(aCListenerS21S0400000_34, view);
        }
    }

    public static void LIZ$3(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        ((C1712150uXy) aCListenerS21S0400000_34.l0).LIZIZ.dismiss();
        ((C1712150uXy) aCListenerS21S0400000_34.l0).LIZIZ.LIZIZ();
        ((C1712150uXy) aCListenerS21S0400000_34.l0).LIZIZ(((LongClickFuncBtn) aCListenerS21S0400000_34.l1).LJI(), ((LongClickFuncBtn) aCListenerS21S0400000_34.l1).LJ());
        LongClickFuncBtn longClickFuncBtn = (LongClickFuncBtn) aCListenerS21S0400000_34.l1;
        InterfaceC1709710uU2 interfaceC1709710uU2 = ((C1712150uXy) aCListenerS21S0400000_34.l0).LJ;
        String simpleName = null;
        if (interfaceC1709710uU2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            interfaceC1709710uU2 = null;
        }
        Intrinsics.checkNotNull(view);
        Message message = ((C1712150uXy) aCListenerS21S0400000_34.l0).LIZLLL;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        longClickFuncBtn.LJIIIZ(interfaceC1709710uU2, view, message, (C0MZQ) aCListenerS21S0400000_34.l2, (AbstractC1707130uPs) aCListenerS21S0400000_34.l3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0400000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.lon28.LongClickFuncBtnGroup$generateBtnView$ret$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_longclick_LongClickFuncBtnGroup$generateBtnView$ret$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        ((C1712150uXy) aCListenerS21S0400000_34.l0).LIZIZ.dismiss();
        ((C1712150uXy) aCListenerS21S0400000_34.l0).LIZIZ.LIZIZ();
        ((C1712150uXy) aCListenerS21S0400000_34.l0).LIZIZ(((LongClickFuncBtn) aCListenerS21S0400000_34.l1).LJI(), ((LongClickFuncBtn) aCListenerS21S0400000_34.l1).LJ());
        LongClickFuncBtn longClickFuncBtn = (LongClickFuncBtn) aCListenerS21S0400000_34.l1;
        InterfaceC1709710uU2 interfaceC1709710uU2 = ((C1712150uXy) aCListenerS21S0400000_34.l0).LJ;
        String simpleName = null;
        if (interfaceC1709710uU2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            interfaceC1709710uU2 = null;
        }
        Intrinsics.checkNotNull(view);
        Message message = ((C1712150uXy) aCListenerS21S0400000_34.l0).LIZLLL;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        longClickFuncBtn.LJIIIZ(interfaceC1709710uU2, view, message, (C0MZQ) aCListenerS21S0400000_34.l2, (AbstractC1707130uPs) aCListenerS21S0400000_34.l3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0400000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.lon28.LongClickFuncBtnGroup$generateBtnView$ret$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_longclick_LongClickFuncBtnGroup$generateBtnView$ret$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        String uri;
        String str;
        List<String> urlList;
        String stickerInfoSource;
        aCListenerS21S0400000_34.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1739000vFH c1739000vFH = (C1739000vFH) aCListenerS21S0400000_34.l1;
        C1739530vG8 c1739530vG8 = (C1739530vG8) aCListenerS21S0400000_34.l3;
        linkedHashMap.put("emoji_type", c1739000vFH.LIZJ);
        String str2 = c1739000vFH.LJIIJ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("chat_type", str2);
        String strValueOf = String.valueOf(c1739000vFH.LJIILIIL);
        if (strValueOf == null) {
            strValueOf = "";
        }
        linkedHashMap.put("emoji_id", strValueOf);
        String str4 = c1739000vFH.LJJIFFI;
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("emoji_from", str4);
        long j = c1739000vFH.LJIILJJIL;
        if (j != -1 && j != 0) {
            linkedHashMap.put("emoji_set_id", String.valueOf(j));
        }
        if (ABIMEmojiMobOpt.LIZ() && StringExtKt.isNotNullOrEmpty(c1739530vG8.LJIILIIL)) {
            String str5 = c1739000vFH.LJIIIIZZ;
            if (str5 == null) {
                str5 = "";
            }
            linkedHashMap.put("conversation_id", str5);
            String str6 = c1739530vG8.LJIILIIL;
            if (str6 == null) {
                str6 = "";
            }
            linkedHashMap.put("enter_method", str6);
        } else {
            String str7 = c1739000vFH.LIZLLL;
            if (str7 == null) {
                str7 = "";
            }
            linkedHashMap.put("enter_method", str7);
        }
        Emoji detailEmoji = ((BaseEmoji) aCListenerS21S0400000_34.l0).getDetailEmoji();
        boolean z = true;
        String simpleName = null;
        if (detailEmoji != null && C1741480vJH.LIZ.LJIILIIL(detailEmoji)) {
            C1741480vJH c1741480vJH = C1741480vJH.LIZ;
            C1739000vFH c1739000vFH2 = (C1739000vFH) aCListenerS21S0400000_34.l1;
            boolean z2 = c1739000vFH2.LIZIZ;
            String str8 = c1739000vFH2.LIZ;
            if (str8 == null) {
                str8 = "emoji_preview";
            }
            c1741480vJH.LJIIZILJ(z2, true, str8, linkedHashMap, detailEmoji);
            z = false;
        } else {
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            C1739000vFH c1739000vFH3 = (C1739000vFH) aCListenerS21S0400000_34.l1;
            boolean z3 = c1739000vFH3.LIZIZ;
            String str9 = c1739000vFH3.LIZ;
            String str10 = c1739000vFH3.LJFF;
            String str11 = c1739000vFH3.LJI;
            String strValueOf2 = String.valueOf(c1739000vFH3.LJIIJJI);
            C1739000vFH c1739000vFH4 = (C1739000vFH) aCListenerS21S0400000_34.l1;
            String str12 = c1739000vFH4.LJIIJ;
            Long lValueOf = Long.valueOf(c1739000vFH4.LJIILIIL);
            C1739000vFH c1739000vFH5 = (C1739000vFH) aCListenerS21S0400000_34.l1;
            EmojiBusinessMobHelper.LJIILJJIL(z3, str9, str10, str11, strValueOf2, str12, lValueOf, c1739000vFH5.LJIILL, c1739000vFH5.LIZJ, c1739000vFH5.LIZLLL, c1739000vFH5.LJJIFFI);
            Emoji detailEmoji2 = ((BaseEmoji) aCListenerS21S0400000_34.l0).getDetailEmoji();
            if (detailEmoji2 != null && (stickerInfoSource = detailEmoji2.getStickerInfoSource()) != null) {
                str3 = stickerInfoSource;
            }
            linkedHashMap.put("sticker_info_source", str3);
            Emoji detailEmoji3 = ((BaseEmoji) aCListenerS21S0400000_34.l0).getDetailEmoji();
            if (detailEmoji3 != null) {
                C1739000vFH c1739000vFH6 = (C1739000vFH) aCListenerS21S0400000_34.l1;
                EmojiServiceProxy.get().LJIILLIIL();
                C1741480vJH c1741480vJH2 = C1741480vJH.LIZ;
                long id = detailEmoji3.getId();
                UrlModel animateUrl = detailEmoji3.getAnimateUrl();
                if (animateUrl != null) {
                    uri = animateUrl.getUri();
                } else {
                    uri = null;
                }
                UrlModel animateUrl2 = detailEmoji3.getAnimateUrl();
                if (animateUrl2 != null && (urlList = animateUrl2.getUrlList()) != null) {
                    str = urlList.get(0);
                } else {
                    str = null;
                }
                long resourcesId = detailEmoji3.getResourcesId();
                int stickerType = detailEmoji3.getStickerType();
                String str13 = c1739000vFH6.LIZ;
                if (str13 == null) {
                    str13 = "emoji_preview";
                }
                c1741480vJH2.LJ(stickerType, id, resourcesId, uri, str, str13, linkedHashMap, c1739000vFH6.LIZIZ);
            }
        }
        Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
        EmojiBusinessMobHelper.LJIILL("emoji_preview", z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(((BigEmojiPopHelper) aCListenerS21S0400000_34.l2).LJIIJJI());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0400000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pop2.BigEmojiPopHelper$bindAddEmojiView$1", "com_ss_android_ugc_aweme_emoji_emoticonpanel_pop_BigEmojiPopHelper$bindAddEmojiView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        String stickerInfoSource;
        String uri;
        String str;
        List<String> urlList;
        String stickerInfoSource2;
        aCListenerS21S0400000_34.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1739000vFH c1739000vFH = (C1739000vFH) aCListenerS21S0400000_34.l1;
        BaseEmoji baseEmoji = (BaseEmoji) aCListenerS21S0400000_34.l0;
        C1739530vG8 c1739530vG8 = (C1739530vG8) aCListenerS21S0400000_34.l3;
        linkedHashMap.put("emoji_type", c1739000vFH.LIZJ);
        String str2 = c1739000vFH.LJIIJ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("chat_type", str2);
        String strValueOf = String.valueOf(c1739000vFH.LJIILIIL);
        if (strValueOf == null) {
            strValueOf = "";
        }
        linkedHashMap.put("emoji_id", strValueOf);
        String str4 = c1739000vFH.LJJIFFI;
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("emoji_from", str4);
        long j = c1739000vFH.LJIILJJIL;
        if (j != -1 && j != 0) {
            linkedHashMap.put("emoji_set_id", String.valueOf(j));
        }
        Emoji detailEmoji = baseEmoji.getDetailEmoji();
        if (detailEmoji == null || (stickerInfoSource = detailEmoji.getStickerInfoSource()) == null) {
            stickerInfoSource = "";
        }
        linkedHashMap.put("emoji_source", stickerInfoSource);
        if (ABIMEmojiMobOpt.LIZ() && StringExtKt.isNotNullOrEmpty(c1739530vG8.LJIILIIL)) {
            String str5 = c1739000vFH.LJIIIIZZ;
            if (str5 == null) {
                str5 = "";
            }
            linkedHashMap.put("conversation_id", str5);
            String str6 = c1739530vG8.LJIILIIL;
            if (str6 == null) {
                str6 = "";
            }
            linkedHashMap.put("enter_method", str6);
        } else {
            String str7 = c1739000vFH.LIZLLL;
            if (str7 == null) {
                str7 = "";
            }
            linkedHashMap.put("enter_method", str7);
        }
        Emoji detailEmoji2 = ((BaseEmoji) aCListenerS21S0400000_34.l0).getDetailEmoji();
        boolean z = true;
        String simpleName = null;
        if (detailEmoji2 != null && C1741480vJH.LIZ.LJIILIIL(detailEmoji2)) {
            C1741480vJH c1741480vJH = C1741480vJH.LIZ;
            C1739000vFH c1739000vFH2 = (C1739000vFH) aCListenerS21S0400000_34.l1;
            boolean z2 = c1739000vFH2.LIZIZ;
            String str8 = c1739000vFH2.LIZ;
            if (str8 == null) {
                str8 = "emoji_preview";
            }
            c1741480vJH.LJIIZILJ(z2, true, str8, linkedHashMap, detailEmoji2);
            z = false;
        } else {
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            C1739000vFH c1739000vFH3 = (C1739000vFH) aCListenerS21S0400000_34.l1;
            boolean z3 = c1739000vFH3.LIZIZ;
            String str9 = c1739000vFH3.LIZ;
            String str10 = c1739000vFH3.LJFF;
            String str11 = c1739000vFH3.LJI;
            String strValueOf2 = String.valueOf(c1739000vFH3.LJIIJJI);
            C1739000vFH c1739000vFH4 = (C1739000vFH) aCListenerS21S0400000_34.l1;
            String str12 = c1739000vFH4.LJIIJ;
            Long lValueOf = Long.valueOf(c1739000vFH4.LJIILIIL);
            C1739000vFH c1739000vFH5 = (C1739000vFH) aCListenerS21S0400000_34.l1;
            EmojiBusinessMobHelper.LJIILJJIL(z3, str9, str10, str11, strValueOf2, str12, lValueOf, c1739000vFH5.LJIILL, c1739000vFH5.LIZJ, c1739000vFH5.LIZLLL, c1739000vFH5.LJJIFFI);
            Emoji detailEmoji3 = ((BaseEmoji) aCListenerS21S0400000_34.l0).getDetailEmoji();
            if (detailEmoji3 != null && (stickerInfoSource2 = detailEmoji3.getStickerInfoSource()) != null) {
                str3 = stickerInfoSource2;
            }
            linkedHashMap.put("sticker_info_source", str3);
            Emoji detailEmoji4 = ((BaseEmoji) aCListenerS21S0400000_34.l0).getDetailEmoji();
            if (detailEmoji4 != null) {
                C1739000vFH c1739000vFH6 = (C1739000vFH) aCListenerS21S0400000_34.l1;
                EmojiServiceProxy.get().LJIILLIIL();
                C1741480vJH c1741480vJH2 = C1741480vJH.LIZ;
                long id = detailEmoji4.getId();
                UrlModel animateUrl = detailEmoji4.getAnimateUrl();
                if (animateUrl != null) {
                    uri = animateUrl.getUri();
                } else {
                    uri = null;
                }
                UrlModel animateUrl2 = detailEmoji4.getAnimateUrl();
                if (animateUrl2 != null && (urlList = animateUrl2.getUrlList()) != null) {
                    str = urlList.get(0);
                } else {
                    str = null;
                }
                long resourcesId = detailEmoji4.getResourcesId();
                int stickerType = detailEmoji4.getStickerType();
                String str13 = c1739000vFH6.LIZ;
                if (str13 == null) {
                    str13 = "emoji_preview";
                }
                c1741480vJH2.LJ(stickerType, id, resourcesId, uri, str, str13, linkedHashMap, c1739000vFH6.LIZIZ);
            }
        }
        Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
        EmojiBusinessMobHelper.LJIILL("emoji_preview", z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(((PopHelper) aCListenerS21S0400000_34.l2).LJIILLIIL());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0400000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pop2.PopHelper$bindAddEmojiView$1", "com_ss_android_ugc_aweme_emoji_emoticonpanel_pop_PopHelper$bindAddEmojiView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        Object tag;
        String str;
        Context context;
        Context context2;
        String text;
        View parentView;
        Context context3;
        aCListenerS21S0400000_34.getClass();
        String simpleName = null;
        if (view != null) {
            tag = view.getTag(67108864);
        } else {
            tag = null;
        }
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        C1706710uPC c1706710uPC = (C1706710uPC) aCListenerS21S0400000_34.l0;
        FansGroupMileStoneContent fansGroupMileStoneContent = (FansGroupMileStoneContent) aCListenerS21S0400000_34.l1;
        String strValueOf = String.valueOf(((Message) aCListenerS21S0400000_34.l2).getConversationShortId());
        IMMember iMMember = (IMMember) aCListenerS21S0400000_34.l3;
        c1706710uPC.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Pair<Integer, String>> list = MileStoneViewModel.l;
        View parentView2 = c1706710uPC.getParentView();
        if (parentView2 != null) {
            context = parentView2.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        MileStoneViewModel mileStoneViewModelLIZ = C1706680uP9.LIZ((FragmentActivity) context);
        if (mileStoneViewModelLIZ.b != -1 && fansGroupMileStoneContent.getMileStoneType() == mileStoneViewModelLIZ.b && fansGroupMileStoneContent.getExpiredTime() > System.currentTimeMillis()) {
            linkedHashMap.put("a:milestone_wish", String.valueOf(fansGroupMileStoneContent.getMileStoneType()));
        }
        if (str != null && str.length() > 0) {
            LinearLayout linearLayout = c1706710uPC.a;
            if (linearLayout != null) {
                context2 = linearLayout.getContext();
            } else {
                context2 = null;
            }
            SearchableEditText searchableEditText = new SearchableEditText(context2, null);
            if (iMMember != null) {
                text = iMMember.getGroupAliasOrNickName();
            } else {
                text = null;
            }
            if (TextUtils.isEmpty(text) && ((parentView = c1706710uPC.getParentView()) == null || (context3 = parentView.getContext()) == null || (text = context3.getString(R.string.__res_0x7f1141b5)) == null)) {
                text = "";
            }
            Intrinsics.checkNotNull(text);
            Intrinsics.checkNotNullParameter(text, "text");
            searchableEditText.LIZLLL(1, text, "", null);
            ArrayList arrayListLIZ = C1717520ugd.LIZ(strValueOf, searchableEditText.getMentionSpans());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(str);
            searchableEditText.append(StringBuilderCache.release(sb));
            C1724620us5 c1724620us5 = new C1724620us5();
            C1744080vNT.LJII(c1724620us5);
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZ.LIZIZ = strValueOf;
            MessageTask messageTask = c1743650vMmLIZIZ.LIZ;
            messageTask.LJIIIIZZ = c1724620us5;
            messageTask.LJFF = linkedHashMap;
            c1743650vMmLIZIZ.LJIIJ(TextContent.obtain(String.valueOf(searchableEditText.getText()), 700, arrayListLIZ));
            c1743650vMmLIZIZ.LJII();
        }
        String mileStoneType4Log = ((FansGroupMileStoneContent) aCListenerS21S0400000_34.l1).getMileStoneType4Log();
        HashMap map = new HashMap();
        map.put("show_type", mileStoneType4Log);
        C1866710yZG.LJFF("group_word_bless_card_click", map);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS21S0400000_34.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.car.FansGroupMileStoneFanVbStyle1$bind$onClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_card_FansGroupMileStoneFanVbStyle1$bind$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$2(ACListenerS21S0400000_34 aCListenerS21S0400000_34, View view) {
        String nickName;
        String strLIZ;
        String strLIZ2;
        Object[] objArr;
        aCListenerS21S0400000_34.getClass();
        String simpleName = null;
        Integer numValueOf = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            RedPacketSpringDetailUserViewHolder redPacketSpringDetailUserViewHolder = (RedPacketSpringDetailUserViewHolder) aCListenerS21S0400000_34.l0;
            String str = (String) ((Ref.ObjectRef) aCListenerS21S0400000_34.l1).element;
            IMContact iMContact = (IMContact) ((Ref.ObjectRef) aCListenerS21S0400000_34.l2).element;
            boolean zLJI = ((C2185261AXp) aCListenerS21S0400000_34.l3).LJI();
            String str2 = redPacketSpringDetailUserViewHolder.f10303m;
            C1723450uqC.LIZ().LJII(redPacketSpringDetailUserViewHolder.f10303m);
            String strRelease = "";
            if (iMContact == null || (nickName = iMContact.getNickName()) == null) {
                nickName = "";
            }
            String strLIZ3 = C23435090c.LIZ(R.string.__res_0x7f1147a2);
            String strLIZ4 = C23435090c.LIZ(R.string.__res_0x7f1147a2);
            if (C568800MCl.LJII(str)) {
                strLIZ = C23435090c.LIZ(R.string.__res_0x7f1147a4);
                strLIZ3 = C23435090c.LIZ(R.string.__res_0x7f1147a4);
                if (nickName.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(nickName);
                    sb.append(C23435090c.LIZ(R.string.__res_0x7f1147a4));
                    strRelease = StringBuilderCache.release(sb);
                    strLIZ4 = C23435090c.LIZ(R.string.__res_0x7f1147a3);
                }
                strLIZ2 = C23435090c.LIZ(R.string.__res_0x7f1147a4);
            } else {
                if (nickName.length() <= 0) {
                    strLIZ = "";
                } else {
                    strLIZ = String.format(C23435090c.LIZ(R.string.__res_0x7f1147a1), Arrays.copyOf(new Object[]{nickName}, 1));
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "format(...)");
                    strRelease = String.format(C23435090c.LIZ(R.string.__res_0x7f1147a1), Arrays.copyOf(new Object[]{nickName}, 1));
                    Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
                }
                strLIZ2 = C23435090c.LIZ(R.string.__res_0x7f1147a5);
            }
            int type = EmojiTipsTitleScence.SPRING_TIPS.getType();
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = str;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "showIMUnreadAvatarInternal";
            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("lite_interaction_uid", str);
            linkedHashMap.put("params_for_activity", "ug_activity");
            String str3 = "0";
            if (!zLJI) {
                objArr = "0";
            } else {
                objArr = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_lucky_king", objArr);
            if (iMUserLJIILJJIL != null) {
                numValueOf = Integer.valueOf(iMUserLJIILJJIL.getFollowStatus());
            }
            linkedHashMap.put("lite_interaction_relation_tag", String.valueOf(numValueOf));
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LJFF(redPacketSpringDetailUserViewHolder.k);
            c1735060v8v.LJIILIIL(str);
            c1735060v8v.LJ(str2);
            c1735060v8v.LIZIZ(new C1737590vD0((View) redPacketSpringDetailUserViewHolder.h.getValue(), (View) redPacketSpringDetailUserViewHolder.a.getValue()));
            c1735060v8v.LJII(new C1382170lxk(true, 2));
            c1735060v8v.LJI(new C1734970v8m("click_redpacket_detail", "message", linkedHashMap, linkedHashMap, null, false, false, null, null, true, strLIZ, strRelease, str, strLIZ2, strLIZ3, strLIZ4, str, type, null, null, 786928));
            lightInteractionService.LIZJ(c1735060v8v.LIZ());
            simpleName = null;
            C1AYO c1ayoPl1 = ((RedPacketDetailViewModel) ((RedPacketSpringDetailUserViewHolder) aCListenerS21S0400000_34.l0).n.getValue()).pl1(null);
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("to_user_id", ((Ref.ObjectRef) aCListenerS21S0400000_34.l1).element);
            if (((C2185261AXp) aCListenerS21S0400000_34.l3).LJI()) {
                str3 = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("is_lucky", str3);
            C1AYN.LJIJI("wallet_im_redpacket_detail_lite_interaction", c1ayoPl1, MapsKt__MapsKt.mapOf(pairArr));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ5 = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS21S0400000_34.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ5);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.vh.RedPacketSpringDetailUserViewHolder$bind$3", "com_ss_android_ugc_aweme_fund_redpacket_vh_RedPacketSpringDetailUserViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS21S0400000_34(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
