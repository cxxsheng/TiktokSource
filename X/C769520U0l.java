package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.NewCoverEditRootScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ClipEditPreviewScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769520U0l extends LogicComponent<PreviewApiComponent> implements InterfaceC680210QfQ, PreviewApiComponent {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C769520U0l c;
    public final Lazy d;
    public final MutableLiveData e;

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final MutableLiveData Yc() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final MutableLiveData Bv0() {
        return s0().u;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void cc0() {
        s0().cc0();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void i00() {
        s0().i00();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final MutableLiveData lN0() {
        return s0().f12463t;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void xG() {
        s0().xG();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final RectF PS() {
        return s0().PS();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final int Ym0() {
        return s0().Ym0();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final List<Float> Zr() {
        return s0().Zr();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final InterfaceC769530U0m lx() {
        return s0().LLJLIL();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final C0U1U pc1() {
        return s0().pc1();
    }

    public final ClipEditPreviewScene s0() {
        return (ClipEditPreviewScene) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final float[] xC() {
        return s0().xC();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id.tym, s0(), "preview_scene");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void gN(boolean z) {
        s0().gN(z);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void Fv0(Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        s0().Fv0(callback);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void MX(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        s0().MX(bitmap);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void Tq(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        s0().Tq(bitmap);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void rA(int i, int i2) {
        s0().rA(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void O30(RectF rectF, boolean z) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        s0().O30(rectF, z);
    }

    public C769520U0l(NewCoverEditRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = this;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 72));
        this.e = s0().c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void Uh0(String mediaId, String templateId, List layerInfo, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        s0().Uh0(mediaId, templateId, layerInfo, function1, z);
    }
}
