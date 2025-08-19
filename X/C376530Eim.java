package X;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376530Eim {
    public final C376760Ej9 LIZ;
    public final Function1<List<String>, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C376530Eim(C376760Ej9 tableConfig, Function1<? super List<String>, Unit> deleteExecutor) {
        Intrinsics.checkNotNullParameter(tableConfig, "tableConfig");
        Intrinsics.checkNotNullParameter(deleteExecutor, "deleteExecutor");
        this.LIZ = tableConfig;
        this.LIZIZ = deleteExecutor;
    }
}
