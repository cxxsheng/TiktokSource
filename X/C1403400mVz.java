package X;

import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403400mVz implements InterfaceC1403230mVi {
    public final InterfaceC1403840mWh a;
    public final IMomentPageFloorViewModel b;
    public final InterfaceC1402960mVH c;
    public final InterfaceC1403950mWs d;
    public final InterfaceC1403360mVv e;
    public final InterfaceC1402500mUX f;
    public final InterfaceC1403200mVf g;
    public final Function0<MomentFeedPageParam> h;

    public final Object[] LIZIZ() {
        return new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1403400mVz) {
            return CheckNpe.checkEqual(((C1403400mVz) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentPageContext:%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1403840mWh LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1403360mVv LIZLLL() {
        return this.e;
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1403200mVf LJIIIIZZ() {
        return this.g;
    }

    @Override // X.InterfaceC1403230mVi
    public final IMomentPageFloorViewModel LJIILIIL() {
        return this.b;
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1402500mUX LJIILJJIL() {
        return this.f;
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1402960mVH LJJLI() {
        return this.c;
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1403950mWs LJZ() {
        return this.d;
    }

    @Override // X.InterfaceC1403230mVi
    public final MomentFeedPageParam LJIIJ() {
        return this.h.invoke();
    }

    public C1403400mVz(InterfaceC1403840mWh repository, MomentPageFloorViewModel pageFloorViewModel, C1403120mVX feedBridgeViewModel, InterfaceC1403950mWs activityAbility, C1302710jta pageScope, C1402510mUY businessAbility, C1403390mVy businessVMStore, Function0 enterParamsProvider) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(pageFloorViewModel, "pageFloorViewModel");
        Intrinsics.checkNotNullParameter(feedBridgeViewModel, "feedBridgeViewModel");
        Intrinsics.checkNotNullParameter(activityAbility, "activityAbility");
        Intrinsics.checkNotNullParameter(pageScope, "pageScope");
        Intrinsics.checkNotNullParameter(businessAbility, "businessAbility");
        Intrinsics.checkNotNullParameter(businessVMStore, "businessVMStore");
        Intrinsics.checkNotNullParameter(enterParamsProvider, "enterParamsProvider");
        this.a = repository;
        this.b = pageFloorViewModel;
        this.c = feedBridgeViewModel;
        this.d = activityAbility;
        this.e = pageScope;
        this.f = businessAbility;
        this.g = businessVMStore;
        this.h = enterParamsProvider;
    }
}
