package X;

import Y.ACListenerS22S0200000_9;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.flow.common.POIWithCameraFlowControlUIAlbum$initSubscribe$7;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.AvAlbumTab;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0QQP, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QQP implements IFlowControlUIAlbum {
    public final LifecycleOwner LIZ;
    public final ShortVideoContext LIZIZ;
    public final ChooseMediaViewModel LIZJ;
    public final Function0<InterfaceC672920QKx> LIZLLL;
    public final Function1<List<MyMediaModel>, Unit> LJ;
    public final WeakReference<Activity> LJFF;
    public final ArrayList<SmartImageView> LJI;
    public boolean LJII;
    public List<String> LJIIIIZZ;
    public AvAlbumTab LJIIIZ;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumBottom getBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getTopView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final String getUITag() {
        return "poiWithCameraFlowControlUiAlbum";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean isAlbumHideFirstItemIfNoPermission() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean shouldShowAlbumFirstItemView() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public final void LIZJ() {
        ?? EmptyList;
        List<MyMediaModel> listLJIIL;
        InterfaceC672920QKx interfaceC672920QKxInvoke = this.LIZLLL.invoke();
        if (interfaceC672920QKxInvoke != null && (listLJIIL = interfaceC672920QKxInvoke.LJIIL()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIL, 10));
            Iterator it = listLJIIL.iterator();
            while (it.hasNext()) {
                EmptyList.add(((MediaModel) it.next()).getFileLocalUriPath());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = false;
        if (EmptyList.size() == this.LJIIIIZZ.size()) {
            int size = EmptyList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (!Intrinsics.areEqual(EmptyList.get(i), this.LJIIIIZZ.get(i))) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        }
        if (z != this.LJII) {
            this.LJII = z;
            Iterator<SmartImageView> it2 = this.LJI.iterator();
            while (it2.hasNext()) {
                LIZ(it2.next(), this.LJII);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getAlbumFirstItemView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartImageView smartImageView = new SmartImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(-1, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS22S0200000_9(this, context, 2));
        LIZ(smartImageView, this.LJII);
        this.LJI.add(smartImageView);
        return smartImageView;
    }

    public static MyMediaModel LIZIZ(C756160Ted c756160Ted) {
        String str = c756160Ted.LJIILLIIL;
        MyMediaModel myMediaModel = new MyMediaModel(str.hashCode());
        myMediaModel.setFileLocalUriPath(str);
        myMediaModel.setWidth(c756160Ted.LIZ);
        myMediaModel.setHeight(c756160Ted.LIZIZ);
        myMediaModel.setRotateDegree(c756160Ted.LIZLLL);
        myMediaModel.setMimeType(c756160Ted.LJIILIIL);
        myMediaModel.setFileSize(c756160Ted.LIZJ);
        if (c756160Ted.LJIIL) {
            myMediaModel.setType(1);
            myMediaModel.setDuration(0L);
            return myMediaModel;
        }
        myMediaModel.setType(4);
        myMediaModel.setDuration(c756160Ted.LJFF);
        myMediaModel.setFps(c756160Ted.LJII);
        myMediaModel.setBitrate(c756160Ted.LJI);
        myMediaModel.setCodec(c756160Ted.LJIIIIZZ);
        return myMediaModel;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
        return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
    }

    public static void LIZ(SmartImageView smartImageView, boolean z) {
        if (z) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f080d24);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            smartImageView.setClickable(true);
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f084c5b);
        lightenImageRequestBuilderLoad2.into(smartImageView);
        lightenImageRequestBuilderLoad2.display();
        smartImageView.setClickable(false);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
        List<String> listEmptyList;
        AvAlbumModel avAlbumModel;
        Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
        ChooseMediaViewModel chooseMediaViewModel = this.LIZJ;
        if (chooseMediaViewModel != null) {
            chooseMediaViewModel.Zk1(this.LIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.flow.common.POIWithCameraFlowControlUIAlbum$initSubscribe$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewDockerAddMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 126));
        }
        ChooseMediaViewModel chooseMediaViewModel2 = this.LIZJ;
        if (chooseMediaViewModel2 != null) {
            chooseMediaViewModel2.Zk1(this.LIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.flow.common.POIWithCameraFlowControlUIAlbum$initSubscribe$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewDockerDelMediaState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, NitaOptAB.OPEN_ALL));
        }
        ChooseMediaViewModel chooseMediaViewModel3 = this.LIZJ;
        if (chooseMediaViewModel3 != null) {
            chooseMediaViewModel3.Zk1(this.LIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.flow.common.POIWithCameraFlowControlUIAlbum$initSubscribe$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getPreviewDockerSwapState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 128));
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZ), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new POIWithCameraFlowControlUIAlbum$initSubscribe$7(this, null), 2, null);
        ChooseMediaViewModel chooseMediaViewModel4 = this.LIZJ;
        if (chooseMediaViewModel4 == null || (avAlbumModel = chooseMediaViewModel4.x) == null || (listEmptyList = avAlbumModel.p2) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJIIIIZZ = listEmptyList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0QQP(Activity activity, LifecycleOwner lifecycleOwner, ShortVideoContext shortVideoContext, ChooseMediaViewModel chooseMediaViewModel, Function0<? extends InterfaceC672920QKx> videoImageMixedController, Function1<? super List<MyMediaModel>, Unit> onFinish) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(videoImageMixedController, "videoImageMixedController");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = shortVideoContext;
        this.LIZJ = chooseMediaViewModel;
        this.LIZLLL = videoImageMixedController;
        this.LJ = onFinish;
        this.LJFF = new WeakReference<>(activity);
        this.LJI = new ArrayList<>();
        this.LJII = true;
        this.LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIIZ = AvAlbumTab.ALL;
    }
}
