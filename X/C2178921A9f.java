package X;

import com.ss.android.ugc.aweme.live.model.AtmosphereShowType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2178921A9f {
    public static AtmosphereShowType LIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        AtmosphereShowType atmosphereShowType = AtmosphereShowType.Show;
        if (!Intrinsics.areEqual(value, atmosphereShowType.getValue())) {
            return AtmosphereShowType.Hide;
        }
        return atmosphereShowType;
    }
}
