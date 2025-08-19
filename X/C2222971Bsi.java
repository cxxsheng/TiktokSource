package X;

import com.tt.miniapp.component.nativeview.NativeViewRenderParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222971Bsi {
    public final String LIZ;
    public final Function1<NativeViewRenderParams, Unit> LIZIZ;
    public final Function2<String, String, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2222971Bsi(String componentId, Function1<? super NativeViewRenderParams, Unit> onNativeViewRender, Function2<? super String, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(onNativeViewRender, "onNativeViewRender");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = componentId;
        this.LIZIZ = onNativeViewRender;
        this.LIZJ = callback;
    }
}
