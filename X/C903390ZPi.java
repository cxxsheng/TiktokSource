package X;

import com.bytedance.android.livesdkapi.gamestickerv2.config.SizeMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903390ZPi {
    public static SizeMode LIZ(String str) {
        for (SizeMode sizeMode : SizeMode.values()) {
            if (Intrinsics.areEqual(sizeMode.getMode(), str)) {
                return sizeMode;
            }
        }
        return SizeMode.UNKNOWN;
    }
}
