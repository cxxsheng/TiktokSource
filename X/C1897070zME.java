package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.creative.ChapterDetail;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zME, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897070zME extends LogicComponent<InterfaceC1897080zMF> implements InterfaceC680210QfQ, InterfaceC1897080zMF {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C1897060zMD c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1897080zMF
    public final void l8(ChapterDetail chapterDetail) {
        Intrinsics.checkNotNullParameter(chapterDetail, "chapterDetail");
        this.c.l8(chapterDetail);
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id.b3p, this.c, "inputSceneTag");
    }

    public C1897070zME(C1897930zNc parentScene, ObjectContainer diContainer) {
        C1897060zMD c1897060zMD = new C1897060zMD(diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = c1897060zMD;
    }
}
