package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.pin.StickerPinViewModel;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736150SnS extends UiComponent<StickerPinViewModel> implements InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final Function1<Lifecycle, StickerPinViewModel> k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C736120SnP> f2244m;
    public String n;
    public final String o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.o;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, StickerPinViewModel> x0() {
        return this.k;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C736150SnS.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        p = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.n = "";
        this.h.hide((Scene) this.j.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        String str;
        C731290Sfc c731290Sfc;
        Pair pair = (Pair) ((EditStickerAdaptApi) this.l.getValue(this, p[0])).Ak().getValue();
        if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
            str = "";
        }
        this.n = str;
        if (this.h.isAdded((Scene) this.j.getValue())) {
            this.h.show((Scene) this.j.getValue());
        } else {
            this.h.add(this.i, (Scene) this.j.getValue(), "StickerPinScene");
        }
    }

    public C736150SnS(ObjectContainer diContainer, EditStickerSceneV2 parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.tdr;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1256));
        this.k = AFLambdaS373S0000000_17.get$arr$(354);
        this.l = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f2244m = new ALambdaS848S0100000_17(this, 1257);
        this.n = "";
        this.o = "StickerPinComponent";
    }
}
