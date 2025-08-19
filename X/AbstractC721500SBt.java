package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0SBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC721500SBt extends AbstractC2201941Azt {
    public boolean a;
    public boolean b;
    public boolean c;
    public Function0<Unit> d;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public void onDestroyView() {
        super.onDestroyView();
        LLJJIJIIJIL(false);
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        if (this.b) {
            this.b = false;
            if (this.a) {
                Function0<Unit> function0 = this.d;
                if (function0 != null) {
                    function0.invoke();
                }
                PreviewImageItemScene previewImageItemScene = (PreviewImageItemScene) this;
                previewImageItemScene.g.LJ((C2312821FYf) previewImageItemScene.D.getValue());
            }
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.c = true;
    }

    public final void LLJJIJIIJIL(boolean z) {
        if (this.a == z) {
            return;
        }
        this.a = z;
        if (!this.c) {
            this.b = true;
            return;
        }
        if (z) {
            Function0<Unit> function0 = this.d;
            if (function0 != null) {
                function0.invoke();
            }
            PreviewImageItemScene previewImageItemScene = (PreviewImageItemScene) this;
            previewImageItemScene.g.LJ((C2312821FYf) previewImageItemScene.D.getValue());
            return;
        }
        PreviewImageItemScene previewImageItemScene2 = (PreviewImageItemScene) this;
        if (previewImageItemScene2.F) {
            ArrayList<ImageStickerItemModel> stickers = previewImageItemScene2.f.getStickerInfo().getStickers();
            stickers.clear();
            stickers.addAll(C734120SkB.LIZIZ(previewImageItemScene2.LLJLLL().LJLLI()));
            ((C0SZ4) previewImageItemScene2.s.getValue()).qo();
            InterfaceC734140SkD interfaceC734140SkDLLJZIJLIL = previewImageItemScene2.LLJZIJLIL();
            if (interfaceC734140SkDLLJZIJLIL != null) {
                interfaceC734140SkDLLJZIJLIL.l50();
            }
            previewImageItemScene2.F = true;
        }
        previewImageItemScene2.g.LIZ((C2312821FYf) previewImageItemScene2.D.getValue());
    }
}
