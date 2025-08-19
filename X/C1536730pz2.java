package X;

import com.bytedance.ies.web.jsbridge2.JsBridge2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536730pz2 implements InterfaceC1536790pz8, Disposable {
    public final /* synthetic */ InterfaceC1536800pz9 a;
    public final /* synthetic */ InterfaceC1536800pz9 b;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    @Override // X.InterfaceC1536790pz8
    public final List<InterfaceC1527470pk6> LLJJIII() {
        return this.b.LLJJIII();
    }

    public C1536730pz2(InterfaceC1536800pz9 interfaceC1536800pz9) {
        this.b = interfaceC1536800pz9;
        this.a = interfaceC1536800pz9;
    }

    @Override // X.InterfaceC1483720obX
    public final void Wf(JsBridge2 jsBridge2) {
        Intrinsics.checkNotNullParameter(jsBridge2, "jsBridge2");
        this.b.Wf(jsBridge2);
    }
}
