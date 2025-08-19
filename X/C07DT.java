package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element.ElementType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07DT, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07DT<T> implements InterfaceC1867507Da<T> {
    public final ElementType LIZ;
    public final ArrayList<T> LIZIZ;

    @Override // X.InterfaceC1867507Da
    public final ArrayList<T> getChildren() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1867507Da
    public final ElementType getElementType() {
        return this.LIZ;
    }

    public C07DT(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.LIZ = elementType;
        this.LIZIZ = new ArrayList<>();
    }
}
