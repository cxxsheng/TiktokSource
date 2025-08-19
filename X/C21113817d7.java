package X;

import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.17d7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21113817d7 extends AbstractC1642460sjZ<InterfaceC21114017d9> implements InterfaceC21114017d9 {
    public int LIZIZ;
    public int LIZJ;
    public final MVIState<?> LIZLLL;

    public final void LJIIJ() {
        if (this.LIZ.isEmpty() || this.LIZLLL.modifiedProperties.isEmpty()) {
            return;
        }
        C21114817dH c21114817dHLIZ = C21114317dC.LIZ(this.LIZLLL, false);
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114017d9) it.next()).LIZIZ(this.LIZJ, c21114817dHLIZ);
        }
    }

    @Override // X.InterfaceC21114017d9
    public final void LIZ(C21114817dH c21114817dH) {
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114017d9) it.next()).LIZ(c21114817dH);
        }
    }

    @Override // X.InterfaceC21114017d9
    public final void LJFF(BaseMVIViewModel<?, ?> baseMVIViewModel) {
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114017d9) it.next()).LJFF(baseMVIViewModel);
        }
    }

    @Override // X.InterfaceC21114017d9
    public final void LJI(InterfaceC21117017dd<?, ?> interfaceC21117017dd) {
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114017d9) it.next()).LJI(interfaceC21117017dd);
        }
    }

    @Override // X.InterfaceC21114017d9
    public final void LJIIIIZZ(C21114817dH c21114817dH) {
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114017d9) it.next()).LJIIIIZZ(c21114817dH);
        }
    }

    public final void LJIIJJI(Map<Object, ? extends C21109417cP<?>> map) {
        if (this.LIZ.isEmpty() || this.LIZLLL.modifiedProperties.isEmpty()) {
            return;
        }
        C21114817dH c21114817dHLIZ = C21114317dC.LIZ(this.LIZLLL, false);
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114017d9) it.next()).LJ(c21114817dHLIZ, map);
        }
    }

    public C21113817d7(MVIState<?> mVIState, Collection<? extends InterfaceC21114017d9> collection) {
        super(collection);
        this.LIZLLL = mVIState;
    }

    @Override // X.InterfaceC21114017d9
    public final void LIZIZ(int i, C21114817dH c21114817dH) {
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114017d9) it.next()).LIZIZ(i, c21114817dH);
        }
    }

    @Override // X.InterfaceC21114017d9
    public final void LJ(C21114817dH c21114817dH, Map<Object, ? extends C21109417cP<?>> map) {
        Iterator it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC21114017d9) it.next()).LJ(c21114817dH, map);
        }
    }
}
