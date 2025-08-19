package X;

import com.bytedance.creativex.recorder.sticker.panel.RecordStickerPanelScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.sticker.view.internal.main.EmptyStickerTagHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697330RGu implements InterfaceC697320RGt, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Function1<C1826370xWC, Unit> b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC697320RGt
    public final RecordStickerPanelScene create() {
        IStickerModule iStickerModule = (IStickerModule) this.a.LJII(null, InterfaceC697230RGk.class);
        ObjectContainer objectContainer = this.a;
        C0RRM c0rrm = new C0RRM(iStickerModule.B(), iStickerModule.z(), C699760RQd.a, C697350RGw.LIZ, EmptyStickerTagHandler.LIZ);
        Function1<C1826370xWC, Unit> function1 = this.b;
        if (function1 != null) {
            c0rrm.n = function1;
        }
        return new RecordStickerPanelScene(objectContainer, c0rrm, new InterfaceC2307171FCm() { // from class: X.0RGv
            @Override // X.InterfaceC2307171FCm
            public final void onShow(boolean z) {
            }
        }, new C0MB1(), null);
    }

    public C697330RGu(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = null;
    }
}
