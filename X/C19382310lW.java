package X;

import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10lW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19382310lW {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final Map<?, ?> LIZIZ;
    public final JsonObject LIZJ;
    public final String LIZLLL;
    public final Lazy LJ;

    public final String LIZ() {
        return (String) this.LJ.getValue();
    }

    public C19382310lW(String expKey, String labelDate, Map map, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(expKey, "expKey");
        Intrinsics.checkNotNullParameter(labelDate, "labelDate");
        this.LIZ = expKey;
        this.LIZIZ = map;
        this.LIZJ = jsonObject;
        this.LIZLLL = labelDate;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 157));
    }
}
