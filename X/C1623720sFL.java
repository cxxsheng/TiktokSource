package X;

import com.bytedance.android.live.room.api.messagewindow.process.MsgWindowAdjustSource;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sFL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623720sFL extends C1528505rs {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final C1623740sFN LJ;
    public final MsgWindowAdjustSource LJFF;

    public C1623720sFL() {
        this(false, false, false, false, new C1623740sFN(), MsgWindowAdjustSource.UNKNOWN);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgWindowPositionAdjustEvent(isShown=");
        sb.append(this.LJ.LIZ);
        sb.append(", adjustTopMargin=");
        sb.append(this.LIZ);
        sb.append(", adjustBottomMargin=");
        sb.append(this.LIZIZ);
        sb.append(", adjustRightMargin=");
        sb.append(this.LIZJ);
        sb.append(", adjustLeftMargin=");
        sb.append(this.LIZLLL);
        sb.append(", topMargin=");
        sb.append(this.LJ.LIZIZ);
        sb.append(", bottomMargin=");
        sb.append(this.LJ.LIZLLL);
        sb.append(", rightMargin=");
        sb.append(this.LJ.LIZJ);
        sb.append(", leftMargin=");
        sb.append(this.LJ.LJ);
        sb.append(", source=");
        sb.append(this.LJFF.getDescription());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1623720sFL(boolean z, boolean z2, boolean z3, boolean z4, C1623740sFN adjustConfig, MsgWindowAdjustSource source) {
        Intrinsics.checkNotNullParameter(adjustConfig, "adjustConfig");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = adjustConfig;
        this.LJFF = source;
    }
}
