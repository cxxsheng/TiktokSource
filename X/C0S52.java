package X;

import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditItemScene;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditRootScene;

/* renamed from: X.0S52, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S52 implements C0S4I {
    public final /* synthetic */ SimpleImageEditRootScene a;

    @Override // X.C0S4I
    public final Integer getCurrentPosition() {
        return 0;
    }

    @Override // X.C0S4I
    public final void LJJJJLL() {
        SimpleImageEditItemScene simpleImageEditItemScene = this.a.e;
        if (simpleImageEditItemScene != null) {
            simpleImageEditItemScene.LJJJJLL();
        }
    }

    @Override // X.C0S4I
    public final void i8() {
        SimpleImageEditItemScene simpleImageEditItemScene = this.a.e;
        if (simpleImageEditItemScene != null) {
            simpleImageEditItemScene.LLJLLIL();
        }
        C0S51.LIZ = true;
    }

    public C0S52(SimpleImageEditRootScene simpleImageEditRootScene) {
        this.a = simpleImageEditRootScene;
    }

    @Override // X.C0S4I
    public final void g8(boolean z) {
        SimpleImageEditItemScene simpleImageEditItemScene = this.a.e;
        if (simpleImageEditItemScene != null) {
            simpleImageEditItemScene.g8(true);
        }
    }

    @Override // X.C0S4I
    public final Boolean h8(int i) {
        SimpleImageEditItemScene simpleImageEditItemScene = this.a.e;
        if (simpleImageEditItemScene != null) {
            return Boolean.valueOf(simpleImageEditItemScene.LLLILZ());
        }
        return null;
    }
}
