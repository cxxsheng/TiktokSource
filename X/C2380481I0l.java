package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380481I0l {
    public final String LIZ;
    public final int LIZIZ;
    public final Function2<Integer, RoomAuthStatus.Style, Unit> LIZJ;
    public final RoomAuthStatus.Style LIZLLL;

    public C2380481I0l() {
        throw null;
    }

    public C2380481I0l(String key, int i, Function2 setAuthValue, RoomAuthStatus.Style style, int i2) {
        style = (i2 & 8) != 0 ? null : style;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(setAuthValue, "setAuthValue");
        this.LIZ = key;
        this.LIZIZ = i;
        this.LIZJ = setAuthValue;
        this.LIZLLL = style;
    }
}
