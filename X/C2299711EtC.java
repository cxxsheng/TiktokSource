package X;

import android.graphics.Rect;
import android.text.Spanned;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.larus.business.markdown.api.extplugin.image.CustomImgWidgetExtKt;
import com.larus.business.markdown.api.extplugin.image.ICustomImgHandler;
import com.larus.business.markdown.api.extplugin.image.ICustomImgSpan;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.CustomAsyncDrawable;
import io.noties.markwon.image.ImageSize;
import io.noties.markwon.image.ImageSizeResolver;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Image;
import org.commonmark.node.Node;

/* renamed from: X.1EtC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299711EtC extends AbstractMarkwonPlugin {
    public final Integer LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final int LIZLLL;
    public final Rect LJ;
    public final ICustomImgHandler LJFF;
    public final Map<String, Object> LJI;
    public TextView LJII;
    public CharSequence LJIIIIZZ;

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureConfiguration(MarkwonConfiguration.Builder builder) {
        final int iIntValue;
        Intrinsics.checkNotNullParameter(builder, "builder");
        final Rect rect = this.LJ;
        Integer num = this.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        final int i = this.LIZLLL;
        builder.imageSizeResolver(new ImageSizeResolver(rect, iIntValue, i) { // from class: X.1EtE
            public final Rect LIZ;
            public final int LIZIZ;
            public final int LIZJ;

            @Override // io.noties.markwon.image.ImageSizeResolver
            public final Rect resolveImageSize(AsyncDrawable asyncDrawable) {
                int iLIZJ;
                int iLIZJ2;
                if (asyncDrawable instanceof CustomAsyncDrawable) {
                    asyncDrawable.getClass();
                }
                if (this.LIZ != null && asyncDrawable.getImageSize() == null) {
                    return this.LIZ;
                }
                ImageSize imageSize = asyncDrawable.getImageSize();
                Rect bounds = asyncDrawable.getResult().getBounds();
                int iMax = Math.max(this.LIZIZ, asyncDrawable.getLastKnownCanvasWidth());
                float lastKnowTextSize = asyncDrawable.getLastKnowTextSize();
                if (imageSize == null) {
                    return C2299741EtF.LIZ(iMax, this.LIZJ, bounds);
                }
                ImageSize.Dimension dimension = imageSize.width;
                ImageSize.Dimension dimension2 = imageSize.height;
                float fWidth = bounds.width() / bounds.height();
                if (dimension != null) {
                    if ("%".equals(dimension.unit)) {
                        iLIZJ = (int) (iMax * (dimension.value / 100.0f));
                    } else {
                        iLIZJ = C2299741EtF.LIZJ(dimension, lastKnowTextSize);
                    }
                    if (dimension2 != null && !"%".equals(dimension2.unit)) {
                        iLIZJ2 = C2299741EtF.LIZJ(dimension2, lastKnowTextSize);
                    } else {
                        iLIZJ2 = (int) ((iLIZJ / fWidth) + 0.5f);
                    }
                    bounds = new Rect(0, 0, iLIZJ, iLIZJ2);
                } else if (dimension2 != null && !"%".equals(dimension2.unit)) {
                    int iLIZJ3 = C2299741EtF.LIZJ(dimension2, lastKnowTextSize);
                    bounds = new Rect(0, 0, (int) ((iLIZJ3 * fWidth) + 0.5f), iLIZJ3);
                }
                return C2299741EtF.LIZ(iMax, this.LIZJ, bounds);
            }

            {
                this.LIZ = rect;
                this.LIZIZ = iIntValue;
                this.LIZJ = i;
            }
        });
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final Integer num = this.LIZ;
        final int i = this.LIZIZ;
        final Integer num2 = this.LIZJ;
        final int i2 = this.LIZLLL;
        final Rect rect = this.LJ;
        final ICustomImgHandler iCustomImgHandler = this.LJFF;
        final Map<String, Object> map = this.LJI;
        builder.setFactory(Image.class, new C2299701EtB(num, i, num2, i2, rect, iCustomImgHandler, map) { // from class: X.1EtD
            /* JADX WARN: Removed duplicated region for block: B:21:0x005a A[PHI: r1
              0x005a: PHI (r1v5 android.text.Spanned) = (r1v3 android.text.Spanned), (r1v7 android.text.Spanned) binds: [B:20:0x0058, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C2299701EtB, io.noties.markwon.image.ImageSpanFactory, io.noties.markwon.SpanFactory
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object getSpans(io.noties.markwon.MarkwonConfiguration r9, io.noties.markwon.RenderProps r10) {
                /*
                    r8 = this;
                    java.lang.String r0 = "configuration"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "props"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    io.noties.markwon.Prop<java.lang.String> r0 = io.noties.markwon.image.ImageProps.DESTINATION
                    java.lang.Object r7 = r0.require(r10)
                    java.lang.String r0 = "DESTINATION.require(props)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
                    io.noties.markwon.Prop<java.lang.Integer> r0 = io.noties.markwon.image.ImageProps.IMAGE_START_INDEX
                    java.lang.Object r0 = r0.get(r10)
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 != 0) goto L24
                    java.lang.Object r0 = super.getSpans(r9, r10)
                    return r0
                L24:
                    int r6 = r0.intValue()
                    io.noties.markwon.Prop<java.lang.Integer> r0 = io.noties.markwon.image.ImageProps.IMAGE_END_INDEX
                    java.lang.Object r0 = r0.get(r10)
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 != 0) goto L37
                    java.lang.Object r0 = super.getSpans(r9, r10)
                    return r0
                L37:
                    int r5 = r0.intValue()
                    X.1EtC r0 = r8.LJII
                    android.widget.TextView r0 = r0.LJII
                    r1 = 0
                    if (r0 == 0) goto L46
                    java.lang.CharSequence r1 = r0.getText()
                L46:
                    boolean r0 = r1 instanceof android.text.Spanned
                    if (r0 == 0) goto L4e
                    android.text.Spanned r1 = (android.text.Spanned) r1
                    if (r1 != 0) goto L5a
                L4e:
                    X.1EtC r0 = r8.LJII
                    java.lang.CharSequence r1 = r0.LJIIIIZZ
                    boolean r0 = r1 instanceof android.text.Spanned
                    if (r0 == 0) goto L84
                    android.text.Spanned r1 = (android.text.Spanned) r1
                    if (r1 == 0) goto L84
                L5a:
                    java.lang.Class<com.larus.business.markdown.api.extplugin.image.ICustomImgSpan> r0 = com.larus.business.markdown.api.extplugin.image.ICustomImgSpan.class
                    java.lang.Object[] r4 = r1.getSpans(r6, r5, r0)
                    com.larus.business.markdown.api.extplugin.image.ICustomImgSpan[] r4 = (com.larus.business.markdown.api.extplugin.image.ICustomImgSpan[]) r4
                    if (r4 == 0) goto L84
                    int r3 = r4.length
                    r2 = 0
                L66:
                    if (r2 >= r3) goto L84
                    r1 = r4[r2]
                    int r0 = r1.getStartIndex()
                    if (r0 != r6) goto L81
                    int r0 = r1.getEndIndex()
                    if (r0 != r5) goto L81
                    java.lang.String r0 = r1.getUrl()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
                    if (r0 == 0) goto L81
                    return r1
                L81:
                    int r2 = r2 + 1
                    goto L66
                L84:
                    java.lang.Object r1 = super.getSpans(r9, r10)
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2299721EtD.getSpans(io.noties.markwon.MarkwonConfiguration, io.noties.markwon.RenderProps):java.lang.Object");
            }

            {
                Integer numValueOf = Integer.valueOf(i2);
            }
        });
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void afterSetText(TextView textView) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(textView, "textView");
        super.afterSetText(textView);
        ViewParent parent = textView.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            CustomImgWidgetExtKt.clearWidgetCache(viewGroup);
        }
        CharSequence text = textView.getText();
        if (text instanceof Spanned) {
            ICustomImgSpan[] spans = (ICustomImgSpan[]) ((Spanned) text).getSpans(0, text.length(), ICustomImgSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "spans");
            for (ICustomImgSpan iCustomImgSpan : spans) {
                iCustomImgSpan.afterAttach(textView);
            }
        }
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void beforeRender(TextView textView, Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        super.beforeRender(textView, node);
        this.LJII = textView;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void beforeRender(CharSequence charSequence, Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        super.beforeRender(charSequence, node);
        this.LJIIIIZZ = charSequence;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void beforeSetText(TextView textView, Spanned markdown) {
        ICustomImgSpan[] iCustomImgSpanArr;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        super.beforeSetText(textView, markdown);
        CharSequence text = textView.getText();
        Spanned spanned = null;
        if (text instanceof Spanned) {
            spanned = (Spanned) text;
        }
        if (spanned == null || (iCustomImgSpanArr = (ICustomImgSpan[]) spanned.getSpans(0, text.length(), ICustomImgSpan.class)) == null) {
            iCustomImgSpanArr = new ICustomImgSpan[0];
        }
        Object[] spans = markdown.getSpans(0, markdown.length(), ICustomImgSpan.class);
        Intrinsics.checkNotNullExpressionValue(spans, "markdown.getSpans(0, mar…ustomImgSpan::class.java)");
        List<ICustomImgSpan> mutableList = ArraysKt___ArraysKt.toMutableList(spans);
        for (ICustomImgSpan span : iCustomImgSpanArr) {
            if (!mutableList.remove(span)) {
                span.onDetach(textView);
            } else {
                Intrinsics.checkNotNullExpressionValue(span, "span");
                span.LIZ(markdown, span);
            }
        }
        for (ICustomImgSpan span2 : mutableList) {
            Intrinsics.checkNotNullExpressionValue(span2, "span");
            span2.beforeAttach(textView, markdown);
        }
    }

    public C2299711EtC(Integer num, int i, Integer num2, int i2, Rect rect, ICustomImgHandler iCustomImgHandler, Map<String, ? extends Object> map) {
        this.LIZ = num;
        this.LIZIZ = i;
        this.LIZJ = num2;
        this.LIZLLL = i2;
        this.LJ = rect;
        this.LJFF = iCustomImgHandler;
        this.LJI = map;
    }
}
