package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0lcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368860lcH extends UiComponent<EditStickerPanelViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final boolean j;
    public final C680150QfK k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<Lifecycle, EditStickerPanelViewModel> f3279m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditStickerPanelViewModel> x0() {
        return this.f3279m;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1368860lcH.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        n = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded((Scene) this.l.getValue())) {
            this.h.add(this.i, (Scene) this.l.getValue(), "EditStickerPanelScene");
        }
    }

    public C1368860lcH(int i, ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = z;
        this.k = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1201));
        this.f3279m = new ALambdaS913S0100000_29(this, 1160);
    }
}
