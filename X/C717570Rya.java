package X;

import Y.AObjectS287S0100000_17;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VEVideoEditorDefaultImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717570Rya extends EditPreviewComponent<InterfaceC706670Rh0> implements InterfaceC706670Rh0 {
    public final C706710Rh4 g2;
    public final C694510R5y<Triple<Float, Float, Float>> p2;
    public final C694510R5y<Pair<Float, Long>> u2;
    public final Lazy v2;

    public C717570Rya() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.x1.observe(this, new AObjectS287S0100000_17(this, 5));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final VEVideoEditor x0() {
        if (this.g2.o == null) {
            return new VEVideoEditorDefaultImpl(this.e.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor());
        }
        return new C717330RyC(this.e.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C717570Rya(ObjectContainer diContainer, C706710Rh4 params) {
        super(diContainer, params, null, 8);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g2 = params;
        this.p2 = new C694510R5y<>();
        this.u2 = new C694510R5y<>();
        new MutableLiveData();
        this.v2 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 69));
    }
}
