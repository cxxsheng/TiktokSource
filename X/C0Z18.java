package X;

import android.net.Uri;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z18, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z18 {
    public final Uri LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;
    public Function0<Unit> LIZLLL;
    public Function1<? super String, Unit> LJ;
    public Function0<Unit> LJFF;
    public Function2<? super Integer, ? super String, Unit> LJI;

    public C0Z18(Uri uri, Map<String, ? extends Object> map, Map<String, ? extends Object> globalProps) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        this.LIZ = uri;
        this.LIZIZ = map;
        this.LIZJ = globalProps;
    }
}
