package X;

import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916570Zqm {
    public final PreviewDialogPriority LIZ;
    public final List<Class<? extends AbstractC916820ZrB>> LIZIZ;
    public final InterfaceC942420aWT LIZJ;
    public final InterfaceC942420aWT LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C916570Zqm)) {
            return false;
        }
        C916570Zqm c916570Zqm = (C916570Zqm) obj;
        return this.LIZ == c916570Zqm.LIZ && Intrinsics.areEqual(this.LIZIZ, c916570Zqm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c916570Zqm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c916570Zqm.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC942420aWT interfaceC942420aWT = this.LIZJ;
        int iHashCode2 = (iHashCode + (interfaceC942420aWT == null ? 0 : interfaceC942420aWT.hashCode())) * 31;
        InterfaceC942420aWT interfaceC942420aWT2 = this.LIZLLL;
        return iHashCode2 + (interfaceC942420aWT2 != null ? interfaceC942420aWT2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogWidgetConfig(dialogPriority=");
        sb.append(this.LIZ);
        sb.append(", hideWidgetList=");
        sb.append(this.LIZIZ);
        sb.append(", hideWidgetsAnim=");
        sb.append(this.LIZJ);
        sb.append(", reShowWidgetAnim=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C916570Zqm(PreviewDialogPriority dialogPriority, List<? extends Class<? extends AbstractC916820ZrB>> hideWidgetList, InterfaceC942420aWT interfaceC942420aWT, InterfaceC942420aWT interfaceC942420aWT2) {
        Intrinsics.checkNotNullParameter(dialogPriority, "dialogPriority");
        Intrinsics.checkNotNullParameter(hideWidgetList, "hideWidgetList");
        this.LIZ = dialogPriority;
        this.LIZIZ = hideWidgetList;
        this.LIZJ = interfaceC942420aWT;
        this.LIZLLL = interfaceC942420aWT2;
    }
}
