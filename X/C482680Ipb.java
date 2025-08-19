package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;

/* renamed from: X.0Ipb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482680Ipb extends BdpAppEvent.LazyParamsBuilder {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;

    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
    public final void lazyParams() {
        kv("_param_for_special", "micro_app");
        kv("from_mp_id", this.LIZ);
        kv("publish_mp_id", this.LIZIZ);
        kv("publish_from", this.LIZJ);
        kv("result_type", this.LIZLLL);
    }

    public C482680Ipb(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
