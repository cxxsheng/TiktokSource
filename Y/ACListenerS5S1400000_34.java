package Y;

import X.C0XNL;
import X.C1373505Ja;
import X.C1712120uXv;
import X.C1712260uY9;
import X.C1724700usD;
import X.C1726060uuP;
import X.C1748790vV4;
import X.C1854550yFe;
import X.C205157159k;
import X.C576790Md0;
import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.TagBanner;
import com.bd.im.model.group.tag.TagCustomizedType;
import com.bd.im.model.group.tag.TagItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeSession;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagBannerBlock;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ACListenerS5S1400000_34 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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
        }
    }

    public static final void onClick$0(ACListenerS5S1400000_34 aCListenerS5S1400000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS5S1400000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S1400000_34.class.getName());
            LIZ$0(aCListenerS5S1400000_34, view);
        }
    }

    public static final void onClick$1(ACListenerS5S1400000_34 aCListenerS5S1400000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS5S1400000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S1400000_34.class.getName());
            LIZ$1(aCListenerS5S1400000_34, view);
        }
    }

    public static final void onClick$2(ACListenerS5S1400000_34 aCListenerS5S1400000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS5S1400000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S1400000_34.class.getName());
            LIZ$2(aCListenerS5S1400000_34, view);
        }
    }

    public static void LIZ$0(ACListenerS5S1400000_34 aCListenerS5S1400000_34, View view) {
        String simpleName;
        aCListenerS5S1400000_34.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C1726060uuP.LIZJ(((TagBanner) aCListenerS5S1400000_34.l1).getSchema(), "group_member_tag_page", "smart_router");
            String str = ((GroupMemberTagBannerBlock) aCListenerS5S1400000_34.l2).f3733t;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", "group_member_label");
            linkedHashMap.putAll(C1748790vV4.LIZIZ((Conversation) aCListenerS5S1400000_34.l4, aCListenerS5S1400000_34.s0, "", (TagItem) aCListenerS5S1400000_34.l3));
            linkedHashMap.put("banner_authorize", "to_see");
            C1748790vV4.LIZLLL(str, linkedHashMap);
            GroupMemberTagBannerBlock groupMemberTagBannerBlock = (GroupMemberTagBannerBlock) aCListenerS5S1400000_34.l2;
            TagItem tagItem = (TagItem) aCListenerS5S1400000_34.l3;
            groupMemberTagBannerBlock.getClass();
            Integer customizedType = tagItem.getCustomizedType();
            int type = TagCustomizedType.MINI_GAME.getType();
            if (customizedType != null && customizedType.intValue() == type) {
                final String customizedId = tagItem.getCustomizedId();
                final String name = tagItem.getName();
                new IMMobEvent(customizedId, name) { // from class: X.0vVI
                    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
                    public final List<String> LIZIZ() {
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"_param_for_special", "mp_id", "mp_name", "launch_from", "location", Scene.SCENE_SERVICE});
                    }

                    {
                        super("mp_click", null, null, 6);
                        LIZJ("_param_for_special", "micro_game");
                        LIZJ("mp_id", customizedId);
                        LIZJ("mp_name", name);
                        LIZJ("launch_from", "chat");
                        LIZJ("location", "group_club");
                        LIZJ(Scene.SCENE_SERVICE, "024001");
                    }
                }.report();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S1400000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.tagsetting.GroupMemberTagBannerBlock$updateUI$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_tagsetting_GroupMemberTagBannerBlock$updateUI$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS5S1400000_34 aCListenerS5S1400000_34, View view) {
        Integer numValueOf;
        String str;
        String strLJJJJ;
        String strLJJLIIIJLLLLLLLZ;
        String strLJJJI;
        Conversation conversation;
        C1712260uY9 c1712260uY9;
        SessionInfo sessionInfo;
        Message message;
        FragmentActivity fragmentActivity;
        SelectableTextViewModel selectableTextViewModel;
        if (((PopupWindow) aCListenerS5S1400000_34.l1).isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss((PopupWindow) aCListenerS5S1400000_34.l1);
        }
        String str2 = aCListenerS5S1400000_34.s0;
        String simpleName = null;
        if (str2 != null) {
            C205157159k.LIZ(str2);
            Activity activity = ViewUtils.getActivity((View) aCListenerS5S1400000_34.l2);
            if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (selectableTextViewModel = SelectableTextViewModel.Companion.get(fragmentActivity)) != null) {
                selectableTextViewModel.hideSelection();
            }
            if (ImAbNewReportExperiment.LIZ() && (sessionInfo = (c1712260uY9 = (C1712260uY9) aCListenerS5S1400000_34.l3).LIZIZ) != null && (message = c1712260uY9.LIZLLL) != null) {
                new C1712120uXv(message, sessionInfo, "search_partly").report();
            } else {
                Map mapLJFF = C576790Md0.LJFF(((C1712260uY9) aCListenerS5S1400000_34.l3).LIZLLL);
                C1712260uY9 c1712260uY92 = (C1712260uY9) aCListenerS5S1400000_34.l3;
                Conversation conversation2 = (Conversation) aCListenerS5S1400000_34.l4;
                if (conversation2 != null) {
                    numValueOf = Integer.valueOf(conversation2.getConversationType());
                } else {
                    numValueOf = null;
                }
                c1712260uY92.getClass();
                String strLIZ = C1712260uY9.LIZ(numValueOf);
                C1712260uY9 c1712260uY93 = (C1712260uY9) aCListenerS5S1400000_34.l3;
                if (c1712260uY93.LIZIZ instanceof ShareMergeSession) {
                    str = "chat_history";
                } else {
                    str = "chat";
                }
                String strLJI = C1724700usD.LJI(c1712260uY93.LIZJ);
                SessionInfo sessionInfo2 = ((C1712260uY9) aCListenerS5S1400000_34.l3).LIZIZ;
                if (sessionInfo2 != null && sessionInfo2.isGroupChat() && (conversation = (Conversation) aCListenerS5S1400000_34.l4) != null) {
                    strLJJJJ = ConversationExtKt.LJJJJ(conversation);
                } else {
                    strLJJJJ = null;
                }
                Conversation conversation3 = (Conversation) aCListenerS5S1400000_34.l4;
                if (conversation3 != null) {
                    strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation3);
                } else {
                    strLJJLIIIJLLLLLLLZ = null;
                }
                Conversation conversation4 = (Conversation) aCListenerS5S1400000_34.l4;
                if (conversation4 != null) {
                    strLJJJI = ConversationExtKt.LJJJI(conversation4);
                } else {
                    strLJJJI = null;
                }
                C1854550yFe.LJLJLLL("search_partly", "click", false, "text", strLIZ, "", null, str, strLJI, strLJJJJ, strLJJLIIIJLLLLLLLZ, strLJJJI, mapLJFF);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S1400000_34.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.TextSelectPopupWindowHelper$show$2$1", "com_ss_android_ugc_aweme_im_widget_TextSelectPopupWindowHelper$show$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS5S1400000_34 aCListenerS5S1400000_34, View view) {
        Integer numValueOf;
        String str;
        String strLJJJJ;
        String strLJJLIIIJLLLLLLLZ;
        String strLJJJI;
        Conversation conversation;
        C1712260uY9 c1712260uY9;
        SessionInfo sessionInfo;
        Message message;
        FragmentActivity fragmentActivity;
        SelectableTextViewModel selectableTextViewModel;
        if (((PopupWindow) aCListenerS5S1400000_34.l1).isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss((PopupWindow) aCListenerS5S1400000_34.l1);
        }
        String str2 = aCListenerS5S1400000_34.s0;
        if (str2 != null && str2.length() != 0) {
            Options.copyToClipboard(((View) aCListenerS5S1400000_34.l2).getContext(), aCListenerS5S1400000_34.s0, "bpea-im_text_select_popup_window_copy");
        }
        Activity activity = ViewUtils.getActivity((View) aCListenerS5S1400000_34.l2);
        String simpleName = null;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (selectableTextViewModel = SelectableTextViewModel.Companion.get(fragmentActivity)) != null) {
            selectableTextViewModel.hideSelection();
        }
        if (ImAbNewReportExperiment.LIZ() && (sessionInfo = (c1712260uY9 = (C1712260uY9) aCListenerS5S1400000_34.l3).LIZIZ) != null && (message = c1712260uY9.LIZLLL) != null) {
            new C1712120uXv(message, sessionInfo, "copy_partly").report();
        } else {
            Map mapLJFF = C576790Md0.LJFF(((C1712260uY9) aCListenerS5S1400000_34.l3).LIZLLL);
            C1712260uY9 c1712260uY92 = (C1712260uY9) aCListenerS5S1400000_34.l3;
            Conversation conversation2 = (Conversation) aCListenerS5S1400000_34.l4;
            if (conversation2 != null) {
                numValueOf = Integer.valueOf(conversation2.getConversationType());
            } else {
                numValueOf = null;
            }
            c1712260uY92.getClass();
            String strLIZ = C1712260uY9.LIZ(numValueOf);
            C1712260uY9 c1712260uY93 = (C1712260uY9) aCListenerS5S1400000_34.l3;
            if (c1712260uY93.LIZIZ instanceof ShareMergeSession) {
                str = "chat_history";
            } else {
                str = "chat";
            }
            String strLJI = C1724700usD.LJI(c1712260uY93.LIZJ);
            SessionInfo sessionInfo2 = ((C1712260uY9) aCListenerS5S1400000_34.l3).LIZIZ;
            if (sessionInfo2 != null && sessionInfo2.isGroupChat() && (conversation = (Conversation) aCListenerS5S1400000_34.l4) != null) {
                strLJJJJ = ConversationExtKt.LJJJJ(conversation);
            } else {
                strLJJJJ = null;
            }
            Conversation conversation3 = (Conversation) aCListenerS5S1400000_34.l4;
            if (conversation3 != null) {
                strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation3);
            } else {
                strLJJLIIIJLLLLLLLZ = null;
            }
            Conversation conversation4 = (Conversation) aCListenerS5S1400000_34.l4;
            if (conversation4 != null) {
                strLJJJI = ConversationExtKt.LJJJI(conversation4);
            } else {
                strLJJJI = null;
            }
            C1854550yFe.LJLJLLL("copy_partly", "click", false, "text", strLIZ, "", null, str, strLJI, strLJJJJ, strLJJLIIIJLLLLLLLZ, strLJJJI, mapLJFF);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S1400000_34.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.TextSelectPopupWindowHelper$show$1", "com_ss_android_ugc_aweme_im_widget_TextSelectPopupWindowHelper$show$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS5S1400000_34(Object obj, String str, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
        this.l3 = obj3;
        this.l4 = obj4;
    }
}
