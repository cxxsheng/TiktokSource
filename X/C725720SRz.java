package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.SubtitleKV;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0SRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725720SRz extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] v;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2183m;
    public final LifecycleOwner n;
    public final C680160QfL o;
    public final C680150QfK p;
    public final C680150QfK q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2184t;
    public final AObjectS155S0100000_17 u;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f11073e;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083308;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f11073e;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.SUBTITLE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2183m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        if (!C0SS0.LIZ() && this.r && C719590S4k.LIZ()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C725720SRz.class, "infiniSubtitleApi", "getInfiniSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C725720SRz.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C725720SRz.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.SUBTITLE;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.f2184t);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.u);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (this.r) {
            C680150QfK c680150QfK = this.p;
            KProperty<?>[] kPropertyArr = v;
            if (CreationReviewerExtKt.LJIILLIIL((CreationData) c680150QfK.getValue(this, kPropertyArr[1])) && !CreationReviewerExtKt.Z((CreationData) this.p.getValue(this, kPropertyArr[1])) && CreativeLoginDSLKt.LJFF() && !InfiniPackDataReviewerExtKt.LJJLIIIJJI(((InfiniWindowsPreviewApi) this.q.getValue(this, kPropertyArr[2])).r5().getData()) && ((InfiniWindowsPreviewApi) this.q.getValue(this, kPropertyArr[2])).Op0() / 1000 <= ABManager.getInstance().getIntValue(true, "subtitle_feature_max_duration", 31744, 1800000)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIJJI(int i) {
        if (this.s) {
            C425560Gff c425560Gff = C0SS0.LIZ;
            if (c425560Gff != null) {
                c425560Gff.LIZIZ();
            }
            this.s = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r10) {
        /*
            r9 = this;
            super.onClick(r10)
            androidx.lifecycle.MutableLiveData r0 = r9.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L14
            int r0 = r0.intValue()
            if (r0 != 0) goto L14
            return
        L14:
            X.0QfK r1 = r9.q
            kotlin.reflect.KProperty<java.lang.Object>[] r3 = X.C725720SRz.v
            r0 = 2
            r0 = r3[r0]
            java.lang.Object r0 = r1.getValue(r9, r0)
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi) r0
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJIII(r0)
            r2 = 1
            r5 = 0
            if (r0 != 0) goto L63
            androidx.fragment.app.FragmentActivity r0 = r9.LJI()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.net.NetUtils.LIZJ(r0)
            if (r0 != 0) goto L60
            androidx.fragment.app.FragmentActivity r1 = r9.LJI()
            r0 = 2131822431(0x7f11075f, float:1.9277633E38)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r0, r1)
        L45:
            boolean r0 = r9.s
            if (r0 == 0) goto L52
            X.0Gff r0 = X.C0SS0.LIZ
            if (r0 == 0) goto L50
            r0.LIZIZ()
        L50:
            r9.s = r5
        L52:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.tools.infini.erase.utils.SubtitleKV.LIZ
            java.lang.Object r1 = r0.getValue()
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = "subtitle_clicked"
            r1.storeBoolean(r0, r2)
            return
        L60:
            java.lang.String r4 = "main_first"
            goto L65
        L63:
            java.lang.String r4 = "main_reclick"
        L65:
            X.0QfL r1 = r9.o
            r0 = r3[r5]
            java.lang.Object r0 = r1.getValue(r9, r0)
            com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi r0 = (com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi) r0
            if (r0 == 0) goto L74
            r0.w81(r5, r5)
        L74:
            X.0QfK r1 = r9.p
            r0 = r3[r2]
            java.lang.Object r3 = r1.getValue(r9, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3 = (com.ss.android.ugc.aweme.shortvideo.infini.CreationData) r3
            r6 = 0
            r8 = 28
            r7 = r5
            com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt.LJI(r3, r4, r5, r6, r7, r8)
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C725720SRz.onClick(android.view.View):void");
    }

    public C725720SRz(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2183m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZIZ(diContainer, InfiniSubtitleApi.class);
        this.p = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.r = true;
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0AxV
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (C276480Aln.LIZ[event.ordinal()] == 1) {
                    ((Keva) SubtitleKV.LIZ.getValue()).storeBoolean("subtitle_guide_show_for_this_creation", false);
                    this.a.n.getLifecycle().removeObserver(this);
                }
            }
        });
        this.f2184t = new AObjectS155S0100000_17(this, 100);
        this.u = new AObjectS155S0100000_17(this, 70);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        if (!C0SS0.LIZ() && smartImageView != null) {
            FragmentActivity activity = LJI();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!C0SS0.LIZ()) {
                C425560Gff c425560Gff = C0SS0.LIZ;
                if (c425560Gff != null) {
                    c425560Gff.LIZ();
                }
                C425560Gff c425560Gff2 = new C425560Gff(1033);
                C0SS0.LIZ = c425560Gff2;
                String string = activity.getString(R.string.__res_0x7f11073e);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c425560Gff2.LIZJ(activity, smartImageView, null, string);
                ((Keva) SubtitleKV.LIZ.getValue()).storeBoolean("subtitle_guide_show_for_this_creation", true);
                this.s = true;
                TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0SS1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C725720SRz c725720SRz = this.a;
                        if (c725720SRz.s) {
                            C425560Gff c425560Gff3 = C0SS0.LIZ;
                            if (c425560Gff3 != null) {
                                c425560Gff3.LIZIZ();
                            }
                            c725720SRz.s = false;
                        }
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
        return this.s;
    }
}
