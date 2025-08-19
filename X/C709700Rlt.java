package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.gamora.editor.EnterFrom;
import com.ss.android.ugc.gamora.editor.NextStepType;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rlt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709700Rlt {
    public final Context LIZ;
    public final EnterFrom LIZIZ;
    public final NextStepType LIZJ;
    public final boolean LIZLLL;
    public final long LJ;
    public final InterfaceC709950RmI LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C709700Rlt) {
            return CheckNpe.checkEqual(((C709700Rlt) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NextStepConfig:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    @JvmStatic
    public static final C709200Rl5 LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C709200Rl5(context);
    }

    public /* synthetic */ C709700Rlt(Context context, EnterFrom enterFrom, NextStepType nextStepType, boolean z, int i) {
        long jCurrentTimeMillis;
        C709510Rla c709510Rla;
        boolean z2 = (i & 8) != 0 ? true : z;
        if ((i & 16) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if ((i & 32) != 0) {
            c709510Rla = new C709510Rla();
        } else {
            c709510Rla = null;
        }
        this(context, enterFrom, nextStepType, z2, jCurrentTimeMillis, c709510Rla);
    }

    public C709700Rlt(Context uiContext, EnterFrom enterFrom, NextStepType nextStepType, boolean z, long j, InterfaceC709950RmI goNextCallback) {
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(nextStepType, "nextStepType");
        Intrinsics.checkNotNullParameter(goNextCallback, "goNextCallback");
        this.LIZ = uiContext;
        this.LIZIZ = enterFrom;
        this.LIZJ = nextStepType;
        this.LIZLLL = z;
        this.LJ = j;
        this.LJFF = goNextCallback;
    }
}
