package X;

import android.graphics.Point;
import com.facebook.imagepipeline.common.ResizeOptions;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886710z5W extends C1212410hXw {
    public long LIZLLL;
    public Point LJ;
    public ResizeOptions LJFF;
    public final Set<String> LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1886710z5W(C1212410hXw internal) {
        super(internal.LIZ, internal.LIZIZ);
        Intrinsics.checkNotNullParameter(internal, "internal");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(internal.LIZJ);
        this.LIZJ = linkedHashMap;
        this.LIZLLL = -1L;
        this.LJI = new LinkedHashSet();
    }
}
