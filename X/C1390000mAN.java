package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.EcAlbumDetailRootScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.EcAssetListViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.EcAssetPreviewViewModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0mAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390000mAN extends UiComponent<EcAssetPreviewViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<Lifecycle, EcAssetPreviewViewModel> f3303m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EcAssetPreviewViewModel> x0() {
        return this.f3303m;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1390000mAN.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1390000mAN.class, "detailViewModel", "getDetailViewModel()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/list/logic/EcAssetListViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        this.h.show((Scene) this.l.getValue(), R.anim.__res_0x7f0102bf);
        C680150QfK c680150QfK = this.k;
        KProperty<?>[] kPropertyArr = n;
        ((EcAssetListViewModel) c680150QfK.getValue(this, kPropertyArr[1])).cl1(true);
        ImmersionBar immersionBarWith = ImmersionBar.with((Activity) this.j.getValue(this, kPropertyArr[0]));
        immersionBarWith.statusBarColor(R.color.transparent);
        immersionBarWith.fullScreen(true);
        immersionBarWith.statusBarDarkFont(false);
        immersionBarWith.init();
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.h.hide((Scene) this.l.getValue(), R.anim.__res_0x7f0102cc);
        C680150QfK c680150QfK = this.k;
        KProperty<?>[] kPropertyArr = n;
        ((EcAssetListViewModel) c680150QfK.getValue(this, kPropertyArr[1])).cl1(false);
        ImmersionBar immersionBarWith = ImmersionBar.with((Activity) this.j.getValue(this, kPropertyArr[0]));
        immersionBarWith.statusBarColor(R.color.transparent);
        immersionBarWith.fullScreen(true);
        C2317371Fga.LJJIII.getUiService().getClass();
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public C1390000mAN(ObjectContainer diContainer, EcAlbumDetailRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ag0;
        this.j = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.k = C680170QfM.LIZ(diContainer, EcAssetListViewModel.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 487));
        this.f3303m = AFLambdaS387S0000000_29.get$arr$(112);
    }
}
