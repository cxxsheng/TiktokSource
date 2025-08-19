package X;

import X.InterfaceC20346414cd;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20345814cX<C extends InterfaceC20346414cd> implements InterfaceC20346314cc<C> {
    public final List<InterfaceC20345914cY<C>> LIZ;
    public Function0<Unit> LIZIZ;
    public int LIZJ;

    @Override // X.InterfaceC20346314cc
    public final void LIZ(C context) {
        InterfaceC20345914cY interfaceC20345914cY;
        Intrinsics.checkNotNullParameter(context, "context");
        List<InterfaceC20345914cY<C>> list = this.LIZ;
        if (list != null && (interfaceC20345914cY = (InterfaceC20345914cY) CollectionsKt___CollectionsKt.getOrNull(list, this.LIZJ)) != null) {
            if (!interfaceC20345914cY.LIZJ()) {
                Function0<Unit> function0 = this.LIZIZ;
                if (function0 != null) {
                    function0.invoke();
                }
                this.LIZIZ = null;
            }
            this.LIZJ++;
            interfaceC20345914cY.scheduler().LIZ(new RunnableC20346014cZ(interfaceC20345914cY, context, this));
            return;
        }
        Function0<Unit> function02 = this.LIZIZ;
        if (function02 != null) {
            function02.invoke();
        }
        this.LIZIZ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20345814cX(List<? extends InterfaceC20345914cY<C>> list, Function0<Unit> function0) {
        this.LIZ = list;
        this.LIZIZ = function0;
    }
}
