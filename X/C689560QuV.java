package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C689560QuV extends LogicComponent<InterfaceC689580QuX> implements InterfaceC689580QuX, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C689560QuV c;
    public final ShortVideoContext d;
    public final AIEmojiRouteParam e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        C1DDF c1ddf = new C1DDF(this.b, this.d, this.a, this.e);
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        Intrinsics.checkNotNull(c1ddf);
        abstractC2274651Dts.add(R.id.vo4, c1ddf, "AiEmojiComponent");
    }

    public C689560QuV(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = this;
        this.d = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.e = (AIEmojiRouteParam) diContainer.LJIILIIL(null, AIEmojiRouteParam.class);
    }
}
