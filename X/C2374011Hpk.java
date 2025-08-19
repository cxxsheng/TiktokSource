package X;

import com.android.dx.dex.file.ItemType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: X.1Hpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374011Hpk extends AbstractC2374021Hpl {
    public final TreeMap<C2374511HqY, C2374031Hpm> LJFF;

    @Override // X.AbstractC2373941Hpd
    public final Collection<? extends AbstractC2374541Hqb> LIZJ() {
        return this.LJFF.values();
    }

    @Override // X.AbstractC2374021Hpl
    public final void LJIIJ() {
        Iterator<C2374031Hpm> it = this.LJFF.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next().LJII(i);
            i++;
        }
    }

    public C2374011Hpk(C2373841HpT c2373841HpT) {
        super("method_handles", c2373841HpT, 8);
        this.LJFF = new TreeMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI(final C2374511HqY c2374511HqY) {
        if (c2374511HqY != null) {
            LJI();
            if (this.LJFF.get(c2374511HqY) == null) {
                this.LJFF.put(c2374511HqY, new AbstractC2374371HqK(c2374511HqY) { // from class: X.1Hpm
                    public final C2374511HqY b;

                    @Override // X.AbstractC2374541Hqb
                    public final int LIZLLL() {
                        return 8;
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final ItemType LIZJ() {
                        return ItemType.TYPE_METHOD_HANDLE_ITEM;
                    }

                    {
                        this.b = c2374511HqY;
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final void LIZIZ(C2373841HpT c2373841HpT) {
                        c2373841HpT.LJIILIIL.LJIIJJI(this.b);
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final void LJ(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
                        this.b.getClass();
                        this.b.getClass();
                        c2373841HpT.LJIIIIZZ.LJIIJJI(null);
                        this.b.getClass();
                        if (!c2373391Hok.LIZLLL()) {
                            c2373391Hok.LJIIJJI(0);
                            c2373391Hok.LJIIJJI(0);
                            this.b.getClass();
                            this.b.getClass();
                            c2373391Hok.LJIIJJI(c2373841HpT.LJIIIIZZ.LJIIJJI(null));
                            c2373391Hok.LJIIJJI(0);
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LJI());
                        sb.append(' ');
                        this.b.toString();
                        throw null;
                    }
                });
                return;
            }
            return;
        }
        throw new NullPointerException("methodHandle == null");
    }
}
