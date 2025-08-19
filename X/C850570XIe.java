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
import com.larus.business.markdown.api.SpanUtilsKt;
import com.larus.business.markdown.api.depend.ICustomDataHandler;
import io.noties.markwon.html.customdata.ICustomDataSpan;
import io.noties.markwon.html.customdata.ICustomDataWidget;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850570XIe extends ReplacementSpan implements ICustomDataSpan {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;
    public int h;
    public final ICustomDataHandler i;
    public Map<String, ? extends Object> j;
    public final boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f2434m;
    public Spanned n;
    public ICustomDataWidget o;
    public Size p;

    public C850570XIe() {
        throw null;
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    public final String getDataExtra() {
        return this.d;
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    public final String getDataTag() {
        return this.e;
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    public final String getDataType() {
        return this.a;
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    public final String getDataValue() {
        return this.b;
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    public final String getDataValueId() {
        return this.c;
    }

    public final boolean LIZJ() {
        if ((Intrinsics.areEqual(this.a, "mixed_media_card") || Intrinsics.areEqual(this.a, "creation") || Intrinsics.areEqual(this.a, "vlm_mixed_media_card")) && this.k) {
            return true;
        }
        return false;
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    public final void setNeedRefresh(boolean z) {
        this.l = z;
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    public final void afterAttach(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.getText();
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    public final void onRecycle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        ICustomDataWidget iCustomDataWidget = this.o;
        if (iCustomDataWidget != null) {
            iCustomDataWidget.onRecycle();
        }
    }

    public final int LIZIZ(Spanned spanned) {
        int paddingStart;
        if (LIZJ()) {
            int i = this.h;
            TextView textView = this.f2434m;
            int paddingEnd = 0;
            if (textView != null) {
                paddingStart = textView.getPaddingStart();
            } else {
                paddingStart = 0;
            }
            int i2 = i + paddingStart;
            TextView textView2 = this.f2434m;
            if (textView2 != null) {
                paddingEnd = textView2.getPaddingEnd();
            }
            return i2 + paddingEnd;
        }
        if (this.k) {
            return this.h;
        }
        return this.h - SpanUtilsKt.getLeadingMargin(spanned, this.f);
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    public final void onDetach(TextView textView) {
        View viewAsView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(textView, "textView");
        ICustomDataWidget iCustomDataWidget = this.o;
        if (iCustomDataWidget != null && (viewAsView = iCustomDataWidget.asView()) != null) {
            ViewParent parent = viewAsView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewAsView);
            }
        }
        this.f2434m = null;
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    public final void LIZ(TextView textView) {
        Size sizeOnReuse;
        Intrinsics.checkNotNullParameter(textView, "textView");
        ICustomDataWidget iCustomDataWidget = this.o;
        if (iCustomDataWidget == null || (sizeOnReuse = iCustomDataWidget.onReuse(textView, this, this.j)) == null) {
            return;
        }
        this.p = sizeOnReuse;
        View viewAsView = iCustomDataWidget.asView();
        ViewGroup.LayoutParams layoutParams = viewAsView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (layoutParams.width != this.p.getWidth() || layoutParams.height != this.p.getHeight()) {
            ViewGroup.LayoutParams layoutParams2 = viewAsView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = this.p.getWidth();
                layoutParams2.height = this.p.getHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewAsView, layoutParams2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023b  */
    @Override // io.noties.markwon.html.customdata.ICustomDataSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void beforeAttach(android.widget.TextView r19, android.text.Spanned r20) {
        /*
            Method dump skipped, instructions count: 983
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C850570XIe.beforeAttach(android.widget.TextView, android.text.Spanned):void");
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        TextView textView;
        int height;
        Intrinsics.checkNotNullParameter(paint, "paint");
        int leadingMargin = 0;
        if ((charSequence == null || charSequence.length() != i2) && (textView = this.f2434m) != null) {
            height = (int) ((this.p.getHeight() - textView.getLineSpacingExtra()) / textView.getLineSpacingMultiplier());
        } else {
            height = this.p.getHeight();
        }
        if (fontMetricsInt != null) {
            int i3 = -height;
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("span_size, get: ");
        sb.append(this.p.getWidth());
        sb.append(", ");
        sb.append(height);
        StringBuilderCache.release(sb);
        int i4 = this.h;
        Spanned spanned = this.n;
        if (spanned != null) {
            leadingMargin = SpanUtilsKt.getLeadingMargin(spanned, this.f);
        }
        return Math.min(i4 - leadingMargin, this.p.getWidth());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a4  */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r10, java.lang.CharSequence r11, int r12, int r13, float r14, int r15, int r16, int r17, android.graphics.Paint r18) {
        /*
            r9 = this;
            r4 = r15
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "paint"
            r1 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r3 = r9
            android.widget.TextView r2 = r3.f2434m
            if (r2 != 0) goto L13
            return
        L13:
            io.noties.markwon.html.customdata.ICustomDataWidget r0 = r3.o
            if (r0 != 0) goto L18
            return
        L18:
            android.view.View r7 = r0.asView()
            r5 = r11
            boolean r0 = r5 instanceof android.text.SpannableString
            r6 = r12
            if (r0 == 0) goto La4
            r1 = r5
            android.text.SpannableString r1 = (android.text.SpannableString) r1
            if (r1 == 0) goto La4
            java.lang.Class<io.noties.markwon.core.spans.MarkdownSpanInfo> r0 = io.noties.markwon.core.spans.MarkdownSpanInfo.class
            java.lang.Object[] r1 = r1.getSpans(r6, r13, r0)
            java.lang.String r0 = "getSpans(start, end, T::class.java)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.Object r0 = kotlin.collections.ArraysKt.firstOrNull(r1)
            io.noties.markwon.core.spans.MarkdownSpanInfo r0 = (io.noties.markwon.core.spans.MarkdownSpanInfo) r0
            if (r0 == 0) goto La4
            int r0 = r0.getAlpha()
            float r1 = (float) r0
        L3f:
            r0 = 255(0xff, float:3.57E-43)
            float r0 = (float) r0
            float r1 = r1 / r0
            r7.setAlpha(r1)
            int r0 = r2.getTop()
            int r4 = r4 + r0
            int r0 = r2.getPaddingTop()
            int r4 = r4 + r0
            boolean r0 = r3.LIZJ()
            if (r0 == 0) goto L8b
            int r0 = r2.getLeft()
        L5a:
            android.view.ViewGroup$LayoutParams r2 = r7.getLayoutParams()
            boolean r1 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r1 == 0) goto Laf
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            if (r2 == 0) goto Laf
            int r1 = r2.topMargin
            if (r1 != r4) goto L6e
            int r1 = r2.leftMargin
            if (r1 == r0) goto Laf
        L6e:
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            if (r1 == 0) goto La7
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            r1.topMargin = r4
            r1.leftMargin = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r7, r1)
            r0 = 4
            r7.setVisibility(r0)
            Y.ARunnableS38S0201000_20 r2 = new Y.ARunnableS38S0201000_20
            r8 = 2
            r2.<init>(r3, r4, r5, r6, r7, r8)
            t.TimonTransmit.android_view_View_post(r7, r2)
            return
        L8b:
            boolean r0 = r3.k
            if (r0 == 0) goto L99
            int r1 = r2.getLeft()
            int r0 = r2.getPaddingLeft()
        L97:
            int r0 = r0 + r1
            goto L5a
        L99:
            int r1 = (int) r14
            int r0 = r2.getLeft()
            int r1 = r1 + r0
            int r0 = r2.getPaddingLeft()
            goto L97
        La4:
            r1 = 1132396544(0x437f0000, float:255.0)
            goto L3f
        La7:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r1.<init>(r0)
            throw r1
        Laf:
            int r0 = r7.getVisibility()
            if (r0 == 0) goto Lc9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "span just show image marginTop "
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r7.setVisibility(r0)
            return
        Lc9:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "span already show image marginTop "
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C850570XIe.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
    }

    public C850570XIe(String dataType, String dataValue, String dataValueId, String str, String dataTag, int i, int i2, int i3, ICustomDataHandler dataHandler, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(dataValue, "dataValue");
        Intrinsics.checkNotNullParameter(dataValueId, "dataValueId");
        Intrinsics.checkNotNullParameter(dataTag, "dataTag");
        Intrinsics.checkNotNullParameter(dataHandler, "dataHandler");
        this.a = dataType;
        this.b = dataValue;
        this.c = dataValueId;
        this.d = str;
        this.e = dataTag;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = dataHandler;
        this.j = map;
        this.k = z;
        this.l = false;
        this.p = new Size(0, 0);
        new Rect();
    }
}
