package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353100Dm5 {
    public final List<String> LIZ;
    public final List<C353140Dm9> LIZIZ;

    public C353100Dm5(List<String> globalSkipTriggers, List<C353140Dm9> moduleSkipTriggers) {
        Intrinsics.checkNotNullParameter(globalSkipTriggers, "globalSkipTriggers");
        Intrinsics.checkNotNullParameter(moduleSkipTriggers, "moduleSkipTriggers");
        this.LIZ = globalSkipTriggers;
        this.LIZIZ = moduleSkipTriggers;
    }
}
