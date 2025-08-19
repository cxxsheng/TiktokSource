package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.NewCoverEditRootScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765690Tu0 extends LogicComponent<InterfaceC765680Ttz> implements InterfaceC765680Ttz, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final Lazy c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id._0u7_res_0x7f0aaeca, (Scene) this.c.getValue(), "navi_scene");
    }

    @Override // X.InterfaceC765680Ttz
    public final void vw(long j) {
        ((NaviScene) this.c.getValue()).vw(j);
    }

    public C765690Tu0(NewCoverEditRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 53));
    }
}
