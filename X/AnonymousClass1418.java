package X;

import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1418, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1418 implements C141O {
    public static final /* synthetic */ int e = 0;
    public AnonymousClass1431 a;
    public ViewGroup b;
    public AnonymousClass1431 c;
    public List<? extends C141Y> d;

    public final void LIZ() {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.D1();
        }
    }

    public final void LIZIZ() {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.E1();
        }
    }

    public final void LJ() {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.P1();
        }
    }

    public final void LJFF() {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.Q1();
        }
    }

    public final void LJIIJ() {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.a2();
        }
    }

    public final void LJIIJJI() {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.d2();
        }
    }

    public final void LJIIL() {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.e2();
        }
    }

    public final boolean LIZLLL() {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null && anonymousClass1431.I1()) {
            return true;
        }
        return false;
    }

    @Override // X.C141O
    public final C141Y getLastVisibleItem() {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            return anonymousClass1431.getLastVisibleItem();
        }
        return null;
    }

    @Override // X.C141O
    public final int getListHeight() {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            return anonymousClass1431.getListHeight();
        }
        return 0;
    }

    @Override // X.C141O
    public final void setCanPlaySkyLightAnimation(boolean z) {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.setCanPlaySkyLightAnimation(z);
        }
    }

    public final void LJI(String str) {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.T1("FollowPageState.ON_RESUME");
        }
    }

    public final void LJIIIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.X1(uid);
        }
    }

    public final List LIZJ(C202393141c secType) {
        Intrinsics.checkNotNullParameter(secType, "secType");
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            return anonymousClass1431.H1(secType);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJIIIIZZ(long j) {
        Room roomLIZJ;
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null && j >= 0) {
            C202438142v c202438142v = anonymousClass1431.e;
            if (c202438142v == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c202438142v = null;
            }
            Collection collection = c202438142v.mItems;
            Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
            int i = 0;
            for (Object obj : collection) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C939740aS9 c939740aS9 = ((C141Y) obj).LIZIZ;
                if (c939740aS9 != null && (roomLIZJ = c939740aS9.LIZJ()) != null && roomLIZJ.getId() == j) {
                    if (i > 0) {
                        AnonymousClass1431.Z1(anonymousClass1431, i - 1);
                        return;
                    } else {
                        AnonymousClass1431.Z1(anonymousClass1431, i);
                        return;
                    }
                }
                i = i2;
            }
        }
    }

    public final void LJII(boolean z, boolean z2) {
        AnonymousClass1431 anonymousClass1431 = this.c;
        if (anonymousClass1431 != null) {
            anonymousClass1431.V1(z, z2);
        }
    }
}
