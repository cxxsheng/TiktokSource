package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743980vNJ implements InterfaceC1743900vNB {
    public static final C1743980vNJ LIZ = new C1743980vNJ();
    public static final C1858640yMF LIZIZ;

    @Override // X.InterfaceC1743900vNB
    public final void LIZ() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJFF() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void getAccess() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void getBizName() {
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJ() {
    }

    @Override // X.InterfaceC1743900vNB
    public final C1858640yMF LJIIZILJ() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1743900vNB
    public final String getToken() {
        return TTTokenManager.LJFF();
    }

    static {
        C1740710vI2.LIZLLL();
        PlatformAbility.LIZIZ.getApplication().getBusinessVersionName();
        LIZIZ = C1858640yMF.LIZ;
    }

    @Override // X.InterfaceC1743900vNB
    public final void LIZLLL(LongClickFuncBtn funcBtn) {
        Intrinsics.checkNotNullParameter(funcBtn, "funcBtn");
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJII(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJIIJ(Object absSessionHint) {
        Intrinsics.checkNotNullParameter(absSessionHint, "absSessionHint");
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJIIJJI(List<Message> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJIILLIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1743900vNB
    public final Map<String, String> LJIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC1743900vNB
    public final void LJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LJIIJJI(CollectionsKt__CollectionsKt.mutableListOf(message));
    }
}
