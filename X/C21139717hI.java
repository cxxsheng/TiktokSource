package X;

import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.17hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21139717hI extends AbstractC21246917ya {
    public static final C09U9 LJ = new AbstractC21247017yb(0) { // from class: X.09U9
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C21139717hI.LJFF;
        }
    };
    public static final C21139717hI LJFF = new C21139717hI();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21140117hM.class, InterfaceC21139417hF.class, InterfaceC21140217hN.class, InterfaceC21139517hG.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"__serializable_object__.com.bytedance.platform.aio.router.param.model.AioInitialModel", "__serializable_object__.com.bytedance.platform.aio.router.param.model.AioInitialRpcInfo", "__serializable_object__.com.bytedance.platform.aio.router.param.model.AioPropertyInfo", "__serializable_object__.com.bytedance.platform.aio.router.param.model.AioRpcParam"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        InterfaceC21140117hM.LLLZIIL.getClass();
        InterfaceC21139417hF.LLLZIL.getClass();
        InterfaceC21140217hN.LLLZL.getClass();
        InterfaceC21139517hG.LLLZLL.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(InterfaceC21140117hM.class, C21139817hJ.LIZLLL), TuplesKt.to(InterfaceC21139417hF.class, C21139617hH.LIZLLL), TuplesKt.to(InterfaceC21140217hN.class, C21140017hL.LIZLLL), TuplesKt.to(InterfaceC21139517hG.class, C21139917hK.LJFF));
    }
}
