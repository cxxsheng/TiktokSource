package X;

import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInjectFeatureView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zN7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897620zN7 extends LogicComponent<InterfaceC1897690zNE> implements InterfaceC680210QfQ, InterfaceC1897690zNE {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C1897600zN5 c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1897690zNE
    public final void sK() {
        this.c.LLJLLIL(false);
    }

    @Override // X.InterfaceC1897690zNE
    public final void Ju0() {
        C1897600zN5 c1897600zN5 = this.c;
        GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = c1897600zN5.n;
        if (generateSmartChapterWithFlowHelper != null) {
            generateSmartChapterWithFlowHelper.LJIILIIL(LifecycleOwnerKt.getLifecycleScope(c1897600zN5));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id.hen, this.c, "editSceneTag");
    }

    @Override // X.InterfaceC1897690zNE
    public final void VI(boolean z) {
        this.c.VI(true);
    }

    @Override // X.InterfaceC1897690zNE
    public final void ZE(boolean z) {
        GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.c.n;
        if (generateSmartChapterWithFlowHelper != null) {
            generateSmartChapterWithFlowHelper.LIZ(z);
        }
    }

    @Override // X.InterfaceC1897690zNE
    public final void f30(InterfaceC1897540zMz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1897600zN5 c1897600zN5 = this.c;
        c1897600zN5.getClass();
        ChapterInjectFeatureView chapterInjectFeatureView = c1897600zN5.d;
        if (chapterInjectFeatureView != null) {
            chapterInjectFeatureView.setOnChapterEditFeatureListener(listener);
        }
    }

    public C1897620zN7(C1897930zNc parentScene, ObjectContainer diContainer) {
        C1897600zN5 c1897600zN5 = new C1897600zN5(diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = c1897600zN5;
    }
}
