package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;

/* renamed from: X.0sdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638570sdI extends NormalGiftMessage {
    public int P;
    public IImageModel Q;
    public String R;
    public IImageModel S;
    public String T;
    public String U;
    public long V;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public IImageModel f3524X;

    /* renamed from: Y, reason: collision with root package name */
    public Long f3525Y;

    public final boolean LJJI() {
        if ((this.P & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage
    public final long getTotalMoney() {
        Long l = this.f3525Y;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final String LJJ() {
        if (LJJI()) {
            return "6";
        }
        if ((this.P & 2) == 2) {
            if (this.S != null) {
                return "8";
            }
            return "7";
        }
        return "0";
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((NormalGiftMessage) obj);
    }

    public C1638570sdI(long j) {
        super(0L, j);
        this.R = "";
        this.T = "";
        this.U = "";
        this.V = 2000L;
        this.W = 1;
        this.f3525Y = 0L;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage
    /* renamed from: LJIIIIZZ */
    public final int compareTo(NormalGiftMessage normalGiftMessage) {
        if (normalGiftMessage == null) {
            return 0;
        }
        if (getTotalMoney() != normalGiftMessage.getTotalMoney()) {
            return super.compareTo(normalGiftMessage);
        }
        if (!(normalGiftMessage instanceof C1638570sdI)) {
            return 1;
        }
        if (LJJI() && !((C1638570sdI) normalGiftMessage).LJJI()) {
            return 1;
        }
        if (LJJI() || !((C1638570sdI) normalGiftMessage).LJJI()) {
            return 0;
        }
        return -1;
    }
}
