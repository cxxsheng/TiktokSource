package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1In1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397801In1 implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final InterfaceC756950Tfu c;
    public final C0SG4 d;
    public final InterfaceC730710Seg e;
    public final C680150QfK f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZIZ() {
        return (CreationData) this.f.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2397801In1.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d0  */
    @Override // X.InterfaceC1385860m3h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1385760m3X LIZ(android.view.View r29) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2397801In1.LIZ(android.view.View):X.0m3X");
    }

    public C2397801In1(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = (InterfaceC756950Tfu) diContainer.LJII(null, InterfaceC756950Tfu.class);
        this.d = (C0SG4) diContainer.LJII(null, C0SG4.class);
        this.e = (InterfaceC730710Seg) diContainer.LJIILIIL(null, InterfaceC730710Seg.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
