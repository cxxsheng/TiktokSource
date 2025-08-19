package com.bytedance.android.ec.window.base.search.history;

import X.C0XNL;
import X.C614630Nww;
import X.C614680Nx1;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.ec.window.base.search.history.ECWindowHistoryChip;
import com.bytedance.android.replay.ReplayContext;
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
public final class ECWindowHistoryChip extends LinearLayout {
    public static final int d = DimensUtilKt.getDp(5);
    public static final ColorStateList e;
    public static final float f;
    public static final int g;
    public static final int h;
    public TextView a;
    public ImageView b;
    public C614630Nww c;

    public final C614630Nww getHistory() {
        return this.c;
    }

    public final void LIZ() {
        setImageResource(R.drawable.__res_0x7f085b30);
    }

    public final void LIZIZ() {
        setImageResource(R.drawable.__res_0x7f085b31);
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

    static {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(-15329245);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        e = colorStateListValueOf;
        f = DimensUtilKt.getDp(8);
        g = DimensUtilKt.getDp(6);
        h = DimensUtilKt.getDp(12);
    }

    private final void setImageResource(int i) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            imageView2.setImageResource(i);
        }
    }

    public final void setHistory(C614630Nww c614630Nww) {
        String str;
        this.c = c614630Nww;
        TextView textView = this.a;
        if (textView != null) {
            if (c614630Nww != null) {
                str = c614630Nww.LIZLLL;
            } else {
                str = null;
            }
            textView.setText(str);
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.b;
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
                CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.sea.hi.ECWindowHistoryChip", "com_bytedance_android_ec_window_base_search_history_ECWindowHistoryChip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowHistoryChip(Context context, Style style) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(style, "style");
        setOrientation(0);
        int i = C614680Nx1.LIZ[style.ordinal()];
        if (i != 1) {
            if (i == 2) {
                TextView textView = new TextView(getContext());
                this.a = textView;
                textView.setCompoundDrawablePadding(d);
                TextView textView2 = this.a;
                if (textView2 != null) {
                    textView2.setTextColor(e);
                }
                TextView textView3 = this.a;
                if (textView3 != null) {
                    textView3.setMaxLines(1);
                }
                TextView textView4 = this.a;
                if (textView4 != null) {
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                }
                TextView textView5 = this.a;
                if (textView5 != null) {
                    int i2 = h;
                    int i3 = g;
                    textView5.setPadding(i2, i3, i2, i3);
                }
                TextView textView6 = this.a;
                if (textView6 != null) {
                    textView6.setTextSize(2, 14.0f);
                }
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Nx0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view;
                        TextView textView7;
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        ECWindowHistoryChip eCWindowHistoryChip = this.a;
                        eCWindowHistoryChip.addView(eCWindowHistoryChip.a, layoutParams);
                        ViewParent parent = this.a.getParent();
                        Object parent2 = null;
                        if (parent != null) {
                            parent2 = parent.getParent();
                        }
                        if ((parent2 instanceof View) && (view = (View) parent2) != null && (textView7 = this.a.a) != null) {
                            textView7.setMaxWidth(view.getWidth() - (ECWindowHistoryChip.d * 2));
                        }
                    }
                });
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        imageView.setImageResource(R.drawable.__res_0x7f085b31);
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        final LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int i4 = d;
        layoutParams.setMargins(i4, i4, i4, i4);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Nx4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECWindowHistoryChip eCWindowHistoryChip = this.a;
                eCWindowHistoryChip.addView(eCWindowHistoryChip.b, layoutParams);
            }
        });
    }
}
