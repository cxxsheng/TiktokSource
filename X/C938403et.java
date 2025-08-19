package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C938403et {
    public final ViewGroup LIZ;
    public final Context LIZIZ;
    public final LayoutInflater LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final boolean LJFF;

    public C938403et(ViewGroup parent, Context context, LayoutInflater inflater, String eventType, int i, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = parent;
        this.LIZIZ = context;
        this.LIZJ = inflater;
        this.LIZLLL = eventType;
        this.LJ = i;
        this.LJFF = z;
    }
}
