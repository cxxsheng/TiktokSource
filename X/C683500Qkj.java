package X;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.ScanQRAnimLineScene;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.view.ScanLineView;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683500Qkj extends LogicComponent<InterfaceC684420QmD> implements InterfaceC684420QmD, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C683500Qkj d;
    public final ScanQRAnimLineScene e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC684420QmD
    public final void kN() throws Resources.NotFoundException {
        if (!this.a.isAdded(this.e)) {
            this.a.add(this.c, this.e, "ScanQRAnimLineScene");
        }
        this.a.show(this.e);
    }

    @Override // X.InterfaceC684420QmD
    public final void Jc1() {
        C1106704Ek c1106704Ek;
        AnimatorSet animatorSet;
        ScanQRAnimLineScene scanQRAnimLineScene = this.e;
        ScanLineView scanLineView = scanQRAnimLineScene.e;
        if (scanLineView != null && (c1106704Ek = scanLineView.e) != null && (animatorSet = c1106704Ek.LIZ) != null) {
            animatorSet.cancel();
        }
        ScanLineView scanLineView2 = scanQRAnimLineScene.e;
        if (scanLineView2 != null) {
            scanLineView2.setVisibility(8);
        }
        if (this.a.isAdded(this.e)) {
            this.a.hide(this.e);
        }
    }

    public C683500Qkj(ObjectContainer diContainer, ScanRecordRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.vo__res_0x7f0a8e30;
        this.d = this;
        this.e = new ScanQRAnimLineScene(diContainer);
    }
}
