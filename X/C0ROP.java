package X;

import com.ss.android.medialib.presenter.IStickerRequestCallback;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.property.FixRecordStickerLeak;
import com.ss.android.ugc.aweme.property.ToolFixStickerCallbackList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ROP, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0ROP {
    public static final List<IStickerRequestCallback> LIZ;
    public static final C699270ROg LIZIZ;

    static {
        List<IStickerRequestCallback> arrayList;
        if (((Boolean) ToolFixStickerCallbackList.LIZ.getValue()).booleanValue()) {
            arrayList = new CopyOnWriteArrayList<>();
        } else {
            arrayList = new ArrayList<>();
        }
        LIZ = arrayList;
        LIZIZ = C699270ROg.LIZ;
    }

    public static final void LIZ(IEffectController iEffectController, IStickerRequestCallback listener) {
        Intrinsics.checkNotNullParameter(iEffectController, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((Boolean) FixRecordStickerLeak.LIZ.getValue()).booleanValue() || !LIZ.contains(listener)) {
            LIZ.add(listener);
        }
        iEffectController.LJJJLZIJ(LIZIZ);
    }

    public static final void LIZIZ(IEffectController iEffectController, IStickerRequestCallback listener) {
        Intrinsics.checkNotNullParameter(iEffectController, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((Boolean) FixRecordStickerLeak.LIZ.getValue()).booleanValue() || LIZ.contains(listener)) {
            LIZ.remove(listener);
        }
        if (LIZ.isEmpty()) {
            iEffectController.LJJJLZIJ(null);
        }
    }
}
