package X;

import com.bytedance.android.live.broadcast.commerce.LiveCommerceEffectService;
import com.bytedance.android.live.core.log.ALogger;

/* renamed from: X.0nLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435440nLf implements C07VH, InterfaceC638660Oub {
    public final /* synthetic */ LiveCommerceEffectService a = new LiveCommerceEffectService();

    @Override // X.InterfaceC638660Oub
    public final void LIZ(long j, boolean z) {
        this.a.LIZ(j, z);
    }

    @Override // X.InterfaceC638660Oub
    public final boolean LIZIZ() {
        return this.a.LIZIZ();
    }

    @Override // X.InterfaceC638660Oub
    public final boolean LIZJ() {
        return this.a.LIZJ();
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC638660Oub
    public final void release() {
        this.a.release();
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i("BroadcastGlobalScope", "GlobalCommerceEffectService onStart");
    }
}
