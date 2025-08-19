package X;

import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678650Qcu extends LogicComponent<InterfaceC720490S7w> implements InterfaceC720490S7w, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C678650Qcu b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.InterfaceC720490S7w
    public final void MW0() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C678650Qcu.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C678650Qcu.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC720490S7w
    public final void Hl0(boolean z) {
        ((InterfaceC678660Qcv) this.d.getValue()).nY();
        ((InterfaceC678630Qcs) this.c.getValue()).fE0(z);
    }

    @Override // X.InterfaceC720490S7w
    public final void ju(KtvRecordParam ktvParams, boolean z) {
        Intrinsics.checkNotNullParameter(ktvParams, "ktvParams");
        ToolsLogUtil.d(C418520GMl.LIZIZ, "KtvRootComponent.kt, init, sticker load, panel=lyrics, lyricstylefont, song-title, reverberation");
        ((InterfaceC678630Qcs) this.c.getValue()).fE0(z);
    }

    public C678650Qcu(EditRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC678630Qcs.class);
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC678660Qcv.class);
        C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
    }
}
