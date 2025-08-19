package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.scan.record.question.ScanNetLineScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683490Qki extends LogicComponent<InterfaceC683510Qkk> implements InterfaceC683510Qkk, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C683490Qki d;
    public final ScanNetLineScene e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC683510Qkk
    public final void f81(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.a.isAdded(this.e)) {
                this.a.add(this.c, this.e, "ScanNetLineScene");
            }
            this.a.show(this.e);
        } else {
            if (!this.a.isAdded(this.e)) {
                return;
            }
            this.a.hide(this.e);
        }
    }

    public C683490Qki(ObjectContainer diContainer, ScanRecordRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.vo8;
        this.d = this;
        this.e = new ScanNetLineScene(diContainer);
    }
}
