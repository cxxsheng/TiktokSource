package X;

import Y.AObjectS168S0100000_31;
import Y.AObjectS87S0200000_33;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tXU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673410tXU extends AbstractC1673700tXx {
    public final ConcurrentHashMap<Runnable, C960190az8> A;
    public final AObjectS87S0200000_33 B;
    public final AObjectS168S0100000_31 C;
    public C1572910qvO y;
    public final Handler z;

    @Override // X.AbstractC1673700tXx
    public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        QArchLiveData<C1673100tWz> qArchLiveData;
        C1572910qvO c1572910qvO = this.y;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.x) != null) {
            qArchLiveData.removeObserver(this.B);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        QArchLiveData<C1673100tWz> qArchLiveData;
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C1572910qvO c1572910qvO = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class);
        }
        this.y = c1572910qvO;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.x) != null) {
            qArchLiveData.observe(fragment, this.B);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        ViewModelProvider viewModelProviderLIZ;
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<Integer> c1673830tYA;
        Fragment fragment = this.a.getFragment();
        if (fragment != null && CommonAdDataBaseUtils.LJL(this.a.getAweme()) && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null && (c1673830tYA = adFeedPlayerVM.u) != null) {
            c1673830tYA.observe(fragment, this.C, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        ViewModelProvider viewModelProviderLIZ;
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<Integer> c1673830tYA;
        this.A.clear();
        Fragment fragment = this.a.getFragment();
        if (fragment != null && CommonAdDataBaseUtils.LJL(this.a.getAweme()) && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null && (c1673830tYA = adFeedPlayerVM.u) != null) {
            c1673830tYA.removeObserver(this.C);
        }
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLIIIJ(InterfaceC21510018zv lokiComponent) throws JSONException {
        C1673830tYA<Boolean> c1673830tYA;
        QArchLiveData<C1673100tWz> qArchLiveData;
        IComponentView iComponentViewLJIIJ;
        QArchLiveData<C1673100tWz> qArchLiveData2;
        C1673100tWz value;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE)) {
            C1572910qvO c1572910qvO = this.y;
            JSONObject jSONObjectLIZIZ = null;
            if (c1572910qvO != null && (qArchLiveData = c1572910qvO.x) != null && qArchLiveData.getValue() != null && (iComponentViewLJIIJ = lokiComponent.LJIIJ()) != null) {
                C1572910qvO c1572910qvO2 = this.y;
                if (c1572910qvO2 != null && (qArchLiveData2 = c1572910qvO2.x) != null && (value = qArchLiveData2.getValue()) != null) {
                    jSONObjectLIZIZ = value.LIZIZ();
                }
                iComponentViewLJIIJ.sendEvent("onPageChangeEvent", jSONObjectLIZIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // X.AbstractC1673700tXx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJI(final X.InterfaceC21510018zv r11) {
        /*
            r10 = this;
            java.lang.String r0 = "lokiComponent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.bytedance.ies.android.loki_api.model.LokiComponentData r0 = r11.LJIIIZ()
            java.util.Map r1 = r0.getHostData()
            r9 = 0
            if (r1 == 0) goto L23
            java.lang.String r0 = "loki_ignore_show_seconds"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto L23
        L1a:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L25
            return
        L23:
            r1 = r9
            goto L1a
        L25:
            com.bytedance.ies.android.loki_api.model.LokiComponentData r0 = r11.LJIIIZ()
            java.util.Map r2 = r0.getHostData()
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r6 = "olokcom2stlo"
            java.lang.String r5 = "c.s.a.u.aw.com1.f.lok.con2.fee109"
            if (r2 == 0) goto L84
            java.lang.String r1 = "valid_show_position"
            java.lang.Object r0 = r2.get(r1)
            if (r0 == 0) goto L84
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Number"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> L56
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L56
            int r0 = r1.intValue()     // Catch: java.lang.Throwable -> L56
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L56
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L56
            goto L61
        L56:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r2)
        L61:
            r0 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L6d
            r2 = r1
        L6d:
            java.lang.Number r2 = (java.lang.Number) r2
            int r3 = r2.intValue()
            if (r3 < 0) goto L84
            X.0tXV r2 = new X.0tXV
            r2.<init>()
            java.util.concurrent.ConcurrentHashMap<java.lang.Runnable, X.0az8> r1 = r10.A
            X.0az8 r0 = new X.0az8
            r0.<init>(r3)
            r1.put(r2, r0)
        L84:
            X.146D r0 = r10.a
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAweme()
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJL(r4)
            if (r0 == 0) goto Lcc
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb1
            r2.<init>()     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r1 = "video_count"
            if (r4 == 0) goto Laa
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r4.images     // Catch: java.lang.Throwable -> Lb1
            if (r0 == 0) goto Laa
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Lb1
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lb1
        Laa:
            r2.put(r1, r9)     // Catch: java.lang.Throwable -> Lb1
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> Lb1
            goto Lbc
        Lb1:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r2)
        Lbc:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r0 == 0) goto Lc7
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
        Lc7:
            java.lang.String r0 = "slides_video_info"
            r3.put(r0, r2)
        Lcc:
            r11.setGlobalProps(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1673410tXU.LJJLIIIJJI(X.18zv):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1673410tXU(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.z = provider.LJIIIIZZ(0, null);
        this.A = new ConcurrentHashMap<>();
        this.B = new AObjectS87S0200000_33(lokiProvider, this, 11);
        this.C = new AObjectS168S0100000_31(lokiProvider, 44);
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        C1673220tXB c1673220tXB;
        C1673720tXz c1673720tXz;
        C1673830tYA<Boolean> c1673830tYA;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
        super.LJJLI(lokiComponent, error);
        Fragment fragment = this.a.getFragment();
        if (fragment != null && CommonAdDataBaseUtils.LJL(this.a.getAweme())) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
            if (viewModelProviderLIZ != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (c1673830tYA = c1673720tXz.a) != null) {
                c1673830tYA.setValue(Boolean.TRUE);
            }
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null && (c1673220tXB = (C1673220tXB) viewModelProviderLIZ2.get(C1673220tXB.class)) != null) {
                C1673830tYA<Boolean> c1673830tYA2 = c1673220tXB.a;
                Boolean bool = Boolean.TRUE;
                c1673830tYA2.setValue(bool);
                c1673220tXB.b.setValue(new Pair<>(bool, bool));
            }
        }
    }
}
