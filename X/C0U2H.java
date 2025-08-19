package X;

import Y.AObjectS156S0100000_18;
import Y.AObjectS288S0100000_18;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackground;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackgroundData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0U2H, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U2H extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2311m;
    public final LifecycleOwner n;
    public boolean o;
    public final AObjectS156S0100000_18 p;
    public final AObjectS156S0100000_18 q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2312t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1184cb;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1184cb;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.CHANGE_CANVAS_BG;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return this.o;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2311m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Drawable LJJIJ() {
        return (Drawable) this.f2312t.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0U2H.class, "socialTextBgApi", "getSocialTextBgApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextBgApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0U2H.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C694510R5y c694510R5yOr;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.CHANGE_CANVAS_BG;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.p);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.q);
        }
        C0U2I c0u2i = (C0U2I) this.r.getValue(this, u[0]);
        if (c0u2i != null && (c694510R5yOr = c0u2i.Or()) != null) {
            LJJJJ((Integer) c694510R5yOr.LIZLLL());
            c694510R5yOr.observe(this.n, new AObjectS288S0100000_18(this, 162));
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        C1G59.LJIILIIL(C756860Tfl.LIZIZ, "ChangeCanvasBgToolbarConfig, onClick call");
        C0U2I c0u2i = (C0U2I) this.r.getValue(this, u[0]);
        if (c0u2i != null) {
            c0u2i.j10();
        }
    }

    public final void LJJJJ(Integer num) {
        Object objCreateFailure;
        int iLJFF;
        InterfaceC741680SwN interfaceC741680SwNR5;
        InfiniPackData data;
        InfiniCanvasBackgroundData canvasBgData;
        List<InfiniCanvasBackground> list;
        InfiniCanvasBackground infiniCanvasBackground;
        Integer numValueOf;
        Drawable drawable;
        LayerDrawable layerDrawable;
        try {
            Drawable drawable2 = (Drawable) this.f2312t.getValue();
            if ((drawable2 instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) drawable2) != null) {
                drawable = layerDrawable.getDrawable(2);
            } else {
                drawable = null;
            }
            if (drawable instanceof GradientDrawable) {
                objCreateFailure = (GradientDrawable) drawable;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.to.con1.ChangeCanvasBgToolbarConfig", "updateDrawableColor", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        GradientDrawable gradientDrawable = (GradientDrawable) objCreateFailure;
        if (gradientDrawable == null) {
            return;
        }
        if (num != null) {
            iLJFF = num.intValue();
        } else {
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.s.getValue(this, u[1]);
            if (infiniWindowsPreviewApi != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5()) != null && (data = interfaceC741680SwNR5.getData()) != null && (canvasBgData = data.getCanvasBgData()) != null && (list = canvasBgData.getList()) != null && (infiniCanvasBackground = (InfiniCanvasBackground) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (numValueOf = Integer.valueOf(infiniCanvasBackground.getStartColor())) != null) {
                iLJFF = numValueOf.intValue();
            } else {
                iLJFF = C2252381Cz3.LIZIZ.LIZJ().LJFF();
            }
        }
        C1G59.LJIILIIL(C756860Tfl.LIZIZ, "ChangeCanvasBgToolbarConfig, updateDrawableColor call, bgColor = " + num + ", finalCurBgColorInt = " + iLJFF + ", ");
        gradientDrawable.setColor(ColorStateList.valueOf(iLJFF));
        LJIILLIIL(true);
    }

    public C0U2H(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2311m = diContainer;
        this.n = lifecycleOwner;
        this.o = true;
        this.p = new AObjectS156S0100000_18(this, 37);
        this.q = new AObjectS156S0100000_18(this, 40);
        this.r = C680170QfM.LIZIZ(diContainer, C0U2I.class);
        this.s = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f2312t = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 797));
    }
}
