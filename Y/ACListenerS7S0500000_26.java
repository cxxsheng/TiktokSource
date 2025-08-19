package Y;

import X.C0KOO;
import X.C0XNL;
import X.C1178790gfi;
import X.C1180010ghg;
import X.C1180110ghq;
import X.C1207620hQD;
import X.C1207760hQR;
import X.C1208130hR2;
import X.C1208440hRX;
import X.C1209130hSe;
import X.C1209290hSu;
import X.C1209440hT9;
import X.C963880b55;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.commodity.mob.JumpLinkClickMobEvent;
import com.ss.android.ugc.aweme.discover.model.GsJumpLink;
import com.ss.android.ugc.aweme.discover.model.GsTab;
import com.ss.android.ugc.aweme.discover.model.GsTitle;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers.ReferenceInlineClickEvent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers.ReferenceInlineTagHandler;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.copilot.SearchAiCopilotStateProvider;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACListenerS7S0500000_26 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static final void onClick$0(ACListenerS7S0500000_26 aCListenerS7S0500000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS7S0500000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0500000_26.class.getName());
            LIZ$0(aCListenerS7S0500000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS7S0500000_26 aCListenerS7S0500000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS7S0500000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0500000_26.class.getName());
            LIZ$1(aCListenerS7S0500000_26, view);
        }
    }

    public static final void onClick$2(ACListenerS7S0500000_26 aCListenerS7S0500000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS7S0500000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0500000_26.class.getName());
            LIZ$2(aCListenerS7S0500000_26, view);
        }
    }

    public static void LIZ$0(ACListenerS7S0500000_26 aCListenerS7S0500000_26, View view) {
        String text;
        String schema;
        String str;
        String name;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0500000_26.l0) && StringUtilsKt.isNonNullOrEmpty(((GsJumpLink) aCListenerS7S0500000_26.l1).getSchema()) && SmartRouter.canOpen(((GsJumpLink) aCListenerS7S0500000_26.l1).getSchema())) {
            C1180010ghg c1180010ghg = (C1180010ghg) aCListenerS7S0500000_26.l2;
            GsTab gsTab = (GsTab) aCListenerS7S0500000_26.l3;
            int iIntValue = ((Number) aCListenerS7S0500000_26.l4).intValue();
            c1180010ghg.getClass();
            JumpLinkClickMobEvent jumpLinkClickMobEvent = new JumpLinkClickMobEvent();
            GsJumpLink jumpLink = gsTab.getJumpLink();
            if (jumpLink != null) {
                text = jumpLink.getText();
            } else {
                text = null;
            }
            jumpLinkClickMobEvent.LJJI("jump_more_content", text);
            GsJumpLink jumpLink2 = gsTab.getJumpLink();
            if (jumpLink2 != null) {
                schema = jumpLink2.getSchema();
            } else {
                schema = null;
            }
            jumpLinkClickMobEvent.LJJI("jump_more_schema", schema);
            jumpLinkClickMobEvent.LLIIL("guide_search");
            String str2 = "search_order_center";
            if (C1178790gfi.LIZ(c1180010ghg.getContext())) {
                str = "search_order_center";
            } else {
                str = "ecommerce";
            }
            jumpLinkClickMobEvent.LJZI(str);
            if (!C1178790gfi.LIZ(c1180010ghg.getContext())) {
                str2 = "search_ecommerce";
            }
            jumpLinkClickMobEvent.LJJIJIIJI(str2);
            jumpLinkClickMobEvent.LLFFF(gsTab.getId());
            GsTitle title = gsTab.getTitle();
            if (title != null) {
                name = title.getName();
            } else {
                name = null;
            }
            jumpLinkClickMobEvent.LLFF(name);
            jumpLinkClickMobEvent.LLFII(Integer.valueOf(iIntValue));
            jumpLinkClickMobEvent.LJJLIIIJ(c1180010ghg.j);
            jumpLinkClickMobEvent.LJJLL(c1180010ghg.j);
            jumpLinkClickMobEvent.LJZ(c1180010ghg.w);
            jumpLinkClickMobEvent.LJJLIIJ(0);
            jumpLinkClickMobEvent.post();
            SmartRouter.buildRoute(((C1180010ghg) aCListenerS7S0500000_26.l2).getContext(), ((GsJumpLink) aCListenerS7S0500000_26.l1).getSchema()).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0500000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.gui3.CommodityGuideSearchHeadViewV2$tabJumpLinkShow$lambda$8$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_CommodityGuideSearchHeadViewV2$tabJumpLinkShow$lambda$8$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS7S0500000_26 aCListenerS7S0500000_26, View view) {
        String text;
        String schema;
        String str;
        String name;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS7S0500000_26.l0) && StringUtilsKt.isNonNullOrEmpty(((GsJumpLink) aCListenerS7S0500000_26.l1).getSchema()) && SmartRouter.canOpen(((GsJumpLink) aCListenerS7S0500000_26.l1).getSchema())) {
            C1180110ghq c1180110ghq = (C1180110ghq) aCListenerS7S0500000_26.l2;
            GsTab gsTab = (GsTab) aCListenerS7S0500000_26.l3;
            int iIntValue = ((Number) aCListenerS7S0500000_26.l4).intValue();
            c1180110ghq.getClass();
            JumpLinkClickMobEvent jumpLinkClickMobEvent = new JumpLinkClickMobEvent();
            GsJumpLink jumpLink = gsTab.getJumpLink();
            if (jumpLink != null) {
                text = jumpLink.getText();
            } else {
                text = null;
            }
            jumpLinkClickMobEvent.LJJI("jump_more_content", text);
            GsJumpLink jumpLink2 = gsTab.getJumpLink();
            if (jumpLink2 != null) {
                schema = jumpLink2.getSchema();
            } else {
                schema = null;
            }
            jumpLinkClickMobEvent.LJJI("jump_more_schema", schema);
            jumpLinkClickMobEvent.LLIIL("guide_search");
            String str2 = "search_order_center";
            if (C1178790gfi.LIZ(c1180110ghq.getContext())) {
                str = "search_order_center";
            } else {
                str = "ecommerce";
            }
            jumpLinkClickMobEvent.LJZI(str);
            if (!C1178790gfi.LIZ(c1180110ghq.getContext())) {
                str2 = "search_ecommerce";
            }
            jumpLinkClickMobEvent.LJJIJIIJI(str2);
            jumpLinkClickMobEvent.LLFFF(gsTab.getId());
            GsTitle title = gsTab.getTitle();
            if (title != null) {
                name = title.getName();
            } else {
                name = null;
            }
            jumpLinkClickMobEvent.LLFF(name);
            jumpLinkClickMobEvent.LLFII(Integer.valueOf(iIntValue));
            jumpLinkClickMobEvent.LJJLIIIJ(c1180110ghq.j);
            jumpLinkClickMobEvent.LJJLL(c1180110ghq.j);
            jumpLinkClickMobEvent.LJZ(c1180110ghq.y);
            jumpLinkClickMobEvent.LJJLIIJ(0);
            jumpLinkClickMobEvent.post();
            SmartRouter.buildRoute(((C1180110ghq) aCListenerS7S0500000_26.l2).getContext(), ((GsJumpLink) aCListenerS7S0500000_26.l1).getSchema()).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0500000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.gui3.CommodityGuideSearchHeadViewV3$tabJumpLinkShow$lambda$8$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_CommodityGuideSearchHeadViewV3$tabJumpLinkShow$lambda$8$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS7S0500000_26 aCListenerS7S0500000_26, View view) {
        C1208440hRX c1208440hRX;
        C1209130hSe c1209130hSe;
        String strLIZIZ;
        String str;
        Map<String, Object> map;
        Integer numLIZ;
        String str2;
        String strLIZLLL;
        String strLIZ;
        String strLJII;
        String str3;
        String str4;
        String strLIZ2;
        String strLIZIZ2;
        C1208130hR2 c1208130hR2;
        C963880b55 c963880b55LIZLLL;
        C1207620hQD c1207620hQDLIZ;
        C1208130hR2 c1208130hR22;
        C963880b55 c963880b55LIZLLL2;
        C1207620hQD c1207620hQDLIZ2;
        List<C1207760hQR> listLJ;
        C1207760hQR c1207760hQR;
        C1208130hR2 c1208130hR23;
        C963880b55 c963880b55LIZLLL3;
        C1207620hQD c1207620hQDLIZ3;
        C1208130hR2 c1208130hR24;
        C963880b55 c963880b55LIZLLL4;
        C1207620hQD c1207620hQDLIZ4;
        aCListenerS7S0500000_26.getClass();
        String simpleName = null;
        if (!C0KOO.LIZ() && (c1208440hRX = (C1208440hRX) aCListenerS7S0500000_26.l0) != null && (c1209130hSe = c1208440hRX.LIZLLL) != null && c1209130hSe.LIZ) {
            ReferenceInlineClickEvent referenceInlineClickEvent = new ReferenceInlineClickEvent();
            referenceInlineClickEvent.LJJI("button_type", "authoritative_source");
            Intrinsics.checkNotNull(referenceInlineClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers.ReferenceInlineMobEvent");
            C1209440hT9 c1209440hT9 = (C1209440hT9) aCListenerS7S0500000_26.l1;
            if (c1209440hT9 != null) {
                strLIZIZ = c1209440hT9.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            String str5 = "";
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            referenceInlineClickEvent.LJJI("click_detail", strLIZIZ);
            referenceInlineClickEvent.LJJIJIIJI("search_result");
            C1209290hSu c1209290hSu = (C1209290hSu) aCListenerS7S0500000_26.l2;
            if (c1209290hSu != null) {
                str = c1209290hSu.b;
            } else {
                str = null;
            }
            referenceInlineClickEvent.LJJLIIIJ(str);
            referenceInlineClickEvent.LJJI("is_aladdin", ProfileManager.VERSION);
            Intrinsics.checkNotNull(referenceInlineClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers.ReferenceInlineMobEvent");
            C1209290hSu c1209290hSu2 = (C1209290hSu) aCListenerS7S0500000_26.l2;
            if (c1209290hSu2 != null) {
                map = c1209290hSu2.e;
            } else {
                map = null;
            }
            referenceInlineClickEvent.LJJLIIIJL(String.valueOf(map));
            C1209290hSu c1209290hSu3 = (C1209290hSu) aCListenerS7S0500000_26.l2;
            if (c1209290hSu3 != null && (c1208130hR24 = c1209290hSu3.c) != null && (c963880b55LIZLLL4 = c1208130hR24.LIZLLL()) != null && (c1207620hQDLIZ4 = c963880b55LIZLLL4.LIZ()) != null) {
                numLIZ = c1207620hQDLIZ4.LIZ();
            } else {
                numLIZ = null;
            }
            referenceInlineClickEvent.LJJLIIJ(numLIZ);
            C1209290hSu c1209290hSu4 = (C1209290hSu) aCListenerS7S0500000_26.l2;
            if (c1209290hSu4 != null) {
                str2 = c1209290hSu4.b;
            } else {
                str2 = null;
            }
            referenceInlineClickEvent.LJJLL(str2);
            C1209290hSu c1209290hSu5 = (C1209290hSu) aCListenerS7S0500000_26.l2;
            if (c1209290hSu5 != null && (c1208130hR23 = c1209290hSu5.c) != null && (c963880b55LIZLLL3 = c1208130hR23.LIZLLL()) != null && (c1207620hQDLIZ3 = c963880b55LIZLLL3.LIZ()) != null) {
                strLIZLLL = c1207620hQDLIZ3.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            referenceInlineClickEvent.LJJZ(strLIZLLL);
            referenceInlineClickEvent.LJJI("list_result_type", "ai_chat_message");
            Intrinsics.checkNotNull(referenceInlineClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers.ReferenceInlineMobEvent");
            C1209290hSu c1209290hSu6 = (C1209290hSu) aCListenerS7S0500000_26.l2;
            if (c1209290hSu6 != null && (c1208130hR22 = c1209290hSu6.c) != null && (c963880b55LIZLLL2 = c1208130hR22.LIZLLL()) != null && (c1207620hQDLIZ2 = c963880b55LIZLLL2.LIZ()) != null && (listLJ = c1207620hQDLIZ2.LJ()) != null && (c1207760hQR = listLJ.get(0)) != null) {
                strLIZ = c1207760hQR.LIZ();
            } else {
                strLIZ = null;
            }
            referenceInlineClickEvent.LJJI("list_item_id", strLIZ);
            Intrinsics.checkNotNull(referenceInlineClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers.ReferenceInlineMobEvent");
            C1209290hSu c1209290hSu7 = (C1209290hSu) aCListenerS7S0500000_26.l2;
            if (c1209290hSu7 != null && (c1208130hR2 = c1209290hSu7.c) != null && (c963880b55LIZLLL = c1208130hR2.LIZLLL()) != null && (c1207620hQDLIZ = c963880b55LIZLLL.LIZ()) != null) {
                strLJII = c1207620hQDLIZ.LJII();
            } else {
                strLJII = null;
            }
            referenceInlineClickEvent.LJLI(strLJII);
            C1209440hT9 c1209440hT92 = (C1209440hT9) aCListenerS7S0500000_26.l1;
            if (c1209440hT92 != null && (strLIZIZ2 = c1209440hT92.LIZIZ()) != null) {
                str5 = strLIZIZ2;
            }
            referenceInlineClickEvent.LJJI(MiPushMessage.KEY_CONTENT, str5);
            Intrinsics.checkNotNull(referenceInlineClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers.ReferenceInlineMobEvent");
            referenceInlineClickEvent.LJJI("token_type", "ai_chat_integration");
            Intrinsics.checkNotNull(referenceInlineClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers.ReferenceInlineMobEvent");
            referenceInlineClickEvent.post();
            C1209440hT9 c1209440hT93 = (C1209440hT9) aCListenerS7S0500000_26.l1;
            ReferenceInlineTagHandler referenceInlineTagHandler = (ReferenceInlineTagHandler) aCListenerS7S0500000_26.l3;
            C1209290hSu c1209290hSu8 = (C1209290hSu) aCListenerS7S0500000_26.l2;
            SearchAiCopilotStateProvider searchAiCopilotStateProvider = (SearchAiCopilotStateProvider) aCListenerS7S0500000_26.l4;
            C1208440hRX c1208440hRX2 = (C1208440hRX) aCListenerS7S0500000_26.l0;
            IUserDomainNativeStorage iUserDomainNativeStorage = (IUserDomainNativeStorage) referenceInlineTagHandler.LIZ.getValue();
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("search_ai_popup_");
            if (c1209290hSu8 != null) {
                str3 = c1209290hSu8.b;
            } else {
                str3 = null;
            }
            sb.append(str3);
            String strRelease = StringBuilderCache.release(sb);
            C1209130hSe c1209130hSe2 = c1208440hRX2.LIZLLL;
            if (c1209290hSu8 != null) {
                str4 = c1209290hSu8.b;
            } else {
                str4 = null;
            }
            iUserDomainNativeStorage.setUserDomainStorageItem(curUserId, strRelease, searchAiCopilotStateProvider.LJII(c1209130hSe2, str4), null, null, null);
            Context context = view.getContext();
            if (c1209440hT93 != null) {
                strLIZ2 = c1209440hT93.LIZ();
            } else {
                strLIZ2 = null;
            }
            SmartRouter.buildRoute(context, strLIZ2).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ3 = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS7S0500000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ3);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.taghandlers.ReferenceInlineTagHandler$handle$spans$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_taghandlers_ReferenceInlineTagHandler$handle$spans$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS7S0500000_26(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
