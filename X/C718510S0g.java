package X;

import Y.AObjectS155S0100000_17;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.utility.Lists;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VEApiComponentProxy;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718510S0g extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] x;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2128m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final C680160QfL r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2129t;
    public boolean u;
    public final AObjectS155S0100000_17 v;
    public final AObjectS155S0100000_17 w;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1129f7;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08332a;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1129f7;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.MULTI_EDIT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2128m;
    }

    public final InterfaceC716520Rwt LJJJJI() {
        return (InterfaceC716520Rwt) this.q.getValue(this, x[2]);
    }

    public final C0S1H LJJJJIZL() {
        return (C0S1H) LJJJJI().Ll().getValue();
    }

    public final VideoPublishEditModel LJJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, x[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.MULTI_EDIT;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.v);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.w);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (!LJJJJJ().isCutVideoFeature()) {
            VideoPublishEditModel videoPublishEditModelLJJJJJ = LJJJJJ();
            Intrinsics.checkNotNullParameter(videoPublishEditModelLJJJJJ, "<this>");
            if (videoPublishEditModelLJJJJJ.isMultiVideoEditFeature() && !LJJJJJ().isCanvas() && this.p.getValue(this, x[1]) != null && this.u) {
                return true;
            }
            return false;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C718510S0g.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C718510S0g.class, "editAutoEnhanceApi", "getEditAutoEnhanceApi()Lcom/ss/android/ugc/gamora/editor/enhance/EditAutoEnhanceApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C718510S0g.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C718510S0g.class, "editBeautyApi", "getEditBeautyApi()Lcom/ss/android/ugc/gamora/editor/beauty/api/EditBeautyApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C718510S0g.class, "editFilterApi", "getEditFilterApi()Lcom/ss/android/ugc/gamora/editor/filter/core/EditFilterApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void LJJJJ() {
        int i;
        InterfaceC718560S0l interfaceC718560S0l;
        LJJJJI().tc(false, false, false);
        C680150QfK c680150QfK = this.s;
        KProperty<?>[] kPropertyArr = x;
        C0R7N c0r7n = (C0R7N) c680150QfK.getValue(this, kPropertyArr[4]);
        boolean z = true;
        c0r7n.e9(true);
        VEApiComponentProxy.a.LLZLLLL();
        if (LJJJJJ().autoEnhanceOn && (interfaceC718560S0l = (InterfaceC718560S0l) this.p.getValue(this, kPropertyArr[1])) != null) {
            interfaceC718560S0l.Rd(false);
        }
        LifecycleOwner lifecycleOwner = this.n;
        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.bytedance.scene.Scene");
        ((LiveData) ((EditEffectVideoModel) C738830Srm.LIZJ(LJI(), (Scene) lifecycleOwner).get(EditEffectVideoModel.class)).l.getValue()).setValue(null);
        SubtitleExtentionsKt.LIZIZ.clear();
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.f2129t.getValue();
        if (interfaceC730710Seg == null || !interfaceC730710Seg.ne()) {
            z = false;
        }
        if (LJJJJJ().mTimeEffect != null || !Lists.isEmpty(LJJJJJ().mEffectList) || LJJJJJ().hasInfoStickers() || z) {
            InterfaceC730710Seg interfaceC730710Seg2 = (InterfaceC730710Seg) this.f2129t.getValue();
            if (interfaceC730710Seg2 != null) {
                interfaceC730710Seg2.qi1();
            }
            ArrayList<EffectPointModel> arrayListCi = LJJJJI().ci();
            C908020Zcz<C713310Rri> c908020ZczS20 = LJJJJI().s20();
            if (!Lists.isEmpty(arrayListCi)) {
                C715310Ruw.LJ("", new ALambdaS542S0200000_17((ArrayList) arrayListCi, (ArrayList<EffectPointModel>) c908020ZczS20, (C908020Zcz<C713310Rri>) 123));
            }
            if (!Lists.isEmpty(LJJJJJ().mEffectList)) {
                LJJJJJ().mEffectList.clear();
            }
        }
        LJJJJJ().veAudioEffectParam = null;
        LJJJJJ().autoEnhanceOn = false;
        LJJJJJ().mTimeEffect = null;
        LJJJJJ().mCurFilterIds = null;
        LJJJJJ().setFilterModel(null);
        InterfaceC718520S0h interfaceC718520S0h = (InterfaceC718520S0h) this.r.getValue(this, kPropertyArr[3]);
        if (interfaceC718520S0h != null) {
            interfaceC718520S0h.g71();
        }
        if (LJJJJJ().commentVideoModel != null) {
            CommentVideoModel commentVideoModel = LJJJJJ().commentVideoModel;
            if (commentVideoModel != null) {
                commentVideoModel.setStartTime(0);
            }
            CommentVideoModel commentVideoModel2 = LJJJJJ().commentVideoModel;
            if (commentVideoModel2 != null) {
                commentVideoModel2.setEndTime(0);
            }
        }
        MultiEditVideoRecordData curMultiEditVideoRecordData = LJJJJJ().getCurMultiEditVideoRecordData();
        Intrinsics.checkNotNull(curMultiEditVideoRecordData);
        C0S1H c0s1hLJJJJIZL = LJJJJIZL();
        Intrinsics.checkNotNull(c0s1hLJJJJIZL);
        curMultiEditVideoRecordData.preVideoDuration = c0s1hLJJJJIZL.getDuration();
        int iG61 = LJJJJI().G61();
        int iRF = LJJJJI().RF();
        if (LJJJJIZL() != null) {
            C0S1H c0s1hLJJJJIZL2 = LJJJJIZL();
            Intrinsics.checkNotNull(c0s1hLJJJJIZL2);
            VESize vESizeLJJJJLL = c0s1hLJJJJIZL2.LJJJJLL(iG61, iRF);
            int i2 = vESizeLJJJJLL.width;
            if (i2 > 0 && (i = vESizeLJJJJLL.height) > 0) {
                C718540S0j.LJI = iG61;
                C718540S0j.LJII = iRF;
                C718540S0j.LJIIIIZZ = i2;
                C718540S0j.LJIIIZ = i;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fb  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r12) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C718510S0g.onClick(android.view.View):void");
    }

    public C718510S0g(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2128m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC718560S0l.class);
        this.q = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC718520S0h.class);
        this.s = C680170QfM.LIZ(diContainer, C0R7N.class);
        this.f2129t = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.u = true;
        this.v = new AObjectS155S0100000_17(this, 166);
        this.w = new AObjectS155S0100000_17(this, 170);
    }
}
