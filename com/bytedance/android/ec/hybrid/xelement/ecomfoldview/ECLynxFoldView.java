package com.bytedance.android.ec.hybrid.xelement.ecomfoldview;

import X.AbstractC2235581CVd;
import X.C1CV1;
import X.C2288441Eb1;
import X.C2288511Eb8;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.xelement.ecomfoldview.ECLynxFoldView;
import com.bytedance.ies.xelement.viewpager.CustomAppBarLayoutNG;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldHeader;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldSlot;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldToolbar;
import com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView;
import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.scroll.UIScrollView;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.featurecount.LynxFeatureCounter;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.gesture.handler.BaseGestureHandler;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes46.dex */
public final class ECLynxFoldView extends BaseLynxFoldView<CustomAppBarLayoutNG, C2288441Eb1> implements GestureArenaMember {
    public static final C2288511Eb8 Companion = new Object() { // from class: X.1Eb8
    };
    public Map<Integer, BaseGestureHandler> gestureHandlers;
    public int headerTapSlop;
    public boolean isEnableChildListOffset;
    public boolean isHeaderFold;
    public boolean isHeaderOverSlot;
    public boolean isHeaderSupportScrollView;
    public boolean isOverflow;
    public boolean isToolBarInteractionEnable;

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollX() {
        return 0;
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public boolean isOffsetSupportHeight() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isScrollContainer() {
        return true;
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public void updateTabViewOnLynxUITree() {
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public int getHeaderTapSlopNum() {
        return this.headerTapSlop;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollY() {
        return ((CustomAppBarLayoutNG) ((AbstractC2235581CVd) this.mView).getAppBarLayout()).getTopAndBottomOffset();
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onInvalidate() {
        if (this.mView != 0 && isEnableNewGesture()) {
            ViewCompat.postInvalidateOnAnimation(this.mView);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        GestureArenaManager gestureArenaManager;
        super.onPropsUpdated();
        if (this.gestureHandlers != null && (gestureArenaManager = getGestureArenaManager()) != null && !gestureArenaManager.isMemberExist(getGestureArenaMemberId())) {
            this.mGestureArenaMemberId = gestureArenaManager.addMember(this);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        getMFoldViewLayout().getAppBarLayout().setScrollListener(null);
        GestureArenaManager gestureArenaManager = getGestureArenaManager();
        if (gestureArenaManager != null) {
            gestureArenaManager.removeMember(this);
        }
        Map<Integer, BaseGestureHandler> map = this.gestureHandlers;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.GestureArenaMember
    public Map<Integer, BaseGestureHandler> getGestureHandlers() {
        if (!isEnableNewGesture()) {
            return null;
        }
        if (this.gestureHandlers == null) {
            this.gestureHandlers = BaseGestureHandler.convertToGestureHandler(getSign(), getLynxContext(), this, getGestureDetectorMap());
        }
        return this.gestureHandlers;
    }

    @LynxProp(name = "android-header-over-slot")
    public final void setAndroidHeaderOverSlot(boolean z) {
        this.isHeaderOverSlot = z;
    }

    @LynxProp(defaultInt = 0, name = "android-header-tap-slop")
    public final void setAndroidHeaderTapSlop(int i) {
        this.headerTapSlop = i;
    }

    @LynxProp(defaultBoolean = false, name = "header-scrollview-enable")
    public final void setHeaderScrollViewEnable(boolean z) {
        this.isHeaderSupportScrollView = z;
    }

    @LynxProp(defaultBoolean = true, name = "toolbar-interaction-enable")
    public final void setToolbarInteractionEnable(boolean z) {
        this.isToolBarInteractionEnable = z;
    }

    @LynxProp(name = "header-over-slot")
    public final void setUnifiedHeaderOverSlot(boolean z) {
        this.isHeaderOverSlot = z;
    }

    public ECLynxFoldView(LynxContext lynxContext) {
        super(lynxContext);
        this.isToolBarInteractionEnable = true;
        this.isHeaderOverSlot = true;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void consumeGesture(boolean z) {
        C2288441Eb1 c2288441Eb1 = (C2288441Eb1) this.mView;
        c2288441Eb1.f4833m = Boolean.valueOf(z);
        if (z) {
            c2288441Eb1.l = false;
        }
    }

    @LynxProp(defaultBoolean = false, name = "android-nested-scroll-as-child")
    public final void setNestedScrollAsChild(boolean z) {
        getMFoldViewLayout().setNestedScrollAsChild(z);
    }

    @LynxProp(defaultBoolean = true, name = "tab-movable-enable")
    public final void setTabMovableEnable(boolean z) {
        getMFoldViewLayout().getAppBarLayout().setIsEnableTabbarDrag(z);
    }

    private final boolean isEventTargetInScrollView(EventTarget eventTarget) {
        if (eventTarget instanceof UIScrollView) {
            return true;
        }
        if (eventTarget != null && !(eventTarget instanceof LynxFoldViewNG)) {
            return isEventTargetInScrollView(eventTarget.parent());
        }
        return false;
    }

    private final boolean isToolbarInteractionNotEnable(EventTarget eventTarget) {
        if ((eventTarget instanceof LynxFoldToolbar) && !((LynxBaseUI) eventTarget).isUserInteractionEnabled()) {
            return true;
        }
        if (eventTarget != null && !(eventTarget instanceof LynxFoldViewNG)) {
            return isToolbarInteractionNotEnable(eventTarget.parent());
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        super.afterPropsUpdated(stylesDiffMap);
        if (isEnableScrollMonitor()) {
            getMFoldViewLayout().getAppBarLayout().setScrollListener(new C1CV1() { // from class: X.1Ean
                /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
                @Override // X.C1CV1
                public final void onFling() {
                    this.LIZ.getLynxContext().getLynxViewClient().onFling(new LynxViewClient.ScrollInfo(this.LIZ.getView(), this.LIZ.getTagName(), this.LIZ.getScrollMonitorTag()));
                }

                /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
                @Override // X.C1CV1
                public final void onScrollStart() {
                    this.LIZ.getLynxContext().getLynxViewClient().onScrollStart(new LynxViewClient.ScrollInfo(this.LIZ.getView(), this.LIZ.getTagName(), this.LIZ.getScrollMonitorTag()));
                }

                /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
                @Override // X.C1CV1
                public final void onScrollStop() {
                    this.LIZ.getLynxContext().getLynxViewClient().onScrollStop(new LynxViewClient.ScrollInfo(this.LIZ.getView(), this.LIZ.getTagName(), this.LIZ.getScrollMonitorTag()));
                }
            });
        }
    }

    public final void handleOverflow(boolean z) {
        this.isOverflow = z;
        ((ViewGroup) this.mView).setClipChildren(!z);
        getMFoldViewLayout().getMAppBarLayout().setClipChildren(!z);
    }

    @LynxProp(defaultBoolean = true, name = "android-enable-touch-stop-fling")
    public final void setEnableTouchStopFling(boolean z) {
        ((CustomAppBarLayoutNG) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMFoldViewLayout(), R.id.a06)).setEnableTouchStopFling(z);
        if (!z) {
            LynxFeatureCounter.count(70, this.mContext.getInstanceId());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOverflow(Integer num) {
        super.setOverflow(num);
        Comparable comparable = num;
        if (num == null) {
            comparable = Boolean.FALSE;
        }
        handleOverflow(!Intrinsics.areEqual((Object) comparable, (Object) 1));
    }

    private final void changeScrollFlag(boolean z) {
        ViewGroup.LayoutParams layoutParams = getMFoldViewLayout().getCollapsingToolbarLayout().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        if (z) {
            layoutParams2.setScrollFlags(layoutParams2.getScrollFlags() | 1);
        } else {
            layoutParams2.setScrollFlags((layoutParams2.getScrollFlags() >> 1) << 1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMFoldViewLayout().getCollapsingToolbarLayout(), layoutParams2);
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean isAtBorder(boolean z) {
        if (((CustomAppBarLayoutNG) ((AbstractC2235581CVd) this.mView).getAppBarLayout()).getTopAndBottomOffset() != 0 && ((CustomAppBarLayoutNG) ((AbstractC2235581CVd) this.mView).getAppBarLayout()).getTopAndBottomOffset() != ((AbstractC2235581CVd) this.mView).getAppBarLayout().getTotalScrollRange()) {
            return false;
        }
        return true;
    }

    @LynxUIMethod
    public final void scrollsToTop(ReadableMap readableMap) {
        getMFoldViewLayout().getAppBarLayout().setExpanded(true);
        List<LynxBaseUI> mChildren = this.mChildren;
        Intrinsics.checkNotNullExpressionValue(mChildren, "mChildren");
        for (LynxBaseUI lynxBaseUI : mChildren) {
            if (lynxBaseUI instanceof ECLynxFoldSlot) {
                ((ECLynxFoldSlot) lynxBaseUI).scrollToTop();
            }
        }
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            boolean zContainsKey = map.containsKey("nestedListOffset");
            this.isEnableChildListOffset = zContainsKey;
            if (zContainsKey) {
                List<LynxBaseUI> mChildren = this.mChildren;
                Intrinsics.checkNotNullExpressionValue(mChildren, "mChildren");
                for (LynxBaseUI lynxBaseUI : mChildren) {
                    if (lynxBaseUI instanceof ECLynxFoldSlot) {
                        ((ECLynxFoldSlot) lynxBaseUI).updateOffset(getMGranularity(), getSign());
                    }
                }
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2288441Eb1 createView(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createView start: ");
        sb.append(this);
        sb.append(' ');
        sb.append(context);
        LLog.i("LynxFoldViewNG", StringBuilderCache.release(sb));
        if (context == null) {
            return null;
        }
        setMFoldViewLayout(new C2288441Eb1(context, this));
        initDefaultValue(context);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createView end: ");
        sb2.append(this);
        sb2.append(", ");
        sb2.append(getMFoldViewLayout());
        LLog.i("LynxFoldViewNG", StringBuilderCache.release(sb2));
        return getMFoldViewLayout();
    }

    @LynxUIMethod
    public final void getScrollInfo(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putInt("scrollX", 0);
        javaOnlyMap.putInt("scrollY", LynxUIHelper.px2dip(this.mContext, Math.abs(((CustomAppBarLayoutNG) ((AbstractC2235581CVd) this.mView).getAppBarLayout()).getTopAndBottomOffset())));
        javaOnlyMap.putInt("scrollRange", LynxUIHelper.px2dip(this.mContext, getMFoldViewLayout().getCollapsingToolbarLayout().getHeight() - getMFoldViewLayout().getFoldToolBar().getHeight()));
        callback.invoke(0, javaOnlyMap);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setGestureDetectors(Map<Integer, GestureDetector> map) {
        GestureArenaManager gestureArenaManager;
        Map<Integer, BaseGestureHandler> map2;
        super.setGestureDetectors(map);
        if (map == null || map.isEmpty() || (gestureArenaManager = getGestureArenaManager()) == null) {
            return;
        }
        if (gestureArenaManager.isMemberExist(getGestureArenaMemberId()) && (map2 = this.gestureHandlers) != null) {
            map2.clear();
            this.gestureHandlers = null;
        }
        if (this.gestureHandlers == null && getSign() > 0) {
            this.gestureHandlers = BaseGestureHandler.convertToGestureHandler(getSign(), getLynxContext(), this, getGestureDetectorMap());
        }
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.remove(child);
            child.setParent(null);
            if (child instanceof LynxFoldToolbar) {
                C2288441Eb1 mFoldViewLayout = getMFoldViewLayout();
                View view = ((LynxUI) child).getView();
                Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
                mFoldViewLayout.getClass();
                mFoldViewLayout.getMFoldToolBar().setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mFoldViewLayout.getMFoldToolBar(), view);
                return;
            }
            if (child instanceof LynxFoldHeader) {
                C2288441Eb1 mFoldViewLayout2 = getMFoldViewLayout();
                View view2 = ((LynxUI) child).getView();
                Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
                mFoldViewLayout2.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mFoldViewLayout2.getMCollapsingToolbarLayout(), view2);
                return;
            }
            if (child instanceof LynxFoldSlot) {
                C2288441Eb1 mFoldViewLayout3 = getMFoldViewLayout();
                View view3 = ((LynxUI) child).getView();
                Intrinsics.checkNotNullExpressionValue(view3, "getView(...)");
                mFoldViewLayout3.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mFoldViewLayout3, view3);
                return;
            }
            if (!(child instanceof ECLynxFoldSlot)) {
                return;
            }
            C2288441Eb1 mFoldViewLayout4 = getMFoldViewLayout();
            View view4 = ((LynxUI) child).getView();
            Intrinsics.checkNotNullExpressionValue(view4, "getView(...)");
            mFoldViewLayout4.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mFoldViewLayout4, view4);
        }
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onGestureScrollBy(final float f, final float f2) {
        if (!isEnableNewGesture()) {
            return;
        }
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Eap
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                T t2 = this.a.mView;
                if (t2 == 0) {
                    return;
                }
                t2.scrollBy(0, (int) f2);
                if (Math.abs(f) > Float.MIN_VALUE || Math.abs(f2) > Float.MIN_VALUE) {
                    this.a.recognizeGesturere();
                }
            }
        });
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView
    public void onAppBarOffsetChanged(AppBarLayout appBarLayout, int i) {
        boolean z;
        if (appBarLayout == null) {
            return;
        }
        if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
            z = true;
        } else {
            z = false;
        }
        this.isHeaderFold = z;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean canConsumeGesture(float f, float f2) {
        if (!isEnableNewGesture() || this.mView == 0) {
            return false;
        }
        if (isAtBorder(true) && f2 < 0.0f) {
            return false;
        }
        if (isAtBorder(false) && f2 > 0.0f) {
            return false;
        }
        return true;
    }

    @LynxUIMethod
    public final void scrollBy(ReadableMap readableMap, final Callback callback) {
        if (callback == null) {
            return;
        }
        if (readableMap != null && readableMap.hasKey("offset")) {
            final double dDipToPx = PixelUtils.dipToPx(readableMap.getDouble("offset", 0.0d));
            UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.1Eam
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECLynxFoldView eCLynxFoldView = this.a;
                    double d = dDipToPx;
                    float[] fArrScrollBy = eCLynxFoldView.scrollBy((float) d, (float) d);
                    JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                    javaOnlyMap.putDouble("consumedX", (int) PixelUtils.pxToDip(fArrScrollBy[0]));
                    javaOnlyMap.putDouble("consumedY", (int) PixelUtils.pxToDip(fArrScrollBy[1]));
                    javaOnlyMap.putDouble("unconsumedX", (int) PixelUtils.pxToDip(fArrScrollBy[2]));
                    javaOnlyMap.putDouble("unconsumedY", (int) PixelUtils.pxToDip(fArrScrollBy[3]));
                    callback.invoke(0, javaOnlyMap);
                }
            });
        } else {
            callback.invoke(4, "Invoke scrollBy failed due to param is null");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.LynxNewGestureDelegate
    public float[] scrollBy(float f, float f2) {
        float[] fArr = new float[4];
        BaseLynxFoldView.doOffsetToMethodWithoutAnim$default(this, 0.0d, (int) f2, 1, null);
        if (Math.abs(f) > Float.MIN_VALUE || Math.abs(f2) > Float.MIN_VALUE) {
            recognizeGesturere();
        }
        fArr[0] = 0.0f;
        float fAbs = Math.abs(((CustomAppBarLayoutNG) ((AbstractC2235581CVd) this.mView).getAppBarLayout()).getTopAndBottomOffset());
        fArr[1] = fAbs;
        fArr[2] = f;
        fArr[3] = f2 - fAbs;
        return fArr;
    }

    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView, com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child instanceof LynxUI) {
            this.mChildren.add(i, child);
            child.setParent(this);
            if (child instanceof LynxFoldToolbar) {
                C2288441Eb1 mFoldViewLayout = getMFoldViewLayout();
                View view = ((LynxFoldToolbar) child).getView();
                Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
                mFoldViewLayout.getClass();
                mFoldViewLayout.getMFoldToolBar().setVisibility(0);
                ViewCompat.setPaddingRelative(mFoldViewLayout.getMFoldToolBar(), 0, 0, 0, 0);
                mFoldViewLayout.getMFoldToolBar().addView(view);
                getMFoldViewLayout().getMFoldToolBar().setClipChildren(!r6.isOverflow());
                return;
            }
            if (child instanceof LynxFoldHeader) {
                C2288441Eb1 mFoldViewLayout2 = getMFoldViewLayout();
                View view2 = ((LynxFoldHeader) child).getView();
                Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
                mFoldViewLayout2.getClass();
                mFoldViewLayout2.getMCollapsingToolbarLayout().addView(view2, 0);
                getMFoldViewLayout().getMCollapsingToolbarLayout().setClipChildren(!r6.isOverflow());
                return;
            }
            if (child instanceof LynxFoldSlot) {
                C2288441Eb1 mFoldViewLayout3 = getMFoldViewLayout();
                View view3 = ((LynxUI) child).getView();
                Intrinsics.checkNotNullExpressionValue(view3, "getView(...)");
                mFoldViewLayout3.LIZ(view3);
                if (!this.isOverflow || !this.isHeaderOverSlot) {
                    return;
                }
                C2288441Eb1 mFoldViewLayout4 = getMFoldViewLayout();
                mFoldViewLayout4.bringChildToFront(mFoldViewLayout4.getMAppBarLayout());
                return;
            }
            if (!(child instanceof ECLynxFoldSlot)) {
                return;
            }
            if (this.isEnableChildListOffset) {
                ((ECLynxFoldSlot) child).updateOffset(getMGranularity(), getSign());
            }
            C2288441Eb1 mFoldViewLayout5 = getMFoldViewLayout();
            View view4 = ((LynxUI) child).getView();
            Intrinsics.checkNotNullExpressionValue(view4, "getView(...)");
            mFoldViewLayout5.LIZ(view4);
        }
    }

    @LynxUIMethod
    public final void setFoldExpanded(ReadableMap params, Callback callback) {
        int pxWithDisplayMetrics;
        Intrinsics.checkNotNullParameter(params, "params");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("success", Boolean.FALSE);
        if (params.hasKey("offset")) {
            String string = params.getString("offset", "");
            Intrinsics.checkNotNull(string);
            if (!StringsKt__StringsJVMKt.endsWith$default(string, "px", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(string, "rpx", false, 2, null)) {
                pxWithDisplayMetrics = -1;
            } else {
                pxWithDisplayMetrics = (int) UnitUtils.toPxWithDisplayMetrics(string, 0.0f, -1.0f, this.mContext.getScreenMetrics());
            }
            if (params.hasKey("smooth") && !params.getBoolean("smooth")) {
                BaseLynxFoldView.doOffsetToMethodWithoutAnim$default(this, 0.0d, pxWithDisplayMetrics, 1, null);
            } else {
                BaseLynxFoldView.doAnimateOffsetToMethod$default(this, 0.0d, pxWithDisplayMetrics, 1, null);
            }
            javaOnlyMap.put("success", Boolean.TRUE);
        } else {
            javaOnlyMap.put("msg", "no index key");
        }
        if (callback != null) {
            callback.invoke(0, javaOnlyMap);
        }
    }

    private final EventTarget findTargetWithOutToolBar(float f, float f2, UIGroup<?> uIGroup) {
        HashMap map = new HashMap();
        for (int childCount = uIGroup.getChildCount() - 1; -1 < childCount; childCount--) {
            LynxBaseUI childAt = uIGroup.getChildAt(childCount);
            if (!(childAt instanceof LynxFoldToolbar)) {
                if (childAt instanceof UIShadowProxy) {
                    childAt = ((UIShadowProxy) childAt).getChild();
                }
                if (childAt instanceof LynxUI) {
                    map.put(((LynxUI) childAt).getView(), childAt);
                }
            }
        }
        return findUIWithCustomLayoutByChildren(f, f2, uIGroup, map);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public EventTarget findUIWithCustomLayout(float f, float f2, UIGroup<?> uIGroup) {
        EventTarget eventTargetFindUIWithCustomLayout = super.findUIWithCustomLayout(f, f2, uIGroup);
        if (!this.isToolBarInteractionEnable && isToolbarInteractionNotEnable(eventTargetFindUIWithCustomLayout)) {
            Iterator<LynxBaseUI> it = this.mChildren.iterator();
            while (it.hasNext()) {
                if ((it.next() instanceof LynxFoldHeader) && !this.isHeaderFold) {
                    eventTargetFindUIWithCustomLayout = findTargetWithOutToolBar(f, f2, this);
                }
            }
        } else if (this.isHeaderSupportScrollView) {
            changeScrollFlag(!isEventTargetInScrollView(eventTargetFindUIWithCustomLayout));
        }
        Intrinsics.checkNotNull(eventTargetFindUIWithCustomLayout);
        return eventTargetFindUIWithCustomLayout;
    }
}
