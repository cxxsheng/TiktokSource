package X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PNy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648230PNy {
    public final String LIZ;
    public final String LIZIZ;
    public final ArrayList<WeakReference<InterfaceC636810Orc>> LIZJ;

    public C648230PNy(String url, String id, ArrayList<WeakReference<InterfaceC636810Orc>> listeners) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        this.LIZ = url;
        this.LIZIZ = id;
        this.LIZJ = listeners;
    }
}
