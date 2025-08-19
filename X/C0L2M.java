package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L2M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L2M extends LogicComponent<C0L2N> implements C0L2N, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final ShortVideoContext c;
    public final C0L2M d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id.voj, new C0L2I(this.b, this.c), "life_comment_camera_tips");
    }

    public C0L2M(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.c = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.d = this;
    }
}
