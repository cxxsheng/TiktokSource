package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Rw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716040Rw7 extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] v;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2109m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final Lazy q;
    public final C680160QfL r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2110t;
    public final AObjectS155S0100000_17 u;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1184d8;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08332e;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1184d8;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.VOLUME;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2109m;
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, v[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716040Rw7.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C716040Rw7.class, "editVolumeApi", "getEditVolumeApi()Lcom/ss/android/ugc/gamora/editor/volume/EditVolumeApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C716040Rw7.class, "editMusicApi", "getEditMusicApi()Lcom/ss/android/ugc/gamora/editor/music/EditMusicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.VOLUME;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.f2110t);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.u);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        CommentVideoModel commentVideoModel;
        if (LJJJJ().isDuetSing()) {
            return false;
        }
        if (!VideoPublishEditModelExt.LJIIIIZZ(LJJJJ())) {
            if (((!VideoPublishEditModelExt.LJIIIZ() || !LJJJJ().isReaction()) && ((VideoPublishEditModelExt.LJIIIZ() || LJJJJ().isDuet()) && (!C715650RvU.LIZ() || LJJJJ().isImageEditMode() || Intrinsics.areEqual(LJJJJ().getEditReportModel().getShootWay(), "others_share")))) || ((LJJJJ().isCanvasPhoto() && (commentVideoModel = LJJJJ().commentVideoModel) != null && commentVideoModel.getType() == 5) || this.p.getValue(this, v[1]) == null || !this.s)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.q.getValue();
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.bp0(false);
        }
        if (VideoPublishEditModelExt.LJIIIZ() && !LJJJJ().isReaction() && !VideoPublishEditModelExt.LJIIIIZZ(LJJJJ()) && !C715650RvU.LIZ()) {
            InterfaceC716750RxG interfaceC716750RxG = (InterfaceC716750RxG) this.r.getValue(this, v[2]);
            if (interfaceC716750RxG != null) {
                interfaceC716750RxG.ET0();
                return;
            }
            return;
        }
        InterfaceC716050Rw8 interfaceC716050Rw8 = (InterfaceC716050Rw8) this.p.getValue(this, v[1]);
        if (interfaceC716050Rw8 != null) {
            interfaceC716050Rw8.show();
        }
        VideoEditPageMobHelper.LJJJLL(LJJJJ());
    }

    public C716040Rw7(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2109m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC716050Rw8.class);
        this.q = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC716750RxG.class);
        this.s = true;
        this.f2110t = new AObjectS155S0100000_17(this, 139);
        this.u = new AObjectS155S0100000_17(this, 140);
    }
}
