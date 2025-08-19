package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPagerIndicatorV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rW1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595620rW1 extends View {
    public final int a;
    public boolean b;
    public boolean c;
    public final String d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public Paint h;

    public final void LIZIZ(final boolean z) {
        this.b = z;
        LIZ(null, false);
        postInvalidate();
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.0nRm
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String strLJJIII;
                String str;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (this.a.a == 0) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118daf);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118daa);
                }
                if (z) {
                    str = "已选中 ";
                } else {
                    str = "未选中 ";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(strLJJIII);
                info.setContentDescription(StringBuilderCache.release(sb));
                info.setClassName(Button.class.getName());
                info.setClickable(true);
                info.setFocusable(true);
            }
        });
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.b) {
            paint = this.f;
        } else {
            paint = this.e;
        }
        this.h = paint;
        float fMeasureText = paint.measureText(this.d);
        canvas.drawText(this.d, 0.0f, PublicScreenAreaPagerIndicatorV2.e - this.h.getFontMetrics().descent, this.h);
        if (this.c) {
            float f = PublicScreenAreaPagerIndicatorV2.h;
            canvas.drawCircle(fMeasureText + f, PublicScreenAreaPagerIndicatorV2.d + f, f, this.g);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.pub.vie4.PublicScreenAreaPagerIndicatorV2$TabView", "com_bytedance_android_livesdk_interactivity_api_publicscreen_viewpager_PublicScreenAreaPagerIndicatorV2$TabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Function0 function0, boolean z) {
        int i = this.a;
        if (i != 0 && i == 1) {
            boolean z2 = this.c;
            if (this.b) {
                this.c = false;
            } else {
                this.c = z;
            }
            if (z2 != this.c) {
                postInvalidate();
                if (this.c && function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1595620rW1(Context context, int i) {
        String str;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        Boolean value = C1408340mdx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean zBooleanValue = value.booleanValue();
        if (i == 0) {
            str = "评论区";
        } else {
            str = "聊天频道";
        }
        this.d = str;
        Paint paint = new Paint();
        paint.setColor(PublicScreenAreaPagerIndicatorV2.i);
        paint.setTextSize(UtilityKotlinExtentionsKt.LJIIJ(12));
        if (zBooleanValue) {
            paint.setShadowLayer(8.0f, 0.0f, 0.0f, PublicScreenAreaPagerIndicatorV2.k);
        }
        this.e = paint;
        Paint paint2 = new Paint();
        paint2.setColor(PublicScreenAreaPagerIndicatorV2.j);
        paint2.setTextSize(UtilityKotlinExtentionsKt.LJIIJ(12));
        if (zBooleanValue) {
            paint2.setShadowLayer(8.0f, 0.0f, 0.0f, PublicScreenAreaPagerIndicatorV2.k);
        }
        this.f = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(PublicScreenAreaPagerIndicatorV2.l);
        this.g = paint3;
        this.h = paint;
    }
}
