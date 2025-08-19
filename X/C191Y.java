package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;

/* renamed from: X.191Y, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C191Y extends QViewModel {
    public static final /* synthetic */ int h = 0;
    public int c;
    public boolean d;
    public boolean f;
    public boolean g;
    public final C1673830tYA<C192P> a = new C1673830tYA<>("quickSlidePredictForAd", null);
    public final C1673830tYA<Double> b = new C1673830tYA<>("ctrModelResultForAd", Double.valueOf(-1.0d));
    public C191X e = C191X.LJIILIIL;

    static {
        new C1569790qqM();
    }

    public final boolean Yk1() {
        if (this.d) {
            if (this.c >= 0) {
                return false;
            }
            return true;
        }
        if (this.c <= 0) {
            return false;
        }
        return true;
    }
}
