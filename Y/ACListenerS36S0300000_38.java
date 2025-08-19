package Y;

import X.AnonymousClass0958;
import X.AnonymousClass1164;
import X.C0WV9;
import X.C0XNL;
import X.C1031890cqm;
import X.C106T;
import X.C106W;
import X.C1084570eDk;
import X.C109X;
import X.C10CE;
import X.C10CJ;
import X.C10EW;
import X.C10T0;
import X.C10Z3;
import X.C1340550ksc;
import X.C1675200taN;
import X.C1694890u68;
import X.C1699330uDI;
import X.C1699530uDc;
import X.C16YH;
import X.C192323105u;
import X.C192325105w;
import X.C192374107t;
import X.C192426109t;
import X.C19244810Ap;
import X.C19262910Ho;
import X.C19283710Po;
import X.C19308210Yz;
import X.C19348710g6;
import X.C19358510hg;
import X.C19360210hx;
import X.C19363210iR;
import X.C19405810pJ;
import X.C19460210y5;
import X.C19460310y6;
import X.C19460910yC;
import X.C19461010yD;
import X.C19461410yH;
import X.C19512111Fk;
import X.C1EAQ;
import X.C562600LvD;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.collection.RenamedArrayMap;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.book.book.detail.VideoBookDetailBottomPresenter;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.utils.VideoBookDetailFeedParam;
import com.bytedance.ies.ugc.aweme.book.model.BookStruct;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.anchor.api.AnchorApi;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.anchor.api.resp.AnchorDeleteHistoryResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils;
import com.ss.android.ugc.aweme.mix.experiment.CompilationCreationTipExperiment;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelLimitedTimeFreeVH;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelNewYearShowVH;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.EndorsementInfo;
import com.ss.android.ugc.aweme.profile.model.FollowingListEntranceInfoStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public class ACListenerS36S0300000_38 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, UnsupportedEncodingException {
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

    public static final void onClick$0(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$0(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$1(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$1(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$10(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws UnsupportedEncodingException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$10(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$11(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws UnsupportedEncodingException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$11(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$12(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws UnsupportedEncodingException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$12(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$14(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$13(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$15(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$14(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$2(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$2(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$3(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$3(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$4(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$4(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$5(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$5(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$6(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$6(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$7(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$7(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$8(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$8(aCListenerS36S0300000_38, view);
        }
    }

    public static final void onClick$9(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws UnsupportedEncodingException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS36S0300000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS36S0300000_38.class.getName());
            LIZ$9(aCListenerS36S0300000_38, view);
        }
    }

    public static void LIZ$1(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        String third;
        String aid;
        String bookId;
        BookStruct first;
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS36S0300000_38.l0, 800L)) {
            Triple<BookStruct, String, String> triple = ((VideoBookDetailBottomPresenter) aCListenerS36S0300000_38.l1).d;
            if (triple != null) {
                third = triple.getThird();
            } else {
                third = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(third)) {
                SmartRouter.buildRoute(((View) aCListenerS36S0300000_38.l2).getContext(), third).open();
            }
            VideoBookDetailBottomPresenter videoBookDetailBottomPresenter = (VideoBookDetailBottomPresenter) aCListenerS36S0300000_38.l1;
            videoBookDetailBottomPresenter.getClass();
            Aweme aweme = videoBookDetailBottomPresenter.c;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Triple<BookStruct, String, String> triple2 = videoBookDetailBottomPresenter.d;
            if (triple2 != null && (first = triple2.getFirst()) != null) {
                bookId = first.getBookId();
            } else {
                bookId = null;
            }
            BookDetailParams bookDetailFeedParam = ((VideoBookDetailFeedParam) videoBookDetailBottomPresenter.a.LJJIL()).getBookDetailFeedParam();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "book_bottom_bar_related_video");
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("book_id", bookId);
            C10EW.LIZ(eventMapBuilderNewBuilder, bookDetailFeedParam);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("book_bottom_bar_shoot_entrance_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "mobDetailBookBottomShootClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.de.VideoBookDetailBottomPresenter$bind$lambda$2$$inlined$setDebounceClickListener$default$1", "com_bytedance_ies_ugc_aweme_book_book_detail_VideoBookDetailBottomPresenter$bind$lambda$2$$inlined$setDebounceClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$10(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws UnsupportedEncodingException {
        Integer numLJIIIIZZ;
        aCListenerS36S0300000_38.getClass();
        C10CE c10ce = C10CE.LIZ;
        Context context = ((DuxButton) aCListenerS36S0300000_38.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C192426109t c192426109t = (C192426109t) aCListenerS36S0300000_38.l1;
        C19244810Ap c19244810Ap = c192426109t.LIZ;
        C10CJ c10cj = c192426109t.LJ;
        String str = c192426109t.LJFF;
        C10CJ c10cj2 = c192426109t.LJI;
        C19244810Ap c19244810Ap2 = (C19244810Ap) ((PadChannelLimitedTimeFreeVH) aCListenerS36S0300000_38.l2).a;
        String simpleName = null;
        if (c19244810Ap2 != null) {
            numLJIIIIZZ = c19244810Ap2.LJIIIIZZ();
        } else {
            numLJIIIIZZ = null;
        }
        c10ce.getClass();
        C10CE.LJIILIIL(context, c19244810Ap, c10cj, str, c10cj2, numLJIIIIZZ, null, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.vie.PadChannelLimitedTimeFreeVH$setData$7$3", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_viewholder_PadChannelLimitedTimeFreeVH$setData$7$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$11(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws UnsupportedEncodingException {
        Integer numLJIIIIZZ;
        aCListenerS36S0300000_38.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C10CE c10ce = C10CE.LIZ;
            Context context = ((DuxButton) aCListenerS36S0300000_38.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C192426109t c192426109t = (C192426109t) aCListenerS36S0300000_38.l1;
            C19244810Ap c19244810Ap = c192426109t.LIZ;
            C10CJ c10cj = c192426109t.LJ;
            String str = c192426109t.LJFF;
            C10CJ c10cj2 = c192426109t.LJI;
            C19244810Ap c19244810Ap2 = (C19244810Ap) ((PadChannelNewYearShowVH) aCListenerS36S0300000_38.l2).a;
            if (c19244810Ap2 != null) {
                numLJIIIIZZ = c19244810Ap2.LJIIIIZZ();
            } else {
                numLJIIIIZZ = null;
            }
            c10ce.getClass();
            C10CE.LJIILIIL(context, c19244810Ap, c10cj, str, c10cj2, numLJIIIIZZ, null, null);
            C109X.LIZLLL("PadChannelNewYearShowVH", "click cardContainer to living room");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.vie.PadChannelNewYearShowVH$setData$6$3", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_viewholder_PadChannelNewYearShowVH$setData$6$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$12(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws UnsupportedEncodingException {
        Integer numLJIIIIZZ;
        aCListenerS36S0300000_38.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C10CE c10ce = C10CE.LIZ;
            Context context = ((DuxButton) aCListenerS36S0300000_38.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C192426109t c192426109t = (C192426109t) aCListenerS36S0300000_38.l1;
            C19244810Ap c19244810Ap = c192426109t.LIZ;
            C10CJ c10cj = c192426109t.LJ;
            String str = c192426109t.LJFF;
            C10CJ c10cj2 = c192426109t.LJI;
            C19244810Ap c19244810Ap2 = (C19244810Ap) ((PadChannelNewYearShowVH) aCListenerS36S0300000_38.l2).a;
            if (c19244810Ap2 != null) {
                numLJIIIIZZ = c19244810Ap2.LJIIIIZZ();
            } else {
                numLJIIIIZZ = null;
            }
            c10ce.getClass();
            C10CE.LJIILIIL(context, c19244810Ap, c10cj, str, c10cj2, numLJIIIIZZ, null, null);
            C109X.LIZLLL("PadChannelNewYearShowVH", "click show button to living room");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.vie.PadChannelNewYearShowVH$setData$6$4", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_viewholder_PadChannelNewYearShowVH$setData$6$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        String simpleName;
        aCListenerS36S0300000_38.getClass();
        IRetrofit iRetrofit = AnchorApi.LIZ;
        int type = C19262910Ho.d.getTYPE();
        String id = ((AnchorCell) aCListenerS36S0300000_38.l0).getId();
        if (id == null) {
            id = "";
        }
        Task<AnchorDeleteHistoryResponse> anchorDeleteHistoryResponse = ((AnchorApi.RealApi) AnchorApi.LIZ.create(AnchorApi.RealApi.class)).getAnchorDeleteHistoryResponse(type, id, false);
        final C106T c106t = (C106T) aCListenerS36S0300000_38.l1;
        final C106T.c cVar = (C106T.c) aCListenerS36S0300000_38.l2;
        final AnchorCell anchorCell = (AnchorCell) aCListenerS36S0300000_38.l0;
        anchorDeleteHistoryResponse.continueWith(new Continuation() { // from class: X.106V
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (((BaseResponse) task.getResult()).status_code == 0) {
                    c106t.a.a.remove(cVar.getAdapterPosition());
                    c106t.a.notifyItemRemoved(cVar.getAdapterPosition());
                    c106t.a.notifyItemRangeChanged(cVar.getAdapterPosition(), c106t.a.a.size());
                    C106W c106w = c106t.b;
                    if (c106w != null) {
                        c106w.LLLILZ(anchorCell);
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.an.bin.ba.BaseItemViewBinder$DeleteItemViewHolder$bind$1", "com_ss_android_ugc_aweme_anchor_binder_base_BaseItemViewBinder$DeleteItemViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        Pair<Boolean, String> pair;
        Integer value;
        String str;
        MutableLiveData<Integer> mutableLiveData;
        C19460910yC c19460910yCLIZ;
        aCListenerS36S0300000_38.getClass();
        Map<Integer, String> map = C19460310y6.LIZ;
        User user = (User) aCListenerS36S0300000_38.l0;
        C19461010yD c19461010yD = ((C19461410yH) aCListenerS36S0300000_38.l1).LJ;
        String simpleName = null;
        if (c19461010yD != null && (c19460910yCLIZ = c19461010yD.LIZ()) != null) {
            pair = c19460910yCLIZ.LJ;
        } else {
            pair = null;
        }
        SelfFollowingRelationViewModel selfFollowingRelationViewModel = ((C19461410yH) aCListenerS36S0300000_38.l1).LJIILIIL;
        if (selfFollowingRelationViewModel != null && (mutableLiveData = selfFollowingRelationViewModel.B) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        C19460310y6.LJIJJLI(user, 1, pair, value);
        C19460210y5 c19460210y5 = ((C19461410yH) aCListenerS36S0300000_38.l1).LJFF;
        if (c19460210y5 != null) {
            str = c19460210y5.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "following")) {
            C19460310y6.LJJI("click");
        }
        SmartRouter.buildRoute(((C19461410yH) aCListenerS36S0300000_38.l1).LIZ.getContext(), ((FollowingListEntranceInfoStruct) aCListenerS36S0300000_38.l2).getEntranceCommonUrl()).open();
        C19461410yH c19461410yH = (C19461410yH) aCListenerS36S0300000_38.l1;
        c19461410yH.LJIIJJI(c19461410yH.LJIILL);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.re.blocks.SelfFollowingUserTextLabelBlock$setEntranceLabel$1$2", "com_ss_android_ugc_aweme_following_refactor_blocks_SelfFollowingUserTextLabelBlock$setEntranceLabel$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        String str;
        String strLIZ;
        String uid;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        String strLIZ5;
        String strLIZ6;
        aCListenerS36S0300000_38.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (str = ((MixStruct) aCListenerS36S0300000_38.l0).mixId) != null && str.length() > 0) {
            MixStruct mixStruct = (MixStruct) aCListenerS36S0300000_38.l0;
            C1699530uDc c1699530uDc = (C1699530uDc) aCListenerS36S0300000_38.l1;
            View view2 = (View) aCListenerS36S0300000_38.l2;
            String strLIZJ = C10Z3.LIZ().LIZJ();
            if (strLIZJ != null && strLIZJ.length() > 0 && (strLIZ = AnonymousClass0958.LIZ(strLIZJ, "mix_id", str)) != null) {
                User user = mixStruct.author;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                String strLIZ7 = AnonymousClass0958.LIZ(strLIZ, "user_id", uid);
                if (strLIZ7 != null && (strLIZ2 = AnonymousClass0958.LIZ(strLIZ7, "enter_from", "compilation_detail")) != null && (strLIZ3 = AnonymousClass0958.LIZ(strLIZ2, "mix_creation_enable", String.valueOf(CompilationCreationTipExperiment.LIZ().LIZ()))) != null && (strLIZ4 = AnonymousClass0958.LIZ(strLIZ3, "hybrid_sdk_version", "bullet")) != null && (strLIZ5 = AnonymousClass0958.LIZ(strLIZ4, "block_back_press", ProfileManager.VERSION)) != null && (strLIZ6 = AnonymousClass0958.LIZ(strLIZ5, "previous_page", c1699530uDc.LIZIZ.r9().LIZLLL)) != null) {
                    SmartRouter.buildRoute(view2.getContext(), strLIZ6).open();
                }
            }
            C1699330uDI.onVipCompilationActionEvent(mixStruct, "click", "profile", "edit");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ8 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ8);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.de.viewpresenter.CompilationDetailEditPresenter$bindMixInfo$2$1", "com_ss_android_ugc_aweme_mix_refactor_detail_viewpresenter_CompilationDetailEditPresenter$bindMixInfo$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$9(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws UnsupportedEncodingException {
        Integer numLJIIIIZZ;
        aCListenerS36S0300000_38.getClass();
        C10CE c10ce = C10CE.LIZ;
        Context context = ((DuxButton) aCListenerS36S0300000_38.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C192426109t c192426109t = (C192426109t) aCListenerS36S0300000_38.l1;
        C19244810Ap c19244810Ap = c192426109t.LIZ;
        C10CJ c10cj = c192426109t.LJ;
        String str = c192426109t.LJFF;
        C10CJ c10cj2 = c192426109t.LJI;
        C19244810Ap c19244810Ap2 = (C19244810Ap) ((PadChannelLimitedTimeFreeVH) aCListenerS36S0300000_38.l2).a;
        String simpleName = null;
        if (c19244810Ap2 != null) {
            numLJIIIIZZ = c19244810Ap2.LJIIIIZZ();
        } else {
            numLJIIIIZZ = null;
        }
        c10ce.getClass();
        C10CE.LJIILIIL(context, c19244810Ap, c10cj, str, c10cj2, numLJIIIIZZ, null, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.vie.PadChannelLimitedTimeFreeVH$setData$7$2", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_viewholder_PadChannelLimitedTimeFreeVH$setData$7$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        String second;
        String aid;
        String bookId;
        BookStruct first;
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS36S0300000_38.l0, 800L)) {
            VideoBookDetailBottomPresenter videoBookDetailBottomPresenter = (VideoBookDetailBottomPresenter) aCListenerS36S0300000_38.l1;
            Triple<BookStruct, String, String> triple = videoBookDetailBottomPresenter.d;
            if (triple != null) {
                second = triple.getSecond();
            } else {
                second = null;
            }
            String strLIZ = videoBookDetailBottomPresenter.LIZ(second, (VideoBookDetailFeedParam) ((VideoBookDetailBottomPresenter) aCListenerS36S0300000_38.l1).a.LJJIL());
            if (strLIZ != null) {
                C1031890cqm c1031890cqm = C1031890cqm.LIZIZ;
                Context context = ((ConstraintLayout) aCListenerS36S0300000_38.l2).getContext();
                VideoBookDetailBottomPresenter videoBookDetailBottomPresenter2 = (VideoBookDetailBottomPresenter) aCListenerS36S0300000_38.l1;
                Aweme aweme = videoBookDetailBottomPresenter2.c;
                String enterFrom = videoBookDetailBottomPresenter2.a.LJJIL().getEnterFrom();
                if (enterFrom == null) {
                    enterFrom = "book_detail";
                }
                c1031890cqm.openBookDetail(context, strLIZ, aweme, enterFrom, false, new ALambdaS922S0100000_38((VideoBookDetailBottomPresenter) aCListenerS36S0300000_38.l1, 24));
                VideoBookDetailBottomPresenter videoBookDetailBottomPresenter3 = (VideoBookDetailBottomPresenter) aCListenerS36S0300000_38.l1;
                videoBookDetailBottomPresenter3.getClass();
                Aweme aweme2 = videoBookDetailBottomPresenter3.c;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                Triple<BookStruct, String, String> triple2 = videoBookDetailBottomPresenter3.d;
                if (triple2 != null && (first = triple2.getFirst()) != null) {
                    bookId = first.getBookId();
                } else {
                    bookId = null;
                }
                BookDetailParams bookDetailFeedParam = ((VideoBookDetailFeedParam) videoBookDetailBottomPresenter3.a.LJJIL()).getBookDetailFeedParam();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "book_bottom_bar_related_video");
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                eventMapBuilderNewBuilder.appendParam("book_id", bookId);
                C10EW.LIZ(eventMapBuilderNewBuilder, bookDetailFeedParam);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("book_detail_page_entrance_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "mobDetailBookBottomBarClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.de.VideoBookDetailBottomPresenter$bind$$inlined$setDebounceClickListener$default$1", "com_bytedance_ies_ugc_aweme_book_book_detail_VideoBookDetailBottomPresenter$bind$$inlined$setDebounceClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws JSONException {
        String simpleName;
        if (Intrinsics.areEqual(((C192323105u) aCListenerS36S0300000_38.l0).a, "enter_page")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
            eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
            eventMapBuilderNewBuilder.appendParam("game_name", ((AnchorCell) aCListenerS36S0300000_38.l1).LIZJ());
            eventMapBuilderNewBuilder.appendParam("game_id", ((AnchorCell) aCListenerS36S0300000_38.l1).getId());
            eventMapBuilderNewBuilder.appendParam("position", ((C192323105u) aCListenerS36S0300000_38.l0).a);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("gc_label_game_add", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.anchor.binder.game.GameItemViewBinder", "com.ss.android.ugc.aweme.anchor.binder.game.GameItemViewBinder$GameHolder$bind$1", "com_ss_android_ugc_aweme_anchor_binder_game_GameItemViewBinder$GameHolder$bind$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", ((AnchorCell) aCListenerS36S0300000_38.l1).getId());
            jSONObject.put("name", ((AnchorCell) aCListenerS36S0300000_38.l1).LIZJ());
            jSONObject.put("icon", ((AnchorCell) aCListenerS36S0300000_38.l1).LIZ());
            jSONObject.put(MiPushMessage.KEY_TITLE, ((AnchorCell) aCListenerS36S0300000_38.l1).LIZJ());
            jSONObject.put(MiPushMessage.KEY_DESC, ((AnchorCell) aCListenerS36S0300000_38.l1).LIZIZ());
            jSONObject.put(MiPushMessage.KEY_EXTRA, ((AnchorCell) aCListenerS36S0300000_38.l1).getExtra());
            jSONObject.put("keyword", ((AnchorCell) aCListenerS36S0300000_38.l1).LIZJ());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.an.bin.gam.GameItemViewBinder$GameHolder$bind$1", "com_ss_android_ugc_aweme_anchor_binder_game_GameItemViewBinder$GameHolder$bind$1__onClick$___twin___", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        GameAnchorUtils.LIZ.getClass();
        String strLIZLLL = GameAnchorUtils.LIZLLL();
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        renamedArrayMap.put("anchor_content", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C1340550ksc.LIZ.getClass();
        try {
            jSONObject.put("url", C1340550ksc.LIZLLL(strLIZLLL, renamedArrayMap));
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.an.bin.gam.GameItemViewBinder$GameHolder$bind$1", "com_ss_android_ugc_aweme_anchor_binder_game_GameItemViewBinder$GameHolder$bind$1__onClick$___twin___", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e2);
        }
        if (!TextUtils.isEmpty(((AnchorCell) aCListenerS36S0300000_38.l1).LIZJ())) {
            GameAnchorUtils gameAnchorUtils = GameAnchorUtils.LIZ;
            String id = ((AnchorCell) aCListenerS36S0300000_38.l1).getId();
            String str = "";
            if (id == null) {
                id = "";
            }
            String strLIZJ = ((AnchorCell) aCListenerS36S0300000_38.l1).LIZJ();
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            gameAnchorUtils.getClass();
            EventBusWrapper.post(new C16YH(new AnchorTransData("user_click", AnchorBusinessType.GAME.getTYPE(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str, "", 1, id, null, null)));
        }
        C106W c106w = ((C192325105w) aCListenerS36S0300000_38.l2).b;
        if (c106w != null) {
            c106w.closeAnchorBaseActivity();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.an.bin.gam.GameItemViewBinder$GameHolder$bind$1", "com_ss_android_ugc_aweme_anchor_binder_game_GameItemViewBinder$GameHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        Aweme aweme;
        String str;
        List<? extends Aweme> mutableList;
        String uid;
        String secUid;
        String aid;
        String uid2;
        String secUid2;
        int enterpriseType;
        String str2;
        C19358510hg c19358510hg = (C19358510hg) aCListenerS36S0300000_38.l0;
        SmartImageView smartImageView = (SmartImageView) aCListenerS36S0300000_38.l1;
        Aweme aweme2 = (Aweme) aCListenerS36S0300000_38.l2;
        c19358510hg.getClass();
        String simpleName = null;
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(c19358510hg.getContext(), R.string.network_unavailable).show();
        } else {
            C19360210hx c19360210hx = c19358510hg.q;
            if (c19360210hx != null) {
                aweme = c19360210hx.LIZJ;
            } else {
                aweme = null;
            }
            RelationItemViewMobParams mobParams = c19358510hg.getMobParams();
            if (mobParams != null) {
                str = mobParams.LJIIIIZZ;
            } else {
                str = null;
            }
            AlienCardClickEventType alienCardClickEventType = AlienCardClickEventType.COMMON_ENTER_CARD;
            C1675200taN.LIZIZ(aweme, str, "click_aweme", alienCardClickEventType);
            List<? extends Aweme> list = c19358510hg.o;
            if (list != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                mutableList = null;
            }
            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
            User user = c19358510hg.getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            User user2 = c19358510hg.getUser();
            if (user2 != null) {
                secUid = user2.getSecUid();
            } else {
                secUid = null;
            }
            C562600LvD.LIZ = c19512111Fk.getAwemeModel(mutableList, uid, secUid, false);
            Bundle bundle = new Bundle();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            bundle.putString("id", aid);
            bundle.putString("video_from", "from_rec_large_card");
            bundle.putInt("video_type", 0);
            User user3 = c19358510hg.getUser();
            if (user3 != null) {
                uid2 = user3.getUid();
            } else {
                uid2 = null;
            }
            bundle.putString("userid", uid2);
            User user4 = c19358510hg.getUser();
            if (user4 != null) {
                secUid2 = user4.getSecUid();
            } else {
                secUid2 = null;
            }
            bundle.putString("sec_userid", secUid2);
            if (aweme2 != null) {
                enterpriseType = aweme2.getEnterpriseType();
            } else {
                enterpriseType = 0;
            }
            bundle.putInt("profile_enterprise_type", enterpriseType);
            bundle.putString("refer", "others_homepage");
            bundle.putInt("from_post_list", 1);
            RelationItemViewMobParams mobParams2 = c19358510hg.getMobParams();
            if (mobParams2 != null) {
                str2 = mobParams2.LJJII;
            } else {
                str2 = null;
            }
            bundle.putString("card_type", str2);
            HashMap map = new HashMap();
            map.put("is_next_card", ProfileManager.VERSION);
            map.put("item_source", "big_card");
            bundle.putSerializable("feed_param_log_extra", map);
            HashMap map2 = new HashMap();
            map2.put("previous_recommend_reason", c19358510hg.p);
            bundle.putSerializable("feed_param_extra", map2);
            if (smartImageView == null) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(C0WV9.LIZ(c19358510hg.getContext()), "aweme://aweme/detail/");
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
            } else {
                C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(smartImageView, smartImageView.getWidth(), smartImageView.getHeight());
                Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(C0WV9.LIZ(c19358510hg.getContext()), "aweme://aweme/detail/");
                smartRouteBuildRoute2.withParam(bundle);
                smartRouteBuildRoute2.withBundleAnimation(c1eaqLIZ.toBundle());
                smartRouteBuildRoute2.open();
            }
            RelationItemViewMobParams mobParams3 = c19358510hg.getMobParams();
            if (mobParams3 != null) {
                C19363210iR.LIZIZ.LIZIZ(c19358510hg.getUser(), mobParams3, 0);
            }
            C1675200taN.LIZIZ(aweme2, null, "enter_video", alienCardClickEventType);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.singleuser.MateSingleUserCollectionView$bindAwemeCover$1", "com_ss_android_ugc_aweme_bigcard_mate_singleuser_MateSingleUserCollectionView$bindAwemeCover$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS36S0300000_38 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS36S0300000_38.LIZ$3(Y.ACListenerS36S0300000_38, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public static void LIZ$4(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        ?? r3;
        String string;
        String simpleName;
        String uid = ((User) aCListenerS36S0300000_38.l0).getUid();
        String secUid = ((User) aCListenerS36S0300000_38.l0).getSecUid();
        boolean zCanBeSearchedByPhoneNumberEnable = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().canBeSearchedByPhoneNumberEnable();
        if (zCanBeSearchedByPhoneNumberEnable && ((IMUser) aCListenerS36S0300000_38.l1).isRedPhoneNumber()) {
            r3 = 1;
        } else {
            r3 = 0;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C19405810pJ) aCListenerS36S0300000_38.l2).itemView.getContext(), "//user/profile");
        smartRouteBuildRoute.withParam("enter_from", ((C19405810pJ) aCListenerS36S0300000_38.l2).r);
        smartRouteBuildRoute.withParam("uid", uid);
        smartRouteBuildRoute.withParam("sec_user_id", secUid);
        smartRouteBuildRoute.withParam("second_previous_page", ((C19405810pJ) aCListenerS36S0300000_38.l2).q);
        smartRouteBuildRoute.withParam("profile_enterprise_type", ((User) aCListenerS36S0300000_38.l0).getCommerceUserLevel());
        smartRouteBuildRoute.withParam("is_from_phone_number", (int) r3);
        if (r3 != 0) {
            string = ((C19405810pJ) aCListenerS36S0300000_38.l2).itemView.getContext().getString(R.string.__res_0x7f116ffd);
        } else {
            string = "";
        }
        smartRouteBuildRoute.withParam("previous_recommend_reason", string);
        smartRouteBuildRoute.open();
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJLI = ((User) aCListenerS36S0300000_38.l0).getUid();
        C19405810pJ c19405810pJ = (C19405810pJ) aCListenerS36S0300000_38.l2;
        String str = c19405810pJ.r;
        enterPersonalDetailEvent.LIZJ = str;
        enterPersonalDetailEvent.LLIIJI = str;
        enterPersonalDetailEvent.LJJLIIIJLLLLLLLZ = c19405810pJ.q;
        enterPersonalDetailEvent.LJJLIIIJLJLI = "1044";
        enterPersonalDetailEvent.LLFZ = String.valueOf(c19405810pJ.s);
        if (zCanBeSearchedByPhoneNumberEnable) {
            enterPersonalDetailEvent.LLILLL = Boolean.valueOf((boolean) r3);
        }
        enterPersonalDetailEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.FriendsSearchAdapter$ViewHolder$2", "com_ss_android_ugc_aweme_following_FriendsSearchAdapter$ViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$6(Y.ACListenerS36S0300000_38 r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS36S0300000_38.LIZ$6(Y.ACListenerS36S0300000_38, android.view.View):void");
    }

    public static void LIZ$7(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) {
        String strLIZ;
        String uid;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        String uid2;
        String strLIZ5;
        String strLIZ6;
        String strLIZ7;
        String strLIZ8;
        String strLIZ9;
        aCListenerS36S0300000_38.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (C1694890u68.LIZJ((MixStruct) aCListenerS36S0300000_38.l0)) {
                DuxToast.showText(((View) aCListenerS36S0300000_38.l1).getContext(), "暂不支持编辑该合集，请前往PC端操作");
            } else {
                String str = ((MixStruct) aCListenerS36S0300000_38.l0).mixId;
                if (str != null && str.length() > 0) {
                    MixStruct mixStruct = (MixStruct) aCListenerS36S0300000_38.l0;
                    C1699530uDc c1699530uDc = (C1699530uDc) aCListenerS36S0300000_38.l2;
                    View view2 = (View) aCListenerS36S0300000_38.l1;
                    if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
                        String strLIZJ = C10Z3.LIZ().LIZJ();
                        if (strLIZJ != null && strLIZJ.length() > 0 && (strLIZ4 = AnonymousClass0958.LIZ(strLIZJ, "mix_id", str)) != null) {
                            User user = mixStruct.author;
                            if (user != null) {
                                uid2 = user.getUid();
                            } else {
                                uid2 = null;
                            }
                            String strLIZ10 = AnonymousClass0958.LIZ(strLIZ4, "user_id", uid2);
                            if (strLIZ10 != null && (strLIZ5 = AnonymousClass0958.LIZ(strLIZ10, "enter_from", "compilation_detail")) != null && (strLIZ6 = AnonymousClass0958.LIZ(strLIZ5, "mix_creation_enable", String.valueOf(CompilationCreationTipExperiment.LIZ().LIZ()))) != null && (strLIZ7 = AnonymousClass0958.LIZ(strLIZ6, "hybrid_sdk_version", "bullet")) != null && (strLIZ8 = AnonymousClass0958.LIZ(strLIZ7, "block_back_press", ProfileManager.VERSION)) != null && (strLIZ9 = AnonymousClass0958.LIZ(strLIZ8, "previous_page", c1699530uDc.LIZIZ.r9().LIZLLL)) != null) {
                                SmartRouter.buildRoute(view2.getContext(), strLIZ9).open();
                            }
                        }
                    } else {
                        String strLIZIZ = C10Z3.LIZ().LIZIZ();
                        if (strLIZIZ != null && strLIZIZ.length() > 0 && (strLIZ = AnonymousClass0958.LIZ(strLIZIZ, "mix_id", str)) != null) {
                            User user2 = mixStruct.author;
                            if (user2 != null) {
                                uid = user2.getUid();
                            } else {
                                uid = null;
                            }
                            String strLIZ11 = AnonymousClass0958.LIZ(strLIZ, "user_id", uid);
                            if (strLIZ11 != null && (strLIZ2 = AnonymousClass0958.LIZ(strLIZ11, "enter_from", "compilation_detail")) != null && (strLIZ3 = AnonymousClass0958.LIZ(strLIZ2, "previous_page", c1699530uDc.LIZIZ.r9().LIZLLL)) != null) {
                                SmartRouter.buildRoute(view2.getContext(), strLIZ3).open();
                            }
                        }
                    }
                    C1699330uDI.onVipCompilationActionEvent(mixStruct, "click", "profile", "edit");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ12 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS36S0300000_38.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ12);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.de.viewpresenter.CompilationDetailEditPresenter$bindMixInfo$1$1", "com_ss_android_ugc_aweme_mix_refactor_detail_viewpresenter_CompilationDetailEditPresenter$bindMixInfo$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$13(ACListenerS36S0300000_38 aCListenerS36S0300000_38, View view) throws JSONException {
        String str;
        String str2;
        String aid;
        String aid2;
        String requestId;
        Object objValueOf;
        String str3;
        String str4;
        C19283710Po c19283710Po = (C19283710Po) aCListenerS36S0300000_38.l0;
        EndorsementInfo endorsementInfo = (EndorsementInfo) aCListenerS36S0300000_38.l1;
        User user = (User) aCListenerS36S0300000_38.l2;
        c19283710Po.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            String str5 = ProfileManager.VERSION;
            String str6 = "personal_homepage";
            if (endorsementInfo.getEndorsementType() == 1) {
                Room roomLJII = LiveAdOuterService.LJIIL().LJII();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("value", endorsementInfo.getAction());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.pan32", "lclfoend2", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                C19348710g6 c19348710g6 = new C19348710g6();
                if (c19283710Po.LJJJJLL() != null) {
                    c19348710g6 = c19283710Po.LJJJJLL();
                }
                EventMapBuilder eventMapBuilderLJJLJ = C19283710Po.LJJLJ(user);
                eventMapBuilderLJJLJ.appendParam("author_id", user.getUid());
                if (c19283710Po.LJJJLIIL()) {
                    str2 = "personal_homepage";
                } else {
                    str2 = "others_homepage";
                }
                eventMapBuilderLJJLJ.appendParam("enter_from", str2);
                eventMapBuilderLJJLJ.appendParam("link_type", endorsementInfo.getLinkType());
                eventMapBuilderLJJLJ.appendParam("label_type", "corporate_label");
                Aweme aweme = c19348710g6.LIZIZ;
                String strValueOf = "";
                if (aweme == null || aweme.getAid() == null) {
                    aid = "";
                } else {
                    aid = c19348710g6.LIZIZ.getAid();
                }
                eventMapBuilderLJJLJ.appendParam("group_id", aid);
                eventMapBuilderLJJLJ.appendParam("extra_ad_type", C1084570eDk.LIZ(c19348710g6.LIZIZ));
                eventMapBuilderLJJLJ.appendParam("relation_tag", user.getFollowStatus());
                eventMapBuilderLJJLJ.appendParam("ad_info", C10T0.LIZ(c19348710g6.LIZIZ));
                Aweme aweme2 = c19348710g6.LIZIZ;
                if (aweme2 == null || aweme2.getAid() == null) {
                    aid2 = "";
                } else {
                    aid2 = c19348710g6.LIZIZ.getAid();
                }
                eventMapBuilderLJJLJ.appendParam("group_id", aid2);
                eventMapBuilderLJJLJ.appendParam("personal_enter_page", c19283710Po.getPreviousPage());
                eventMapBuilderLJJLJ.appendParam("related_component", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                Aweme aweme3 = c19348710g6.LIZIZ;
                if (aweme3 == null || aweme3.getRequestId() == null) {
                    requestId = "";
                } else {
                    requestId = c19348710g6.LIZIZ.getRequestId();
                }
                eventMapBuilderLJJLJ.appendParam("request_id", requestId);
                if (roomLJII == null) {
                    objValueOf = "";
                } else {
                    objValueOf = Long.valueOf(roomLJII.getId());
                }
                eventMapBuilderLJJLJ.appendParam("room_id", objValueOf);
                eventMapBuilderLJJLJ.appendParam("enter_from_merge", c19348710g6.LJIJ);
                if (roomLJII != null) {
                    strValueOf = String.valueOf(roomLJII.getOwnerUserIdString());
                }
                eventMapBuilderLJJLJ.appendParam("anchor_id", strValueOf);
                eventMapBuilderLJJLJ.appendParam("enter_method", "click_link");
                eventMapBuilderLJJLJ.appendParam("action_type", "click");
                eventMapBuilderLJJLJ.appendParam("role_id", EnterpriseServiceImpl.LJJJJLL().LIZJ(user));
                if (!C192374107t.LIZJ(user)) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                eventMapBuilderLJJLJ.appendParam("is_enterprise", str3);
                if (!C192374107t.LIZ(user, "Employee")) {
                    str5 = "0";
                }
                eventMapBuilderLJJLJ.appendParam("is_employee", str5);
                Aweme aweme4 = c19348710g6.LIZIZ;
                if (aweme4 != null && aweme4.getLiveRoom() != null) {
                    str4 = "live";
                } else {
                    str4 = UGCMonitor.TYPE_VIDEO;
                }
                eventMapBuilderLJJLJ.appendParam("scene_channel", str4);
                eventMapBuilderLJJLJ.appendParam("to_user_id", user.getUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_link", eventMapBuilderLJJLJ.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "logClickForEndorsement", "(Lcom/ss/android/ugc/aweme/profile/model/EndorsementInfo;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
            }
            if (endorsementInfo.getEndorsementType() == 2) {
                EventMapBuilder eventMapBuilderLJJLJ2 = C19283710Po.LJJLJ(user);
                if (AccountProxyService.userService().isMe(user.getUid())) {
                    str = "personal_homepage";
                } else {
                    str = "others_homepage";
                }
                eventMapBuilderLJJLJ2.appendParam("enter_from", str);
                eventMapBuilderLJJLJ2.appendParam("link_type", endorsementInfo.getLinkType());
                eventMapBuilderLJJLJ2.appendParam("label_type", "personal_info_label");
                eventMapBuilderLJJLJ2.appendParam("author_id", user.getUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_link", eventMapBuilderLJJLJ2.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "logClickForEndorsement", "(Lcom/ss/android/ugc/aweme/profile/model/EndorsementInfo;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
            }
            if (endorsementInfo.getEndorsementType() == 5) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                if (!AccountProxyService.userService().isMe(user.getUid())) {
                    str6 = "others_homepage";
                }
                eventMapBuilder.appendParam("enter_from", str6);
                eventMapBuilder.appendParam("relation_label_type", "loyal_fans");
                eventMapBuilder.appendParam("author_id", user.getUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_label_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "logClickForEndorsement", "(Lcom/ss/android/ugc/aweme/profile/model/EndorsementInfo;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
            }
            SmartRouter.buildRoute(c19283710Po.LJJIJIIJI(), endorsementInfo.getAction()).open();
        }
    }

    public ACListenerS36S0300000_38(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS36S0300000_38(android.view.View r2, com.ss.android.ugc.aweme.feed.model.MixStruct r3, X.C1699530uDc r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            int r5 = 7 - r5
            if (r5 == 0) goto L11
            r0 = r1
            r0.l0 = r3
            r0.l1 = r4
            r0.l2 = r2
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            r0.l2 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS36S0300000_38.<init>(android.view.View, com.ss.android.ugc.aweme.feed.model.MixStruct, X.0uDc, int):void");
    }
}
