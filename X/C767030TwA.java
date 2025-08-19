package X;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.CanvasBackgroundDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.CanvasBorderDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipAnimatorDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEnableDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEndTransitionDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipScaleAnimationDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767030TwA implements InterfaceC761140Tmf<C767060TwD> {
    public static final /* synthetic */ int LIZIZ = 0;

    public static NLECanvasClip LIZ(C767060TwD params) {
        float fFloatValue;
        float fFloatValue2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        float fFloatValue3;
        Long lValueOf;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Long lValueOf2 = null;
        NLECanvasClip nLECanvasClip = new NLECanvasClip(string, params.a, params.b, params.c, params.k, params.d.getFirst().intValue(), params.d.getSecond().intValue(), params.f, "", 0.0f, null);
        float fFloatValue4 = 1.0f;
        if (!params.j && !params.u) {
            Float f = params.f2295m;
            if (f != null) {
                fFloatValue4 = f.floatValue();
            }
            C761130Tme c761130Tme = InterfaceC761140Tmf.LIZ;
            boolean z = params.j;
            Pair<Integer, Integer> pair = params.d;
            Pair<Integer, Integer> pair2 = params.e;
            c761130Tme.getClass();
            fFloatValue4 *= C761130Tme.LIZ(pair, pair2, z);
        } else {
            Float f2 = params.f2295m;
            if (f2 != null) {
                Intrinsics.checkNotNull(f2);
                fFloatValue4 = f2.floatValue();
            }
        }
        Pair<Float, Float> pair3 = params.n;
        if (pair3 != null) {
            fFloatValue = pair3.getFirst().floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Pair<Float, Float> pair4 = params.n;
        if (pair4 != null) {
            fFloatValue2 = pair4.getSecond().floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        Pair<Boolean, Boolean> pair5 = params.o;
        if (pair5 != null) {
            zBooleanValue = pair5.getFirst().booleanValue();
        } else {
            zBooleanValue = false;
        }
        Pair<Boolean, Boolean> pair6 = params.o;
        if (pair6 != null) {
            zBooleanValue2 = pair6.getSecond().booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        Float f3 = params.p;
        if (f3 != null) {
            fFloatValue3 = f3.floatValue();
        } else {
            fFloatValue3 = 0.0f;
        }
        nLECanvasClip.addDecoration(new ClipTransformDecoration(fFloatValue, fFloatValue2, fFloatValue4, fFloatValue4, zBooleanValue, zBooleanValue2, fFloatValue3, 0.0f));
        String str2 = params.q;
        if (str2 != null && (str = params.r) != null) {
            nLECanvasClip.addDecoration(new ClipAnimatorDecoration(str, str2));
        }
        nLECanvasClip.addDecoration(new ClipTrimDecoration(1.0f, params.g, params.h, params.y, params.z, "ImageBuildClip"));
        CanvasBackground canvasBackground = params.l;
        if (canvasBackground != null) {
            nLECanvasClip.addDecoration(new CanvasBackgroundDecoration(new C767000Tw7(canvasBackground.getFilePath(), canvasBackground.getTopColor(), canvasBackground.getBottomColor())));
        }
        Pair<Float, Float> pair7 = params.s;
        if (pair7 != null && params.f2296t != null) {
            Intrinsics.checkNotNull(pair7);
            Pair<Float, Float> pair8 = params.f2296t;
            Intrinsics.checkNotNull(pair8);
            nLECanvasClip.addDecoration(new ClipCropDecoration(pair7, pair8));
        }
        int i = params.v;
        if (i != 0) {
            nLECanvasClip.addDecoration(new CanvasBorderDecoration(i, params.w));
        }
        Triple<Long, Boolean, String> triple = params.x;
        if (triple != null) {
            nLECanvasClip.addDecoration(new ClipEndTransitionDecoration(triple.getFirst().longValue(), triple.getSecond().booleanValue(), triple.getThird()));
        }
        Triple<Float, Float, Long> triple2 = params.A;
        if (triple2 != null) {
            float fFloatValue5 = triple2.getFirst().floatValue();
            float fFloatValue6 = triple2.getSecond().floatValue();
            long jLongValue = triple2.getThird().longValue();
            if (params.B != null) {
                lValueOf = Long.valueOf(r1.getFirst().intValue());
            } else {
                lValueOf = null;
            }
            if (params.B != null) {
                lValueOf2 = Long.valueOf(r1.getSecond().intValue());
            }
            nLECanvasClip.addDecoration(new ClipScaleAnimationDecoration(fFloatValue5, fFloatValue6, jLongValue, lValueOf, lValueOf2));
        }
        Boolean bool = params.C;
        if (bool != null) {
            nLECanvasClip.addDecoration(new ClipEnableDecoration(bool.booleanValue()));
        }
        return nLECanvasClip;
    }
}
