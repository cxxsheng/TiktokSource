package X;

import X.InterfaceC673990QPa;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11p5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19659211p5<P extends InterfaceC673990QPa> extends GameDetailComponent<P> {
    public final C19660911pM LJIIJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19659211p5(C19660911pM componentFactory, String componentClass) {
        super(componentClass);
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        Intrinsics.checkNotNullParameter(componentClass, "componentClass");
        this.LJIIJ = componentFactory;
    }
}
