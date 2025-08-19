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
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipVideoCompileInfoDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipVolumeDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniVideoCompileInfo;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767040TwB implements InterfaceC761140Tmf<C767050TwC> {
    public static final /* synthetic */ int LIZIZ = 0;

    public static NLECanvasClip LIZ(C767050TwC params) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        float fFloatValue4;
        Long lValueOf;
        String str;
        float fFloatValue5;
        Intrinsics.checkNotNullParameter(params, "params");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Long lValueOf2 = null;
        NLECanvasClip nLECanvasClip = new NLECanvasClip(string, params.a, params.j, 3, params.k, params.e.getFirst().intValue(), params.e.getSecond().intValue(), params.b, "", params.f2294t, null);
        nLECanvasClip.addDecoration(new ClipVideoCompileInfoDecoration(new InfiniVideoCompileInfo(params.h, params.i, params.g)));
        if (!params.l) {
            Float f = params.n;
            if (f != null) {
                fFloatValue5 = f.floatValue();
            } else {
                fFloatValue5 = 1.0f;
            }
            C761130Tme c761130Tme = InterfaceC761140Tmf.LIZ;
            boolean z = params.l;
            Pair<Integer, Integer> pair = params.e;
            Pair<Integer, Integer> pair2 = params.f;
            c761130Tme.getClass();
            fFloatValue = C761130Tme.LIZ(pair, pair2, z) * fFloatValue5;
        } else {
            Float f2 = params.n;
            if (f2 != null) {
                Intrinsics.checkNotNull(f2);
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
        }
        float f3 = params.f2294t;
        if (f3 != 1.0f) {
            nLECanvasClip.addDecoration(new ClipVolumeDecoration(f3));
        }
        Pair<Float, Float> pair3 = params.o;
        if (pair3 != null) {
            fFloatValue2 = pair3.getFirst().floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        Pair<Float, Float> pair4 = params.o;
        if (pair4 != null) {
            fFloatValue3 = pair4.getSecond().floatValue();
        } else {
            fFloatValue3 = 0.0f;
        }
        Pair<Boolean, Boolean> pair5 = params.p;
        if (pair5 != null) {
            zBooleanValue = pair5.getFirst().booleanValue();
        } else {
            zBooleanValue = false;
        }
        Pair<Boolean, Boolean> pair6 = params.p;
        if (pair6 != null) {
            zBooleanValue2 = pair6.getSecond().booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        Float f4 = params.q;
        if (f4 != null) {
            fFloatValue4 = f4.floatValue();
        } else {
            fFloatValue4 = 0.0f;
        }
        nLECanvasClip.addDecoration(new ClipTransformDecoration(fFloatValue2, fFloatValue3, fFloatValue, fFloatValue, zBooleanValue, zBooleanValue2, fFloatValue4, 0.0f));
        String str2 = params.r;
        if (str2 != null && (str = params.s) != null) {
            nLECanvasClip.addDecoration(new ClipAnimatorDecoration(str, str2));
        }
        nLECanvasClip.addDecoration(new ClipTrimDecoration(1.0f, params.c, params.d, params.z, params.A, "VideoBuildClip"));
        CanvasBackground canvasBackground = params.f2293m;
        if (canvasBackground != null) {
            nLECanvasClip.addDecoration(new CanvasBackgroundDecoration(new C767000Tw7(canvasBackground.getFilePath(), canvasBackground.getTopColor(), canvasBackground.getBottomColor())));
        }
        Pair<Float, Float> pair7 = params.u;
        if (pair7 != null && params.v != null) {
            Intrinsics.checkNotNull(pair7);
            Pair<Float, Float> pair8 = params.v;
            Intrinsics.checkNotNull(pair8);
            nLECanvasClip.addDecoration(new ClipCropDecoration(pair7, pair8));
        }
        int i = params.w;
        if (i != 0) {
            nLECanvasClip.addDecoration(new CanvasBorderDecoration(i, params.x));
        }
        Triple<Long, Boolean, String> triple = params.y;
        if (triple != null) {
            nLECanvasClip.addDecoration(new ClipEndTransitionDecoration(triple.getFirst().longValue(), triple.getSecond().booleanValue(), triple.getThird()));
        }
        Triple<Float, Float, Long> triple2 = params.B;
        if (triple2 != null) {
            float fFloatValue6 = triple2.getFirst().floatValue();
            float fFloatValue7 = triple2.getSecond().floatValue();
            long jLongValue = triple2.getThird().longValue();
            if (params.C != null) {
                lValueOf = Long.valueOf(r1.getFirst().intValue());
            } else {
                lValueOf = null;
            }
            if (params.C != null) {
                lValueOf2 = Long.valueOf(r1.getSecond().intValue());
            }
            nLECanvasClip.addDecoration(new ClipScaleAnimationDecoration(fFloatValue6, fFloatValue7, jLongValue, lValueOf, lValueOf2));
        }
        Boolean bool = params.D;
        if (bool != null) {
            nLECanvasClip.addDecoration(new ClipEnableDecoration(bool.booleanValue()));
        }
        return nLECanvasClip;
    }
}
