package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Re, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1904307Re extends AbstractC1905307Ro {
    public String h;
    public String i;
    public final boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f1254m;

    public /* synthetic */ C1904307Re(boolean z, String str, String str2, boolean z2) {
        this(z, str, str2, "", z2, true);
    }

    public C1904307Re(boolean z, String title, String description, String disableToast, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(disableToast, "disableToast");
        this.h = title;
        this.i = description;
        this.j = z;
        this.k = z2;
        this.l = z3;
        this.f1254m = disableToast;
    }
}
