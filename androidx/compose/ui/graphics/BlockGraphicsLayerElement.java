package androidx.compose.ui.graphics;

import X.AbstractC389240F7v;
import X.C0FK2;
import X.C0FK7;
import X.InterfaceC389360F8h;
import androidx.compose.ui.node.NodeCoordinator;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public final class BlockGraphicsLayerElement extends AbstractC389240F7v<BlockGraphicsLayerModifier> {
    public final Function1<InterfaceC389360F8h, Unit> LIZIZ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new BlockGraphicsLayerModifier(this.LIZIZ);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockGraphicsLayerElement:%s", this.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BlockGraphicsLayerElement(Function1<? super InterfaceC389360F8h, Unit> function1) {
        this.LIZIZ = function1;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        BlockGraphicsLayerModifier blockGraphicsLayerModifier = (BlockGraphicsLayerModifier) c0fk7;
        blockGraphicsLayerModifier.n = this.LIZIZ;
        NodeCoordinator nodeCoordinator = C0FK2.LIZLLL(blockGraphicsLayerModifier, 2).j;
        if (nodeCoordinator != null) {
            nodeCoordinator.LLIFFJFJJ(blockGraphicsLayerModifier.n, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlockGraphicsLayerElement)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((BlockGraphicsLayerElement) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
