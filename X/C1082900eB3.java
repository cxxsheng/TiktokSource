package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eB3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082900eB3 {
    public static final AnonymousClass0347 LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        return new AnonymousClass0347(bundle.getString("track_node"));
    }

    public static final void LIZIZ(Bundle bundle, InterfaceC1067450dm8 node) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(node, "node");
        bundle.putString("track_node", C1067440dm7.LJFF(node));
    }
}
