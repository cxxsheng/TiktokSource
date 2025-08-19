package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mtk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587170Mtk {
    public final FragmentActivity LIZ;
    public final C0NEU LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C587170Mtk) {
            return CheckNpe.checkEqual(((C587170Mtk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallShelterHelp$Companion$ShelterContext:%s,%s,%s", LIZ());
    }

    public C587170Mtk(FragmentActivity activity, ECMallFragment popupHelp, String sceneId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(popupHelp, "popupHelp");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        this.LIZ = activity;
        this.LIZIZ = popupHelp;
        this.LIZJ = sceneId;
    }
}
