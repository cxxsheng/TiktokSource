package com.bytedance.android.livesdk.feed.widget;

import X.C05JX;
import X.C0BFQ;
import X.C0BFR;
import X.C0XNL;
import X.C2284211EMe;
import X.InterfaceC281890AuW;
import Y.ACListenerS3S0301000_6;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes52.dex */
public class LiveTabIndicator extends HorizontalScrollView {
    public LinearLayout a;
    public C0BFQ b;
    public boolean c;
    public final Map<Long, Boolean> d;
    public List<C2284211EMe> e;
    public C0BFR f;

    public int getLayoutId() {
        return R.layout.__res_0x7f0d428e;
    }

    private InterfaceC281890AuW getParentViewPager() {
        ViewParent parent = this;
        while (parent != null && !(parent instanceof InterfaceC281890AuW)) {
            parent = parent.getParent();
        }
        return (InterfaceC281890AuW) parent;
    }

    public int[] getLeftAndRightPadding() {
        if (this.e.size() == 1) {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(getResources().getDisplayMetrics().density * 16.0f);
            int screenWidth = (int) ((UIUtils.getScreenWidth(getContext()) - textPaint.measureText(this.e.get(0).LJIIIIZZ())) / 2.0f);
            return new int[]{screenWidth, screenWidth};
        }
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
        return new int[]{iDip2Px, iDip2Px};
    }

    public int getItemGap() {
        float size;
        if (this.e.size() <= 5 && this.e.size() > 1) {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(getResources().getDisplayMetrics().scaledDensity * 16.0f);
            Context context = getContext();
            if (this.e.size() <= 5) {
                size = (375 / this.e.size()) - 32;
            } else {
                size = 48.0f;
            }
            float fDip2Px = UIUtils.dip2Px(context, size);
            Iterator<C2284211EMe> it = this.e.iterator();
            int i = 0;
            while (it.hasNext()) {
                float fMeasureText = textPaint.measureText(it.next().LJIIIIZZ());
                float f = i;
                if (fMeasureText <= fDip2Px) {
                    fMeasureText = fDip2Px;
                }
                i = (int) (f + fMeasureText);
            }
            int width = getWidth();
            int[] leftAndRightPadding = getLeftAndRightPadding();
            return (((width - leftAndRightPadding[0]) - leftAndRightPadding[1]) - i) / (this.e.size() - 1);
        }
        return (int) UIUtils.dip2Px(getContext(), 30.0f);
    }

    public void setOnTabClickListener(C0BFQ c0bfq) {
        this.b = c0bfq;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.w.LiveTabIndicator", "com_bytedance_android_livesdk_feed_widget_LiveTabIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setTitles(List<C2284211EMe> list) {
        if (getWidth() != 0) {
            LIZ(list);
            return;
        }
        if (this.f == null) {
            this.f = new C0BFR(this, list);
        }
        C0BFR c0bfr = this.f;
        c0bfr.a = list;
        removeOnLayoutChangeListener(c0bfr);
        addOnLayoutChangeListener(this.f);
    }

    public final void LIZIZ(C2284211EMe c2284211EMe) {
        int childCount = this.a.getChildCount();
        for (int i = 0; i < childCount; i++) {
            C05JX c05jx = (C05JX) this.a.getChildAt(i);
            long jLJFF = this.e.get(i).LJFF();
            if (jLJFF == c2284211EMe.LJFF()) {
                c05jx.setChecked(true);
                ((HashMap) this.d).put(Long.valueOf(jLJFF), Boolean.TRUE);
                this.e.get(i).LJIJ = true;
            } else {
                c05jx.setChecked(false);
                ((HashMap) this.d).put(Long.valueOf(jLJFF), Boolean.FALSE);
                this.e.get(i).LJIJ = false;
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        InterfaceC281890AuW parentViewPager;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            InterfaceC281890AuW parentViewPager2 = getParentViewPager();
            if (parentViewPager2 != null) {
                parentViewPager2.LIZ();
            }
        } else if (motionEvent.getAction() == 2) {
            if (zOnInterceptTouchEvent && (parentViewPager = getParentViewPager()) != null) {
                parentViewPager.LIZ();
            }
        } else {
            InterfaceC281890AuW parentViewPager3 = getParentViewPager();
            if (parentViewPager3 != null) {
                parentViewPager3.LIZ();
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.w.LiveTabIndicator", "com_bytedance_android_livesdk_feed_widget_LiveTabIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List<C2284211EMe> list) {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            if (!CollectionUtils.isEmpty(list)) {
                this.e = list;
                for (int i = 0; i < list.size(); i++) {
                    C2284211EMe c2284211EMe = list.get(i);
                    if (i == 0 && this.c) {
                        ((HashMap) this.d).put(Long.valueOf(c2284211EMe.LJFF()), Boolean.TRUE);
                        this.c = false;
                    }
                    C05JX c05jx = new C05JX(getContext());
                    float fDip2Px = UIUtils.dip2Px(getContext(), this.e.size() <= 5 ? (375 / this.e.size()) - 32 : 48.0f);
                    TextPaint textPaint = new TextPaint();
                    float fMeasureText = textPaint.measureText(c2284211EMe.LJIIIIZZ());
                    textPaint.setTextSize(getResources().getDisplayMetrics().density * 16.0f);
                    if (fDip2Px <= fMeasureText) {
                        fDip2Px = fMeasureText;
                    }
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) fDip2Px, -1);
                    int[] leftAndRightPadding = getLeftAndRightPadding();
                    int itemGap = getItemGap();
                    if (i == 0) {
                        layoutParams.setMargins(leftAndRightPadding[0], 0, 0, 0);
                        layoutParams.setMarginStart(leftAndRightPadding[0]);
                        layoutParams.setMarginEnd(0);
                    } else if (i == this.e.size() - 1) {
                        layoutParams.setMargins(itemGap, 0, leftAndRightPadding[1], 0);
                        layoutParams.setMarginStart(itemGap);
                        layoutParams.setMarginEnd(leftAndRightPadding[1]);
                    } else {
                        layoutParams.setMargins(itemGap, 0, 0, 0);
                        layoutParams.setMarginStart(itemGap);
                        layoutParams.setMarginEnd(0);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c05jx, layoutParams);
                    c05jx.setGravity(17);
                    c05jx.setTextAlignment(4);
                    c05jx.setTextColor(getResources().getColorStateList(R.color.__res_0x7f06209f));
                    c05jx.setText(c2284211EMe.LJIIIIZZ());
                    c05jx.setIndicatorWidth((int) UIUtils.dip2Px(getContext(), this.e.size() <= 5 ? (375 / this.e.size()) - 32 : 48.0f));
                    if (((HashMap) this.d).containsKey(Long.valueOf(c2284211EMe.LJFF()))) {
                        c05jx.setChecked(((Boolean) ((HashMap) this.d).get(Long.valueOf(c2284211EMe.LJFF()))).booleanValue());
                    }
                    c05jx.a.setTextSize(1, 16.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c05jx, new ACListenerS3S0301000_6(this, c2284211EMe, i, c05jx, 7));
                    this.a.addView(c05jx);
                }
                if (list.size() == 1) {
                    setVisibility(8);
                }
            }
        }
    }

    public LiveTabIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = true;
        this.d = new HashMap();
        HorizontalScrollView.inflate(getContext(), getLayoutId(), this);
        setHorizontalScrollBarEnabled(false);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e11);
    }

    public LiveTabIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.c = true;
        this.d = new HashMap();
        HorizontalScrollView.inflate(getContext(), getLayoutId(), this);
        setHorizontalScrollBarEnabled(false);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e11);
    }
}
