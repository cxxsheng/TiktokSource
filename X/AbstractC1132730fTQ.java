package X;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1132730fTQ {
    public abstract AbstractC1132730fTQ LIZIZ();

    public abstract void LJ(AbstractC1132730fTQ abstractC1132730fTQ);

    public void LIZJ() {
        if (LIZIZ() == this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clear current holder:");
            Object objLIZIZ = LIZIZ();
            if (objLIZIZ == null) {
                objLIZIZ = "null";
            }
            sb.append(objLIZIZ);
            C1128530fMe.LIZ(StringBuilderCache.release(sb));
            LJ(null);
        }
    }

    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play:");
        sb.append(this);
        C1128530fMe.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("layoutHolder change:");
        Object objLIZIZ = LIZIZ();
        if (objLIZIZ == null) {
            objLIZIZ = "null";
        }
        sb2.append(objLIZIZ);
        sb2.append("->");
        sb2.append(this);
        C1128530fMe.LIZ(StringBuilderCache.release(sb2));
        if (LIZIZ() != null) {
            AbstractC1132730fTQ abstractC1132730fTQLIZIZ = LIZIZ();
            Intrinsics.checkNotNull(abstractC1132730fTQLIZIZ);
            abstractC1132730fTQLIZIZ.LIZJ();
        }
        LJ(this);
    }

    public static void LIZ(ViewOnClickListenerC1129930fOu viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        viewGroup.setClipChildren(false);
        if (viewGroup.getParent() instanceof ViewGroup) {
            ViewParent parent = viewGroup.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).setClipChildren(false);
        }
    }
}
