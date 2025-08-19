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

/* renamed from: X.0Ryb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717580Ryb extends EditPreviewComponent<InterfaceC706690Rh2> implements InterfaceC706690Rh2 {
    public final C706720Rh5 g2;
    public final C694510R5y<Triple<Float, Float, Float>> p2;
    public final C694510R5y<Pair<Float, Long>> u2;
    public final Lazy v2;

    public C717580Ryb() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.x1.observe(this, new AObjectS287S0100000_17(this, 6));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final VEVideoEditor x0() {
        if (this.g2.o == null) {
            return new VEVideoEditorDefaultImpl(this.e.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor());
        }
        return new C717380RyH(this.e.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C717580Ryb(ObjectContainer diContainer, C706720Rh5 params) {
        super(diContainer, params, null, 8);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g2 = params;
        this.p2 = new C694510R5y<>();
        this.u2 = new C694510R5y<>();
        new MutableLiveData();
        this.v2 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 70));
    }
}
