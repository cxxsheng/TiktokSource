package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718570S0m extends AbsToolbarItemConfiguration {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f2130t;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2131m;
    public final AbstractC2274651Dts n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680160QfL q;
    public final AObjectS155S0100000_17 r;
    public final AObjectS155S0100000_17 s;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f113083;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08328d;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f113083;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.FILTER;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2131m;
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, f2130t[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C718570S0m.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C718570S0m.class, "editFilterApi", "getEditFilterApi()Lcom/ss/android/ugc/gamora/editor/filter/core/EditFilterApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C718570S0m.class, "imageSceneAdapter", "getImageSceneAdapter()Lcom/ss/android/ugc/aweme/privewedit/adapter/IImageEditItemSceneAdapter;", 0);
        Reflection.property1(propertyReference1Impl3);
        f2130t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.FILTER;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.r);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.s);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        Integer currentPosition;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        if (LJJJJ().isImageEditMode()) {
            C680160QfL c680160QfL = this.q;
            KProperty<?>[] kPropertyArr = f2130t;
            C0S4I c0s4i = (C0S4I) c680160QfL.getValue(this, kPropertyArr[2]);
            if (c0s4i != null && (currentPosition = c0s4i.getCurrentPosition()) != null) {
                ((C0R7N) this.p.getValue(this, kPropertyArr[1])).y81(VideoPublishEditModelExtKt.LJIILIIL(LJJJJ(), C2268221DjV.LIZ().LJJZZI().LJI(), currentPosition.intValue()), false, true, LJI());
            }
            ((C0R7N) this.p.getValue(this, kPropertyArr[1])).gj1();
            VideoEditPageMobHelper.LJJJIL(LJJJJ());
            return;
        }
        ((C0R7N) this.p.getValue(this, f2130t[1])).gj1();
        VideoEditPageMobHelper.LJJJIL(LJJJJ());
        C2311121FRr.LIZJ("filter_panel_show", LJJJJ(), new Pair[0]);
    }

    public C718570S0m(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f2131m = diContainer;
        this.n = parentScene;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZ(diContainer, C0R7N.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0S4I.class);
        this.r = new AObjectS155S0100000_17(this, 142);
        this.s = new AObjectS155S0100000_17(this, 143);
    }
}
