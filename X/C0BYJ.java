package X;

import com.bytedance.android.live.liveinteract.linkpanel.viewbinder.ApplyTitlePanelType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BYJ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BYJ {
    public final boolean LIZ;
    public final int LIZIZ;
    public final ApplyTitlePanelType LIZJ;

    public /* synthetic */ C0BYJ(boolean z, int i) {
        this(z, i, ApplyTitlePanelType.UNKNOWN);
    }

    public C0BYJ(boolean z, int i, ApplyTitlePanelType panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = panelType;
    }
}
