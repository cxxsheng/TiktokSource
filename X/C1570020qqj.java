package X;

import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.coroutines.jvm.internal.Boxing;

/* renamed from: X.0qqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570020qqj implements InterfaceC1570100qqr {
    public final Aweme LIZ;
    public final double LIZIZ;
    public final boolean LIZJ;

    @Override // X.InterfaceC1570100qqr
    public final int LIZIZ() {
        return 102;
    }

    @Override // X.InterfaceC1570100qqr
    public final Object LIZ() {
        Aweme aweme = this.LIZ;
        boolean z = true;
        if (aweme == null) {
            return Boxing.boxBoolean(true);
        }
        if (CommonAdDataBaseUtils.LJIJJLI(aweme) < 0.0d) {
            return Boxing.boxBoolean(!this.LIZJ);
        }
        if (CommonAdDataBaseUtils.LJIJJLI(this.LIZ) <= this.LIZIZ) {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    public C1570020qqj(Aweme aweme, double d, boolean z) {
        this.LIZ = aweme;
        this.LIZIZ = d;
        this.LIZJ = z;
    }
}
