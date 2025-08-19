package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180341AEr {
    public static <Item, VH extends RecyclerView.ViewHolder> void LIZ(InterfaceC2180211AEe<Item, VH> interfaceC2180211AEe, VH holder) {
        Intrinsics.checkNotNullParameter(interfaceC2180211AEe, "this");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC2180361AEt) {
            ((InterfaceC2180361AEt) holder).detach();
        }
    }

    public static <Item, VH extends RecyclerView.ViewHolder> void LIZIZ(InterfaceC2180211AEe<Item, VH> interfaceC2180211AEe, VH holder) {
        Intrinsics.checkNotNullParameter(interfaceC2180211AEe, "this");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC2180351AEs) {
            ((InterfaceC2180351AEs) holder).unbind();
        }
    }
}
