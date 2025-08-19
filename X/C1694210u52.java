package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;

/* renamed from: X.0u52, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694210u52 extends AbstractC1694160u4x {
    public final Aweme LIZIZ;

    @Override // X.AbstractC1694160u4x, X.InterfaceC1694180u4z
    public final String description() {
        return "play_ahead";
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZIZ() {
        return LIZLLL(this.LIZIZ);
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZ() {
        ItemPreAccessChargeInfo itemPreAccessChargeInfo;
        Aweme aweme = this.LIZIZ;
        if (aweme != null && (itemPreAccessChargeInfo = aweme.preAccessChargeInfo) != null && itemPreAccessChargeInfo.hasPaid) {
            return "success";
        }
        return "lock";
    }

    public C1694210u52(Aweme aweme, InterfaceC1694180u4z interfaceC1694180u4z) {
        super(interfaceC1694180u4z);
        this.LIZIZ = aweme;
    }
}
