package X;

import com.bytedance.android.live.base.model.feed.FeedExtra;

/* renamed from: X.1AIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181261AIf<CacheKey, V> extends AbstractC2181241AId<Long, V, CacheKey> {
    public final InterfaceC19895912mA<V> LJIIZILJ;

    public C2181261AIf(C2181251AIe<CacheKey, V> c2181251AIe) {
        super(c2181251AIe);
        this.LJIIZILJ = c2181251AIe.LJIIZILJ;
    }

    @Override // X.AbstractC2181241AId
    public final Long LJIJJ(FeedExtra feedExtra) {
        if (feedExtra != null && feedExtra.hasMore) {
            return Long.valueOf(feedExtra.g);
        }
        return null;
    }
}
