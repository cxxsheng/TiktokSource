package X;

import com.bytedance.android.latch.LatchOptions;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536770pz6 {
    public static final /* synthetic */ C1536770pz6 LIZIZ = new C1536770pz6();
    public final /* synthetic */ C1536850pzE LIZ = C1537000pzT.LJ;

    public final C1537000pzT LIZ(LatchOptions.ScriptContentLoader scriptContentLoader, Function1 configAction) {
        Intrinsics.checkNotNullParameter(scriptContentLoader, "scriptContentLoader");
        Intrinsics.checkNotNullParameter(configAction, "configAction");
        getClass();
        C1521510paU c1521510paU = new C1521510paU(scriptContentLoader);
        configAction.invoke(c1521510paU);
        return new C1537000pzT(c1521510paU);
    }
}
