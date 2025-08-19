package X;

import android.app.Application;
import android.graphics.Rect;
import com.bytedance.ies.cutsame.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LLV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LLV {
    public static final Pair<Integer, Integer> LIZIZ() {
        int i;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        if (aVScreenAdaptPresenter.LJIIIZ() == 0) {
            aVScreenAdaptPresenter.LJFF(C706770RhA.LJFF(applicationLIZIZ));
        }
        Pair pair = TuplesKt.to(Integer.valueOf(C706770RhA.LJIIIZ(applicationLIZIZ)), Integer.valueOf(aVScreenAdaptPresenter.LIZ()));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        float f = iIntValue2;
        if (iIntValue / f > 0.5625f) {
            i = (int) ((f / 16) * 9);
        } else {
            i = iIntValue;
        }
        int i2 = (iIntValue - i) / 2;
        Rect rect = new Rect(i2, 0, i + i2, iIntValue2);
        return TuplesKt.to(Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
    }

    public static final C542520L9j LIZ(boolean z, Pair<Integer, Integer> resourceSize, Pair<Integer, Integer> surfaceSize, boolean z2) {
        int iIntValue;
        float f;
        int iFloatValue;
        int height;
        int width;
        Intrinsics.checkNotNullParameter(resourceSize, "resourceSize");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        int iIntValue2 = surfaceSize.getSecond().intValue();
        if (z) {
            iIntValue = (int) ((surfaceSize.getSecond().floatValue() / 16.0f) * 9.0f);
        } else {
            iIntValue = surfaceSize.getFirst().intValue();
        }
        float fFloatValue = resourceSize.getSecond().floatValue() / resourceSize.getFirst().intValue();
        float fFloatValue2 = surfaceSize.getSecond().floatValue() / surfaceSize.getFirst().intValue();
        if (!z && fFloatValue > fFloatValue2) {
            f = fFloatValue / fFloatValue2;
        } else {
            f = 1.0f;
        }
        int i = (iIntValue / 4) * 4;
        int i2 = (iIntValue2 / 4) * 4;
        if (z) {
            iFloatValue = i2;
        } else {
            iFloatValue = (int) ((i / resourceSize.getFirst().floatValue()) * resourceSize.getSecond().floatValue());
        }
        if (z2) {
            CompileConfigResolution compileConfigResolutionLIZ = C1IA0.LIZ(new Size(resourceSize.getFirst().intValue(), resourceSize.getSecond().intValue()), new CompileConfigResolution(i, i2));
            width = compileConfigResolutionLIZ.getWidth();
            height = compileConfigResolutionLIZ.getHeight();
        } else {
            height = i2;
            width = i;
        }
        C542520L9j c542520L9j = new C542520L9j(i, i2, i, (iFloatValue / 4) * 4, (width / 4) * 4, (height / 4) * 4, f);
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[calculateRenderInfo] result:");
        sb.append(c542520L9j);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        return c542520L9j;
    }
}
