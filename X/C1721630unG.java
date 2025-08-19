package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarMobHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BaseActionbarViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.BigCardActionbarButtonViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.resource.StraExitConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS161S1200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0unG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721630unG extends BaseHiddenSupportAdapter<BaseActionbarViewHolder> {
    public final C1720140ukr b;
    public SessionInfo d;
    public List<C1721670unK> c = CollectionsKt__CollectionsKt.emptyList();
    public Boolean e = Boolean.FALSE;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 154));

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public final void hide() {
        if (C1724730usG.LIZJ) {
            if (!PlatformAbility.LIZIZ.getProfile().LJJIJLIJ(C1740940vIP.LIZIZ())) {
                C1724730usG.LIZ++;
            }
            System.currentTimeMillis();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.c.get(i).LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
    }

    public C1721630unG(C1720140ukr c1720140ukr) {
        this.b = c1720140ukr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        String conversationId;
        BaseActionbarViewHolder holder = (BaseActionbarViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        C1721670unK c1721670unK = holder.d;
        if (c1721670unK != null) {
            SessionInfo sessionInfo = this.d;
            if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                conversationId = "";
            }
            Runnable runnableRemove = ActionbarMobHelper.LIZJ(conversationId).LIZJ.remove(ActionbarMobHelper.LIZLLL(c1721670unK));
            if (runnableRemove != null) {
                ThreadUtils.LIZ(runnableRemove);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter
    public final void LLLLIL(RecyclerView.ViewHolder vh) {
        String conversationId;
        String conversationId2;
        InputPanelParams inputPanelParams;
        String enterFromForMob;
        Intrinsics.checkNotNullParameter(vh, "vh");
        String enterMethodForMob = null;
        if (vh instanceof BaseActionbarViewHolder) {
            String showType = (String) this.f.getValue();
            List<C1721670unK> dataList = this.c;
            SessionInfo sessionInfo = this.d;
            String str = "";
            if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                conversationId = "";
            }
            SessionInfo sessionInfo2 = this.d;
            Intrinsics.checkNotNullParameter(showType, "showType");
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            String strLJFF = ActionbarMobHelper.LJFF((C1721670unK) CollectionsKt___CollectionsKt.firstOrNull((List) dataList), showType);
            C1721640unH c1721640unHLIZJ = ActionbarMobHelper.LIZJ(conversationId);
            if (!c1721640unHLIZJ.LIZIZ.containsKey(strLJFF)) {
                if (sessionInfo2 != null && sessionInfo2.isFormatChat()) {
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    if (sessionInfo2 != null) {
                        enterFromForMob = sessionInfo2.getEnterFromForMob();
                    } else {
                        enterFromForMob = null;
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI("enter_from", enterFromForMob);
                    if (sessionInfo2 != null) {
                        enterMethodForMob = sessionInfo2.getEnterMethodForMob();
                    }
                    c1849320y7D.LJJIFFI("enter_method", enterMethodForMob);
                    C1708180uRZ.LIZ(C1723450uqC.LIZ().LJII(conversationId), c1849320y7D);
                    C1866710yZG.LJFF("format_action_bar_show", c1849320y7D.builder());
                }
                c1721640unHLIZJ.LIZIZ.put(strLJFF, 1);
                C1721670unK c1721670unK = (C1721670unK) CollectionsKt___CollectionsKt.getOrNull(dataList, 0);
                if (c1721670unK != null && (inputPanelParams = c1721670unK.LJIIIZ) != null) {
                    NoticeSessionUtilsKt.LIZJ("mobShow", new ALambdaS161S1200000_34(inputPanelParams, (InputPanelParams) strLJFF, (String) dataList, (List<C1721670unK>) 1), true);
                }
            }
            final C1721670unK c1721670unK2 = ((BaseActionbarViewHolder) vh).d;
            final int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C1721670unK>) this.c, c1721670unK2);
            if (c1721670unK2 == null) {
                return;
            }
            final SessionInfo sessionInfo3 = this.d;
            String strLIZLLL = ActionbarMobHelper.LIZLLL(c1721670unK2);
            if (sessionInfo3 != null && (conversationId2 = sessionInfo3.getConversationId()) != null) {
                str = conversationId2;
            }
            C1721640unH c1721640unHLIZJ2 = ActionbarMobHelper.LIZJ(str);
            if (!c1721640unHLIZJ2.LIZ.containsKey(strLIZLLL)) {
                Runnable runnable = new Runnable() { // from class: X.0unX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String conversationId3;
                        IMUser singleChatFromUser;
                        String conversationId4;
                        List<StraExitConfig> listLJFF;
                        String strLIZLLL2;
                        String strLIZJ;
                        String str2;
                        String str3;
                        String enterFromForMob2;
                        Integer num;
                        String str4;
                        String enterFromForMob3;
                        String enterMethodForMob2;
                        List<Long> singleChatFromRoleIds;
                        IMUser singleChatFromUser2;
                        String str5;
                        Long lValueOf;
                        String str6;
                        Map<String, String> logExtras;
                        String value;
                        Triple<Integer, Integer, String> tripleLJIIJ;
                        SessionInfo sessionInfo4;
                        Long lValueOf2;
                        SessionInfo sessionInfo5;
                        SessionInfo sessionInfo6;
                        SessionInfo sessionInfo7;
                        List<Long> roleIds;
                        SessionInfo sessionInfo8;
                        String uid;
                        ActionbarButtonConf actionbarButtonConf;
                        SessionInfo sessionInfo9;
                        SessionInfo sessionInfo10;
                        C1721670unK c1721670unK3 = c1721670unK2;
                        int i = iIndexOf;
                        SessionInfo sessionInfo11 = sessionInfo3;
                        String strLIZLLL3 = ActionbarMobHelper.LIZLLL(c1721670unK3);
                        String str7 = "";
                        if (sessionInfo11 == null || (conversationId3 = sessionInfo11.getConversationId()) == null) {
                            conversationId3 = "";
                        }
                        C1721640unH c1721640unHLIZJ3 = ActionbarMobHelper.LIZJ(conversationId3);
                        c1721640unHLIZJ3.LIZJ.remove(strLIZLLL3);
                        if (!c1721640unHLIZJ3.LIZ.containsKey(strLIZLLL3)) {
                            c1721640unHLIZJ3.LIZ.put(strLIZLLL3, 1);
                            InputPanelParams inputPanelParams2 = c1721670unK3.LJIIIZ;
                            if (inputPanelParams2 != null && (sessionInfo10 = inputPanelParams2.LIZ) != null) {
                                singleChatFromUser = sessionInfo10.getSingleChatFromUser();
                            } else {
                                singleChatFromUser = null;
                            }
                            InputPanelParams inputPanelParams3 = c1721670unK3.LJIIIZ;
                            if (inputPanelParams3 != null && (sessionInfo9 = inputPanelParams3.LIZ) != null) {
                                conversationId4 = sessionInfo9.getConversationId();
                            } else {
                                conversationId4 = null;
                            }
                            if (sessionInfo11 != null && sessionInfo11.isFormatChat()) {
                                ActionbarMobHelper.LJI(c1721670unK3, i, sessionInfo11, false);
                            }
                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId4);
                            C1721850unc c1721850unc = c1721670unK3.LJJII;
                            if (c1721850unc != null && (actionbarButtonConf = c1721850unc.LJJI) != null) {
                                listLJFF = actionbarButtonConf.LJFF();
                            } else {
                                listLJFF = null;
                            }
                            C1729980v0j.LJI(conversationId4, listLJFF);
                            C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D2.LJJIFFI("show_type", c1721670unK3.LJIJJ);
                            InputPanelParams inputPanelParams4 = c1721670unK3.LJIIIZ;
                            if (inputPanelParams4 != null) {
                                strLIZLLL2 = inputPanelParams4.LIZLLL();
                            } else {
                                strLIZLLL2 = null;
                            }
                            c1849320y7D2.LJJIFFI("group_type", strLIZLLL2);
                            c1849320y7D2.LJJIFFI("conversation_id", conversationId4);
                            InputPanelParams inputPanelParams5 = c1721670unK3.LJIIIZ;
                            if (inputPanelParams5 != null) {
                                strLIZJ = inputPanelParams5.LIZJ();
                            } else {
                                strLIZJ = null;
                            }
                            c1849320y7D2.LJJIFFI("chat_type", strLIZJ);
                            c1849320y7D2.LJIL(ActionbarMobHelper.LJ(c1721670unK3), "clue_tool");
                            if (IMExtensionsKt.isNonNullOrEmpty(c1721670unK3.LJI)) {
                                str2 = c1721670unK3.LJI;
                            } else {
                                str2 = c1721670unK3.LJIJ;
                            }
                            c1849320y7D2.LJJIFFI("button_name", str2);
                            c1849320y7D2.LJIL(i + 1, "button_index");
                            if (singleChatFromUser != null && (uid = singleChatFromUser.getUid()) != null) {
                                str7 = uid;
                            }
                            c1849320y7D2.LJJIFFI("to_user_id", str7);
                            String str8 = "0";
                            if (!ConversationExtKt.LLILL(conversationLJII)) {
                                str3 = "0";
                            } else {
                                str3 = ProfileManager.VERSION;
                            }
                            c1849320y7D2.LJJIFFI("is_group_owner", str3);
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            c1849320y7D2.LJJIFFI("from_user_id", platformAbility.getAccount().getCurUserId());
                            c1849320y7D2.LJJIFFI("page_name", "chat");
                            InputPanelParams inputPanelParams6 = c1721670unK3.LJIIIZ;
                            if (inputPanelParams6 != null && (sessionInfo8 = inputPanelParams6.LIZ) != null) {
                                enterFromForMob2 = sessionInfo8.getEnterFromForMob();
                            } else {
                                enterFromForMob2 = null;
                            }
                            c1849320y7D2.LJJIFFI("enter_from", enterFromForMob2);
                            C1721850unc c1721850unc2 = c1721670unK3.LJJII;
                            if (c1721850unc2 != null) {
                                num = c1721850unc2.LIZ;
                            } else {
                                num = null;
                            }
                            c1849320y7D2.LJI(num, "button_action_type");
                            if (singleChatFromUser == null || (roleIds = singleChatFromUser.getRoleIds()) == null || !roleIds.contains(5L)) {
                                str4 = "0";
                            } else {
                                str4 = ProfileManager.VERSION;
                            }
                            c1849320y7D2.LJJIFFI("is_life_account_chat", str4);
                            InputPanelParams inputPanelParams7 = c1721670unK3.LJIIIZ;
                            if (inputPanelParams7 != null && (sessionInfo7 = inputPanelParams7.LIZ) != null) {
                                enterFromForMob3 = sessionInfo7.getEnterFromForMob();
                            } else {
                                enterFromForMob3 = null;
                            }
                            c1849320y7D2.LJJIFFI("chat_enter_page", enterFromForMob3);
                            InputPanelParams inputPanelParams8 = c1721670unK3.LJIIIZ;
                            if (inputPanelParams8 != null && (sessionInfo6 = inputPanelParams8.LIZ) != null) {
                                enterMethodForMob2 = sessionInfo6.getEnterMethodForMob();
                            } else {
                                enterMethodForMob2 = null;
                            }
                            c1849320y7D2.LJJIFFI("chat_enter_method", enterMethodForMob2);
                            InputPanelParams inputPanelParams9 = c1721670unK3.LJIIIZ;
                            if (inputPanelParams9 != null && (sessionInfo5 = inputPanelParams9.LIZ) != null) {
                                singleChatFromRoleIds = sessionInfo5.getSingleChatFromRoleIds();
                            } else {
                                singleChatFromRoleIds = null;
                            }
                            c1849320y7D2.LJI(singleChatFromRoleIds, "peer_role_ids");
                            User curUser = platformAbility.getAccount().getCurUser();
                            if (platformAbility.getEnterprise().isEnterpriseVerified(curUser)) {
                                str8 = ProfileManager.VERSION;
                            }
                            c1849320y7D2.LJJIFFI("is_enterprise", str8);
                            if (Intrinsics.areEqual(ProfileManager.VERSION, str8)) {
                                c1849320y7D2.LJJIFFI("role_id", platformAbility.getEnterprise().LIZJ(curUser));
                                c1849320y7D2.LJJIFFI("page_name", "chat");
                                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(conversationId4);
                                if (conversationLJII2 != null) {
                                    lValueOf2 = Long.valueOf(conversationLJII2.getConversationShortId());
                                } else {
                                    lValueOf2 = null;
                                }
                                c1849320y7D2.LJI(lValueOf2, "conv_short_id");
                            }
                            ActionbarMobHelper.LIZ(c1849320y7D2, c1721670unK3);
                            InputPanelParams inputPanelParams10 = c1721670unK3.LJIIIZ;
                            if (inputPanelParams10 != null && (sessionInfo4 = inputPanelParams10.LIZ) != null) {
                                singleChatFromUser2 = sessionInfo4.getSingleChatFromUser();
                            } else {
                                singleChatFromUser2 = null;
                            }
                            IImUtilService utilService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUtilService();
                            if (utilService != null && (tripleLJIIJ = utilService.LJIIJ(singleChatFromUser2)) != null) {
                                c1849320y7D2.LJIL(tripleLJIIJ.getSecond().intValue(), "relation_tag");
                                c1849320y7D2.LJJIFFI("im_role_id", tripleLJIIJ.getThird());
                            }
                            if (c1721670unK3.LIZ == 38) {
                                platformAbility.getMiniApp().LJI(c1721670unK3.LJIIIIZZ, c1849320y7D2);
                            }
                            Map<String, String> map = c1721670unK3.LJIL;
                            if (map != null && !map.isEmpty()) {
                                Map<String, String> map2 = c1721670unK3.LJIL;
                                Intrinsics.checkNotNull(map2);
                                for (Map.Entry<String, String> entry : map2.entrySet()) {
                                    if (entry.getKey().length() > 0 && (value = entry.getValue()) != null && value.length() != 0) {
                                        c1849320y7D2.LJJIFFI(entry.getKey(), entry.getValue());
                                    }
                                }
                            }
                            if (sessionInfo11 != null && (logExtras = sessionInfo11.getLogExtras()) != null) {
                                str5 = logExtras.get(MiPushMessage.KEY_EXTRA);
                            } else {
                                str5 = null;
                            }
                            c1849320y7D2.LJJIFFI("extra_data", str5);
                            if (Intrinsics.areEqual(c1721670unK3.LIZJ, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113acb)) || Intrinsics.areEqual(c1721670unK3.LJI, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113acb))) {
                                Pair<Integer, Integer> pairLJIJI = C20553215Nv.LIZIZ.LJIJI(conversationId4);
                                c1849320y7D2.LJIL(pairLJIJI.getFirst().intValue(), "streak_status");
                                c1849320y7D2.LJIL(pairLJIJI.getSecond().intValue(), "streak_monster_status");
                            }
                            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                                c1849320y7D2.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversationLJII));
                                c1849320y7D2.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
                                c1849320y7D2.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
                            }
                            Map<String, String> map3 = c1721670unK3.LJIJJLI;
                            if (map3 != null && (str6 = map3.get("emoji_source")) != null) {
                                c1849320y7D2.LJJIFFI("emoji_source", str6);
                            }
                            c1849320y7D2.LJJIFFI("params_for_special", "hamlet");
                            if (conversationLJII != null) {
                                lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
                            } else {
                                lValueOf = null;
                            }
                            c1849320y7D2.LJI(lValueOf, "conv_short_id");
                            ActionbarMobHelper.LIZIZ(c1849320y7D2, c1721670unK3);
                            C1866710yZG.LJFF("chat_action_bar_button_show", c1849320y7D2.builder());
                            if (Intrinsics.areEqual(c1721670unK3.LIZJ, "设备注")) {
                                PlatformAbility.LIZIZ.getRelation().LJJLIIIJJIZ("action_bar");
                            }
                            ActionbarMobHelper.LJIIIIZZ(ActionbarMobHelper.MobEventType.BUTTON_SHOW.getType(), conversationId4, c1721670unK3.LJIL);
                        }
                    }
                };
                c1721640unHLIZJ2.LIZJ.put(strLIZLLL, runnable);
                ThreadUtils.LIZJ(100L, runnable);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        BaseActionbarViewHolder holder = (BaseActionbarViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.i2(this.c.get(i), (String) this.f.getValue(), this.d, this.e);
        EventBusWrapper.post(new C1718430ui6(false));
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0ukq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    RecyclerView.LayoutManager layoutManager;
                    RecyclerView.LayoutManager layoutManager2;
                    String conversationId;
                    String conversationId2;
                    String conversationId3;
                    String conversationId4;
                    RecyclerView recyclerView2 = this.a.a;
                    if (recyclerView2 != null) {
                        layoutManager = recyclerView2.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if (layoutManager instanceof LinearLayoutManager) {
                        RecyclerView recyclerView3 = this.a.a;
                        if (recyclerView3 != null) {
                            layoutManager2 = recyclerView3.getLayoutManager();
                        } else {
                            layoutManager2 = null;
                        }
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager2;
                        if (linearLayoutManager != null && linearLayoutManager.findLastVisibleItemPosition() == i) {
                            SessionInfo sessionInfo = this.a.d;
                            if (sessionInfo != null) {
                                conversationId = sessionInfo.getConversationId();
                            } else {
                                conversationId = null;
                            }
                            ImPerfMonitor.LIZIZ(conversationId, "bind");
                            C1720140ukr c1720140ukr = this.a.b;
                            if (c1720140ukr != null && c1720140ukr.LJFF != 0 && c1720140ukr.LIZLLL != 0) {
                                c1720140ukr.LJ = System.currentTimeMillis();
                                HashMap map = new HashMap();
                                map.put("exp_duration", String.valueOf(c1720140ukr.LJ - c1720140ukr.LJFF));
                                map.put("is_exp", c1720140ukr.LIZJ);
                                map.put("duration", String.valueOf(c1720140ukr.LJ - c1720140ukr.LIZLLL));
                                IMModuleTag iMModuleTag = IMModuleTag.InputMonitor;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Actionbar monitor:exp_duration=");
                                sb.append((String) map.get("exp_duration"));
                                sb.append(",duration=");
                                sb.append((String) map.get("duration"));
                                sb.append(",is_exp=");
                                sb.append((String) map.get("is_exp"));
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                SessionInfo sessionInfo2 = c1720140ukr.LIZ;
                                if (sessionInfo2 != null) {
                                    conversationId2 = sessionInfo2.getConversationId();
                                } else {
                                    conversationId2 = null;
                                }
                                for (Map.Entry entry : ((LinkedHashMap) C1717280ugF.LIZIZ(String.valueOf(C1754620veT.LJ(conversationId2)))).entrySet()) {
                                    map.put(entry.getKey(), entry.getValue());
                                }
                                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                SessionInfo sessionInfo3 = c1720140ukr.LIZ;
                                if (sessionInfo3 != null) {
                                    conversationId3 = sessionInfo3.getConversationId();
                                } else {
                                    conversationId3 = null;
                                }
                                Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId3);
                                if (conversationLJII != null) {
                                    for (Map.Entry entry2 : C1717280ugF.LJ(conversationLJII).entrySet()) {
                                        map.put(entry2.getKey(), entry2.getValue());
                                    }
                                }
                                SessionInfo sessionInfo4 = c1720140ukr.LIZ;
                                if (sessionInfo4 != null) {
                                    conversationId4 = sessionInfo4.getConversationId();
                                } else {
                                    conversationId4 = null;
                                }
                                map.putAll(C1711950uXe.LIZ(conversationId4, null));
                                JSONObject jSONObjectLIZJ = c1720140ukr.LIZIZ.LIZJ();
                                Iterator<String> itKeys = jSONObjectLIZJ.keys();
                                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map.put(next, jSONObjectLIZJ.optString(next));
                                }
                                C1866710yZG.LJFF("im_action_bar_event", map);
                                c1720140ukr.LJFF = 0L;
                                c1720140ukr.LIZLLL = 0L;
                                c1720140ukr.LJ = 0L;
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        String conversationId;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != -501) {
            if (i != 1) {
                int i2 = C1721690unM.g;
                SessionInfo sessionInfo = this.d;
                if (sessionInfo != null) {
                    conversationId = sessionInfo.getConversationId();
                } else {
                    conversationId = null;
                }
                NitaPreloader nitaPreloader = NitaPreloader.LIZIZ;
                Context context = parent.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                Activity activity = (Activity) context;
                if (conversationId == null) {
                    conversationId = "";
                }
                nitaPreloader.getClass();
                return new C1721690unM(parent, (View) NitaPreloader.LJIIIZ(activity, R.layout.__res_0x7f0d18d5, parent, "chat_room_action_bar", conversationId).getFirst(), i);
            }
            Lazy<Integer> lazy = BigCardActionbarButtonViewHolder.f;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18d3, parent, false);
            Lazy<Integer> lazy2 = BigCardActionbarButtonViewHolder.f;
            IMViewExtKt.LJIIJ(lazy2.getValue().intValue(), lazy2.getValue().intValue(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new BigCardActionbarButtonViewHolder(parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        int i3 = C1721700unN.h;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18d5, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1721700unN(parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }
}
