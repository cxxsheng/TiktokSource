package X;

import android.content.Context;
import com.bytedance.android.annie.lynx.service.latch.LatchScriptContentLoader;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0paT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521500paT extends C1536900pzJ {
    public Function3<? super Context, ? super AbstractBridge, ? super LatchProcessOptions, ? extends InterfaceC1521610pae> LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1521500paT(LatchScriptContentLoader scriptContentLoader) {
        super(scriptContentLoader);
        Intrinsics.checkNotNullParameter(scriptContentLoader, "scriptContentLoader");
        this.LJFF = C1521240pa3.LIZIZ;
    }
}
