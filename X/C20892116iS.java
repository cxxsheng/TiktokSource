package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.16iS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20892116iS extends C1627510sLS implements InterfaceC20882216gr {
    public final /* synthetic */ PkDoubleAudienceDataContext b;

    @Override // X.InterfaceC20882216gr
    public final int duration() {
        return this.b.duration();
    }

    @Override // X.InterfaceC20882216gr
    public final void lC() throws JSONException {
        this.b.lC();
    }

    @Override // X.InterfaceC20882216gr
    public final String lX0() {
        return this.b.lX0();
    }

    @Override // X.InterfaceC20882216gr
    public final void theme() {
        this.b.getClass();
    }

    @Override // X.InterfaceC20882216gr
    public final void va1(long j) {
        this.b.va1(j);
    }

    @Override // X.InterfaceC20882216gr
    public final String G81() {
        return this.b.f6078t;
    }

    @Override // X.InterfaceC20882216gr
    public final IPkAudienceLoadService.LoadType getLoadType() {
        return this.b.l;
    }

    @Override // X.InterfaceC20882216gr
    public final int h5() {
        return this.b.i.f6083m;
    }

    @Override // X.InterfaceC20882216gr
    public final long q2() {
        return this.b.b;
    }

    public C20892116iS(PkDoubleAudienceDataContext audienceDoubleDataContext) {
        Intrinsics.checkNotNullParameter(audienceDoubleDataContext, "audienceDoubleDataContext");
        this.b = audienceDoubleDataContext;
    }
}
