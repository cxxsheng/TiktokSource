package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tF3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1661980tF3 implements InterfaceC1661760tEh {
    public final C1661510tEI a;
    public String b;
    public long c;
    public long d;

    @Override // X.InterfaceC1661760tEh
    public long LLIILZL() {
        return 0L;
    }

    public AbstractC1661980tF3(C1661510tEI mSlidesItemViewModel) {
        Intrinsics.checkNotNullParameter(mSlidesItemViewModel, "mSlidesItemViewModel");
        this.a = mSlidesItemViewModel;
        this.b = "";
        this.c = 600L;
        this.d = 1800L;
    }

    @Override // X.InterfaceC1661760tEh
    public void bind(Aweme aweme) {
        if (aweme != null) {
            String aid = aweme.getAid();
            if (aid != null) {
                this.b = aid;
            }
            if (!aweme.isAd()) {
                this.c = C1664990tJu.LIZIZ();
                this.d = C1664990tJu.LIZ();
                return;
            }
        }
        this.c = 600L;
        this.d = 1800L;
    }
}
