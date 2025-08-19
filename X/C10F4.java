package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10F4, reason: invalid class name */
/* loaded from: classes33.dex */
public class C10F4<Item> extends C10F8<Item, C10F9<Item>> {
    public C10F4(int i) {
        super(i);
    }

    @Override // X.C10F8
    public C10F9<Item> LIZJ(View view, C2180481AFf<Item, ?, ?> manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        return new C10F9<>(view, manager);
    }
}
