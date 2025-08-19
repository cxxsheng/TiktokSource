package X;

import android.os.Bundle;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.utils.AlbumVBoost;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681990QiI extends LogicComponent<InterfaceC681950QiE> implements InterfaceC681950QiE, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C681990QiI c;
    public final List<InterfaceC682010QiK> d;
    public final C682000QiJ e;
    public MvChoosePhotoScene f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC681950QiE
    public final boolean mb1() {
        return this.e.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.a);
        if (navigationSceneLIZ != null) {
            navigationSceneLIZ.LLJJIJIL(this, this.e);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.a);
        if (navigationSceneLIZ != null) {
            C682000QiJ c682000QiJ = this.e;
            C20342614c1.LIZ();
            ((ArrayList) navigationSceneLIZ.k).remove(c682000QiJ);
        }
    }

    @Override // X.InterfaceC681950QiE
    public final void Fp0(boolean z) {
        MvChoosePhotoScene mvChoosePhotoScene = this.f;
        if (mvChoosePhotoScene != null) {
            mvChoosePhotoScene.finishPage(true);
        }
    }

    @Override // X.InterfaceC681950QiE
    public final void Lr0(InterfaceC682010QiK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.d).add(listener);
    }

    public C681990QiI(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = this;
        this.d = new ArrayList();
        this.e = new C682000QiJ(this);
    }

    @Override // X.InterfaceC681950QiE
    public final void Op(NavigationScene navigationScene, Bundle bundle, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(navigationScene, "navigationScene");
        if (C703150RbK.LIZIZ(navigationScene, MvChoosePhotoScene.class)) {
            return;
        }
        AlbumVBoost.LIZ();
        MvChoosePhotoScene mvChoosePhotoScene = new MvChoosePhotoScene(this.b);
        if (bundle != null) {
            mvChoosePhotoScene.setArguments(bundle);
        }
        this.f = mvChoosePhotoScene;
        C2268861DkX c2268861DkX = new C2268861DkX();
        c2268861DkX.LIZ = z2;
        if (z) {
            MvChoosePhotoScene mvChoosePhotoScene2 = this.f;
            Intrinsics.checkNotNull(mvChoosePhotoScene2);
            c2268861DkX.LIZJ = mvChoosePhotoScene2.getSceneAnimatorExecutor();
        }
        MvChoosePhotoScene mvChoosePhotoScene3 = this.f;
        Intrinsics.checkNotNull(mvChoosePhotoScene3);
        navigationScene.LLLILZLLLI(mvChoosePhotoScene3, c2268861DkX.LIZ());
    }
}
