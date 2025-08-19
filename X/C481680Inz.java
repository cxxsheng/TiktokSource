package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;

/* renamed from: X.0Inz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481680Inz extends BdpAppEvent.LazyParamsBuilder {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;

    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
    public final void lazyParams() {
        kv("_param_for_special", "micro_app");
        kv("mp_id", this.LIZ);
        kv("push_type", this.LIZIZ);
        kv("bind_source", this.LIZJ);
    }

    public C481680Inz(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
