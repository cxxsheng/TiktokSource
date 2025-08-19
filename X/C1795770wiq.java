package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;

/* renamed from: X.0wiq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795770wiq extends BdpAppEvent.LazyParamsBuilder {
    public final /* synthetic */ String LIZ;

    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
    public final void lazyParams() {
        kv("button_type", this.LIZ);
    }

    public C1795770wiq(String str) {
        this.LIZ = str;
    }
}
