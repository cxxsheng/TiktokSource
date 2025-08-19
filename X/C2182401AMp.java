package X;

import Y.AConsumerS285S0200000_37;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import io.reactivex.functions.Predicate;
import kotlin.Pair;

/* renamed from: X.1AMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182401AMp implements InterfaceC2182391AMo {
    public final VideoCoverDataSource a;
    public boolean b;

    @Override // X.InterfaceC2182391AMo
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC2182391AMo
    public final void LIZIZ(String str) {
    }

    @Override // X.InterfaceC2182391AMo
    public final void LJJIFFI() {
    }

    public C2182401AMp(VideoCoverDataSource videoCoverDataSource) {
        this.a = videoCoverDataSource;
    }

    @Override // X.InterfaceC2182391AMo
    public final void LIZJ(final int i, String str, int i2, InterfaceC1885990z4M interfaceC1885990z4M) {
        this.a.LIZ().filter(new Predicate() { // from class: X.0wAB
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return ((Integer) ((Pair) obj).getFirst()).equals(Integer.valueOf(i));
            }
        }).subscribe(new AConsumerS285S0200000_37(this, interfaceC1885990z4M, 7));
    }
}
