package X;

import Y.AActionS592S0100000_32;
import android.content.Context;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;

/* renamed from: X.0sBX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621360sBX extends C1627510sLS implements InterfaceC1621200sBH {
    public final Context b;
    public final DataCenter c;
    public final CompositeDisposable d;
    public final PropertyOwner<Unit> e;
    public final PropertyOwner f;
    public final PropertyOwner<Integer> g;
    public final PropertyOwner h;

    @Override // X.InterfaceC1621200sBH
    public final CompositeDisposable Tg() {
        return this.d;
    }

    @Override // X.InterfaceC1621200sBH
    public final Context getContext() {
        return this.b;
    }

    @Override // X.InterfaceC1621200sBH
    public final DataCenter getDataCenter() {
        return this.c;
    }

    @Override // X.InterfaceC1621200sBH
    public final void Sw() {
        this.e.LIZJ(Unit.INSTANCE);
    }

    @Override // X.InterfaceC1621200sBH
    public final void Mz(int i) {
        this.g.LIZJ(Integer.valueOf(i));
    }

    public C1621360sBX(Context context, DataCenter dataCenter) {
        this.b = context;
        this.c = dataCenter;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        PropertyOwner<Unit> propertyOwner = new PropertyOwner<>(Unit.INSTANCE);
        this.e = propertyOwner;
        this.f = propertyOwner;
        PropertyOwner<Integer> propertyOwner2 = new PropertyOwner<>(-1);
        this.g = propertyOwner2;
        this.h = propertyOwner2;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS592S0100000_32(this, 19)), compositeDisposable);
    }
}
