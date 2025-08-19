package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.gamecp.cloudgame_impl.bussiness.queue.CGAheadInitController;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197433126i {
    public final LiveData<AbstractC1759200vlr> LIZ;
    public final CloudGameStartParam LIZIZ;
    public final CGAheadInitController LIZJ;
    public Long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C197433126i) {
            return CheckNpe.checkEqual(((C197433126i) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CGAheadInitActParams:%s,%s,%s", LIZ());
    }

    public C197433126i(MutableLiveData liveData, CloudGameStartParam startParam, CGAheadInitController controller) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = liveData;
        this.LIZIZ = startParam;
        this.LIZJ = controller;
    }
}
