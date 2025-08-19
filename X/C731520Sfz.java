package X;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731520Sfz {
    public static final NLESeekFlag LIZ(VEEditor.SEEK_MODE seekMode) {
        Intrinsics.checkNotNullParameter(seekMode, "seekMode");
        int i = C731510Sfy.LIZ[seekMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek;
                }
                return NLESeekFlag.EDITOR_SEEK_FLAG_LAST_UpdateInOut;
            }
            return NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek;
        }
        return NLESeekFlag.EDITOR_SEEK_FLAG_OnGoing;
    }
}
