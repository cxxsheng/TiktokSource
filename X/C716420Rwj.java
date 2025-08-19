package X;

import Y.AObjectS155S0100000_17;
import Y.AObjectS287S0100000_17;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.text.EditTextRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Rwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716420Rwj extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] w;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2124m;
    public final AbstractC2274651Dts n;
    public final C680150QfK o;
    public final Lazy p;
    public final Lazy q;
    public boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2125t;
    public final AObjectS155S0100000_17 u;
    public final AObjectS155S0100000_17 v;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f112a53;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.SAVE_DRAFT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2124m;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716420Rwj.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        w = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Float LJJIIJZLJL() {
        float f;
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 1) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        return Float.valueOf(f);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZ() {
        if (this.r && this.p.getValue() != null) {
            return R.color.TextReverse;
        }
        return R.color.white;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return R.string.__res_0x7f112a36;
        }
        return R.string.__res_0x7f112a35;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Drawable LJJIJ() {
        if (this.r) {
            return (Drawable) this.f2125t.getValue();
        }
        Object value = this.s.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Drawable) value;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C692300Qyv<Boolean> c692300QyvFN0;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.SAVE_DRAFT;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.u);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.v);
        }
        InterfaceC719620S4n interfaceC719620S4n = (InterfaceC719620S4n) this.p.getValue();
        if (interfaceC719620S4n != null && (c692300QyvFN0 = interfaceC719620S4n.FN0()) != null) {
            c692300QyvFN0.observe(this.n, new AObjectS287S0100000_17(this, 177));
        }
        ((InterfaceC720000S5z) this.q.getValue()).F2().observe(this.n, new AObjectS287S0100000_17(this, 178));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if ((num != null && num.intValue() == 0) || NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        ((InterfaceC716520Rwt) this.o.getValue(this, w[0])).fv(null);
    }

    public C716420Rwj(ObjectContainer diContainer, EditTextRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f2124m = diContainer;
        this.n = parentScene;
        this.o = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.p = GamoraAlsExtKt.LIZIZ(this, InterfaceC719620S4n.class);
        this.q = GamoraAlsExtKt.LIZ(this, InterfaceC720000S5z.class);
        this.r = true;
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(292));
        this.f2125t = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(417));
        this.u = new AObjectS155S0100000_17(this, 163);
        this.v = new AObjectS155S0100000_17(this, 167);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJJIL(SmartImageView smartImageView, View view, View view2, View view3) {
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 1) {
            if (smartImageView != null) {
                smartImageView.setAlpha(1.0f);
            }
        } else {
            if (smartImageView == null) {
                return;
            }
            smartImageView.setAlpha(0.3f);
        }
    }
}
