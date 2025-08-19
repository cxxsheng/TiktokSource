package X;

import Y.AObjectS156S0100000_18;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.aweme.tools.infini.toolbar.guide.GenericLeftGuideManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0UCB, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UCB extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] B;
    public boolean A;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2319m;
    public final LifecycleOwner n;
    public final C0UCC o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f2320t;
    public boolean u;
    public boolean v;
    public final AObjectS156S0100000_18 w;
    public final AObjectS156S0100000_18 x;
    public final AObjectS156S0100000_18 y;
    public final AObjectS156S0100000_18 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1129e3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1129e3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.GENERIC_TEMPLATE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2319m;
    }

    public final CreationData LJJJJ() {
        return (CreationData) this.q.getValue(this, B[1]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return !((Keva) GenericLeftGuideManager.LIZ.getValue()).getBoolean("key_show", false);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (StringExtKt.isNotNullOrEmpty(this.o.LIZ())) {
            return -1;
        }
        return R.drawable.__res_0x7f0829cc;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C2226908hE LJJIJIIJIL() {
        String strLIZ = this.o.LIZ();
        if (!StringExtKt.isNotNullOrEmpty(strLIZ) || strLIZ == null) {
            return null;
        }
        return new C2226908hE(strLIZ, CollectionsKt__CollectionsJVMKt.listOf(strLIZ));
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (this.u && CreationReviewerExtKt.LJ(LJJJJ()) && !CreationReviewerExtKt.LJIIIIZZ(LJJJJ())) {
            return true;
        }
        return false;
    }

    public final void LJJJJI() {
        if (this.A) {
            Lazy lazy = GenericLeftGuideManager.LIZ;
            C425560Gff c425560Gff = GenericLeftGuideManager.LIZIZ;
            if (c425560Gff != null) {
                c425560Gff.LIZIZ();
            }
            this.A = false;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0UCB.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0UCB.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0UCB.class, "slideSlipBottomStickerApi", "getSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0UCB.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0UCB.class, "oneClickFilmSlideApi", "getOneClickFilmSlideApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/slide/OneClickFilmSlideApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LJ;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.GENERIC_TEMPLATE;
        MutableLiveData mutableLiveDataBf1 = c0ucmLJIIJ.Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.w);
        }
        LJIIJ().K40().observe(this.n, this.x);
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.p.getValue(this, B[0]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null && (c1374920lm3LJ = c0u93LIZLLL.LJ()) != null) {
            C768780Tyz.LIZ(c1374920lm3LJ, this.n, this.y);
        }
        MutableLiveData mutableLiveDataBd1 = LJIIJ().bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        String str;
        C0UCX c0ucxHZ0;
        C0U8H c0u8h;
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            if (MixMaterialEditOneClickFilm.LIZ(LJJJJ())) {
                C680160QfL c680160QfL = this.r;
                KProperty<?>[] kPropertyArr = B;
                EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) c680160QfL.getValue(this, kPropertyArr[2]);
                if ((editSlideSlipBottomStickerApi != null && editSlideSlipBottomStickerApi.getCurrentEffect() != null) || ((c0u8h = (C0U8H) this.s.getValue(this, kPropertyArr[3])) != null && c0u8h.getCurrentEffect() != null)) {
                    String string = LJI().getString(R.string.__res_0x7f11b4d3, LJI().getString(R.string.__res_0x7f112a5d), LJI().getString(R.string.__res_0x7f1129e3));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    CreativeStyleToastFactory.LIZJ(LJI(), string);
                    return;
                }
                return;
            }
            return;
        }
        if (C1831270xe6.LIZ(LJJJJ())) {
            str = "click_entrance";
        } else {
            str = "right_icon";
        }
        C0UC9 c0uc9 = (C0UC9) this.f2319m.LJIILIIL(null, C0UC9.class);
        if (c0uc9 != null && (c0ucxHZ0 = c0uc9.hZ0()) != null) {
            c0ucxHZ0.LJIJI(str);
        }
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            C0UCH c0uch = (C0UCH) this.f2319m.LJIILIIL(null, C0UCH.class);
            if (c0uch != null) {
                c0uch.my0(true, new C772590UCg(str, SystemClock.elapsedRealtime()));
            }
        } else {
            C0UC9 c0uc92 = (C0UC9) this.f2319m.LJIILIIL(null, C0UC9.class);
            if (c0uc92 != null) {
                c0uc92.z51(new C772590UCg(str, SystemClock.elapsedRealtime()));
            }
        }
        super.onClick(view);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIIJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = this.o.LIZIZ();
        if (StringExtKt.isNotNullOrEmpty(strLIZIZ) && strLIZIZ != null) {
            return strLIZIZ;
        }
        return super.LJJIIJ(i, context);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = this.o.LIZIZ();
        if (StringExtKt.isNotNullOrEmpty(strLIZIZ) && strLIZIZ != null) {
            return strLIZIZ;
        }
        return super.LJJIZ(i, context);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJIFFI(View view, AbsToolbarItemConfiguration absToolbarItemConfiguration) {
        C680160QfL c680160QfL = this.f2320t;
        KProperty<?>[] kPropertyArr = B;
        C0UC9 c0uc9 = (C0UC9) c680160QfL.getValue(this, kPropertyArr[4]);
        if (c0uc9 == null || !c0uc9.LJJII()) {
            return false;
        }
        C0UC9 c0uc92 = (C0UC9) this.f2320t.getValue(this, kPropertyArr[4]);
        if (c0uc92 != null) {
            c0uc92.bC("right_icon", false, true);
        }
        return Intrinsics.areEqual(absToolbarItemConfiguration, this);
    }

    public C0UCB(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2319m = diContainer;
        this.n = lifecycleOwner;
        this.o = new C0UCC("", "一键成片", false);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.q = C680170QfM.LIZ(diContainer, CreationData.class);
        this.r = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.s = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.f2320t = C680170QfM.LIZIZ(diContainer, C0UD0.class);
        this.u = true;
        this.w = new AObjectS156S0100000_18(this, 36);
        this.x = new AObjectS156S0100000_18(this, 38);
        this.y = new AObjectS156S0100000_18(this, 34);
        this.z = new AObjectS156S0100000_18(this, 35);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        if (this.v) {
            return false;
        }
        if (smartImageView != null) {
            Lazy lazy = GenericLeftGuideManager.LIZ;
            FragmentActivity activity = LJI();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Lazy lazy2 = GenericLeftGuideManager.LIZ;
            if (!((Keva) lazy2.getValue()).getBoolean("key_show", false)) {
                C425560Gff c425560Gff = GenericLeftGuideManager.LIZIZ;
                if (c425560Gff != null) {
                    c425560Gff.LIZ();
                }
                C425560Gff c425560Gff2 = new C425560Gff(1029);
                GenericLeftGuideManager.LIZIZ = c425560Gff2;
                c425560Gff2.LIZJ(activity, smartImageView, null, "一键成片");
                ((Keva) lazy2.getValue()).storeBoolean("key_show", true);
                this.A = true;
                TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0UCD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJJJI();
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
        return this.A;
    }
}
