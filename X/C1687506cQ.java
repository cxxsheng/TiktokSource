package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* renamed from: X.06cQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1687506cQ extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public final PropertyOwner<C1687406cP> a;
    public final PropertyOwner b;
    public final PropertyOwner<Room> c;
    public final PropertyOwner d;
    public final PropertyOwner<Boolean> e;
    public final PropertyOwner f;
    public final PropertyOwner<Boolean> g;
    public final PropertyOwner h;

    public C1687506cQ() {
        PropertyOwner<C1687406cP> propertyOwner = new PropertyOwner<>(new C1687406cP(false, false, false));
        this.a = propertyOwner;
        this.b = propertyOwner;
        PropertyOwner<Room> propertyOwner2 = new PropertyOwner<>(new Room());
        this.c = propertyOwner2;
        this.d = propertyOwner2;
        Boolean bool = Boolean.FALSE;
        PropertyOwner<Boolean> propertyOwner3 = new PropertyOwner<>(bool);
        this.e = propertyOwner3;
        this.f = propertyOwner3;
        PropertyOwner<Boolean> propertyOwner4 = new PropertyOwner<>(bool);
        this.g = propertyOwner4;
        this.h = propertyOwner4;
    }

    public final void Yk1(boolean z) {
        PropertyOwner<C1687406cP> propertyOwner = this.a;
        C1687406cP c1687406cP = propertyOwner.c;
        propertyOwner.LIZJ(new C1687406cP(c1687406cP.LIZ, z, c1687406cP.LIZJ));
    }
}
