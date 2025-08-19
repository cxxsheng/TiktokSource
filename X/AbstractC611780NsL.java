package X;

import android.view.View;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NsL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC611780NsL<T> {
    public final List<? extends T> LIZ;
    public final HashSet<Integer> LIZIZ;

    public abstract View LIZ(Object obj);

    public AbstractC611780NsL(List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ = new HashSet<>();
        this.LIZ = data;
    }
}
