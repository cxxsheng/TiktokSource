package X;

import Y.ACListenerS19S2100000_2;
import Y.ACListenerS25S0200000_12;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.abtest.ImRecentSearchDeleteNotInGroup;
import com.ss.android.ugc.aweme.im.abtest.ImSearchEnterChatMob;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.CSBBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.search.abtest.MessageTabSearchBaseSessionOptTest;
import com.ss.android.ugc.aweme.im.search.history.ui.AbsHistoryViewHolder;
import com.ss.android.ugc.aweme.im.search.history.ui.SingleHistoryViewHolder;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchHistoryViewModel;
import com.ss.android.ugc.aweme.im.search.ui.SearchHistoryListVH;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857220yJx extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final ImSearchHistoryViewModel a;
    public final SearchHistoryListVH b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C1857200yJv c1857200yJv = this.a.a.get(i);
        Intrinsics.checkNotNullExpressionValue(c1857200yJv, "get(...)");
        return c1857200yJv.LJII();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof AbsHistoryViewHolder) {
            ((AbsHistoryViewHolder) holder).l2();
        }
    }

    public C1857220yJx(ImSearchHistoryViewModel viewModel, SearchHistoryListVH vh) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(vh, "vh");
        this.a = viewModel;
        this.b = vh;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a1b, parent, false);
        if (i != -1) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("viewType ");
                        sb.append(i);
                        C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb)), false, false, 14);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new SingleHistoryViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1857250yK0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1857160yJr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new SingleHistoryViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1857230yJy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        InterfaceC1857260yK1 interfaceC1857260yK1;
        AbstractC1859050yMu abstractC1859050yMuLJ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1857200yJv c1857200yJv = this.a.a.get(i);
        Intrinsics.checkNotNullExpressionValue(c1857200yJv, "get(...)");
        C1857200yJv c1857200yJv2 = c1857200yJv;
        if (holder instanceof SingleHistoryViewHolder) {
            ((SingleHistoryViewHolder) holder).m2(c1857200yJv2.LJI(), c1857200yJv2.LJFF(), c1857200yJv2);
            return;
        }
        if (holder instanceof C1857160yJr) {
            final C1857160yJr c1857160yJr = (C1857160yJr) holder;
            final String strLIZIZ = c1857200yJv2.LIZIZ();
            c1857160yJr.getClass();
            if (strLIZIZ == null) {
                IMLog.LIZJ("conversationId null");
                c1857160yJr.hide();
                return;
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = c1857160yJr.getAdapterPosition();
            C1723450uqC.LIZ().LJIIJJI(Long.parseLong(strLIZIZ), new IRequestListener<Conversation>() { // from class: X.0yJp
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Throwable throwable;
                    if (iMError != null && (throwable = iMError.getThrowable()) != null) {
                        IMLog.e(throwable);
                    }
                    if (ImRecentSearchDeleteNotInGroup.LIZ()) {
                        IMLog.LIZJ("not member error");
                        c1857160yJr.m2(intRef.element, strLIZIZ);
                    }
                    c1857160yJr.hide();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    String name;
                    Conversation conversation2 = conversation;
                    if (conversation2 == null) {
                        IMLog.LIZJ("conversation null");
                        c1857160yJr.hide();
                        return;
                    }
                    C1838770xqC.LIZ.getClass();
                    String strLIZ = C1835430xko.LIZ(conversation2);
                    boolean z = false;
                    if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                        ConversationCoreInfo coreInfo = conversation2.getCoreInfo();
                        if (coreInfo != null && (name = coreInfo.getName()) != null) {
                            if (ImRecentSearchDeleteNotInGroup.LIZ() && !conversation2.isMember()) {
                                IMLog.LIZJ("not member");
                                c1857160yJr.m2(intRef.element, strLIZIZ);
                                c1857160yJr.hide();
                                return;
                            }
                            c1857160yJr.show();
                            C1857160yJr c1857160yJr2 = c1857160yJr;
                            C1749930vWu.LIZ(c1857160yJr2.j2(), true);
                            ImFrescoHelper.LIZIZ(c1857160yJr2.j2(), strLIZ, "ImFrescoHelper.bindAvatar0");
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            C1857160yJr c1857160yJr3 = c1857160yJr;
                            String str = strLIZIZ;
                            c1857160yJr3.getClass();
                            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                            GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SESSION_PULL, str);
                            if (groupActiveInfoLJIIIZ != null && groupActiveInfoLJIIIZ.getOnline()) {
                                z = true;
                            }
                            booleanRef2.element = z;
                            c1857160yJr.h2(booleanRef.element);
                            c1857160yJr.i2(name);
                            return;
                        }
                        IMLog.LIZJ("name null");
                        c1857160yJr.hide();
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("avatar ");
                    sb.append(strLIZ);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    c1857160yJr.hide();
                }
            }, strLIZIZ);
            View itemView = c1857160yJr.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new View.OnClickListener() { // from class: X.0LKN
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C0LKN.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C0LKN c0lkn, View view) {
                    int i2;
                    c0lkn.getClass();
                    String simpleName = null;
                    if (!C1373505Ja.LIZIZ(view, 1200)) {
                        Intrinsics.checkNotNull(view);
                        c1857160yJr.k2();
                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                        Context context = view.getContext();
                        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                        c0lkr.LIZLLL = strLIZIZ;
                        c0lkr.LJI = "message";
                        c0lkr.LJII = "click_im_search_history";
                        c0lkr.LIZIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_search", "click_im_search_result")));
                        if (ImSearchEnterChatMob.LIZ()) {
                            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                            if (booleanRef.element) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            businessExtra.setExtStatus(i2);
                            c0lkr.LJIIIIZZ = businessExtra;
                        }
                        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c0lkn.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.hi.ui.GroupHistoryViewHolder$bind$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_search_history_ui_GroupHistoryViewHolder$bind$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        if (holder instanceof C1857230yJy) {
            C1857230yJy c1857230yJy = (C1857230yJy) holder;
            String strLJ = c1857200yJv2.LJ();
            AppImageUri appImageUriLIZJ = c1857200yJv2.LIZJ();
            String strLIZLLL = c1857200yJv2.LIZLLL();
            c1857230yJy.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sessionId=");
            sb.append(strLJ);
            sb.append(", fallbackAvatar=");
            sb.append(appImageUriLIZJ);
            sb.append(", fallbackName=");
            sb.append(strLIZLLL);
            IMLog.i(StringBuilderCache.release(sb));
            if (IMCSBBoxExp.isEnable() && Intrinsics.areEqual(strLJ, "general_notice_59")) {
                IMLog2.LJIIJ(IMModuleTag.CSBBox, "in csb epx, remove old group 59 notice session", null);
                c1857230yJy.hide();
                return;
            }
            if (strLJ == null) {
                IMLog.LIZJ("sessionId null");
                c1857230yJy.hide();
                return;
            }
            DefaultFlavorService.LIZIZ().LIZ();
            if (MessageTabSearchBaseSessionOptTest.LIZ()) {
                BaseSessionListLogic.Companion.getClass();
                AbstractC1861480yQp abstractC1861480yQpLJFF = BaseSessionListLogic.Companion.LJFF(strLJ);
                if (abstractC1861480yQpLJFF != null && (abstractC1861480yQpLJFF instanceof InterfaceC1857260yK1)) {
                    InterfaceC1857730yKm interfaceC1857730yKmLJIIJ = abstractC1861480yQpLJFF.LJIIJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bind session from rips with ");
                    sb2.append(interfaceC1857730yKmLJIIJ.getTitle());
                    sb2.append(", ");
                    sb2.append(interfaceC1857730yKmLJIIJ.getAvatar());
                    sb2.append(", ");
                    sb2.append(interfaceC1857730yKmLJIIJ.getId());
                    IMLog.i(StringBuilderCache.release(sb2));
                    c1857230yJy.m2(abstractC1861480yQpLJFF, true);
                    return;
                }
            } else {
                BaseSessionListLogic.Companion.getClass();
                InterfaceC1862270yS6 interfaceC1862270yS6LJFF = BaseSessionListLogic.Companion.LJFF(strLJ);
                if ((interfaceC1862270yS6LJFF instanceof InterfaceC1857260yK1) && (interfaceC1857260yK1 = (InterfaceC1857260yK1) interfaceC1862270yS6LJFF) != null && (abstractC1859050yMuLJ = interfaceC1857260yK1.LJ()) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("bind session from rips with ");
                    sb3.append(abstractC1859050yMuLJ.LJIIIZ());
                    sb3.append(", ");
                    sb3.append(abstractC1859050yMuLJ.LIZJ());
                    sb3.append(", ");
                    sb3.append(abstractC1859050yMuLJ.LJIIZILJ());
                    IMLog.i(StringBuilderCache.release(sb3));
                    c1857230yJy.o2(abstractC1859050yMuLJ, true);
                    return;
                }
            }
            IMLog.i("session not in memory");
            if (MessageTabSearchBaseSessionOptTest.LIZ()) {
                InterfaceC1857280yK3 interfaceC1857280yK3LJIIIZ = PlatformAbility.LIZIZ.getAwemeNotice().LJIIIZ(strLJ);
                if (interfaceC1857280yK3LJIIIZ != null) {
                    AbstractC1861480yQp abstractC1861480yQp = (AbstractC1861480yQp) interfaceC1857280yK3LJIIIZ;
                    InterfaceC1857730yKm interfaceC1857730yKmLJIIJ2 = abstractC1861480yQp.LJIIJ();
                    IMLog.i("bind session from getGeneralNoticeSessionInteractById with " + interfaceC1857730yKmLJIIJ2.getTitle() + ", " + interfaceC1857730yKmLJIIJ2.getAvatar() + ", " + interfaceC1857730yKmLJIIJ2.getId());
                    c1857230yJy.m2(abstractC1861480yQp, false);
                    return;
                }
            } else {
                AbstractC1859050yMu abstractC1859050yMuLIZ = PlatformAbility.LIZIZ.getAwemeNotice().LIZ(strLJ);
                if (abstractC1859050yMuLIZ != null) {
                    IMLog.i("bind session from getGeneralNoticeSessionById with " + abstractC1859050yMuLIZ.LJIIIZ() + ", " + abstractC1859050yMuLIZ.LIZJ() + ", " + abstractC1859050yMuLIZ.LJIIZILJ());
                    c1857230yJy.o2(abstractC1859050yMuLIZ, false);
                    return;
                }
            }
            IMLog.i("session not in db");
            if (strLIZLLL != null && appImageUriLIZJ != null) {
                IMLog.i("using fallback avatar & name");
                c1857230yJy.show();
                ImFrescoHelper.LJJIIZ(c1857230yJy.j2(), appImageUriLIZJ, "NoticeHistoryViewHolder");
                c1857230yJy.h2(false);
                c1857230yJy.i2(strLIZLLL);
                View itemView2 = c1857230yJy.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView2, new ACListenerS19S2100000_2(c1857230yJy, strLJ, strLIZLLL, 2));
                return;
            }
            IMLog.LIZJ("hiding because fallback does not exist! fallbackName=" + strLIZLLL + ", fallbackAvatar=" + appImageUriLIZJ + ", sessionId=" + strLJ);
            c1857230yJy.hide();
            return;
        }
        if (!(holder instanceof C1857250yK0)) {
            return;
        }
        C1857250yK0 c1857250yK0 = (C1857250yK0) holder;
        c1857250yK0.getClass();
        if (!IMCSBBoxExp.isEnable()) {
            IMLog2.LJIIJ(IMModuleTag.CSBBox, "bind CSBBox search history: not in csb epx, hide", null);
            c1857250yK0.hide();
            return;
        }
        CSBBox cSBBoxLIZ = C1859940yOL.LIZ().LIZ();
        if (cSBBoxLIZ == null) {
            IMLog2.LJIIJ(IMModuleTag.CSBBox, "bind CSBBox search history: csbBox is null, hide", null);
            c1857250yK0.hide();
            return;
        }
        if (MessageTabSearchBaseSessionOptTest.LIZ()) {
            if (c1857250yK0.g == null) {
                c1857250yK0.g = new CSBBoxSessionInteract(cSBBoxLIZ);
            }
            CSBBoxSessionInteract cSBBoxSessionInteract = c1857250yK0.g;
            if (cSBBoxSessionInteract == null) {
                return;
            }
            AppImageUri avatar = cSBBoxSessionInteract.LJIIJ().getAvatar();
            if (avatar == null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("uri=null, sessionId=");
                sb4.append(cSBBoxSessionInteract.LJIIJ().getId());
                sb4.append(", name=");
                sb4.append(cSBBoxSessionInteract.LJIIJ().getTitle());
                IMLog.LIZJ(StringBuilderCache.release(sb4));
                c1857250yK0.hide();
                return;
            }
            c1857250yK0.show();
            ImFrescoHelper.LJJIIZ(c1857250yK0.j2(), avatar, "NoticeHistoryViewHolder");
            c1857250yK0.h2(false);
            String title = cSBBoxSessionInteract.LJIIJ().getTitle();
            if (title == null) {
                title = "";
            }
            c1857250yK0.i2(title);
            View itemView3 = c1857250yK0.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView3, new ACListenerS25S0200000_12(cSBBoxSessionInteract, c1857250yK0, 17));
            return;
        }
        C1859120yN1 c1859120yN1 = c1857250yK0.f;
        AppImageUri appImageUriLIZJ2 = c1859120yN1.LIZJ();
        if (appImageUriLIZJ2 == null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("uri=null, sessionId=");
            sb5.append("csb_box");
            sb5.append(", name=");
            sb5.append(c1859120yN1.LJIIIZ());
            IMLog.LIZJ(StringBuilderCache.release(sb5));
            c1857250yK0.hide();
            return;
        }
        c1857250yK0.show();
        ImFrescoHelper.LJJIIZ(c1857250yK0.j2(), appImageUriLIZJ2, "NoticeHistoryViewHolder");
        c1857250yK0.h2(false);
        String strLJIIIZ = c1859120yN1.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(strLJIIIZ, "getName(...)");
        c1857250yK0.i2(strLJIIIZ);
        View itemView4 = c1857250yK0.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView4, new ACListenerS25S0200000_12(c1859120yN1, c1857250yK0, 18));
    }
}
