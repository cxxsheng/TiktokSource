package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonAvatarRender;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749800vWh extends C1749830vWk {
    public final Function2<Context, IMMember, Unit> LJ;
    public final C1749140vVd LJFF;
    public final C1749820vWj LJI;

    @Override // X.C1749830vWk, X.C0MRD
    public final InterfaceC1838620xpx LIZ() {
        return null;
    }

    @Override // X.C1749830vWk, X.C0MRD
    public final InterfaceC1838610xpw LIZIZ() {
        return this.LJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0vVd] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0vWj] */
    public C1749800vWh(String conversationId, Function2<? super Context, ? super IMMember, Unit> onCellClick) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(onCellClick, "onCellClick");
        this.LJ = onCellClick;
        this.LJFF = new InterfaceC1749950vWw() { // from class: X.0vVd
            @Override // X.InterfaceC1749950vWw
            public final C1749150vVe LIZIZ(C1842120xvb model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return new C1749150vVe(true);
            }

            @Override // X.InterfaceC1749950vWw
            public final void LIZ(View view, C1842120xvb model) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(model, "model");
                C1748700vUv c1748700vUv = C1748700vUv.LIZ;
                Object obj = model.LIZJ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
                C1748700vUv.LJ(c1748700vUv, ((IMContact) obj).getUidS());
            }
        };
        this.LJI = new GroupMemberCommonAvatarRender() { // from class: X.0vWj
            @Override // X.C1843510xxq, X.InterfaceC1838610xpw
            public final InterfaceC1749950vWw LIZLLL() {
                return this.LJ.LJFF;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0MR9
    public final void LJIIJ(View view, C1842120xvb model) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        Function2<Context, IMMember, Unit> function2 = this.LJ;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Object obj = model.LIZJ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
        function2.invoke(context, obj);
    }
}
