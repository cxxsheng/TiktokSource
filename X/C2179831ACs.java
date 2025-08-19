package X;

import com.bytedance.android.livesdkapi.gamestickerv2.config.AlignMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ACs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2179831ACs {
    public static AlignMode LIZ(String str) {
        for (AlignMode alignMode : AlignMode.values()) {
            if (Intrinsics.areEqual(alignMode.getMode(), str)) {
                return alignMode;
            }
        }
        return AlignMode.UNKNOWN;
    }
}
