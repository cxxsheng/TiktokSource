package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188471AeA {
    public static NetMediaType LIZ(String str) {
        for (NetMediaType netMediaType : NetMediaType.values()) {
            if (Intrinsics.areEqual(netMediaType.getServerValue(), str)) {
                return netMediaType;
            }
        }
        return null;
    }
}
