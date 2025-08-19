package X;

import android.content.Context;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.LatchProcessOptions;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0paU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521510paU extends C1536900pzJ {
    public Function3<? super Context, ? super String, ? super LatchProcessOptions, ? extends InterfaceC1512310pLe> LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1521510paU(LatchOptions.ScriptContentLoader scriptContentLoader) {
        super(scriptContentLoader);
        Intrinsics.checkNotNullParameter(scriptContentLoader, "scriptContentLoader");
        this.LJFF = C1521530paW.LIZ;
    }
}
