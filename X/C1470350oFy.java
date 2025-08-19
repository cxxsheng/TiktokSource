package X;

import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470350oFy {
    public final ToolbarMatchInterface LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<String, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1470350oFy(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> loadFail) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(loadButton, "loadButton");
        Intrinsics.checkNotNullParameter(loadFail, "loadFail");
        this.LIZ = model;
        this.LIZIZ = loadButton;
        this.LIZJ = loadFail;
    }
}
