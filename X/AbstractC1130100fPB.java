package X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fPB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1130100fPB implements InterfaceC1128900fNF {
    public final InterfaceC1132550fT8 a;
    public ViewGroup b;
    public View c;

    @Override // X.InterfaceC1128900fNF
    public final boolean isVisible() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public AbstractC1130100fPB(InterfaceC1132550fT8 videoCountPendant) {
        Intrinsics.checkNotNullParameter(videoCountPendant, "videoCountPendant");
        this.a = videoCountPendant;
    }
}
