package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import pl.droidsonroids.gif.GifDrawable;

/* renamed from: X.19U8, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19U8 extends ImageSpan implements Drawable.Callback, Observer<C09BC> {
    public final GifDrawable a;
    public final TextView b;
    public final float c;
    public final float d;
    public final TextExtraStruct e;
    public int f;
    public final Context g;
    public final int h;
    public final int i;
    public final float j;
    public float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f4509m;
    public final int n;
    public String o;
    public final float p;
    public final float q;
    public final float r;

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable who, Runnable what, long j) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable who, Runnable what) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        this.a.setBounds((int) UIUtils.dip2Px(this.g, 2.0f), (int) UIUtils.dip2Px(this.g, 0.0f), (int) UIUtils.dip2Px(this.g, 18.0f), (int) UIUtils.dip2Px(this.g, 16.0f));
        return this.a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            String str = c09bc.LIZ;
            switch (str.hashCode()) {
                case 175757201:
                    if (!str.equals("video_on_render_first_frame")) {
                    }
                    this.a.start();
                    break;
                case 189888713:
                    if (!str.equals("holder_on_pause")) {
                    }
                    this.a.stop();
                    break;
                case 350216171:
                    if (!str.equals("on_page_selected")) {
                    }
                    this.a.start();
                    break;
                case 1628582276:
                    if (!str.equals("on_page_unselected")) {
                    }
                    this.a.stop();
                    break;
                case 1652477882:
                    if (!str.equals("holder_on_resume")) {
                    }
                    this.a.start();
                    break;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) throws JSONException {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        CharSequence text = this.b.getText();
        if (!TextUtils.isEmpty(text) && (text instanceof Spanned)) {
            Spanned spanned = (Spanned) text;
            C19U8[] c19u8Arr = (C19U8[]) spanned.getSpans(0, spanned.length(), C19U8.class);
            if (c19u8Arr != null && c19u8Arr.length != 0) {
                Iterator it = ArrayIteratorKt.iterator(c19u8Arr);
                while (it.hasNext()) {
                    C19U8 c19u8 = (C19U8) it.next();
                    if (drawable == c19u8.a) {
                        CharSequence text2 = c19u8.b.getText();
                        if (!TextUtils.isEmpty(text2) && (text2 instanceof Editable)) {
                            Editable editable = (Editable) text2;
                            int spanStart = editable.getSpanStart(c19u8);
                            int spanEnd = editable.getSpanEnd(c19u8);
                            int spanFlags = editable.getSpanFlags(c19u8);
                            try {
                                ((Editable) text2).removeSpan(c19u8);
                                ((Editable) text2).setSpan(c19u8, spanStart, spanEnd, spanFlags);
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.gif18", "inv6dra1", "java/lang/Exception", ProfileManager.VERSION);
                                StackTraceElement stackTraceElement = new StackTraceElement("FluentTask", "invalidateDrawable", "gifspan", 0);
                                String name = ThreadMethodProxy.currentThread().getName();
                                StringBuffer stringBuffer = new StringBuffer();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("start ");
                                sb.append(spanStart);
                                stringBuffer.append(StringBuilderCache.release(sb));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("end ");
                                sb2.append(spanEnd);
                                stringBuffer.append(StringBuilderCache.release(sb2));
                                stringBuffer.append(C1278270jGA.LIZ(new RuntimeException("GifSpan")));
                                EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(stackTraceElement, stringBuffer.toString(), "GifSpan-Error", name, false, "EnsureNotNull");
                                Intrinsics.checkNotNullExpressionValue(eventBodyWrapEnsure, "wrapEnsure(...)");
                                eventBodyWrapEnsure.put("log_type", "Fluent—Error");
                                EventUploadQueue.enqueue(eventBodyWrapEnsure);
                                return;
                            }
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        if (i + 1 >= i2) {
            return 0;
        }
        Rect bounds = getDrawable().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i3 = fontMetricsInt2.descent;
            int i4 = fontMetricsInt2.ascent;
            int i5 = i4 + ((i3 - i4) / 2);
            int i6 = (bounds.bottom - bounds.top) / 2;
            int i7 = i5 - i6;
            fontMetricsInt.ascent = i7;
            fontMetricsInt.top = i7;
            int i8 = i5 + i6;
            fontMetricsInt.bottom = i8;
            fontMetricsInt.descent = i8;
        }
        float f = this.j;
        if (f != -1.0f) {
            paint.setTextSize(f);
        }
        String strSubstring = text.toString().substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        float fDip2Px = this.d;
        int iMeasureText = (int) (paint.measureText(strSubstring) + this.k);
        if (fDip2Px != 0.0f && iMeasureText > fDip2Px) {
            if (fDip2Px > UIUtils.dip2Px(this.g, 5.0f)) {
                fDip2Px -= UIUtils.dip2Px(this.g, 5.0f);
            }
            while (true) {
                strSubstring = StringsKt__StringsKt.removeRange((CharSequence) strSubstring, strSubstring.length() - 1, strSubstring.length()).toString();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append("…");
                if (((int) (paint.measureText(StringBuilderCache.release(sb)) + r4)) <= fDip2Px && !Character.isHighSurrogate(strSubstring.charAt(strSubstring.length() - 1))) {
                    break;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strSubstring);
            sb2.append("…");
            strSubstring = StringBuilderCache.release(sb2);
        }
        this.o = strSubstring;
        if (strSubstring.charAt(0) == '@') {
            String str = this.o;
            String strSubstring2 = str.substring(1, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            this.o = strSubstring2;
        }
        int iMeasureText2 = (int) (paint.measureText(this.o) + this.k + this.p + this.q + this.r);
        this.f = iMeasureText2;
        return iMeasureText2 + this.n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19U8(GifDrawable drawable, TextView textView, float f, float f2, TextExtraStruct struct, final C1318760kJT c1318760kJT) {
        super(drawable);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.a = drawable;
        this.b = textView;
        this.c = f;
        this.d = f2;
        this.e = struct;
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.g = context;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060078);
        this.i = -1;
        this.j = UIUtils.dip2Px(context, 13.0f);
        this.l = UIUtils.dip2Px(context, 2.0f);
        this.f4509m = UIUtils.dip2Px(context, 1.0f);
        this.n = (int) UIUtils.dip2Px(context, 1.0f);
        this.o = "";
        this.p = UIUtils.dip2Px(context, 18.0f);
        this.q = UIUtils.dip2Px(context, 2.0f);
        this.r = UIUtils.dip2Px(context, 2.0f);
        QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.19U9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1318760kJT c1318760kJT2 = c1318760kJT;
                if (c1318760kJT2 != null) {
                    C19U8 c19u8 = this;
                    c1318760kJT2.al1("on_page_unselected", c19u8, false);
                    c1318760kJT2.al1("on_page_selected", c19u8, false);
                    c1318760kJT2.al1("video_on_render_first_frame", c19u8, false);
                    c1318760kJT2.al1("holder_on_pause", c19u8, false);
                    c1318760kJT2.al1("holder_on_resume", c19u8, false);
                }
                Intrinsics.checkNotNullExpressionValue(this.b.getText(), "getText(...)");
                if (c1318760kJT != null) {
                    this.a.start();
                }
                C19U8 c19u82 = this;
                c19u82.k = UIUtils.dip2Px(c19u82.g, 6.0f);
                C19U8 c19u83 = this;
                c19u83.a.setCallback(c19u83);
                C19U8 c19u84 = this;
                c19u84.b.addTextChangedListener(new C19UA(c19u84));
            }
        });
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (i + 1 >= i2) {
            return;
        }
        if (this.f + f > this.c) {
            this.e.setClickable(false);
            canvas.drawText("…", f, i4, paint);
            return;
        }
        if (text.length() != 0 && text.length() > i && text.charAt(i) == 8230) {
            this.e.setClickable(false);
            canvas.drawText("…", f, i4, paint);
            return;
        }
        this.e.setClickable(true);
        synchronized (C1692760u2h.LIZ()) {
        }
        float f2 = this.j;
        if (f2 != -1.0f) {
            paint.setTextSize(f2);
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        paint.setColor(this.h);
        paint.setAntiAlias(true);
        float f3 = i4;
        float fDip2Px = (fontMetrics.top + f3) - UIUtils.dip2Px(this.g, 1.0f);
        float fDip2Px2 = fontMetrics.bottom + f3 + UIUtils.dip2Px(this.g, 1.0f);
        canvas.save();
        canvas.translate(this.f4509m + f, f3);
        canvas.restore();
        RectF rectF = new RectF(f, fDip2Px, this.f + f, fDip2Px2);
        float f4 = this.l;
        canvas.drawRoundRect(rectF, f4, f4, paint);
        paint.setColor(this.i);
        canvas.drawText(this.o, (this.k / 2.0f) + f + this.p + this.q, f3, paint);
        canvas.save();
        int i6 = paint.getFontMetricsInt().descent;
        canvas.translate(f + this.q, ((i4 + i6) - ((i6 - r0.ascent) / 2)) - (this.a.getBounds().height() / 2));
        this.a.draw(canvas);
        canvas.restore();
    }
}
