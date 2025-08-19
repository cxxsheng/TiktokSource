package X;

import com.ss.android.ugc.aweme.teen.creation.edit.EditRootScene;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SEQ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SEQ implements InterfaceC1370190leQ {
    public final /* synthetic */ EditRootScene a;

    @Override // X.InterfaceC1370190leQ
    public final void LLZILL() {
        ((EditStickerScene) this.a.p.getValue()).LLZILL();
    }

    @Override // X.InterfaceC1370190leQ
    public final void a2() {
        ((EditStickerScene) this.a.p.getValue()).a2();
    }

    public C0SEQ(EditRootScene editRootScene) {
        this.a = editRootScene;
    }

    @Override // X.InterfaceC1370190leQ
    public final void LLILL(Effect effect, String str) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        ((EditStickerScene) this.a.p.getValue()).LLILL(effect, str);
    }
}
