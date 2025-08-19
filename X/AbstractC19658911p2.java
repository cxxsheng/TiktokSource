package X;

import X.InterfaceC673990QPa;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11p2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19658911p2<P extends InterfaceC673990QPa> extends GameDetailComponent<P> {
    public C19660911pM LJIIJ;

    public final C19660911pM LJI() {
        C19660911pM c19660911pM = this.LJIIJ;
        if (c19660911pM != null) {
            return c19660911pM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("componentFactory");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19658911p2(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
