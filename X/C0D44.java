package X;

import Y.ACallableS394S0100000_7;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D44, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D44 {
    public static final C0D44 LIZ = new C0D44();
    public static final ArrayList<C0CSJ> LIZIZ = new ArrayList<>();

    public static void LIZ(AbstractC322250CdQ node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Single.fromCallable(new ACallableS394S0100000_7(node, 1)).subscribeOn(Schedulers.io()).subscribe();
    }
}
