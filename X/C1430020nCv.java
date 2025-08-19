package X;

import android.content.Context;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.service.debug.DebugTatPosition;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430020nCv implements InterfaceC1430010nCu {
    public static final C1430020nCv LIZ = new C1430020nCv();

    @Override // X.InterfaceC1430010nCu
    public final void LJJIJIIJIL(Context context, AnnieCard annieCard) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(annieCard, "annieCard");
        ((InterfaceC1430010nCu) Annie.LJIIIZ(InterfaceC1430010nCu.class, "host")).LJJIJIIJIL(context, annieCard);
    }

    @Override // X.InterfaceC1430010nCu
    public final void LJLLLLLL(DebugTatPosition position, C1430040nCx providerService) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(providerService, "providerService");
        ((InterfaceC1430010nCu) Annie.LJIIIZ(InterfaceC1430010nCu.class, "host")).LJLLLLLL(position, providerService);
    }

    @Override // X.InterfaceC1430010nCu
    public final void registerMethod(String name, BaseStatefulMethod.Provider method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        ((InterfaceC1430010nCu) Annie.LJIIIZ(InterfaceC1430010nCu.class, "host")).registerMethod(name, method);
    }

    @Override // X.InterfaceC1430010nCu
    public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        ((InterfaceC1430010nCu) Annie.LJIIIZ(InterfaceC1430010nCu.class, "host")).registerMethod(name, method);
    }
}
