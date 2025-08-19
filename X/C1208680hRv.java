package X;

import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1208680hRv<S, T> implements InterfaceC1208700hRx<S, T> {
    public final InterfaceC1208760hS3<S, T> LIZ;
    public final List<QPresenter> LIZIZ;

    public List<QPresenter> LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1208760hS3
    public final Object LIZ(Object obj) {
        return this.LIZ.LIZ(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1208680hRv(InterfaceC1208760hS3<S, ? extends T> transformer, List<? extends QPresenter> list) {
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.LIZ = transformer;
        this.LIZIZ = list;
    }
}
