package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageViewExtraExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.Style;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz.FeedShareGestureProcessorV2Kt$composePostscriptPng$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.0Tq4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763250Tq4 {
    public static final Flow LIZ(int i, Context context, String postscript) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(postscript, "postscript");
        return FlowKt.flow(new FeedShareGestureProcessorV2Kt$composePostscriptPng$1(postscript, context, i, null));
    }

    public static final void LIZIZ(DynamicLayout dynamicLayoutObj, int i, Function0<Unit> onDone) {
        Style style;
        Float originalWidth;
        Float originalHeight;
        boolean z;
        float fFloatValue;
        float fFloatValue2;
        Float height;
        Align top;
        Float offset;
        Intrinsics.checkNotNullParameter(dynamicLayoutObj, "dynamicLayoutObj");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        View viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayoutObj, "mainShareContent");
        ImageView imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayoutObj, "postscriptText");
        if (imageView != null && viewFindViewById != null && (style = viewFindViewById.getStyle()) != null && (originalWidth = style.getOriginalWidth()) != null) {
            float fFloatValue3 = originalWidth.floatValue();
            Style style2 = viewFindViewById.getStyle();
            if (style2 != null && (originalHeight = style2.getOriginalHeight()) != null) {
                float fFloatValue4 = originalHeight.floatValue();
                float f = 9.0f * fFloatValue3;
                float f2 = 16.0f * fFloatValue4;
                float f3 = f / f2;
                float fCoerceAtMost = (RangesKt___RangesKt.coerceAtMost(f2, f / 0.5625f) * 0.5625f) / f;
                float f4 = 1.0f;
                float f5 = fCoerceAtMost * 1.0f;
                if (ImageViewExtraExtKt.getPostscript(imageView) != null && (!StringsKt__StringsKt.isBlank(r0))) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && f3 < 0.75f && i >= 1) {
                    Constraints constraints = viewFindViewById.getConstraints();
                    if (constraints != null && (top = constraints.getTop()) != null && (offset = top.getOffset()) != null) {
                        fFloatValue = offset.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    float f6 = 1.0f - fFloatValue;
                    Constraints constraints2 = imageView.getConstraints();
                    if (constraints2 != null && (height = constraints2.getHeight()) != null) {
                        fFloatValue2 = height.floatValue();
                    } else {
                        fFloatValue2 = 0.0f;
                    }
                    f4 = 1.0f * ((f6 - fFloatValue2) / 1.0f);
                    f5 = f4 * fCoerceAtMost;
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateContentRatio : width: ");
                sb.append(f4);
                sb.append(", height: ");
                sb.append(f5);
                sb.append(", linesCount: ");
                sb.append(i);
                sb.append(", originalWidth: ");
                sb.append(fFloatValue3);
                sb.append(", originalHeight: ");
                sb.append(fFloatValue4);
                C1G59.LJII(c1776250wDM, "FeedShareGestureProcessorV2", StringBuilderCache.release(sb));
                Constraints constraints3 = viewFindViewById.getConstraints();
                if (constraints3 != null) {
                    Align align = new Align();
                    align.setBaselineID("canvas");
                    align.setAttribute("centerX");
                    align.setOffset(Float.valueOf(0.0f));
                    constraints3.setCenterX(align);
                }
                Constraints constraints4 = viewFindViewById.getConstraints();
                if (constraints4 != null) {
                    constraints4.setLeft(null);
                }
                Constraints constraints5 = viewFindViewById.getConstraints();
                if (constraints5 != null) {
                    constraints5.setWidth(Float.valueOf(f4));
                }
                Constraints constraints6 = viewFindViewById.getConstraints();
                if (constraints6 != null) {
                    constraints6.setHeight(Float.valueOf(f5));
                }
                onDone.invoke();
            }
        }
    }
}
