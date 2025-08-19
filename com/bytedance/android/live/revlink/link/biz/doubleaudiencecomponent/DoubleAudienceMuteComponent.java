package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C17AR;
import X.C20888316hq;
import X.C20900316jm;
import X.C21042017Fv;
import X.InterfaceC20883516h4;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.livesdk.model.RevSeiRegion;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoubleAudienceMuteComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final String b;
    public boolean c;
    public final CompositeDisposable d;
    public final C20888316hq e;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.d.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.y().YK0(), new DoubleAudienceMuteComponent$attach$1(this)), this.d);
    }

    public final String LIZ() {
        C21042017Fv c21042017FvLIZ;
        List<RevSeiRegion> listLIZLLL;
        RevSeiRegion revSeiRegion;
        RevSeiFrame value = this.a.KJ0().getValue();
        if (value != null && (c21042017FvLIZ = value.LIZ()) != null && (listLIZLLL = c21042017FvLIZ.LIZLLL()) != null && (revSeiRegion = (RevSeiRegion) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL)) != null) {
            String uidStr = revSeiRegion.getUidStr();
            if (uidStr == null) {
                return "";
            }
            return uidStr;
        }
        return C20900316jm.LJJLIIIIJ(this).LIZJ();
    }

    public DoubleAudienceMuteComponent(InterfaceC20900516jo context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = "DoubleAudienceMuteComponent";
        this.d = new CompositeDisposable();
        this.e = new C20888316hq();
    }
}
