package X;

import android.content.Context;
import com.lynx.tasm.LynxBackgroundRuntime;
import com.lynx.tasm.LynxBackgroundRuntimeOptions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IYG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IYG implements InterfaceC490160J3z {
    public final LynxBackgroundRuntimeOptions LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final LynxBackgroundRuntime LIZLLL;
    public String LJ;
    public final long LJFF;

    @Override // X.InterfaceC490160J3z
    public final boolean isLynxMergeRuntime() {
        return false;
    }

    @Override // X.InterfaceC490160J3z
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC490160J3z
    public final LynxBackgroundRuntimeOptions getOptions() {
        return this.LIZ;
    }

    @Override // X.InterfaceC490160J3z
    public final void destroy() {
        this.LIZLLL.destroy();
    }

    @Override // X.InterfaceC490160J3z
    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public C0IYG(Context context, LynxBackgroundRuntimeOptions options, String lynxGroupID, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(lynxGroupID, "lynxGroupID");
        this.LIZ = options;
        this.LIZIZ = lynxGroupID;
        this.LIZJ = j;
        LynxBackgroundRuntime lynxBackgroundRuntime = new LynxBackgroundRuntime(context, this.LIZ);
        lynxBackgroundRuntime.addLynxBackgroundRuntimeClient(C0IYF.LIZ);
        this.LIZLLL = lynxBackgroundRuntime;
        this.LJ = "";
        this.LJFF = System.currentTimeMillis();
    }
}
