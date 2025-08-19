package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.ScanGuideScene;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.SearchScanSampleImageGuide;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684580QmT extends LogicComponent<InterfaceC692980R0b> implements InterfaceC680210QfQ, InterfaceC692980R0b {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public ScanGuideScene c;
    public volatile boolean d;
    public final Lazy e;
    public final Lazy f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC692980R0b
    public final boolean ta1() {
        return this.d;
    }

    @Override // X.InterfaceC692980R0b
    public final boolean Dq() {
        if (C2317371Fga.LJJIII.LJLJJLL().isEnable() && ((Boolean) SearchScanSampleImageGuide.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC692980R0b
    public final void uf() {
        ScanGuideScene scanGuideScene = this.c;
        if (scanGuideScene != null && this.a.isAdded(scanGuideScene)) {
            this.a.remove(scanGuideScene);
            this.d = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            super.onCreate()
            kotlin.Lazy r0 = r5.f
            java.lang.Object r3 = r0.getValue()
            X.0QmU r3 = (X.C684590QmU) r3
            r4 = 0
            if (r3 == 0) goto L36
            kotlin.Lazy r0 = r5.e
            java.lang.Object r2 = r0.getValue()
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2
            if (r2 == 0) goto L36
            java.lang.String r0 = "version"
            int r1 = r2.getInt(r0, r4)
            int r0 = r3.LIZLLL()
            if (r1 > r0) goto L36
            int r0 = r3.LIZLLL()
            if (r1 != r0) goto L3a
            java.lang.String r0 = "show_times"
            int r1 = r2.getInt(r0, r4)
            int r0 = r3.LIZ()
            if (r1 < r0) goto L3a
        L36:
            r4 = 1
        L37:
            r5.d = r4
            return
        L3a:
            kotlin.Lazy r0 = r5.f
            java.lang.Object r0 = r0.getValue()
            X.0QmU r0 = (X.C684590QmU) r0
            if (r0 == 0) goto L36
            java.util.Map r2 = r0.LIZJ()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.shortvideo.scan.scanguide.SearchScanSampleImageGuide.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r1 = r2.get(r1)
            X.0G2U r1 = (X.C0G2U) r1
            if (r1 == 0) goto L36
            com.ss.android.ugc.aweme.shortvideo.scan.scanguide.ScanGuideScene r3 = new com.ss.android.ugc.aweme.shortvideo.scan.scanguide.ScanGuideScene
            com.bytedance.objectcontainer.ObjectContainer r0 = r5.b
            r3.<init>(r0, r1)
            r5.c = r3
            X.1Dts r0 = r5.a
            boolean r0 = r0.isAdded(r3)
            if (r0 != 0) goto L76
            X.1Dts r2 = r5.a
            r1 = 2131398189(0x7f0a8e2d, float:1.8417168E38)
            java.lang.String r0 = "ScanSampleGuide"
            r2.add(r1, r3, r0)
        L76:
            X.1Dts r0 = r5.a
            r0.show(r3)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C684580QmT.onCreate():void");
    }

    public C684580QmT(ScanRecordRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(588));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(587));
    }
}
