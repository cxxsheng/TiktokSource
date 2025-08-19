package X;

import com.ss.android.ugc.aweme.im.abtest.ImFireGoAnimSourceDownloadExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.ResourceTriggerType;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726250uui implements InterfaceC1725130usu {
    public final String LIZ;

    @Override // X.InterfaceC1725130usu
    public final int LIZJ() {
        return ResourceTriggerType.FIRE_GO.getValue();
    }

    public C1726250uui(String sourceName) {
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        this.LIZ = sourceName;
    }

    @Override // X.InterfaceC1725130usu
    public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
        Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
        String str = this.LIZ;
        C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
        return new C1726260uuj(str, CommonResourceManager.LIZ(str, CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue()));
    }

    @Override // X.InterfaceC1725130usu
    public final void LJ(InterfaceC1725340utF<?> interfaceC1725340utF, InterfaceC1725230ut4 interfaceC1725230ut4) {
        C1725190ut0.LIZIZ(interfaceC1725340utF, interfaceC1725230ut4);
    }

    @Override // X.InterfaceC1725130usu
    public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((Number) ImFireGoAnimSourceDownloadExp.LIZ.getValue()).intValue() <= 0 || !(interfaceC1725230ut4 instanceof C1726260uuj)) {
            return false;
        }
        C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
        CommonResourceManager.LIZIZ(((C1726260uuj) interfaceC1725230ut4).LIZ, CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue(), callback);
        return true;
    }

    @Override // X.InterfaceC1725130usu
    public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
        Intrinsics.checkNotNullParameter(player, "player");
    }
}
