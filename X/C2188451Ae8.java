package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ae8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188451Ae8 {
    public static final String LIZ(NetMediaType netMediaType) {
        Intrinsics.checkNotNullParameter(netMediaType, "<this>");
        int i = C2188461Ae9.LIZ[netMediaType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "clip";
        }
        return "full_song";
    }
}
