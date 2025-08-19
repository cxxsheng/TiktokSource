package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0RwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716110RwE extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2115m;
    public final LifecycleOwner n;
    public final Lazy o;
    public final C680150QfK p;
    public final C680160QfL q;
    public boolean r;
    public final AObjectS155S0100000_17 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2116t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1184d8;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f0832ba;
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
        return this.f2115m;
    }

    public final CreationData LJJJJ() {
        return (CreationData) this.p.getValue(this, u[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716110RwE.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C716110RwE.class, "infiniEditVolumeApi", "getInfiniEditVolumeApi()Lcom/ss/android/ugc/aweme/tools/infini/editvolume/InfiniEditVolumeApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.VOLUME;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.s);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.f2116t);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        CommentVideoModel commentVideoModel;
        if ((RecordMicrophoneOpt.LIZ() && (!LJJJJ().getEditDuetModel().isDuet() || LJJJJ().getEditorData().getAudioData().getMusicId().length() != 0)) || CreationReviewerExtKt.LLLFFI(LJJJJ())) {
            return false;
        }
        CreationData creationDataLJJJJ = LJJJJ();
        Intrinsics.checkNotNullParameter(creationDataLJJJJ, "<this>");
        if (CreationReviewerExtKt.LLLFF(creationDataLJJJJ)) {
            return true;
        }
        if (((!VideoPublishEditModelExt.LJIIIZ() && !CreationReviewerExtKt.LLLFF(LJJJJ())) || (C715650RvU.LIZ() && !Intrinsics.areEqual(LJJJJ().getEditReportModel().getShootWay(), "others_share"))) && (((commentVideoModel = LJJJJ().getCommentVideoModel()) == null || commentVideoModel.getType() != 5) && this.r)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.o.getValue();
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.bp0(false);
        }
        InterfaceC716120RwF interfaceC716120RwF = (InterfaceC716120RwF) this.q.getValue(this, u[1]);
        if (interfaceC716120RwF != null) {
            interfaceC716120RwF.Jg1();
        }
        VideoEditPageMobHelper.LJJJLZIJ(LJJJJ());
    }

    public C716110RwE(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2115m = diContainer;
        this.n = lifecycleOwner;
        this.o = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.p = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC716120RwF.class);
        this.r = true;
        this.s = new AObjectS155S0100000_17(this, 95);
        this.f2116t = new AObjectS155S0100000_17(this, 97);
    }
}
