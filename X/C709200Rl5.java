package X;

import android.content.Context;
import com.ss.android.ugc.gamora.editor.EnterFrom;
import com.ss.android.ugc.gamora.editor.NextStepType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709200Rl5 {
    public final Context LIZ;
    public EnterFrom LIZIZ;
    public NextStepType LIZJ;
    public boolean LIZLLL;
    public InterfaceC709950RmI LJ;
    public final long LJFF;

    public final C709700Rlt LIZ() {
        return new C709700Rlt(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJFF, this.LJ);
    }

    public final void LIZJ(NextStepType nextStepType) {
        Intrinsics.checkNotNullParameter(nextStepType, "nextStepType");
        this.LIZJ = nextStepType;
    }

    public C709200Rl5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = EnterFrom.FROM_RECORD;
        this.LIZJ = NextStepType.NORMAL_PUBLISH;
        this.LIZLLL = true;
        this.LJ = new C709510Rla();
        this.LJFF = System.currentTimeMillis();
    }

    public final void LIZIZ(boolean z, boolean z2) {
        if (z) {
            this.LIZIZ = EnterFrom.FROM_SYS_SHARE;
        } else if (z2) {
            this.LIZIZ = EnterFrom.FROM_OTHER_PLATFORM;
        } else {
            this.LIZIZ = EnterFrom.FROM_RECORD;
        }
    }
}
