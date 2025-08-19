package com.bytedance.android.ec.store.view;

import X.C0NV7;
import X.C0NV8;
import X.C0XNL;
import X.C337470D4s;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopLabelTextView extends LinearLayout {
    public static final /* synthetic */ int a = 0;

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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECShopLabelTextView", "com_bytedance_android_ec_store_view_ECShopLabelTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopLabelTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.util.AttributeSet] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View, android.view.ViewGroup, com.bytedance.android.ec.store.view.ECShopLabelTextView] */
    public final void LIZ(C0NV8 c0nv8, boolean z) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (c0nv8 == null) {
            return;
        }
        final ?? layoutParams = 0;
        layoutParams = 0;
        if (c0nv8.LIZ() != null) {
            SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
            ExtensionsKt.LJI(simpleDraweeView, c0nv8.LIZ());
            ECUrlModel eCUrlModelLIZ = c0nv8.LIZ();
            if (eCUrlModelLIZ != null) {
                int iLIZ = C0NV7.LIZ(Integer.valueOf(eCUrlModelLIZ.getHeight()));
                ECUrlModel eCUrlModelLIZ2 = c0nv8.LIZ();
                if (eCUrlModelLIZ2 != null) {
                    layoutParams = new LinearLayout.LayoutParams(C0NV7.LIZ(Integer.valueOf(eCUrlModelLIZ2.getWidth())), iLIZ);
                }
            }
            addView(simpleDraweeView, layoutParams);
            return;
        }
        if (c0nv8.LIZIZ() != null) {
            float fIntValue = 12.0f;
            if (z) {
                final Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final int i = 0;
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, layoutParams, i) { // from class: X.0457
                    public final Paint a;

                    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.AutoShrinkTextView", "com_bytedance_android_ec_store_view_AutoShrinkTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // android.widget.TextView
                    public final void setText(CharSequence text, TextView.BufferType type) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        Intrinsics.checkNotNullParameter(type, "type");
                        super.setText(text, type);
                        LJIJJ(getWidth(), text.toString());
                    }

                    public final void LJIJJ(int i2, String str) {
                        if (i2 > 0) {
                            int paddingLeft = (i2 - getPaddingLeft()) - getPaddingRight();
                            float textSize = getTextSize();
                            this.a.setTextSize(textSize);
                            while (true) {
                                if (this.a.measureText(str) <= paddingLeft) {
                                    break;
                                }
                                textSize -= 1.0f;
                                if (textSize <= 1.0f) {
                                    textSize = 1.0f;
                                    break;
                                }
                                this.a.setTextSize(textSize);
                            }
                            setTextSize(0, textSize);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, layoutParams, i);
                        Intrinsics.checkNotNullParameter(context, "context");
                        TextPaint textPaint = new TextPaint();
                        this.a = textPaint;
                        textPaint.set((Paint) getPaint());
                        setGravity(17);
                    }

                    @Override // android.view.View
                    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
                        if (i2 != i4) {
                            LJIJJ(i2, getText().toString());
                        }
                    }
                };
                appCompatTextView.setText(c0nv8.LIZIZ());
                appCompatTextView.setMaxLines(1);
                appCompatTextView.setEllipsize(null);
                appCompatTextView.setIncludeFontPadding(false);
                Integer numLJ = c0nv8.LJ();
                if (numLJ != null) {
                    fIntValue = numLJ.intValue();
                }
                appCompatTextView.setTextSize(2, fIntValue);
                C337470D4s.LJFF(appCompatTextView, appCompatTextView.getPaint(), c0nv8.LIZLLL());
                ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                String strLIZJ = c0nv8.LIZJ();
                eCColorUtils.getClass();
                Integer numLIZIZ = ECColorUtils.LIZIZ(strLIZJ);
                if (numLIZIZ != null) {
                    appCompatTextView.setTextColor(numLIZIZ.intValue());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
                addView(appCompatTextView);
                return;
            }
            TextView textView = new TextView(getContext());
            textView.setText(c0nv8.LIZIZ());
            textView.setMaxLines(1);
            textView.setEllipsize(null);
            Integer numLJ2 = c0nv8.LJ();
            if (numLJ2 != null) {
                fIntValue = numLJ2.intValue();
            }
            textView.setTextSize(2, fIntValue);
            C337470D4s.LJFF(textView, textView.getPaint(), c0nv8.LIZLLL());
            ECColorUtils eCColorUtils2 = ECColorUtils.INSTANCE;
            String strLIZJ2 = c0nv8.LIZJ();
            eCColorUtils2.getClass();
            Integer numLIZIZ2 = ECColorUtils.LIZIZ(strLIZJ2);
            if (numLIZIZ2 != null) {
                textView.setTextColor(numLIZIZ2.intValue());
            }
            addView(textView);
        }
    }
}
