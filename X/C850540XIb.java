package X;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.larus.business.markdown.api.extplugin.image.ICustomImgHandler;
import com.larus.business.markdown.api.extplugin.image.ICustomImgSpan;
import com.larus.business.markdown.api.extplugin.image.ICustomImgWidget;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.image.ImageSize;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850540XIb extends ReplacementSpan implements ICustomImgSpan {
    public final int a;
    public final int b;
    public final String c;
    public final MarkwonTheme d;
    public final boolean e;
    public final ImageSize f;
    public final Integer g;
    public final int h;
    public final int i;
    public final int j;
    public final Rect k;
    public final ICustomImgHandler l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Object> f2433m;
    public ICustomImgWidget n;
    public final Rect o;
    public TextView p;
    public Size q;

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final int getEndIndex() {
        return this.b;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final Integer getImgBgColor() {
        return this.g;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final int getImgCornerRadius() {
        return this.h;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final Map<String, Object> getPayload() {
        return this.f2433m;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final boolean getReplacementTextIsLink() {
        return this.e;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final int getStartIndex() {
        return this.a;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final MarkwonTheme getTheme() {
        return this.d;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final String getUrl() {
        return this.c;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final ICustomImgWidget getWidget() {
        return this.n;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final void setWidget(ICustomImgWidget iCustomImgWidget) {
        this.n = iCustomImgWidget;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final void afterAttach(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.getText();
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final void onDetach(TextView textView) {
        View viewAsView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(textView, "textView");
        ICustomImgWidget iCustomImgWidget = this.n;
        if (iCustomImgWidget != null && (viewAsView = iCustomImgWidget.asView()) != null) {
            ViewParent parent = viewAsView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewAsView);
            }
        }
        this.p = null;
    }

    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    public final void LIZ(Spanned text, ICustomImgSpan span) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(span, "span");
        ICustomImgWidget iCustomImgWidget = this.n;
        if (iCustomImgWidget != null) {
            iCustomImgWidget.LIZ(text, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046 A[Catch: Exception -> 0x00ef, TryCatch #0 {Exception -> 0x00ef, blocks: (B:3:0x000c, B:5:0x0017, B:7:0x001c, B:9:0x0020, B:11:0x0026, B:13:0x002a, B:16:0x0030, B:24:0x0080, B:26:0x008b, B:27:0x008d, B:32:0x0096, B:34:0x009a, B:40:0x00b6, B:36:0x00a0, B:38:0x00af, B:39:0x00b3, B:42:0x00eb, B:17:0x0046, B:19:0x004a, B:21:0x0050, B:23:0x0058), top: B:50:0x000c }] */
    @Override // com.larus.business.markdown.api.extplugin.image.ICustomImgSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void beforeAttach(android.widget.TextView r12, android.text.Spanned r13) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C850540XIb.beforeAttach(android.widget.TextView, android.text.Spanned):void");
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        TextView textView;
        int height;
        Intrinsics.checkNotNullParameter(paint, "paint");
        if ((charSequence == null || charSequence.length() != i2) && (textView = this.p) != null) {
            height = (int) ((this.q.getHeight() - textView.getLineSpacingExtra()) / textView.getLineSpacingMultiplier());
        } else {
            height = this.q.getHeight();
        }
        if (fontMetricsInt != null) {
            int i3 = -this.q.getHeight();
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("span_size, get: ");
        sb.append(this.q.getWidth());
        sb.append(", ");
        sb.append(height);
        StringBuilderCache.release(sb);
        return this.q.getWidth();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0096  */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r11, java.lang.CharSequence r12, int r13, int r14, float r15, int r16, int r17, int r18, android.graphics.Paint r19) {
        /*
            r10 = this;
            r5 = r16
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "paint"
            r1 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r4 = r10
            android.widget.TextView r2 = r4.p
            if (r2 != 0) goto L14
            return
        L14:
            com.larus.business.markdown.api.extplugin.image.ICustomImgWidget r0 = r4.n
            if (r0 != 0) goto L19
            return
        L19:
            android.view.View r8 = r0.asView()
            r6 = r12
            boolean r0 = r6 instanceof android.text.SpannableString
            r7 = r13
            if (r0 == 0) goto L96
            r1 = r6
            android.text.SpannableString r1 = (android.text.SpannableString) r1
            if (r1 == 0) goto L96
            java.lang.Class<io.noties.markwon.core.spans.MarkdownSpanInfo> r0 = io.noties.markwon.core.spans.MarkdownSpanInfo.class
            java.lang.Object[] r1 = r1.getSpans(r7, r14, r0)
            java.lang.String r0 = "getSpans(start, end, T::class.java)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.Object r0 = kotlin.collections.ArraysKt.firstOrNull(r1)
            io.noties.markwon.core.spans.MarkdownSpanInfo r0 = (io.noties.markwon.core.spans.MarkdownSpanInfo) r0
            if (r0 == 0) goto L96
            int r0 = r0.getAlpha()
            float r1 = (float) r0
        L40:
            r0 = 255(0xff, float:3.57E-43)
            float r0 = (float) r0
            float r1 = r1 / r0
            r8.setAlpha(r1)
            int r18 = r18 - r5
            android.util.Size r0 = r4.q
            int r0 = r0.getHeight()
            int r18 = r18 - r0
            int r1 = r18 / 2
            int r0 = r2.getTop()
            int r5 = r5 + r0
            int r0 = r2.getPaddingTop()
            int r5 = r5 + r0
            int r5 = r5 + r1
            int r3 = (int) r15
            int r0 = r2.getLeft()
            int r3 = r3 + r0
            int r0 = r2.getPaddingLeft()
            int r3 = r3 + r0
            android.view.ViewGroup$LayoutParams r2 = r8.getLayoutParams()
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r1)
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r0 = r2.topMargin
            if (r0 != r5) goto La9
            int r0 = r2.leftMargin
            if (r0 != r3) goto La9
            int r0 = r8.getVisibility()
            if (r0 == 0) goto L99
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "span just show image marginTop "
            r1.append(r0)
            r1.append(r5)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r8.setVisibility(r0)
            return
        L96:
            r1 = 1132396544(0x437f0000, float:255.0)
            goto L40
        L99:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "span already show image marginTop "
            r1.append(r0)
            r1.append(r5)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return
        La9:
            android.view.ViewGroup$LayoutParams r0 = r8.getLayoutParams()
            if (r0 == 0) goto Lc6
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            r0.topMargin = r5
            r0.leftMargin = r3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r8, r0)
            r0 = 4
            r8.setVisibility(r0)
            Y.ARunnableS38S0201000_20 r3 = new Y.ARunnableS38S0201000_20
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            t.TimonTransmit.android_view_View_post(r8, r3)
            return
        Lc6:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C850540XIb.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
    }

    public C850540XIb(int i, int i2, String url, MarkwonTheme theme, boolean z, ImageSize imageSize, Integer num, int i3, int i4, int i5, Rect rect, ICustomImgHandler iCustomImgHandler, Map map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.a = i;
        this.b = i2;
        this.c = url;
        this.d = theme;
        this.e = z;
        this.f = imageSize;
        this.g = num;
        this.h = i3;
        this.i = i4;
        this.j = i5;
        this.k = rect;
        this.l = iCustomImgHandler;
        this.f2433m = map;
        this.n = null;
        this.o = new Rect();
        this.q = new Size(0, 0);
    }
}
