package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.profit.scoreboard.RegionId;
import io.reactivex.Observer;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17QY, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17QY implements C07VH, C17Y0 {
    public final InterfaceC1642330sjM a;
    public final List<Observer<?>> b;
    public final PropertyOwner c;
    public final PropertyOwner<Pair<RegionId, C1478970oTs>> d;
    public final PropertyOwner<Pair<RegionId, C1478970oTs>> e;
    public final PropertyOwner f;
    public final PropertyOwner g;
    public final PublishSubject h;
    public final PropertyOwner i;
    public final PublishSubject j;
    public final PublishSubject k;
    public final PropertyOwner l;

    /* renamed from: m, reason: collision with root package name */
    public final PublishSubject f4428m;
    public final PublishSubject n;
    public final PublishSubject o;
    public final PublishSubject p;
    public final PublishSubject q;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17Y0
    public final PublishSubject LIZ() {
        return this.q;
    }

    @Override // X.C17Y0
    public final PublishSubject LIZIZ() {
        return this.p;
    }

    @Override // X.C17Y0
    public final PublishSubject LIZJ() {
        return this.n;
    }

    @Override // X.C17Y0
    public final PropertyOwner LIZLLL() {
        return this.l;
    }

    @Override // X.C17Y0
    public final PropertyOwner LJFF() {
        return this.d;
    }

    @Override // X.C17Y0
    public final PropertyOwner LJII() {
        return this.g;
    }

    @Override // X.C17Y0
    public final PropertyOwner LJIIIIZZ() {
        return this.c;
    }

    @Override // X.C17Y0
    public final PropertyOwner LJIIIZ() {
        return this.e;
    }

    @Override // X.C17Y0
    public final PropertyOwner LJIIJ() {
        return this.f;
    }

    @Override // X.C17Y0
    public final PropertyOwner LJIIJJI() {
        return this.i;
    }

    @Override // X.C17Y0
    public final PublishSubject LJIILIIL() {
        return this.h;
    }

    @Override // X.C17Y0
    public final PublishSubject LJIILJJIL() {
        return this.k;
    }

    @Override // X.C17Y0
    public final PublishSubject LJIILL() {
        return this.j;
    }

    @Override // X.C17Y0
    public final PublishSubject LJIILLIIL() {
        return this.f4428m;
    }

    @Override // X.C17Y0
    public final PublishSubject LJIIZILJ() {
        return this.o;
    }

    public final <T> PublishSubject<T> LJIJ() {
        PublishSubject<T> publishSubjectCreate = PublishSubject.create();
        this.b.add(publishSubjectCreate);
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "also(...)");
        return publishSubjectCreate;
    }

    @Override // X.C07VH
    public final void onStop() {
        Iterator<Observer<?>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onComplete();
        }
    }

    public final <T> PropertyOwner<T> LJIJI(T t2) {
        PropertyOwner<T> propertyOwner = new PropertyOwner<>(t2);
        this.b.add(propertyOwner);
        return propertyOwner;
    }

    public C17QY(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        this.b = new ArrayList();
        Boolean bool = Boolean.FALSE;
        this.c = LJIJI(bool);
        RegionId regionId = RegionId.B;
        PropertyOwner<Pair<RegionId, C1478970oTs>> propertyOwnerLJIJI = LJIJI(TuplesKt.to(regionId, new C1478970oTs(0.0f, 1.0f)));
        this.d = propertyOwnerLJIJI;
        PropertyOwner<Pair<RegionId, C1478970oTs>> propertyOwnerLJIJI2 = LJIJI(TuplesKt.to(regionId, new C1478970oTs(0.0f, 1.0f)));
        this.e = propertyOwnerLJIJI2;
        this.f = roomDataService.isAnchor() ? propertyOwnerLJIJI2 : propertyOwnerLJIJI;
        this.g = LJIJI(0);
        this.h = LJIJ();
        this.i = LJIJI(bool);
        this.j = LJIJ();
        this.k = LJIJ();
        this.l = LJIJI(C1443580nYn.LIZ);
        this.f4428m = LJIJ();
        this.n = LJIJ();
        this.o = LJIJ();
        this.p = LJIJ();
        this.q = LJIJ();
    }
}
