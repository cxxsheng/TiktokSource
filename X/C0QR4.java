package X;

import Y.AObjectS280S0100000_4;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordZoomValueTextView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QR4, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QR4 extends Scene {
    public final C705340Rer<Pair<Integer, Float>> a;
    public RecordZoomValueTextView b;

    public C0QR4(C705340Rer<Pair<Integer, Float>> satCameraState) {
        Intrinsics.checkNotNullParameter(satCameraState, "satCameraState");
        this.a = satCameraState;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.vpv);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.b = (RecordZoomValueTextView) viewRequireViewById;
        this.a.observe(C0R66.LJIIIZ(this, SceneExtensionsKt.LJ(this)), new AObjectS280S0100000_4(this, 4));
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d444f, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
