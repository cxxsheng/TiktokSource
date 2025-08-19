package X;

import com.ss.android.ugc.aweme.CKBeautyContextImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392030mDe extends AbstractC1392040mDf {
    public final C0RSN LJII;
    public final InterfaceC1392220mDx LJIIIIZZ;
    public final InterfaceC1392160mDr LJIIIZ;

    @Override // X.InterfaceC1392000mDb
    public final List<C1391680mD5> LJJIIJZLJL() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1392000mDb
    public final C1391680mD5 LJJIFFI() {
        Object next;
        Iterator<T> it = this.LIZLLL.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1391680mD5) next).LJ.LIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C1391680mD5) next;
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C1391640mD1> LJIIIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZLLL.LIZ.iterator();
        while (it.hasNext()) {
            for (C1391640mD1 c1391640mD1 : ((C1391680mD5) it.next()).LIZJ) {
                arrayList.add(c1391640mD1);
                if (c1391640mD1.LJIIJJI()) {
                    Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(it2.next());
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C1391640mD1> LJIJI(C1391680mD5 mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1392000mDb
    public final List<C700880RUl> LIZLLL(C698360RKt beautyData) {
        Intrinsics.checkNotNullParameter(beautyData, "beautyData");
        ArrayList arrayList = new ArrayList();
        List<C1391680mD5> list = beautyData.LIZ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (LJJIIZI((C1391680mD5) obj, true)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.addAll(LJJI((C1391680mD5) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1392030mDe(C0RSN beautyConfig, InterfaceC1392220mDx beautyKeva, InterfaceC1392160mDr interfaceC1392160mDr, CKBeautyContextImpl beautyContext) {
        super(beautyConfig, beautyKeva, interfaceC1392160mDr, beautyContext);
        Intrinsics.checkNotNullParameter(beautyConfig, "beautyConfig");
        Intrinsics.checkNotNullParameter(beautyKeva, "beautyKeva");
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        this.LJII = beautyConfig;
        this.LJIIIIZZ = beautyKeva;
        this.LJIIIZ = interfaceC1392160mDr;
    }
}
