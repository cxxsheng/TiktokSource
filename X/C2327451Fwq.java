package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.Prop;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import java.util.Collection;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Link;

/* renamed from: X.1Fwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327451Fwq extends AbstractC2327651FxA {
    public final Bitmap LIZ = BitmapFactory.decodeResource(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.drawable.__res_0x7f08120c);

    @Override // X.AbstractC2327651FxA
    public final Collection<String> LIZJ() {
        return SetsKt__SetsKt.mutableSetOf("search");
    }

    @Override // X.AbstractC2327651FxA
    public final CharSequence LIZIZ(AbstractC2327671FxC tag, C2327521Fwx emptyReplacement) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(emptyReplacement, "emptyReplacement");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag.LIZIZ());
        sb.append((char) 8203);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2327651FxA
    public final void LIZ(InterfaceC2299621Et3 visitor, C2327621Fx7 renderer, InterfaceC2327701FxF tag) {
        Object spans;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(tag, "tag");
        C2299081EsB c2299081EsBBuilder = visitor.builder();
        Intrinsics.checkNotNullExpressionValue(c2299081EsBBuilder, "builder(...)");
        int length = c2299081EsBBuilder.length();
        if (tag.start() <= length && tag.end() <= length) {
            String strSubstring = c2299081EsBBuilder.a.substring(tag.start(), tag.end());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag.LIZIZ());
            sb.append((char) 8203);
            if (Intrinsics.areEqual(strSubstring, StringBuilderCache.release(sb))) {
                MarkwonConfiguration markwonConfigurationLJJIIZI = visitor.LJJIIZI();
                Intrinsics.checkNotNullExpressionValue(markwonConfigurationLJJIIZI, "configuration(...)");
                RenderProps renderPropsLJJI = visitor.LJJI();
                Intrinsics.checkNotNullExpressionValue(renderPropsLJJI, "renderProps(...)");
                SpanFactory spanFactoryLIZ = ((C2299831EtO) markwonConfigurationLJJIIZI.LJFF).LIZ(Link.class);
                if (spanFactoryLIZ != null) {
                    renderPropsLJJI.LIZJ(CoreProps.LJI, "aweme://search");
                    Prop<Map<String, String>> prop = CoreProps.LJII;
                    renderPropsLJJI.LIZJ(prop, MapsKt__MapsKt.mapOf(TuplesKt.to("type", "search"), TuplesKt.to(MiPushMessage.KEY_CONTENT, tag.LIZIZ())));
                    spans = spanFactoryLIZ.getSpans(markwonConfigurationLJJIIZI, renderPropsLJJI);
                    renderPropsLJJI.LIZLLL(prop);
                } else {
                    spans = null;
                }
                C2299081EsB.LJFF(visitor.builder(), new ReplacementSpan() { // from class: X.0WnM
                    @Override // android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        return this.a.LIZ.getWidth();
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        if (this.a.LIZ.isRecycled()) {
                            return;
                        }
                        canvas.drawBitmap(this.a.LIZ, f, i3, paint);
                    }
                }, tag.end() - 1, tag.end());
                if (spans != null) {
                    C2299081EsB.LJFF(visitor.builder(), spans, tag.start(), tag.end());
                }
            }
        }
    }
}
