package X;

import androidx.compose.foundation.AbstractClickableNode;
import androidx.compose.foundation.ClickablePointerInputNode;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0EZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371060EZx extends AbstractClickableNode {

    /* renamed from: t, reason: collision with root package name */
    public final C373030Ed8 f1530t;
    public final ClickablePointerInputNode u;

    public C371060EZx() {
        throw null;
    }

    public C371060EZx(InterfaceC370670EYk interfaceC370670EYk, boolean z, String str, C393320FNn c393320FNn, Function0 function0) {
        super(interfaceC370670EYk, z, function0);
        C373030Ed8 c373030Ed8 = new C373030Ed8(z, str, c393320FNn, function0);
        LLFF(c373030Ed8);
        this.f1530t = c373030Ed8;
        ClickablePointerInputNode clickablePointerInputNode = new ClickablePointerInputNode(z, interfaceC370670EYk, function0, this.s);
        LLFF(clickablePointerInputNode);
        this.u = clickablePointerInputNode;
    }
}
