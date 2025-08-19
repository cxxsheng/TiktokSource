package X;

import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.ButtonInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchColumnChangeTipsShowEvent;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZBk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899770ZBk extends FrameLayout implements InterfaceC899220Z9h {
    public final Fragment a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public AlphaAnimation e;
    public final Lazy f;
    public final Lazy g;
    public boolean h;
    public boolean i;
    public boolean j;
    public long k;
    public final C899780ZBl l;

    @Override // X.InterfaceC899220Z9h
    public View getView() {
        return this;
    }

    public final Fragment getFragment() {
        return this.a;
    }

    private final LinearLayout getBottomBarLayout() {
        return (LinearLayout) this.b.getValue();
    }

    private final Handler getCountDownH() {
        return (Handler) this.f.getValue();
    }

    private final SmartImageView getCoverView() {
        return (SmartImageView) this.c.getValue();
    }

    private final long getDelayShowTime() {
        return ((Number) this.g.getValue()).longValue();
    }

    public final MultiColumnViewModel getMultiColumnViewModel() {
        return (MultiColumnViewModel) this.d.getValue();
    }

    @Override // X.InterfaceC899220Z9h
    public Map<String, String> getBottomBarMobMap() {
        String str;
        Pair[] pairArr = new Pair[2];
        if (this.h) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("is_bottom_map", str);
        pairArr[1] = TuplesKt.to("change_method", "bubble");
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // X.InterfaceC899220Z9h
    public final void onDetach() {
        this.h = true;
        this.i = false;
        this.j = false;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f080efb);
        lightenImageRequestBuilderLoad.into(getCoverView());
        lightenImageRequestBuilderLoad.display();
        LIZLLL(false);
        AlphaAnimation alphaAnimation = this.e;
        if (alphaAnimation != null) {
            alphaAnimation.cancel();
        }
        QmiHandler.removeMessages2(getCountDownH(), 1000);
    }

    @Override // X.InterfaceC899220Z9h
    public final void LIZ(boolean z) {
        if (!z) {
            QmiHandler.removeMessages2(getCountDownH(), 1000);
        }
        LIZLLL(z);
    }

    @Override // X.InterfaceC899220Z9h
    public final void LIZIZ(int i) {
        if (i != 0) {
            if (i == 1) {
                QmiHandler.removeMessages2(getCountDownH(), 1000);
                LIZLLL(false);
                return;
            }
            return;
        }
        if (QmiHandler.hasMessages2(getCountDownH(), 1000)) {
            return;
        }
        getCountDownH().sendMessageDelayed(getCountDownH().obtainMessage(1000), getDelayShowTime());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.w.bo.SearchMixMultiColumnBottomCenterBar", "com_ss_android_ugc_aweme_discover_mixfeed_ui_widget_bottombar_SearchMixMultiColumnBottomCenterBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(boolean z) {
        AlphaAnimation alphaAnimation;
        int i;
        AlphaAnimation alphaAnimation2;
        String str;
        String str2;
        SearchCommonMobParam searchCommonMobParamLIZ;
        FragmentActivity fragmentActivity;
        C899580ZAr value;
        int i2 = 8;
        if (z && this.j) {
            setVisibility(8);
            return;
        }
        Fragment fragment = this.a;
        if ((fragment == null || fragment.isVisible()) && ((alphaAnimation = this.e) == null || alphaAnimation.hasEnded())) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            if (getVisibility() != i) {
                if (z) {
                    alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                } else {
                    alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                }
                this.e = alphaAnimation2;
                alphaAnimation2.setDuration(500L);
                alphaAnimation2.setInterpolator(new DecelerateInterpolator());
                startAnimation(this.e);
            }
        }
        if (z) {
            i2 = 0;
        }
        setVisibility(i2);
        if (z && !this.i) {
            Context context = getContext();
            String str3 = null;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (value = ((SearchKeywordViewModel) ViewModelProviders.of(fragmentActivity).get(SearchKeywordViewModel.class)).Yk1().getValue()) != null) {
                str = value.LIZ;
            } else {
                str = null;
            }
            SearchColumnChangeTipsShowEvent searchColumnChangeTipsShowEvent = new SearchColumnChangeTipsShowEvent();
            searchColumnChangeTipsShowEvent.LJJIII(this.a, "a1128.b9768.c89583.d0");
            searchColumnChangeTipsShowEvent.LJJI("change_method", "bubble");
            searchColumnChangeTipsShowEvent.LJJIJIIJI("general_search");
            searchColumnChangeTipsShowEvent.LJJJLZIJ("click_search_anchor");
            if (this.h) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            searchColumnChangeTipsShowEvent.LJJI("is_bottom_map", str2);
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                str3 = searchCommonMobParamLIZ.LIZ;
            }
            searchColumnChangeTipsShowEvent.LJJLL(str3);
            searchColumnChangeTipsShowEvent.LJJZ(str);
            searchColumnChangeTipsShowEvent.LJLIIIL("general");
            searchColumnChangeTipsShowEvent.post();
            this.i = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0ZBl] */
    public C899770ZBk(Context context, Fragment fragment) throws Throwable {
        VosViewModel vosViewModel;
        NextLiveData<Boolean> nextLiveData;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 377));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 379));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(context, 408));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 378));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(267));
        this.h = true;
        if (fragment != null) {
            C1196000h7T c1196000h7T = (C1196000h7T) ViewModelProviders.of(fragment).get(C1196000h7T.class);
            if (c1196000h7T != null) {
                com.bytedance.dux.common.live_data.NextLiveData<Boolean> nextLiveData2 = c1196000h7T.a;
                if (nextLiveData2 != null) {
                    nextLiveData2.observe(fragment, new C856403Gd(new ALambdaS905S0100000_21(this, 53)));
                }
                com.bytedance.dux.common.live_data.NextLiveData<Boolean> nextLiveData3 = c1196000h7T.b;
                if (nextLiveData3 != null) {
                    nextLiveData3.observe(fragment, new C856403Gd(new ALambdaS905S0100000_21(this, 54)));
                }
            }
            FragmentActivity activity = fragment.getActivity();
            if (activity != null && (vosViewModel = (VosViewModel) ViewModelProviders.of(activity).get(VosViewModel.class)) != null && (nextLiveData = vosViewModel.E) != null) {
                nextLiveData.observe(fragment, new C856403Gd(new ALambdaS905S0100000_21(this, 55)));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d316d, this, true);
        setVisibility(8);
        LinearLayout bottomBarLayout = getBottomBarLayout();
        if (bottomBarLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bottomBarLayout, new ACListenerS58S0100000_21(this, 34));
        }
        this.l = new DummyImageDisplayListener() { // from class: X.0ZBl
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                this.LIZIZ.h = true;
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                DraweeView draweeView;
                Context context2;
                GenericDraweeHierarchy genericDraweeHierarchy;
                if ((view instanceof SmartImageView) && (draweeView = (DraweeView) view) != null && (context2 = draweeView.getContext()) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                    genericDraweeHierarchy.setOverlayImage(ContextCompat.getDrawable(context2, R.color.__res_0x7f061847));
                }
                this.LIZIZ.h = false;
            }
        };
    }

    @Override // X.InterfaceC899220Z9h
    public final void LIZJ(C898510Z6o c898510Z6o, boolean z, boolean z2) {
        UrlModel bottomDoubleColumnBubbleCover;
        int width;
        ButtonInfo buttonInfo;
        if (!z) {
            return;
        }
        if (z2) {
            this.h = true;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f080efb);
            lightenImageRequestBuilderLoad.into(getCoverView());
            lightenImageRequestBuilderLoad.display();
        }
        int height = 0;
        this.i = false;
        this.j = false;
        BottomBarConfig bottomBarConfigLIZIZ = C898070Z4w.LIZIZ(c898510Z6o);
        if (bottomBarConfigLIZIZ != null && (((buttonInfo = bottomBarConfigLIZIZ.getButtonInfo()) != null && buttonInfo.isShow()) || bottomBarConfigLIZIZ.isShow())) {
            setVisibility(8);
            this.j = true;
            return;
        }
        GlobalDoodleConfig globalDoodleConfigLJFF = C898070Z4w.LJFF(c898510Z6o);
        if (globalDoodleConfigLJFF != null && (bottomDoubleColumnBubbleCover = globalDoodleConfigLJFF.getBottomDoubleColumnBubbleCover()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new C2226908hE(bottomDoubleColumnBubbleCover.getUri(), bottomDoubleColumnBubbleCover.getUrlList()));
            SmartImageView coverView = getCoverView();
            if (coverView != null) {
                width = coverView.getWidth();
            } else {
                width = 0;
            }
            SmartImageView coverView2 = getCoverView();
            if (coverView2 != null) {
                height = coverView2.getHeight();
            }
            lightenImageRequestBuilderLoad2.resize(width, height);
            lightenImageRequestBuilderLoad2.callerId("double_column_selected_btn_cover");
            lightenImageRequestBuilderLoad2.into(getCoverView());
            lightenImageRequestBuilderLoad2.display(this.l);
        }
    }
}
