package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iIH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241140iIH implements InterfaceC1241130iIG, InterfaceC1241110iIE {
    public final long LIZIZ;
    public final String LIZ = "disaster";
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 134));

    public C1241140iIH(long j) {
        this.LIZIZ = j;
    }

    @Override // X.InterfaceC1241130iIG
    public final boolean LIZ(String str) {
        if (str == null || System.currentTimeMillis() - ((Keva) this.LIZJ.getValue()).getLong(str, 0L) >= this.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1241110iIE
    public final void LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ((Keva) this.LIZJ.getValue()).erase(id);
    }

    @Override // X.InterfaceC1241110iIE
    public final void LIZJ(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Keva keva = (Keva) this.LIZJ.getValue();
        String aid = item.getAid();
        Intrinsics.checkNotNull(aid);
        keva.storeLong(aid, System.currentTimeMillis());
    }
}
