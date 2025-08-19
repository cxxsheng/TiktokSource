package X;

import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0snk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1645050snk implements InterfaceC1644740snF {
    @Override // X.InterfaceC1644740snF
    public AbstractC1644790snK LIZ(InterfaceC1645360soF info, AbstractC1644790snK response, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
        return response;
    }

    @Override // X.InterfaceC1644740snF
    public void LIZJ(InterfaceC1645360soF info, ISendGiftResult iSendGiftResult, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
    }

    @Override // X.InterfaceC1644740snF
    public AbstractC1644790snK LIZIZ(InterfaceC1645360soF info, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
        return C1644920snX.LIZIZ;
    }
}
