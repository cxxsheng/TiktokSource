package X;

import com.bytedance.android.livedress.impl.jsb.GetDressInfoResultModel;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.17ar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21099817ar extends AbstractC21246917ya {
    public static final C2417409Sn LJ;
    public static final C21099817ar LJFF = new C21099817ar();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21099617ap.class, InterfaceC21099417an.class, InterfaceC21100517ay.class, InterfaceC21100617az.class, GetDressInfoResultModel.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"__serializable_object__.com.bytedance.android.livedress.impl.ProfileImageMeta", "__serializable_object__.com.bytedance.android.livedress.impl.ProfileAssetMeta", "__serializable_object__.com.bytedance.android.livedress.impl.jsb.GetDressInfoParamModel", "__serializable_object__.com.bytedance.android.livedress.impl.jsb.GetDressInfoData", "__serializable_object__.com.bytedance.android.livedress.impl.jsb.GetDressInfoResultModel"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Sn] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Sn
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C21099817ar.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        InterfaceC21099617ap.LLIZ.getClass();
        InterfaceC21099417an.LLILZLL.getClass();
        InterfaceC21100517ay.LLJ.getClass();
        InterfaceC21100617az.LLIZLLLIL.getClass();
        GetDressInfoResultModel.LLJI.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(InterfaceC21099617ap.class, C21099717aq.LIZLLL), TuplesKt.to(InterfaceC21099417an.class, C21099517ao.LJ), TuplesKt.to(InterfaceC21100517ay.class, C21100317aw.LJI), TuplesKt.to(InterfaceC21100617az.class, C21100017at.LIZLLL), TuplesKt.to(GetDressInfoResultModel.class, C21099917as.LJ));
    }
}
