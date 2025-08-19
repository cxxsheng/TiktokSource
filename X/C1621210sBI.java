package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sBI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621210sBI implements InterfaceC1621240sBL {
    public final InterfaceC1621200sBH LIZIZ;
    public final boolean LIZJ;
    public final PropertyOwner LIZLLL;
    public final PropertyOwner<Boolean> LJ;
    public final PropertyOwner LJFF;
    public final PropertyOwner<String> LJI;
    public final PropertyOwner LJII;
    public final PropertyOwner<Unit> LJIIIIZZ;
    public final PropertyOwner LJIIIZ;

    @Override // X.InterfaceC1621240sBL
    public final InterfaceC1621480sBj<? extends InterfaceC1621240sBL> LIZ() {
        return null;
    }

    @Override // X.InterfaceC1621240sBL
    public final InterfaceC1621200sBH getPanelContext() {
        return this.LIZIZ;
    }

    public /* synthetic */ C1621210sBI(InterfaceC1621200sBH interfaceC1621200sBH, String str, Boolean bool) {
        this(interfaceC1621200sBH, str, false, "", bool);
    }

    public C1621210sBI(InterfaceC1621200sBH panelContext, String initTitle, boolean z, String str, Boolean bool) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(initTitle, "initTitle");
        this.LIZIZ = panelContext;
        this.LIZJ = z;
        this.LIZLLL = new PropertyOwner(initTitle);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        PropertyOwner<Boolean> propertyOwner = new PropertyOwner<>(Boolean.valueOf(zBooleanValue));
        this.LJ = propertyOwner;
        this.LJFF = propertyOwner;
        PropertyOwner<String> propertyOwner2 = new PropertyOwner<>(str == null ? "" : str);
        this.LJI = propertyOwner2;
        this.LJII = propertyOwner2;
        PropertyOwner<Unit> propertyOwner3 = new PropertyOwner<>(Unit.INSTANCE);
        this.LJIIIIZZ = propertyOwner3;
        this.LJIIIZ = propertyOwner3;
    }
}
