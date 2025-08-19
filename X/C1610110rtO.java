package X;

import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeDimension;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rtO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610110rtO implements InterfaceC1620800sAd {
    public final DegradeScene LIZ;
    public final InterfaceC1611180rv7 LIZIZ;
    public final InterfaceC1610260rtd LIZJ;

    @Override // X.InterfaceC1620800sAd
    public final boolean LIZ() {
        this.LIZJ.LIZ(new C1609910rt4(this.LIZ, DegradeSceneLevel.AudienceExpLevel.Normal, DegradeDimension.GLOBAL), MapsKt__MapsKt.mapOf(TuplesKt.to("expBizSceneType", this.LIZIZ.getType().name()), TuplesKt.to("expBizSceneLevel", this.LIZIZ.getLevel().name())));
        return false;
    }

    @Override // X.InterfaceC1620800sAd
    public final boolean LIZIZ() {
        this.LIZJ.LIZ(new C1609910rt4(this.LIZ, DegradeSceneLevel.AudienceExpLevel.Enhance, DegradeDimension.GLOBAL), MapsKt__MapsKt.mapOf(TuplesKt.to("expBizSceneType", this.LIZIZ.getType().name()), TuplesKt.to("expBizSceneLevel", this.LIZIZ.getLevel().name())));
        return false;
    }

    @Override // X.InterfaceC1620800sAd
    public final boolean LIZJ() {
        this.LIZJ.LIZ(new C1609910rt4(this.LIZ, DegradeSceneLevel.AudienceExpLevel.Degrade, DegradeDimension.GLOBAL), MapsKt__MapsKt.mapOf(TuplesKt.to("expBizSceneType", this.LIZIZ.getType().name()), TuplesKt.to("expBizSceneLevel", this.LIZIZ.getLevel().name())));
        return false;
    }

    public C1610110rtO(DegradeScene degradeScene, C1611030rus expScene, InterfaceC1610260rtd degradeRequester) {
        Intrinsics.checkNotNullParameter(degradeScene, "degradeScene");
        Intrinsics.checkNotNullParameter(expScene, "expScene");
        Intrinsics.checkNotNullParameter(degradeRequester, "degradeRequester");
        this.LIZ = degradeScene;
        this.LIZIZ = expScene;
        this.LIZJ = degradeRequester;
    }
}
