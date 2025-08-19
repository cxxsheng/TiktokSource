package com.bytedance.android.ec.store.search.history;

import X.C0XNL;
import X.C614440Nwd;
import X.C614450Nwe;
import X.C614520Nwl;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.ec.store.search.history.HistoryChip;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class HistoryChip extends LinearLayout {
    public static final int e = DimensUtilKt.getDp(5);
    public static final ColorStateList f;
    public static final float g;
    public static final int h;
    public static final int i;
    public final Style a;
    public TextView b;
    public ImageView c;
    public C614440Nwd d;

    public final TextView getContentTv() {
        return this.b;
    }

    public final C614440Nwd getHistory() {
        return this.d;
    }

    public final Style getStyle() {
        return this.a;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Style {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Style[] $VALUES;
        public static final Style ICON;
        public static final Style TEXT;

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        static {
            Style style = new Style("ICON", 0);
            ICON = style;
            Style style2 = new Style("TEXT", 1);
            TEXT = style2;
            Style[] styleArr = {style, style2};
            $VALUES = styleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public Style(String str, int i) {
        }
    }

    private final int getIconId() {
        if (ECShopABSettings.getEC_SHOP_SEARCH_GUIDE_STYLE() != 0) {
            return R.drawable.__res_0x7f085b32;
        }
        return R.drawable.__res_0x7f085b31;
    }

    public final void LIZIZ() {
        setImageResource(getIconId());
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setRotation(0.0f);
        }
    }

    public final void LIZ() {
        setImageResource(getIconId());
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setRotation(180.0f);
        }
    }

    static {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(-15329245);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        f = colorStateListValueOf;
        g = DimensUtilKt.getDp(8);
        h = DimensUtilKt.getDp(6);
        i = DimensUtilKt.getDp(12);
    }

    public static C614520Nwl LIZJ(HistoryChip historyChip) {
        Context context = historyChip.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C614520Nwl(context, historyChip, true);
    }

    private final void setImageResource(int i2) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.setImageResource(i2);
        }
    }

    public final void setHistory(C614440Nwd c614440Nwd) {
        String str;
        this.d = c614440Nwd;
        TextView textView = this.b;
        if (textView != null) {
            if (c614440Nwd != null) {
                str = c614440Nwd.LIZLLL;
            } else {
                str = null;
            }
            textView.setText(str);
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.e.sto.sea.hi.HistoryChip", "com_bytedance_android_ec_store_search_history_HistoryChip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryChip(Context context, Style style) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(style, "style");
        this.a = style;
        setOrientation(0);
        int i2 = C614450Nwe.LIZ[style.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                TextView textView = new TextView(getContext());
                this.b = textView;
                textView.setCompoundDrawablePadding(e);
                TextView textView2 = this.b;
                if (textView2 != null) {
                    textView2.setTextColor(f);
                }
                TextView textView3 = this.b;
                if (textView3 != null) {
                    textView3.setMaxLines(1);
                }
                TextView textView4 = this.b;
                if (textView4 != null) {
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                }
                TextView textView5 = this.b;
                if (textView5 != null) {
                    int i3 = i;
                    int i4 = h;
                    textView5.setPadding(i3, i4, i3, i4);
                }
                TextView textView6 = this.b;
                if (textView6 != null) {
                    textView6.setTextSize(2, 14.0f);
                }
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Nwh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        HistoryChip historyChip = this.a;
                        historyChip.addView(historyChip.b, layoutParams);
                    }
                });
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.c = new ImageView(getContext());
        LIZIZ();
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        final LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int i5 = e;
        layoutParams.setMargins(i5, i5, i5, i5);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Nwj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HistoryChip historyChip = this.a;
                historyChip.addView(historyChip.c, layoutParams);
            }
        });
    }
}
