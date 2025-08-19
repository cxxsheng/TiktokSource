package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.StoryEditToolbarScene;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Rva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715710Rva extends UiComponent<EditToolbarViewModel> implements InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f2100m;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final int j;
    public final Function1<Lifecycle, EditToolbarViewModel> k;
    public final C680150QfK l;

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditToolbarViewModel> x0() {
        return this.k;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C715710Rva.class, "model", "getModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        f2100m = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.h;
        abstractC2274651Dts.add(this.i, new StoryEditToolbarScene(this.g, null), "StoryEditToolbarScene");
        C680150QfK c680150QfK = this.l;
        KProperty<?>[] kPropertyArr = f2100m;
        String shootWay = ((BaseShortVideoContext) c680150QfK.getValue(this, kPropertyArr[0])).getEditReportModel().getShootWay();
        if (shootWay != null && true == C701330RWe.LJJIJ(shootWay)) {
            abstractC2274651Dts.add(this.j, new C693130R0q(this.g), "IMEditScene");
            return;
        }
        String shootWay2 = ((BaseShortVideoContext) this.l.getValue(this, kPropertyArr[0])).getEditReportModel().getShootWay();
        if (shootWay2 != null && true == Intrinsics.areEqual("im_ecommerce_story", shootWay2)) {
            abstractC2274651Dts.add(this.j, new C709760Rlz(this.g), "IMStoryShopSceneScene");
        } else {
            abstractC2274651Dts.add(this.j, new C0S2N(this.g), "IMStorySendVideoExpScene");
        }
    }

    public C715710Rva(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hh7;
        this.j = R.id.a2g;
        this.k = AFLambdaS373S0000000_17.get$arr$(308);
        this.l = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
    }
}
