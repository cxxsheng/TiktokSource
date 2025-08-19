package X;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0F3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388060F3h implements C0F2Y, InterfaceC387420F0v {
    public final C388080F3j a;
    public final InterfaceC388100F3l b;
    public final C0F2J c;
    public final HashMap<Integer, List<C0FCX>> d = new HashMap<>();

    @Override // X.InterfaceC371120Ea3
    public final int LJJIJIIJIL(float f) {
        return this.b.LJJIJIIJIL(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJIJIL(long j) {
        return this.b.LJJIJIL(j);
    }

    @Override // X.InterfaceC387420F0v
    public final InterfaceC387300F0j LJJIL(int i, int i2, Map<C0EZT, Integer> map, Function1<? super C0F45, Unit> function1) {
        return this.b.LJJIL(i, i2, map, function1);
    }

    @Override // X.C0F11
    public final boolean LJJJJJ() {
        return this.b.LJJJJJ();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return this.b.LJJLIIIJJIZ(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.b.getDensity();
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.b.getFontScale();
    }

    @Override // X.C0F11
    public final LayoutDirection getLayoutDirection() {
        return this.b.getLayoutDirection();
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJII(long j) {
        return this.b.LJJII(j);
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return this.b.LJJIIZI(f);
    }

    @Override // X.InterfaceC371130Ea4
    public final float LJJJIL(long j) {
        return this.b.LJJJIL(j);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return this.b.LJLJL(i);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return this.b.LJLJLJ(f);
    }

    public C388060F3h(C388080F3j c388080F3j, InterfaceC388100F3l interfaceC388100F3l) {
        this.a = c388080F3j;
        this.b = interfaceC388100F3l;
        this.c = c388080F3j.LIZIZ.invoke();
    }

    @Override // X.C0F2Y
    public final List<C0FCX> LJIIL(int i, long j) {
        List<C0FCX> list = this.d.get(Integer.valueOf(i));
        List<C0FCX> list2 = list;
        if (list == null) {
            Object key = this.c.getKey(i);
            List<C0F3U> listLJJZ = this.b.LJJZ(key, this.a.LIZ(i, key, this.c.LIZJ(i)));
            int size = listLJJZ.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(listLJJZ.get(i2).LJJI(j));
            }
            this.d.put(Integer.valueOf(i), arrayList);
            list2 = arrayList;
        }
        return list2;
    }
}
