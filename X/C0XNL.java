package X;

import android.app.Application;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.business.viewinfo.model.CustomLogDetailInfo;
import com.bytedance.android.replay.business.viewinfo.model.CustomStateDetailInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNL extends C0XNU {
    public static final C662820PsT<String> LIZJ;
    public static final C0XNL LIZLLL = new C0XNL();

    @Override // X.C0XNU
    public final void LJ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0XNU
    public final String LJFF() {
        return "TouchEvent";
    }

    @Override // X.C0XNU
    public final boolean LJII() {
        return true;
    }

    @Override // X.C0XNU
    public final List<CustomStateDetailInfo> LJIIIIZZ() {
        return null;
    }

    @Override // X.C0XNU
    public final void LJIIIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0XNU
    public final boolean LJIIL(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return false;
    }

    static {
        Application application = ReplayContext.LIZ;
        LIZJ = new C662820PsT<>(ReplayContext.LJFF.LIZJ);
    }

    @Override // X.C0XNU
    public final List<CustomLogDetailInfo> LJI() {
        C662820PsT<String> c662820PsT = LIZJ;
        List<String> listLIZJ = c662820PsT.LIZJ();
        c662820PsT.LIZIZ();
        if (((ArrayList) listLIZJ).isEmpty()) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new CustomLogDetailInfo("TouchEvent", listLIZJ));
    }

    @Override // X.C0XNU
    public final boolean LIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZIZ;
    }

    @Override // X.C0XNU
    public final boolean LJIIJJI(C0XNV param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return !this.LIZ.LIZJ().isEmpty();
    }
}
