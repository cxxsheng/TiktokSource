package X;

import Y.ACallableS1S1103000_16;
import android.graphics.Bitmap;
import bolts.Task;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694400R5n extends LogicComponent<C0RKU> implements C0RKU, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C694400R5n b;
    public InterfaceC679930Qey c;
    public final InterfaceC687550QrG d;
    public final AIEmojiRouteParam e;
    public final InterfaceC694420R5p f;
    public final C692300Qyv<Integer> g;
    public final C692300Qyv h;

    @Override // X.C0RKU
    public final C692300Qyv C91() {
        return this.h;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        this.g.LJFF(0);
    }

    @Override // X.C0RKU
    public final void i3() {
        Integer value = this.g.getValue();
        if (value != null && value.intValue() == 1) {
            return;
        }
        this.g.LJFF(1);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(C2274291DtI.LJ(this), 1502, new CreativeStyleProgressBuilder());
        interfaceC679930QeyLIZ.show();
        this.c = interfaceC679930QeyLIZ;
        C523270KXi c523270KXi = new C523270KXi();
        c523270KXi.LIZIZ = Bitmap.CompressFormat.JPEG;
        final String strLIZIZ = c523270KXi.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
        this.d.l0().getMediaController().shotScreen(strLIZIZ, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, false, true, Bitmap.CompressFormat.JPEG, new InterfaceC1756310vhC() { // from class: X.0R5o
            @Override // X.InterfaceC1756310vhC
            public final void LIZ(int i) {
                Task.call(new ACallableS1S1103000_16(i, this.LIZ, strLIZIZ, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 1), Task.UI_THREAD_EXECUTOR);
            }
        });
        CreativeMonitorExperiment.LJII("xmoji_shoot", AFLambdaS371S0000000_16.get$arr$(498));
    }

    public C694400R5n(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.d = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.e = (AIEmojiRouteParam) diContainer.LJIILIIL(null, AIEmojiRouteParam.class);
        this.f = (InterfaceC694420R5p) diContainer.LJII(null, InterfaceC694420R5p.class);
        C692300Qyv<Integer> c692300Qyv = new C692300Qyv<>(0);
        this.g = c692300Qyv;
        this.h = c692300Qyv;
    }
}
