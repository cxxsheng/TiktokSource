package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Td7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755220Td7 {
    public final String LIZ;
    public final NLETrackSlot LIZIZ;
    public final int LIZJ;

    public C755220Td7(int i, NLETrackSlot nSlot, C750940TQz canvasInfo, String draftDir) {
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        Intrinsics.checkNotNullParameter(nSlot, "nSlot");
        Intrinsics.checkNotNullParameter(canvasInfo, "canvasInfo");
        this.LIZ = draftDir;
        this.LIZIZ = nSlot;
        this.LIZJ = i;
    }
}
