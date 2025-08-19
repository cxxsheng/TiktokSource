package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717000Rxf implements InterfaceC716880RxT<ClipGenericTemplateDecoration> {
    @Override // X.InterfaceC716880RxT
    public final /* bridge */ /* synthetic */ IClipDecoration LIZ(NLETrackSlot nLETrackSlot) {
        return LIZIZ(nLETrackSlot);
    }

    public static ClipGenericTemplateDecoration LIZIZ(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        String extra = clip.getExtra("recommend_material_id");
        Intrinsics.checkNotNull(extra);
        if (extra.length() > 0) {
            return new ClipGenericTemplateDecoration(extra);
        }
        return null;
    }
}
