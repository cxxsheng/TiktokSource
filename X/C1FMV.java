package X;

import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.kiwi.util.ViewModelStoreOwnerDelegate;
import com.ss.android.ugc.aweme.search.entrance.sidebar.module.input.SearchAiFeedPauseEntrancePresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.PauseModalInfo;
import com.ss.ugc.aweme.PauseSearchStruct;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.1FMV, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FMV extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    private final SearchAiFeedPauseEntrancePresenter getPresenter() {
        return (SearchAiFeedPauseEntrancePresenter) this.c.getValue();
    }

    public final C1FMX getViewModel() {
        return (C1FMX) this.b.getValue();
    }

    public final ViewModelStoreOwnerDelegate getVmStoreOwner() {
        return (ViewModelStoreOwnerDelegate) this.a.getValue();
    }

    public final void LIZIZ() {
        getViewModel().a = false;
        C1FMX viewModel = getViewModel();
        viewModel.b = null;
        viewModel.Zk1();
        getPresenter().getClass();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FMV(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(780));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 257));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 256));
        View.inflate(context, R.layout.__res_0x7f0d2ef1, this);
    }

    @Subscribe
    public final void onSearchAiFeedPauseMiddleEvent(C0USX event) {
        String eventType;
        Intrinsics.checkNotNullParameter(event, "event");
        C1FMX viewModel = getViewModel();
        boolean z = event.LIZ;
        viewModel.a = z;
        if (!z) {
            String value = IFeedPauseModeBizModule.ModuleName.AI_SEARCH.getValue();
            Aweme aweme = getViewModel().getAweme();
            FeedParam feedParamYk1 = getViewModel().Yk1();
            if (feedParamYk1 != null) {
                eventType = feedParamYk1.getEventType();
            } else {
                eventType = null;
            }
            C1229440hzP.LIZJ(aweme, value, eventType);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.ent.feedpause.SearchAiFeedPauseEntrance", "com_ss_android_ugc_aweme_search_ai_entrance_feedpause_SearchAiFeedPauseEntrance_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(VideoItemParams params) {
        PauseSearchStruct pauseSearchStruct;
        String eventType;
        String aid;
        Fragment fragmentP;
        Map<String, Object> mapCreateReportParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        String str;
        PauseModalInfo pauseModalInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        getViewModel().a = false;
        C1FMX viewModel = getViewModel();
        viewModel.getClass();
        viewModel.b = params;
        final SearchAiFeedPauseEntrancePresenter presenter = getPresenter();
        Aweme aweme = params.getAweme();
        LinkedHashMap linkedHashMap = null;
        if (aweme != null && (pauseModalInfo = aweme.pauseModalInfo) != null) {
            pauseSearchStruct = pauseModalInfo.pauseSearchInfo;
        } else {
            pauseSearchStruct = null;
        }
        C20350914dM c20350914dM = new C20350914dM(pauseSearchStruct);
        presenter.getClass();
        TextView textView = (TextView) presenter.LIZLLL.getValue();
        if (textView != null) {
            C1111104Gc.LIZJ(textView, 16.0f);
        }
        View view = (View) presenter.LJ.getValue();
        if (view != null) {
            C1111104Gc.LIZ(20, 20, view);
        }
        View view2 = (View) presenter.LIZJ.getValue();
        if (view2 != null) {
            C1111104Gc.LIZ(24, 24, view2);
        }
        String strLIZ = c20350914dM.LIZ();
        if (strLIZ != null && strLIZ.length() > 0) {
            TextView textView2 = (TextView) presenter.LIZLLL.getValue();
            if (textView2 != null) {
                textView2.setText(strLIZ);
            }
        } else {
            TextView textView3 = (TextView) presenter.LIZLLL.getValue();
            if (textView3 != null) {
                textView3.setText(ContextCompat.getString(presenter.LIZ.getContext(), R.string.__res_0x7f117821));
            }
        }
        if (pauseSearchStruct != null && (str = pauseSearchStruct.icon) != null && str.length() > 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.intoImageView((ImageView) presenter.LJ.getValue());
            lightenImageRequestBuilderLoad.callerId("SearchAiFeedPauseEntrance");
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.1FFw
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view3, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view3, Throwable th) {
                    presenter.LIZIZ();
                }
            });
        } else {
            presenter.LIZIZ();
        }
        View view3 = (View) presenter.LIZJ.getValue();
        if (view3 != null) {
            ViewExtensionsKt.LIZIZ(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
        }
        FeedParam feedParamYk1 = presenter.LIZIZ.Yk1();
        if (feedParamYk1 != null) {
            eventType = feedParamYk1.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme2 = presenter.LIZIZ.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        VideoItemParams videoItemParams = presenter.LIZIZ.b;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            fragmentP = interfaceC1659530tB6.getFragmentP();
        } else {
            fragmentP = null;
        }
        if (fragmentP == null) {
            mapCreateReportParams = null;
        } else {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(fragmentP);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b0438.c126869.d0", pageFinderVia);
        }
        String strLIZ2 = c20350914dM.LIZ();
        if (strLIZ2 != null) {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("words_content", strLIZ2);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("btm", mapCreateReportParams);
        eventMapBuilderNewBuilder.appendParam("ai_chat_button_position", "feed_pause_bar");
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chat_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.utils.SearchAiEntranceMob", "com.ss.android.ugc.aweme.search.ai.utils.SearchAiEntranceMob", "aiChatButtonShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(presenter.LIZ, new ACListenerS17S0200000_3(presenter, c20350914dM, 90));
        View view4 = (View) presenter.LIZJ.getValue();
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS17S0200000_3(presenter, c20350914dM, 91));
        }
        EventBusWrapper.register(this);
    }
}
