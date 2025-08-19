package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;

/* renamed from: X.0IWK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IWK extends BdpAppEvent.LazyParamsBuilder {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ long LIZJ;

    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
    public final void lazyParams() {
        kv("is_latest_version", Integer.valueOf(this.LIZ ? 1 : 0));
        kv("current_version", this.LIZIZ);
        kv("current_version_code", Long.valueOf(this.LIZJ));
    }

    public C0IWK(boolean z, String str, long j) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
