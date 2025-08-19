package Y;

import X.AbstractC399120Fe7;
import X.C026R;
import X.C08ML;
import X.C08NA;
import X.C08PU;
import X.C08QH;
import X.C08RW;
import X.C08T4;
import X.C0DE8;
import X.C0SV0;
import X.C0XNL;
import X.C1096410eWq;
import X.C1217500hg9;
import X.C1217520hgB;
import X.C1373505Ja;
import X.C1396110mKE;
import X.C2148908Ng;
import X.C2149708No;
import X.C2151408Of;
import X.C2152108Om;
import X.C2176708Xy;
import X.C2205308dk;
import X.C2205408dl;
import X.C2220108g8;
import X.C2224508gq;
import X.C2224708gs;
import X.C340670DHa;
import X.C348670Dew;
import X.C348680Dex;
import X.C348690Dey;
import X.C348700Dez;
import X.C362800E4d;
import X.C870380XyT;
import X.InterfaceC1217560hgF;
import X.InterfaceC1306000jyt;
import X.InterfaceC2148808Nf;
import X.InterfaceC2151308Oe;
import X.InterfaceC21579719Qq;
import X.InterfaceC2164808Tj;
import X.InterfaceC2222108gS;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner.SimpleCarouselIndicator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.productlist.dto.ProductItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchTextCopyViewHolder;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.MovieSource;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.PoiWord;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyItem;
import com.ss.android.ugc.aweme.feed.ui.SearchRelatedViewLayout;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.DiscoverEmoticonViewHolder;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiListAdapter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.mall.model.MallFilterStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.NovelCollectStruct;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenDetailFeedPanel;
import com.ss.android.ugc.aweme.tools.infini.brush.ui.BrushListAdapter;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewHistoryTextAdapter;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewTextTemplateAdapter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.android.editor.components.base.resourceview.ResourceListAdapter;
import defpackage.v2;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class ACListenerS3S0201000_4 implements View.OnClickListener {
    public final int $t;
    public int i2;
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
        }
    }

    public static final void onClick$0(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$0(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$1(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$10(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$10(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$11(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$11(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$12(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$12(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$13(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$13(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$14(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$14(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$15(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$15(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$16(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$16(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$17(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$17(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$18(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$18(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$19(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$19(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$2(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$20(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$20(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$21(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$21(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$22(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$22(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$23(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$23(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$24(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$24(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$25(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$25(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$26(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$26(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$3(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$3(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$4(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$4(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$5(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$5(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$6(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$6(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$7(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$7(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$8(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$8(aCListenerS3S0201000_4, view);
        }
    }

    public static final void onClick$9(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS3S0201000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0201000_4.class.getName());
            LIZ$9(aCListenerS3S0201000_4, view);
        }
    }

    public static void LIZ$0(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        InterfaceC1217560hgF interfaceC1217560hgF = ((C1217500hg9) aCListenerS3S0201000_4.l0).y;
        int i = aCListenerS3S0201000_4.i2;
        EpisodeData episodeData = (EpisodeData) aCListenerS3S0201000_4.l1;
        Intrinsics.checkNotNull(episodeData);
        interfaceC1217560hgF.h5(i, episodeData);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ada.SearchEpisodeAdapter$onBindBasicViewHolder$2", "com_ss_android_ugc_aweme_discover_mixfeed_adapter_SearchEpisodeAdapter$onBindBasicViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        InterfaceC1217560hgF interfaceC1217560hgF = ((C1217520hgB) aCListenerS3S0201000_4.l0).y;
        int i = aCListenerS3S0201000_4.i2;
        EpisodeData episodeData = (EpisodeData) aCListenerS3S0201000_4.l1;
        Intrinsics.checkNotNull(episodeData);
        interfaceC1217560hgF.h5(i, episodeData);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ada.SearchSeriesEpisodeAdapter$onBindBasicViewHolder$1", "com_ss_android_ugc_aweme_discover_mixfeed_adapter_SearchSeriesEpisodeAdapter$onBindBasicViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        InterfaceC21579719Qq interfaceC21579719Qq;
        C08ML listener = ((SearchRelatedViewLayout) aCListenerS3S0201000_4.l0).getListener();
        String simpleName = null;
        if (listener != null) {
            List list = (List) aCListenerS3S0201000_4.l1;
            if (list != null) {
                interfaceC21579719Qq = (InterfaceC21579719Qq) CollectionsKt___CollectionsKt.getOrNull(list, aCListenerS3S0201000_4.i2);
            } else {
                interfaceC21579719Qq = null;
            }
            listener.LIZ(interfaceC21579719Qq, aCListenerS3S0201000_4.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.SearchRelatedViewLayout$getSearchRelatedView$textView$1$1", "com_ss_android_ugc_aweme_feed_ui_SearchRelatedViewLayout$getSearchRelatedView$textView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        ((C2152108Om) aCListenerS3S0201000_4.l0).a.LIZ((HotSearchItem) aCListenerS3S0201000_4.l1, aCListenerS3S0201000_4.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.lis.HotSpotListHeaderAdapter$HeaderViewHolder$bind$1", "com_ss_android_ugc_aweme_hotspot_list_HotSpotListHeaderAdapter$HeaderViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        aCListenerS3S0201000_4.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Emoji emoji = (Emoji) aCListenerS3S0201000_4.l0;
            if (emoji != null) {
                ((DiscoverEmoticonViewHolder) aCListenerS3S0201000_4.l1).a.LJ(aCListenerS3S0201000_4.i2, view, emoji);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.searchemoji.DiscoverEmoticonViewHolder$bind$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_feature_searchemoji_DiscoverEmoticonViewHolder$bind$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        C08NA c08na = (C08NA) aCListenerS3S0201000_4.l0;
        if (c08na != null) {
            c08na.LIZ(((C2149708No) aCListenerS3S0201000_4.l1).b, aCListenerS3S0201000_4.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.al.pag.PictureViewHolder$bind$1", "com_ss_android_ugc_aweme_poi_album_page_PictureViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        InterfaceC2151308Oe interfaceC2151308Oe = ((C2151408Of) aCListenerS3S0201000_4.l0).b;
        if (interfaceC2151308Oe != null) {
            Intrinsics.checkNotNull(view);
            interfaceC2151308Oe.LJLJJI(view, (MallFilterStruct) aCListenerS3S0201000_4.l1, aCListenerS3S0201000_4.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ma.fi.PoiMallFilterItemViewHolder$bindData$1", "com_ss_android_ugc_aweme_poi_mall_filter_PoiMallFilterItemViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        ((C348680Dex) aCListenerS3S0201000_4.l0).LIZIZ(aCListenerS3S0201000_4.i2, (C348690Dey) aCListenerS3S0201000_4.l1);
        SkuViewModel.hl1(((C348680Dex) aCListenerS3S0201000_4.l0).a, "click_fxh_button_sku", new Pair[0], null, null, null, 28);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.SkuInstallmentItemView$setCanSelectStatus$1", "com_bytedance_android_ec_common_impl_sku_view_SkuInstallmentItemView$setCanSelectStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        InterfaceC2164808Tj interfaceC2164808Tj = ((ResourceListAdapter) aCListenerS3S0201000_4.l0).c;
        if (interfaceC2164808Tj != null) {
            interfaceC2164808Tj.LIZ((C0SV0) aCListenerS3S0201000_4.l1, aCListenerS3S0201000_4.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.ba.resourceview.ResourceListAdapter$onBindViewHolder$2", "com_ss_ugc_android_editor_components_base_resourceview_ResourceListAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        ((C348670Dew) aCListenerS3S0201000_4.l0).LIZIZ(aCListenerS3S0201000_4.i2, (C348700Dez) aCListenerS3S0201000_4.l1);
        SkuViewModel.hl1(((C348670Dew) aCListenerS3S0201000_4.l0).a, "click_fxh_button_sku", new Pair[0], null, null, null, 28);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.SkuInstallmentOptimizeItemView$setCanSelectStatus$1", "com_bytedance_android_ec_common_impl_sku_view_SkuInstallmentOptimizeItemView$setCanSelectStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        if (((SimpleCarouselIndicator) aCListenerS3S0201000_4.l0).getDotsClickable() && aCListenerS3S0201000_4.i2 < ((InterfaceC2222108gS) aCListenerS3S0201000_4.l1).getCount()) {
            ((InterfaceC2222108gS) aCListenerS3S0201000_4.l1).setCurrentItem(aCListenerS3S0201000_4.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.pag.lis.ban.SimpleCarouselIndicator$addDot$2", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_page_list_banner_SimpleCarouselIndicator$addDot$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        ((C362800E4d) aCListenerS3S0201000_4.l0).b.LIZIZ((ProductItem) aCListenerS3S0201000_4.l1, aCListenerS3S0201000_4.i2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.productlist.ProductListAdapter$onBindViewHolder$3", "com_bytedance_android_shopping_anchorv4_productlist_ProductListAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        C340670DHa c340670DHa = (C340670DHa) aCListenerS3S0201000_4.l0;
        C0DE8 c0de8 = c340670DHa.c;
        if (c0de8 != null) {
            int i = aCListenerS3S0201000_4.i2;
            c340670DHa.LIZ(c0de8, "pic", String.valueOf(i), (Promotion) aCListenerS3S0201000_4.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.WindowNodeView$bindImages$1$1", "com_bytedance_android_shopping_feed_resourcecard_view_WindowNodeView$bindImages$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View it) {
        String simpleName;
        InterfaceC2148808Nf interfaceC2148808Nf = ((C2148908Ng) aCListenerS3S0201000_4.l0).b;
        if (interfaceC2148808Nf != null) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            interfaceC2148808Nf.LLLJL(it, (com.bytedance.locallife.poi.view.mall.model.MallFilterStruct) aCListenerS3S0201000_4.l1, aCListenerS3S0201000_4.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
                sb.append(',');
                if (it == null) {
                    simpleName = null;
                } else {
                    simpleName = it.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.v.ma.fi.PoiMallFilterItemViewHolder$bindData$1", "com_bytedance_locallife_poi_view_mall_filter_PoiMallFilterItemViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        ((C2176708Xy) aCListenerS3S0201000_4.l0).b.oq(aCListenerS3S0201000_4.i2, (MovieSource) aCListenerS3S0201000_4.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.epi.ui.CardListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_discover_ui_episode_ui_CardListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        aCListenerS3S0201000_4.getClass();
        if (NetworkUtils.isNetworkAvailable(ViewUtils.getActivity(view))) {
            C2224508gq c2224508gq = (C2224508gq) aCListenerS3S0201000_4.l0;
            NovelCollectStruct novelCollectStruct = (NovelCollectStruct) aCListenerS3S0201000_4.l1;
            int i = aCListenerS3S0201000_4.i2;
            c2224508gq.getClass();
            C2224508gq.LLLLZLLLI(novelCollectStruct, "click_book", i);
            SmartRouter.buildRoute(view.getContext(), ((NovelCollectStruct) aCListenerS3S0201000_4.l1).getItemSchema()).open();
            EventBusWrapper.post(new C08T4());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ada.ComicCollectAdapter$onBindBasicViewHolder$1$1", "com_ss_android_ugc_aweme_favorites_adapter_ComicCollectAdapter$onBindBasicViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        aCListenerS3S0201000_4.getClass();
        if (NetworkUtils.isNetworkAvailable(ViewUtils.getActivity(view))) {
            ((C2224708gs) aCListenerS3S0201000_4.l0).LLLLZIL((NovelCollectStruct) aCListenerS3S0201000_4.l1, "click_book", aCListenerS3S0201000_4.i2 + 1);
            SmartRouter.buildRoute(view.getContext(), ((NovelCollectStruct) aCListenerS3S0201000_4.l1).getItemSchema()).open();
            EventBusWrapper.post(new C08T4());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ada.NovelCollectAdapter$onBindBasicViewHolder$1$1", "com_ss_android_ugc_aweme_favorites_adapter_NovelCollectAdapter$onBindBasicViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        DanmuEmojiListAdapter danmuEmojiListAdapter = (DanmuEmojiListAdapter) aCListenerS3S0201000_4.l0;
        int i = danmuEmojiListAdapter.c;
        danmuEmojiListAdapter.c = ((C08RW) aCListenerS3S0201000_4.l1).getAdapterPosition();
        if (i != -1) {
            DanmuEmojiListAdapter danmuEmojiListAdapter2 = (DanmuEmojiListAdapter) aCListenerS3S0201000_4.l0;
            danmuEmojiListAdapter2.notifyItemRangeChanged(i, 1, danmuEmojiListAdapter2.e);
        }
        DanmuEmojiListAdapter danmuEmojiListAdapter3 = (DanmuEmojiListAdapter) aCListenerS3S0201000_4.l0;
        danmuEmojiListAdapter3.notifyItemRangeChanged(danmuEmojiListAdapter3.c, 1, danmuEmojiListAdapter3.e);
        DanmuEmojiListAdapter danmuEmojiListAdapter4 = (DanmuEmojiListAdapter) aCListenerS3S0201000_4.l0;
        danmuEmojiListAdapter4.d = false;
        danmuEmojiListAdapter4.a.invoke(Integer.valueOf(aCListenerS3S0201000_4.i2));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.danmuemojipage.DanmuEmojiListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_im_business_danmuemojipage_DanmuEmojiListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        AbstractC399120Fe7 abstractC399120Fe7;
        aCListenerS3S0201000_4.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            if (((C08QH) aCListenerS3S0201000_4.l0).isClickEnable() && ((abstractC399120Fe7 = (AbstractC399120Fe7) aCListenerS3S0201000_4.l1) == null || abstractC399120Fe7.LIZJ(aCListenerS3S0201000_4.i2))) {
                ((C08QH) aCListenerS3S0201000_4.l0).setChecked(aCListenerS3S0201000_4.i2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.com.ui.di.per.GroupPermissionBottomSheetDialog$ItemViewHolder$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_common_ui_dialog_permission_GroupPermissionBottomSheetDialog$ItemViewHolder$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        aCListenerS3S0201000_4.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt((ViewGroup) aCListenerS3S0201000_4.l0, aCListenerS3S0201000_4.i2);
            ((ViewGroup) aCListenerS3S0201000_4.l0).addView(((TeenDetailFeedPanel) aCListenerS3S0201000_4.l1).LLIIII(), aCListenerS3S0201000_4.i2);
            ((TeenDetailFeedPanel) aCListenerS3S0201000_4.l1).LLILZ().setVisibility(8);
            InterfaceC1306000jyt interfaceC1306000jytLLIIIL = ((TeenDetailFeedPanel) aCListenerS3S0201000_4.l1).LLIIIL();
            if (interfaceC1306000jytLLIIIL != null) {
                interfaceC1306000jytLLIIIL.LIZJ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.det2.ui.fra.TeenDetailFeedPanel$replaceBottomSpaceView$2", "com_ss_android_ugc_aweme_teen_detailfeed_ui_fragment_TeenDetailFeedPanel$replaceBottomSpaceView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        aCListenerS3S0201000_4.getClass();
        C1096410eWq c1096410eWq = C1096410eWq.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("画笔点击- ");
        sb.append(aCListenerS3S0201000_4.i2);
        c1096410eWq.LIZ(StringBuilderCache.release(sb));
        List<C1396110mKE> list = ((BrushListAdapter) aCListenerS3S0201000_4.l0).c;
        if (list != null) {
            C1396110mKE c1396110mKE = (C1396110mKE) aCListenerS3S0201000_4.l1;
            for (C1396110mKE c1396110mKE2 : list) {
                c1396110mKE2.LIZJ = false;
                if (Intrinsics.areEqual(c1396110mKE2, c1396110mKE)) {
                    c1396110mKE2.LIZJ = true;
                }
            }
        }
        ((BrushListAdapter) aCListenerS3S0201000_4.l0).a.invoke((C1396110mKE) aCListenerS3S0201000_4.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS3S0201000_4.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bru.ui.BrushListAdapter$onBindViewHolder$3", "com_ss_android_ugc_aweme_tools_infini_brush_ui_BrushListAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        aCListenerS3S0201000_4.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            View view2 = ((C2220108g8) ((RecyclerView.ViewHolder) aCListenerS3S0201000_4.l0)).b;
            if (view2 != null && view2.getVisibility() == 8) {
                ((C2220108g8) ((RecyclerView.ViewHolder) aCListenerS3S0201000_4.l0)).b.setVisibility(0);
            }
            NewHistoryTextAdapter newHistoryTextAdapter = (NewHistoryTextAdapter) aCListenerS3S0201000_4.l1;
            newHistoryTextAdapter.c.LIZIZ(newHistoryTextAdapter.a, aCListenerS3S0201000_4.i2 - 1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.NewHistoryTextAdapter$onBindViewHolder$3", "com_ss_android_ugc_aweme_tools_infini_cover_newtext_NewHistoryTextAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        aCListenerS3S0201000_4.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            View view2 = ((C2220108g8) ((RecyclerView.ViewHolder) aCListenerS3S0201000_4.l0)).b;
            if (view2 != null && view2.getVisibility() == 8) {
                ((C2220108g8) ((RecyclerView.ViewHolder) aCListenerS3S0201000_4.l0)).b.setVisibility(0);
            }
            ((NewTextTemplateAdapter) aCListenerS3S0201000_4.l1).b.LIZ(aCListenerS3S0201000_4.i2 - 1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.NewTextTemplateAdapter$onBindViewHolder$3", "com_ss_android_ugc_aweme_tools_infini_cover_newtext_NewTextTemplateAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$23(Y.ACListenerS3S0201000_4 r4, android.view.View r5) {
        /*
            java.lang.Object r0 = r4.l0
            X.0lk0 r0 = (X.InterfaceC1373650lk0) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L28
            java.lang.Object r0 = r4.l0
            X.0lk0 r0 = (X.InterfaceC1373650lk0) r0
            boolean r0 = r0.LIZJ()
            if (r0 != 0) goto L28
            java.lang.Object r1 = r4.l1
            X.0lk5 r1 = (X.C1373700lk5) r1
            boolean r0 = r1.d
            if (r0 == 0) goto L28
            X.08Px r2 = r1.a
            java.lang.Object r1 = r4.l0
            X.0lk0 r1 = (X.InterfaceC1373650lk0) r1
            int r0 = r4.i2
            r2.LJ(r1, r0)
            goto L37
        L28:
            java.lang.Object r0 = r4.l1
            X.0lk5 r0 = (X.C1373700lk5) r0
            X.08Px r2 = r0.a
            java.lang.Object r1 = r4.l0
            X.0lk0 r1 = (X.InterfaceC1373650lk0) r1
            int r0 = r4.i2
            r2.LIZJ(r1, r0)
        L37:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L86
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L92
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L86
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L92
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L86
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L86
            r2.<init>()     // Catch: java.lang.Exception -> L86
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L86
            r2.append(r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L86
            r2.append(r0)     // Catch: java.lang.Exception -> L86
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L86
            if (r5 == 0) goto L69
            goto L6b
        L69:
            r0 = 0
            goto L73
        L6b:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L86
        L73:
            r2.append(r0)     // Catch: java.lang.Exception -> L86
            r2.append(r1)     // Catch: java.lang.Exception -> L86
            r2.append(r3)     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L86
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L86
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L86
            return
        L86:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.inf.gen13.pa.v.GenericRvAdapter$onBindViewHolder$1$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_tools_infini_generictemplate_panel_view_GenericRvAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS3S0201000_4.LIZ$23(Y.ACListenerS3S0201000_4, android.view.View):void");
    }

    public static void LIZ$25(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String simpleName;
        boolean zContains = ((C2205308dk) aCListenerS3S0201000_4.l0).c.contains(Integer.valueOf(aCListenerS3S0201000_4.i2));
        if (zContains) {
            ((C2205308dk) aCListenerS3S0201000_4.l0).c.remove(Integer.valueOf(aCListenerS3S0201000_4.i2));
        } else {
            ((C2205308dk) aCListenerS3S0201000_4.l0).c.add(Integer.valueOf(aCListenerS3S0201000_4.i2));
        }
        ((C2205408dl) aCListenerS3S0201000_4.l1).h2(!zContains);
        C08PU c08pu = ((C2205308dk) aCListenerS3S0201000_4.l0).a;
        if (c08pu != null) {
            c08pu.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ada.pho11.DislikePanelAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_search_adapter_phone_DislikePanelAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        String schema;
        aCListenerS3S0201000_4.getClass();
        Context context = view.getContext();
        PoiWord poiWord = (PoiWord) aCListenerS3S0201000_4.l0;
        if (poiWord != null) {
            schema = poiWord.getSchema();
        } else {
            schema = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema);
        if (smartRouteBuildRoute != null) {
            smartRouteBuildRoute.open();
        }
        final C870380XyT c870380XyT = (C870380XyT) aCListenerS3S0201000_4.l1;
        final Aweme aweme = c870380XyT.b;
        final PoiWord poiWord2 = (PoiWord) aCListenerS3S0201000_4.l0;
        final int i = aCListenerS3S0201000_4.i2;
        final ItemMobParam itemMobParam = c870380XyT.c;
        Task.callInBackground(new Callable() { // from class: X.0XyS
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String wordId;
                String str;
                String str2;
                String str3;
                String word;
                String str4;
                TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                trendingWordsClickMobEvent.LLIIL("zhongcao_word");
                trendingWordsClickMobEvent.LJZI("general");
                PoiWord poiWord3 = poiWord2;
                String aid = null;
                if (poiWord3 != null) {
                    wordId = poiWord3.getWordId();
                } else {
                    wordId = null;
                }
                trendingWordsClickMobEvent.LJJIJIL(wordId);
                ItemMobParam itemMobParam2 = itemMobParam;
                if (itemMobParam2 != null) {
                    str = itemMobParam2.LJIILJJIL;
                } else {
                    str = null;
                }
                trendingWordsClickMobEvent.LJJLIIIJ(str);
                trendingWordsClickMobEvent.LJJLIIJ(Integer.valueOf(c870380XyT.d));
                ItemMobParam itemMobParam3 = itemMobParam;
                if (itemMobParam3 != null) {
                    str2 = itemMobParam3.LJFF;
                } else {
                    str2 = null;
                }
                trendingWordsClickMobEvent.LJZ(str2);
                ItemMobParam itemMobParam4 = itemMobParam;
                if (itemMobParam4 != null) {
                    str3 = itemMobParam4.LJIIL;
                } else {
                    str3 = null;
                }
                trendingWordsClickMobEvent.LJJLL(str3);
                PoiWord poiWord4 = poiWord2;
                if (poiWord4 != null) {
                    word = poiWord4.getWord();
                } else {
                    word = null;
                }
                trendingWordsClickMobEvent.LLIIIZ(word);
                trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
                trendingWordsClickMobEvent.LJLJLJ();
                ItemMobParam itemMobParam5 = itemMobParam;
                if (itemMobParam5 != null) {
                    str4 = itemMobParam5.LJIILLIIL;
                } else {
                    str4 = null;
                }
                trendingWordsClickMobEvent.LJJLIIIJL(str4);
                Aweme aweme2 = aweme;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                trendingWordsClickMobEvent.LJJIJIIJIL(aid);
                trendingWordsClickMobEvent.post();
                return Unit.INSTANCE;
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS3S0201000_4.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.hangarea.p.PoiWordsAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_base_module_hangarea_poi_PoiWordsAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS3S0201000_4 aCListenerS3S0201000_4, View view) {
        FragmentActivity fragmentActivity;
        SearchTextCopyItem searchTextCopyItem = (SearchTextCopyItem) aCListenerS3S0201000_4.l0;
        if (searchTextCopyItem != null) {
            searchTextCopyItem.LJ(!searchTextCopyItem.LIZLLL());
        }
        ((SearchTextCopyViewHolder) aCListenerS3S0201000_4.l1).i2();
        SearchTextCopyItem searchTextCopyItem2 = (SearchTextCopyItem) aCListenerS3S0201000_4.l0;
        boolean z = false;
        if (searchTextCopyItem2 != null && searchTextCopyItem2.LIZLLL()) {
            ((SearchTextCopyViewHolder) aCListenerS3S0201000_4.l1).a.add(Integer.valueOf(aCListenerS3S0201000_4.i2));
        } else {
            ((SearchTextCopyViewHolder) aCListenerS3S0201000_4.l1).a.remove(Integer.valueOf(aCListenerS3S0201000_4.i2));
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        String simpleName = null;
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            SearchTextCopyViewHolder searchTextCopyViewHolder = (SearchTextCopyViewHolder) aCListenerS3S0201000_4.l1;
            C026R c026r = (C026R) ViewModelProviders.of(fragmentActivity).get(C026R.class);
            List<Integer> list = searchTextCopyViewHolder.a;
            if (list == null || list.isEmpty()) {
                z = true;
            }
            c026r.a.setValue(Boolean.valueOf(true ^ z));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0201000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchTextCopyViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchTextCopyViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS3S0201000_4(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
