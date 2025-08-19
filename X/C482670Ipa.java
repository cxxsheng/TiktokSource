package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;

/* renamed from: X.0Ipa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482670Ipa extends BdpAppEvent.LazyParamsBuilder {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;

    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
    public final void lazyParams() {
        kv("_param_for_special", "micro_app");
        kv("from_mp_id", this.LIZ);
        kv("publish_from", this.LIZIZ);
    }

    public C482670Ipa(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
