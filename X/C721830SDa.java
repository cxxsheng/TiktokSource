package X;

import Y.AObjectS155S0100000_17;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721830SDa extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2156m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final Lazy p;
    public final C680160QfL q;
    public boolean r;
    public final AObjectS155S0100000_17 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2157t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f11b8d3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08268c;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f11b8d3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.TEXT;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return this.r;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2156m;
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, u[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C721830SDa.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C721830SDa.class, "imageSceneAdapter", "getImageSceneAdapter()Lcom/ss/android/ugc/aweme/privewedit/adapter/IImageEditItemSceneAdapter;", 0);
        Reflection.property1(propertyReference1Impl2);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.TEXT;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.s);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.f2157t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC727360SYh textStickerEditApi;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf03;
        InterfaceC739180SsL flashMobStickerEditApi;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.p.getValue();
        if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf03 = interfaceC730710Seg.hf0()) != null && (flashMobStickerEditApi = interfaceC737140Sp3Hf03.getFlashMobStickerEditApi()) != null) {
            flashMobStickerEditApi.x80();
        }
        InterfaceC730710Seg interfaceC730710Seg2 = (InterfaceC730710Seg) this.p.getValue();
        if (interfaceC730710Seg2 != null) {
            interfaceC730710Seg2.hc1();
        }
        boolean z = true;
        if (LJJJJ().isImageEditMode()) {
            C680160QfL c680160QfL = this.q;
            KProperty<?>[] kPropertyArr = u;
            if (c680160QfL.getValue(this, kPropertyArr[1]) != null) {
                C0S4I c0s4i = (C0S4I) this.q.getValue(this, kPropertyArr[1]);
                if (c0s4i != null) {
                    c0s4i.i8();
                }
                C0S4I c0s4i2 = (C0S4I) this.q.getValue(this, kPropertyArr[1]);
                if (c0s4i2 != null) {
                    c0s4i2.LJJJJLL();
                }
                VideoEditPageMobHelper.LJJJJLL(LJJJJ(), "click_button");
                return;
            }
        }
        InterfaceC730710Seg interfaceC730710Seg3 = (InterfaceC730710Seg) this.p.getValue();
        if (interfaceC730710Seg3 == null || (interfaceC737140Sp3Hf02 = interfaceC730710Seg3.hf0()) == null || (editStickerServiceApi = interfaceC737140Sp3Hf02.getEditStickerServiceApi()) == null || (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) == null || !interfaceC733950SjuXw0.LJIILL()) {
            z = false;
        }
        if (z) {
            InterfaceC730710Seg interfaceC730710Seg4 = (InterfaceC730710Seg) this.p.getValue();
            if (interfaceC730710Seg4 != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg4.hf0()) != null && (textStickerEditApi = interfaceC737140Sp3Hf0.getTextStickerEditApi()) != null) {
                textStickerEditApi.cw0(null, new C737920SqJ(SystemClock.elapsedRealtime(), C690540Qw5.LIZIZ), null);
            }
            C2311121FRr.LIZJ("text_sticker_panel_show", LJJJJ(), new Pair[0]);
        } else {
            C0SXE.LIZ(null, "clickTextSticker");
        }
        VideoEditPageMobHelper.LJJJJLL(LJJJJ(), "click_button");
    }

    public C721830SDa(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2156m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0S4I.class);
        this.r = true;
        this.s = new AObjectS155S0100000_17(this, 158);
        this.f2157t = new AObjectS155S0100000_17(this, 161);
    }
}
