package X;

import androidx.compose.foundation.text.modifiers.SelectionController;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389940FAn extends C0FKA implements C0FI0, InterfaceC390010FAu, InterfaceC372910Ecw {
    public SelectionController p;
    public final TextAnnotatedStringNode q;

    @Override // X.InterfaceC390010FAu
    public final /* synthetic */ void LJJI() {
    }

    @Override // X.InterfaceC390010FAu
    public final void LJIIIIZZ(InterfaceC370990EZq interfaceC370990EZq) {
        this.q.LJIIIIZZ(interfaceC370990EZq);
    }

    @Override // X.InterfaceC372910Ecw
    public final void LJJIIZ(NodeCoordinator nodeCoordinator) {
        SelectionController selectionController = this.p;
        if (selectionController != null) {
            selectionController.c = C388870F6k.LIZ(selectionController.c, nodeCoordinator, null, 2);
            selectionController.b.LJFF();
        }
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        return this.q.LJ(interfaceC387420F0v, c0f3u, j);
    }

    @Override // X.C0FI0
    public final int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return this.q.LJJJZ(c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return this.q.LJJLJ(c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return this.q.LJLIIL(c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return this.q.LJLILLLLZI(c0f11, c0f4z, i);
    }

    public C389940FAn(C391850FHw c391850FHw, C0FI8 c0fi8, InterfaceC376370EiW interfaceC376370EiW, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function12, SelectionController selectionController, C0FHU c0fhu) {
        this.p = selectionController;
        TextAnnotatedStringNode textAnnotatedStringNode = new TextAnnotatedStringNode(c391850FHw, c0fi8, interfaceC376370EiW, function1, i, z, i2, i3, list, function12, selectionController, c0fhu);
        LLFF(textAnnotatedStringNode);
        this.q = textAnnotatedStringNode;
        if (this.p != null) {
            return;
        }
        "Do not use SelectionCapableStaticTextModifier unless selectionController != null".toString();
        throw new IllegalArgumentException("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
    }
}
