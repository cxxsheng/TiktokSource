package X;

import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yTV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1863140yTV extends AbstractC1861480yQp implements InterfaceC1861720yRD, InterfaceC1857260yK1 {
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final BaseNotice f3839m;
    public int n;

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.h;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.i;
    }

    @Override // X.InterfaceC1861720yRD
    public void LIZJ(Function1<? super Boolean, C1860750yPe> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // X.InterfaceC1861720yRD
    public void LIZLLL(Function0<String> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public void LJIILLIIL(C1860220yOn mobContext) {
        String str;
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        if (this.l == 438) {
            str = "inspire";
        } else {
            str = "inner_message";
        }
        mobContext.LIZJ.LIZIZ(new C1859600yNn("", -1, this.g, (String) null, this.a, this.n, str, false, "0", (String) null, LJIIIZ(), mobContext.LIZLLL, mobContext.LJ, "", (Map) null, (String) null, 99328));
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.notification.rips.AbsGeneralNoticeSessionInteract");
        if (Intrinsics.areEqual(LJIIJ(), ((SessionInteract) obj).LJIIJ())) {
            return true;
        }
        return false;
    }

    public void LJIJJLI(Map<String, String> param) {
        AnonymousClass1591 anonymousClass1591;
        Intrinsics.checkNotNullParameter(param, "param");
        AnonymousClass1591 anonymousClass15912 = this.j;
        if (anonymousClass15912 != null) {
            anonymousClass15912.LIZJ(new C1859600yNn((String) null, -1, this.g, (String) null, (String) null, this.n, "inner_message", false, "0", (String) null, LJIIIZ(), LJIJI(), (String) null, (String) null, (Map) param, (String) null, 91264));
        }
        if (this.l == 438 && (anonymousClass1591 = this.j) != null) {
            anonymousClass1591.LIZJ(new C1859600yNn((String) null, -1, this.g, (String) null, (String) null, this.n, "inspire", false, "0", (String) null, LJIIIZ(), LJIJI(), (String) null, (String) null, (Map) param, (String) null, 91264));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1863140yTV(String id, int i, long j, int i2, int i3, BaseNotice notice) {
        super(id, i, j, i2);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(notice, "notice");
        this.l = i3;
        this.f3839m = notice;
    }
}
