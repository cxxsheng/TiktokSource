package X;

import Y.AObjectS287S0100000_17;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VEVideoEditorLivePhotoImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Rwd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716360Rwd extends LogicComponent<InterfaceC716370Rwe> implements InterfaceC716370Rwe, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C716360Rwd c;
    public final Lazy d;
    public final Lazy e;
    public final C680150QfK f;
    public final AObjectS287S0100000_17 g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716360Rwd.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (((InterfaceC716520Rwt) this.e.getValue()).sA() instanceof VEVideoEditorLivePhotoImpl) {
            VEVideoEditor vEVideoEditorSA = ((InterfaceC716520Rwt) this.e.getValue()).sA();
            Intrinsics.checkNotNull(vEVideoEditorSA, "null cannot be cast to non-null type dmt.av.video.editorfactory.VEVideoEditorLivePhotoImpl");
            ((VEVideoEditorLivePhotoImpl) vEVideoEditorSA).LJJIJIIJIL.observe(this.a, this.g);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (((InterfaceC716520Rwt) this.e.getValue()).sA() instanceof VEVideoEditorLivePhotoImpl) {
            VEVideoEditor vEVideoEditorSA = ((InterfaceC716520Rwt) this.e.getValue()).sA();
            Intrinsics.checkNotNull(vEVideoEditorSA, "null cannot be cast to non-null type dmt.av.video.editorfactory.VEVideoEditorLivePhotoImpl");
            ((VEVideoEditorLivePhotoImpl) vEVideoEditorSA).LJJIJIIJIL.LIZ(this.g);
        }
    }

    public C716360Rwd(EditRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = this;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 987));
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.f = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.g = new AObjectS287S0100000_17(this, 159);
    }
}
