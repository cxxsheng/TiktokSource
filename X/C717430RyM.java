package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.ktv.sticker.KtvStickerDefaultConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717430RyM extends LogicComponent<InterfaceC678660Qcv> implements InterfaceC678660Qcv, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final InterfaceC717450RyO b;
    public final C717430RyM c;
    public final C717440RyN d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC678660Qcv
    public final void nY() {
        C717440RyN c717440RyN = this.d;
        c717440RyN.getClass();
        c717440RyN.LIZ.LIZ();
    }

    @Override // X.InterfaceC678660Qcv
    public final void j9(int i) {
        this.b.j9(i);
    }

    public C717430RyM(EditRootScene parentScene, ObjectContainer diContainer, KtvStickerDefaultConfig config) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = diContainer;
        this.b = config;
        this.c = this;
        this.d = new C717440RyN(config);
    }
}
