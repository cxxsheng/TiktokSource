package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F85, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F85 implements C0F8A {
    public final ArrayList<String> LIZ;

    @Override // X.C0F8A
    public final int getType() {
        return 1;
    }

    @Override // X.C0F8A
    public final boolean LIZ() {
        return C0F89.LIZ(this);
    }

    public C0F85(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ArrayList<String> arrayList = new ArrayList<>();
        this.LIZ = arrayList;
        arrayList.add(url);
    }
}
