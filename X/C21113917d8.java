package X;

import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.17d8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21113917d8 extends AbstractC1642460sjZ<InterfaceC21114117dA> implements InterfaceC21114117dA {
    public static final /* synthetic */ int LIZJ = 0;
    public final BaseMVIViewModel<?, ?> LIZIZ;

    @Override // X.InterfaceC21114117dA
    public final void LIZLLL(InterfaceC1459600nyd interfaceC1459600nyd) {
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114117dA) it.next()).LIZLLL(interfaceC1459600nyd);
        }
    }

    @Override // X.InterfaceC21114117dA
    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public final C21113817d7 LJIIIZ(C21115817dR c21115817dR) {
        MVIState mVIStateLJIIJ = this.LIZIZ.LJIIJ();
        Set<T> set = this.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC21114017d9 interfaceC21114017d9LJIIIZ = ((InterfaceC21114117dA) it.next()).LJIIIZ(c21115817dR);
            if (interfaceC21114017d9LJIIIZ != null) {
                arrayList.add(interfaceC21114017d9LJIIIZ);
            }
        }
        return new C21113817d7(mVIStateLJIIJ, arrayList);
    }

    public C21113917d8(BaseMVIViewModel<?, ?> baseMVIViewModel, Collection<? extends InterfaceC21114117dA> collection) {
        super(collection);
        this.LIZIZ = baseMVIViewModel;
    }

    @Override // X.InterfaceC21114117dA
    public final void LIZJ(InterfaceC1479650oUy interfaceC1479650oUy, MVIState<?> mVIState) {
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114117dA) it.next()).LIZJ(interfaceC1479650oUy, mVIState);
        }
    }

    @Override // X.InterfaceC21114117dA
    public final void LJII(C21114817dH c21114817dH, BaseMVIViewModel<?, ?> baseMVIViewModel) {
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114117dA) it.next()).LJII(c21114817dH, baseMVIViewModel);
        }
    }
}
