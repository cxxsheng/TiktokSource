package X;

import android.content.res.Resources;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898060zNp extends LogicComponent<InterfaceC1897630zN8> implements InterfaceC680210QfQ, InterfaceC1897630zN8 {
    public final ObjectContainer a;
    public final C1898040zNn b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1897630zN8
    public final void Gi() throws Resources.NotFoundException {
        String str;
        View view;
        C1898040zNn c1898040zNn = this.b;
        c1898040zNn.getClass();
        C1115310f1K.LIZ("ChapterGenerateScene", "(Async)showGenerateScene");
        ChapterMob chapterMobLLJJJ = c1898040zNn.LLJJJ();
        C19UD.LIZ.getClass();
        if (C19UD.LIZIZ()) {
            if (c1898040zNn.LLJJL()) {
                str = "on";
            } else {
                str = "off";
            }
        } else {
            str = "";
        }
        chapterMobLLJJJ.LJJIII("async", str, false);
        if (!c1898040zNn.b.isAdded(c1898040zNn)) {
            c1898040zNn.b.add(R.id.b3p, c1898040zNn, "generateSceneTag", R.anim.bottom_in);
        } else if (!c1898040zNn.b.isShowing(c1898040zNn)) {
            c1898040zNn.b.show(c1898040zNn, R.anim.bottom_in);
        }
        if (C19UD.LIZIZ() && (view = c1898040zNn.h) != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
    }

    public C1898060zNp(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        C1898040zNn c1898040zNn = new C1898040zNn(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = c1898040zNn;
    }
}
