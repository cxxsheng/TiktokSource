package com.alibaba.gaiax.render.view.container.slider;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.view.GXIRootView;
import com.alibaba.gaiax.render.view.GXIViewBindData;
import com.alibaba.gaiax.template.GXColor;
import com.alibaba.gaiax.template.GXSize;
import com.alibaba.gaiax.template.GXSliderConfig;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXSliderView extends RelativeLayout implements GXIViewBindData, GXIRootView {
    public final float INDICATOR_BOTTOM_MARGIN;
    public final float INDICATOR_HORIZONTAL_MARGIN;
    public final float INDICATOR_ITEM_HORIZONTAL_MARGIN;
    public final float INDICATOR_ITEM_SIZE;
    public final String TAG;
    public GXSliderConfig config;
    public GXTemplateContext gxTemplateContext;
    public LinearLayout indicatorContainer;
    public List<View> indicatorItems;
    public final Handler mainHandler;
    public View selectedIndicatorItem;
    public Timer timer;
    public TimerTask timerTask;
    public ViewPager viewPager;

    public boolean com_alibaba_gaiax_render_view_container_slider_GXSliderView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_alibaba_gaiax_render_view_container_slider_GXSliderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final GXSliderConfig getConfig() {
        return this.config;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.alibaba.gaiax.render.view.GXIRootView
    public GXTemplateContext getTemplateContext() {
        return this.gxTemplateContext;
    }

    public final ViewPager getViewPager() {
        return this.viewPager;
    }

    private final void initView() {
        initViewPager();
        initIndicator();
    }

    public final void stopTimer() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
        }
        TimerTask timerTask = this.timerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.timer = null;
        this.timerTask = null;
    }

    private final void initIndicator() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        this.indicatorContainer = linearLayout;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        GXSize.Companion companion = GXSize.Companion;
        layoutParams.setMargins((int) companion.dpToPx(this.INDICATOR_HORIZONTAL_MARGIN), 0, (int) companion.dpToPx(this.INDICATOR_HORIZONTAL_MARGIN), (int) companion.dpToPx(this.INDICATOR_BOTTOM_MARGIN));
        addView(linearLayout, layoutParams);
    }

    private final void initViewPager() {
        ViewPager viewPager = new ViewPager(getContext());
        this.viewPager = viewPager;
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.alibaba.gaiax.render.view.container.slider.GXSliderView.initViewPager.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                GXSliderConfig gXSliderConfig;
                GXSliderConfig gXSliderConfig2 = GXSliderView.this.config;
                if (gXSliderConfig2 != null && gXSliderConfig2.getHasIndicator()) {
                    GXSliderConfig gXSliderConfig3 = GXSliderView.this.config;
                    if (gXSliderConfig3 != null && gXSliderConfig3.getHasIndicator() && (gXSliderConfig = GXSliderView.this.config) != null && gXSliderConfig.getInfinityScroll() && GXSliderView.this.indicatorItems.size() > 0) {
                        GXSliderView gXSliderView = GXSliderView.this;
                        gXSliderView.indicatorChanged(i % gXSliderView.indicatorItems.size());
                    } else {
                        GXSliderView.this.indicatorChanged(i);
                    }
                }
            }
        });
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewPager2, new View.OnTouchListener() { // from class: com.alibaba.gaiax.render.view.container.slider.GXSliderView.initViewPager.2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent event) {
                    Intrinsics.checkNotNullExpressionValue(event, "event");
                    int action = event.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 2) {
                                GXSliderView.this.stopTimer();
                                return false;
                            }
                            return false;
                        }
                        GXSliderView.this.startTimer();
                        return false;
                    }
                    GXSliderView.this.stopTimer();
                    return false;
                }
            });
        }
        addView(this.viewPager, new RelativeLayout.LayoutParams(-1, -1));
    }

    public final void startTimer() {
        GXSliderConfig gXSliderConfig = this.config;
        if (gXSliderConfig != null) {
            long scrollTimeInterval = gXSliderConfig.getScrollTimeInterval();
            if (scrollTimeInterval > 0) {
                this.timer = new PthreadTimer("/GXSliderView");
                TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: com.alibaba.gaiax.render.view.container.slider.GXSliderView$startTimer$$inlined$let$lambda$1
                    public CallbackRunnable _d_p;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        try {
                            StackCarrier.replay(this);
                            com_alibaba_gaiax_render_view_container_slider_GXSliderView$startTimer$$inlined$let$lambda$1_fork_by_async_run();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }

                    public void com_alibaba_gaiax_render_view_container_slider_GXSliderView$startTimer$$inlined$let$lambda$1_fork_by_async_run() {
                        PagerAdapter adapter;
                        ViewPager viewPager = this.this$0.getViewPager();
                        if (viewPager != null) {
                            final int currentItem = viewPager.getCurrentItem();
                            ViewPager viewPager2 = this.this$0.getViewPager();
                            if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null) {
                                final int count = adapter.getCount();
                                this.this$0.mainHandler.post(new Runnable() { // from class: com.alibaba.gaiax.render.view.container.slider.GXSliderView$startTimer$$inlined$let$lambda$1.1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws Resources.NotFoundException {
                                        ViewPager viewPager3 = this.this$0.getViewPager();
                                        if (viewPager3 != null) {
                                            viewPager3.setCurrentItem((currentItem + 1) % count, true);
                                        }
                                    }
                                });
                            }
                        }
                    }
                };
                this.timerTask = transmitTimerTask;
                Timer timer = this.timer;
                if (timer != null) {
                    timer.schedule(transmitTimerTask, scrollTimeInterval, scrollTimeInterval);
                }
            }
        }
    }

    public final void setConfig(GXSliderConfig gXSliderConfig) {
        this.config = gXSliderConfig;
    }

    @Override // com.alibaba.gaiax.render.view.GXIRootView
    public void setTemplateContext(GXTemplateContext gXTemplateContext) {
        this.gxTemplateContext = gXTemplateContext;
    }

    public final void setViewPager(ViewPager viewPager) {
        this.viewPager = viewPager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXSliderView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "GXSliderView";
        this.INDICATOR_HORIZONTAL_MARGIN = 10.0f;
        this.INDICATOR_BOTTOM_MARGIN = 10.0f;
        this.INDICATOR_ITEM_HORIZONTAL_MARGIN = 5.0f;
        this.INDICATOR_ITEM_SIZE = 8.0f;
        this.indicatorItems = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GXSliderView_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        initView();
    }

    public final void indicatorChanged(int i) {
        int size = this.indicatorItems.size();
        if (i >= 0 && size > i) {
            View view = this.indicatorItems.get(i);
            if (!Intrinsics.areEqual(view, this.selectedIndicatorItem)) {
                view.setSelected(true);
                View view2 = this.selectedIndicatorItem;
                if (view2 != null) {
                    view2.setSelected(false);
                }
                this.selectedIndicatorItem = view;
            }
        }
    }

    @Override // com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) throws Resources.NotFoundException {
        PagerAdapter adapter;
        ViewPager viewPager;
        PagerAdapter adapter2;
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 != null && (adapter2 = viewPager2.getAdapter()) != null) {
            adapter2.notifyDataSetChanged();
        }
        GXSliderConfig gXSliderConfig = this.config;
        if (gXSliderConfig != null) {
            int selectedIndex = gXSliderConfig.getSelectedIndex();
            ViewPager viewPager3 = this.viewPager;
            if (viewPager3 != null && (adapter = viewPager3.getAdapter()) != null) {
                int count = adapter.getCount();
                if (selectedIndex >= 0 && count > selectedIndex && (viewPager = this.viewPager) != null) {
                    viewPager.setCurrentItem(selectedIndex, false);
                }
            }
        }
        startTimer();
    }

    public final void setIndicatorCount(int i) {
        this.indicatorItems.clear();
        LinearLayout linearLayout = this.indicatorContainer;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        GXSliderConfig gXSliderConfig = this.config;
        if (gXSliderConfig == null || gXSliderConfig.getHasIndicator()) {
            for (int i2 = 0; i2 < i; i2++) {
                View view = new View(getContext());
                view.setBackground(getIndicatorItemDrawable(this));
                if (i2 == 0) {
                    this.selectedIndicatorItem = view;
                    view.setSelected(true);
                }
                this.indicatorItems.add(view);
                LinearLayout linearLayout2 = this.indicatorContainer;
                if (linearLayout2 != null) {
                    GXSize.Companion companion = GXSize.Companion;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) companion.dpToPx(this.INDICATOR_ITEM_SIZE), (int) companion.dpToPx(this.INDICATOR_ITEM_SIZE));
                    layoutParams.setMargins((int) companion.dpToPx(this.INDICATOR_ITEM_HORIZONTAL_MARGIN), 0, (int) companion.dpToPx(this.INDICATOR_ITEM_HORIZONTAL_MARGIN), 0);
                    linearLayout2.addView(view, layoutParams);
                }
            }
        }
    }

    private final StateListDrawable getIndicatorItemDrawable(GXSliderView gXSliderView) {
        GXColor indicatorUnselectedColor;
        Paint paint;
        GXColor indicatorSelectedColor;
        Paint paint2;
        StateListDrawable stateListDrawable = new StateListDrawable();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
        GXSize.Companion companion = GXSize.Companion;
        shapeDrawable.setIntrinsicWidth((int) companion.dpToPx(this.INDICATOR_ITEM_SIZE));
        shapeDrawable.setIntrinsicHeight((int) companion.dpToPx(this.INDICATOR_ITEM_SIZE));
        shapeDrawable2.setIntrinsicWidth((int) companion.dpToPx(this.INDICATOR_ITEM_SIZE));
        shapeDrawable2.setIntrinsicHeight((int) companion.dpToPx(this.INDICATOR_ITEM_SIZE));
        stateListDrawable.addState(new int[]{R.attr.state_selected}, shapeDrawable);
        stateListDrawable.addState(new int[0], shapeDrawable2);
        GXSliderConfig gXSliderConfig = this.config;
        if (gXSliderConfig != null && (indicatorSelectedColor = gXSliderConfig.getIndicatorSelectedColor()) != null && (paint2 = shapeDrawable.getPaint()) != null) {
            paint2.setColor(indicatorSelectedColor.value(gXSliderView.getContext()));
        }
        GXSliderConfig gXSliderConfig2 = this.config;
        if (gXSliderConfig2 != null && (indicatorUnselectedColor = gXSliderConfig2.getIndicatorUnselectedColor()) != null && (paint = shapeDrawable2.getPaint()) != null) {
            paint.setColor(indicatorUnselectedColor.value(gXSliderView.getContext()));
        }
        return stateListDrawable;
    }

    public static boolean com_alibaba_gaiax_render_view_container_slider_GXSliderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GXSliderView gXSliderView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gXSliderView.com_alibaba_gaiax_render_view_container_slider_GXSliderView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gXSliderView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXSliderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "GXSliderView";
        this.INDICATOR_HORIZONTAL_MARGIN = 10.0f;
        this.INDICATOR_BOTTOM_MARGIN = 10.0f;
        this.INDICATOR_ITEM_HORIZONTAL_MARGIN = 5.0f;
        this.INDICATOR_ITEM_SIZE = 8.0f;
        this.indicatorItems = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GXSliderView_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        initView();
    }
}
