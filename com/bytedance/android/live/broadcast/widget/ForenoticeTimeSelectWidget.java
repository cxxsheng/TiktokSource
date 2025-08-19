package com.bytedance.android.live.broadcast.widget;

import X.C0BDM;
import X.InterfaceC1448670nh0;
import Y.ACListenerS43S0100000_6;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.presenter.ForenoticeSettingPresenter;
import com.bytedance.android.live.broadcast.widget.ForenoticeTimeSelectWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.overscroll.OverScrollDecoratorHelper;
import com.bytedance.android.livesdk.widget.LiveNumberPicker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ForenoticeTimeSelectWidget extends LiveRecyclableWidget {
    public static final String[] i = {"每周一", "每周二", "每周三", "每周四", "每周五", "每周六", "每周日"};
    public static final String[] j = {"00", "10", "20", "30", "40", "50"};
    public static final String[] k;
    public final int a;
    public final ForenoticeSettingPresenter b;
    public final Lazy c;
    public LiveNumberPicker d;
    public LiveNumberPicker e;
    public LinearLayout f;
    public final List<TextView> g;
    public final ACListenerS43S0100000_6 h;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e38;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ((ArrayList) this.g).clear();
    }

    public final InterfaceC1448670nh0 Ig() {
        return (InterfaceC1448670nh0) this.c.getValue();
    }

    static {
        String[] strArr = new String[24];
        int i2 = 0;
        while (true) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i2);
            String strRelease = StringBuilderCache.release(sb);
            while (true) {
                strArr[i2] = strRelease;
                i2++;
                if (i2 < 24) {
                    if (i2 >= 10) {
                        strRelease = String.valueOf(i2);
                    }
                } else {
                    k = strArr;
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.d = (LiveNumberPicker) findViewById(R.id.kvl);
        this.e = (LiveNumberPicker) findViewById(R.id.q_v);
        this.f = (LinearLayout) findViewById(R.id.fo4);
        OverScrollDecoratorHelper.setUpOverScroll((HorizontalScrollView) findViewById(R.id.sr_));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws NumberFormatException {
        Pair pair;
        int i2;
        float f;
        boolean z;
        ((ArrayList) this.g).clear();
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            String[] strArr = i;
            int length = strArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                final String str = strArr[i3];
                int i5 = i4 + 1;
                final AppCompatTextView appCompatTextView = new AppCompatTextView(this.context);
                appCompatTextView.setGravity(17);
                appCompatTextView.setWidth((int) UtilityKotlinExtentionsKt.LJIIIZ(60.0f));
                appCompatTextView.setHeight((int) UtilityKotlinExtentionsKt.LJIIIZ(28.0f));
                appCompatTextView.setText(str);
                appCompatTextView.setTag(new C0BDM(i4));
                appCompatTextView.setTextSize(1, 13.0f);
                appCompatTextView.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(Ig().LJIILIIL()));
                appCompatTextView.setBackgroundResource(Ig().LJI());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, this.h);
                LiveAccessibilityHelper.LIZLLL(appCompatTextView, new AccessibilityDelegateCompat() { // from class: X.1CVa
                    /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onInitializeAccessibilityNodeInfo(android.view.View r4, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r5) {
                        /*
                            r3 = this;
                            java.lang.String r0 = "host"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            java.lang.String r0 = "info"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            super.onInitializeAccessibilityNodeInfo(r4, r5)
                            r2 = 1
                            r5.setCheckable(r2)
                            androidx.appcompat.widget.AppCompatTextView r0 = r1
                            java.lang.Object r0 = r0.getTag()
                            if (r0 == 0) goto L46
                            androidx.appcompat.widget.AppCompatTextView r0 = r1
                            java.lang.Object r0 = r0.getTag()
                            boolean r0 = r0 instanceof X.C0BDM
                            if (r0 == 0) goto L46
                            androidx.appcompat.widget.AppCompatTextView r0 = r1
                            java.lang.Object r1 = r0.getTag()
                            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.ForenoticeTimeSelectWidget.DateItemState"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                            X.0BDM r1 = (X.C0BDM) r1
                            boolean r0 = r1.LIZIZ
                            if (r0 != r2) goto L46
                        L34:
                            r5.setChecked(r2)
                            java.lang.Class<android.widget.CheckBox> r0 = android.widget.CheckBox.class
                            java.lang.String r0 = r0.getName()
                            r5.setClassName(r0)
                            java.lang.String r0 = r2
                            r5.setContentDescription(r0)
                            return
                        L46:
                            r2 = 0
                            goto L34
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2235551CVa.onInitializeAccessibilityNodeInfo(android.view.View, androidx.core.view.accessibility.AccessibilityNodeInfoCompat):void");
                    }
                });
                if (this.b.g[i4] == 1) {
                    z = true;
                } else {
                    z = false;
                }
                Jg(appCompatTextView, z);
                ((ArrayList) this.g).add(appCompatTextView);
                i3++;
                i4 = i5;
            }
            Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) this.g);
            ((ArrayList) this.g).remove(r1.size() - 1);
            ((ArrayList) this.g).add(0, objLast);
            Iterator it = ((ArrayList) this.g).iterator();
            int i6 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view = (View) next;
                if (i6 == 0) {
                    f = 0.0f;
                } else {
                    f = 8.0f;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(f);
                linearLayout.addView(view, layoutParams);
                i6 = i7;
            }
        }
        LiveNumberPicker liveNumberPicker = this.d;
        if (liveNumberPicker != null) {
            liveNumberPicker.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(Ig().LIZ()));
            liveNumberPicker.setDividerColor(UtilityKotlinExtentionsKt.LJIILIIL(Ig().LJIIL()));
            liveNumberPicker.setStartNumber(0);
            String[] strArr2 = k;
            liveNumberPicker.setEndNumber(strArr2.length - 1);
            liveNumberPicker.setCustomTextArray(strArr2);
        }
        LiveNumberPicker liveNumberPicker2 = this.e;
        String[] strArr3 = j;
        if (liveNumberPicker2 != null) {
            liveNumberPicker2.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(Ig().LIZ()));
            liveNumberPicker2.setDividerColor(UtilityKotlinExtentionsKt.LJIILIIL(Ig().LJIIL()));
            liveNumberPicker2.setStartNumber(0);
            liveNumberPicker2.setEndNumber(strArr3.length - 1);
            liveNumberPicker2.setCustomTextArray(strArr3);
        }
        LiveNumberPicker liveNumberPicker3 = this.d;
        if (liveNumberPicker3 != null) {
            liveNumberPicker3.setOnValueChangeListener(null);
        }
        LiveNumberPicker liveNumberPicker4 = this.e;
        if (liveNumberPicker4 != null) {
            liveNumberPicker4.setOnValueChangeListener(null);
        }
        this.b.getClass();
        try {
            String str2 = new SimpleDateFormat("HHmm", Locale.CHINA).format(new Date());
            Intrinsics.checkNotNull(str2);
            String strSubstring = str2.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i8 = Integer.parseInt(strSubstring);
            String strSubstring2 = str2.substring(2, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            int i9 = Integer.parseInt(strSubstring2);
            if (i9 % 10 >= 5) {
                i2 = (i9 / 10) + 1;
            } else {
                i2 = i9 / 10;
            }
            if (i2 >= strArr3.length) {
                i8++;
                i2 = 0;
            }
            if (i8 >= k.length) {
                i8 = 0;
            }
            pair = new Pair(Integer.valueOf(i8), Integer.valueOf(i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre.for34", "grea1tiind", "java/lang/Exception", ProfileManager.VERSION);
            pair = new Pair(0, 0);
        }
        if (((Number) pair.getFirst()).intValue() >= 0 && ((Number) pair.getFirst()).intValue() < k.length && ((Number) pair.getSecond()).intValue() >= 0 && ((Number) pair.getSecond()).intValue() < strArr3.length) {
            LiveNumberPicker liveNumberPicker5 = this.d;
            if (liveNumberPicker5 != null) {
                liveNumberPicker5.setCurrentNumber(((Number) pair.getFirst()).intValue());
            }
            LiveNumberPicker liveNumberPicker6 = this.e;
            if (liveNumberPicker6 != null) {
                liveNumberPicker6.setCurrentNumber(((Number) pair.getSecond()).intValue());
            }
        }
        LiveNumberPicker liveNumberPicker7 = this.d;
        if (liveNumberPicker7 != null) {
            liveNumberPicker7.setOnValueChangeListener(new LiveNumberPicker.OnValueChangeListener() { // from class: X.1CWg
                @Override // com.bytedance.android.livesdk.widget.LiveNumberPicker.OnValueChangeListener
                public final void onValueChange(LiveNumberPicker liveNumberPicker8, int i10, int i11) {
                    if (i11 >= 0) {
                        String[] strArr4 = ForenoticeTimeSelectWidget.i;
                        String[] strArr5 = ForenoticeTimeSelectWidget.k;
                        if (i11 < strArr5.length) {
                            ForenoticeTimeSelectWidget forenoticeTimeSelectWidget = this.LIZ;
                            forenoticeTimeSelectWidget.b.e = strArr5[i11];
                            LiveAccessibilityHelper.LJIILJJIL(forenoticeTimeSelectWidget.d);
                        }
                    }
                }
            });
        }
        LiveNumberPicker liveNumberPicker8 = this.e;
        if (liveNumberPicker8 != null) {
            liveNumberPicker8.setOnValueChangeListener(new LiveNumberPicker.OnValueChangeListener() { // from class: X.1CWh
                @Override // com.bytedance.android.livesdk.widget.LiveNumberPicker.OnValueChangeListener
                public final void onValueChange(LiveNumberPicker liveNumberPicker9, int i10, int i11) {
                    if (i11 >= 0) {
                        String[] strArr4 = ForenoticeTimeSelectWidget.i;
                        String[] strArr5 = ForenoticeTimeSelectWidget.j;
                        if (i11 < strArr5.length) {
                            ForenoticeTimeSelectWidget forenoticeTimeSelectWidget = this.LIZ;
                            forenoticeTimeSelectWidget.b.f = strArr5[i11];
                            LiveAccessibilityHelper.LJIILJJIL(forenoticeTimeSelectWidget.e);
                        }
                    }
                }
            });
        }
        LiveNumberPicker liveNumberPicker9 = this.d;
        if (liveNumberPicker9 != null) {
            this.b.e = liveNumberPicker9.getCustomText(liveNumberPicker9.getCurrentNumber());
        }
        LiveNumberPicker liveNumberPicker10 = this.e;
        if (liveNumberPicker10 != null) {
            this.b.f = liveNumberPicker10.getCustomText(liveNumberPicker10.getCurrentNumber());
        }
        LiveAccessibilityHelper.LIZLLL(this.d, new AccessibilityDelegateCompat() { // from class: X.1CWe
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                int currNumIndex;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setSelected(true);
                LiveNumberPicker liveNumberPicker11 = this.a.d;
                if (liveNumberPicker11 != null) {
                    currNumIndex = liveNumberPicker11.getCurrNumIndex();
                } else {
                    currNumIndex = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                String[] strArr4 = ForenoticeTimeSelectWidget.i;
                sb.append(ForenoticeTimeSelectWidget.k[currNumIndex]);
                sb.append((char) 26102);
                info.setContentDescription(StringBuilderCache.release(sb));
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                int currNumIndex = 0;
                if (4 == event.getEventType()) {
                    LiveNumberPicker liveNumberPicker11 = this.a.d;
                    if (liveNumberPicker11 != null) {
                        currNumIndex = liveNumberPicker11.getCurrNumIndex();
                    }
                    List<CharSequence> text = event.getText();
                    StringBuilder sb = StringBuilderCache.get();
                    String[] strArr4 = ForenoticeTimeSelectWidget.i;
                    String[] strArr5 = ForenoticeTimeSelectWidget.k;
                    sb.append(strArr5[currNumIndex]);
                    sb.append((char) 26102);
                    text.add(StringBuilderCache.release(sb));
                    event.setItemCount(strArr5.length);
                    event.setCurrentItemIndex(currNumIndex);
                }
            }
        });
        LiveAccessibilityHelper.LIZLLL(this.e, new AccessibilityDelegateCompat() { // from class: X.1CWd
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                int currNumIndex;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setSelected(true);
                LiveNumberPicker liveNumberPicker11 = this.a.e;
                if (liveNumberPicker11 != null) {
                    currNumIndex = liveNumberPicker11.getCurrNumIndex();
                } else {
                    currNumIndex = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                String[] strArr4 = ForenoticeTimeSelectWidget.i;
                sb.append(ForenoticeTimeSelectWidget.j[currNumIndex]);
                sb.append((char) 20998);
                info.setContentDescription(StringBuilderCache.release(sb));
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                int currNumIndex = 0;
                if (4 == event.getEventType()) {
                    LiveNumberPicker liveNumberPicker11 = this.a.e;
                    if (liveNumberPicker11 != null) {
                        currNumIndex = liveNumberPicker11.getCurrNumIndex();
                    }
                    List<CharSequence> text = event.getText();
                    StringBuilder sb = StringBuilderCache.get();
                    String[] strArr4 = ForenoticeTimeSelectWidget.i;
                    String[] strArr5 = ForenoticeTimeSelectWidget.j;
                    sb.append(strArr5[currNumIndex]);
                    sb.append((char) 20998);
                    text.add(StringBuilderCache.release(sb));
                    event.setItemCount(strArr5.length);
                    event.setCurrentItemIndex(currNumIndex);
                }
            }
        });
    }

    public ForenoticeTimeSelectWidget(int i2, ForenoticeSettingPresenter mPresenter) {
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        this.a = i2;
        this.b = mPresenter;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 249));
        this.g = new ArrayList();
        this.h = new ACListenerS43S0100000_6(this, 81);
    }

    public final void Jg(TextView textView, boolean z) {
        if (z) {
            textView.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(Ig().LJ()));
            textView.setBackgroundResource(Ig().LJIIIIZZ());
        } else {
            textView.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(Ig().LJIILIIL()));
            textView.setBackgroundResource(Ig().LJI());
        }
        Object tag = textView.getTag();
        if (tag != null && (tag instanceof C0BDM)) {
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.widget.ForenoticeTimeSelectWidget.DateItemState");
            ((C0BDM) tag).LIZIZ = z;
        }
    }
}
