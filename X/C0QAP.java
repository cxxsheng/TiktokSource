package X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QAP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QAP {
    public final String LIZ;
    public final ArrayList<WeakReference<InterfaceC670120QAd>> LIZIZ;

    public C0QAP(String url, String id, ArrayList<WeakReference<InterfaceC670120QAd>> listeners) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        this.LIZ = id;
        this.LIZIZ = listeners;
    }
}
