package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0Rxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717010Rxg implements InterfaceC716880RxT<ClipTransformDecoration> {
    @Override // X.InterfaceC716880RxT
    public final /* bridge */ /* synthetic */ IClipDecoration LIZ(NLETrackSlot nLETrackSlot) {
        return LIZIZ(nLETrackSlot);
    }

    public static ClipTransformDecoration LIZIZ(NLETrackSlot clip) {
        float fFloatValue;
        float fFloatValue2;
        Intrinsics.checkNotNullParameter(clip, "clip");
        String extra = clip.getExtra("fit_scale");
        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
        Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra);
        if (floatOrNull != null) {
            fFloatValue = floatOrNull.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        String extra2 = clip.getExtra("function_rotation");
        Intrinsics.checkNotNullExpressionValue(extra2, "getExtra(...)");
        Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra2);
        if (floatOrNull2 != null) {
            fFloatValue2 = floatOrNull2.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        float f = 360;
        return new ClipTransformDecoration(clip.LJIIL(), clip.LJIILIIL(), clip.LJIIJ(), fFloatValue, clip.LJFF(), clip.LJI(), ((clip.LJIIIZ() - fFloatValue2) + f) % f, fFloatValue2);
    }
}
