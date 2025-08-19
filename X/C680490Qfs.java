package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680490Qfs implements Function0<Boolean> {
    public static final /* synthetic */ KProperty<Object>[] b;
    public final C680160QfL a;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C680490Qfs.class, "gameApiComponent", "getGameApiComponent()Lcom/ss/android/ugc/aweme/sticker/type/game/GameStickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        b = new KProperty[]{propertyReference1Impl};
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean zXc1 = false;
        InterfaceC680500Qft interfaceC680500Qft = (InterfaceC680500Qft) this.a.getValue(this, b[0]);
        if (interfaceC680500Qft != null) {
            zXc1 = interfaceC680500Qft.Xc1();
        }
        return Boolean.valueOf(zXc1);
    }

    public C680490Qfs(ObjectContainer objectContainer) {
        this.a = new C680160QfL(objectContainer.LJIILJJIL(InterfaceC680500Qft.class));
    }
}
