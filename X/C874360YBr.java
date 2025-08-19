package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874360YBr extends AbstractC1331410kds<Aweme> {
    public final DuxTextView f;
    public final DuxImageView g;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        Video video = ((Aweme) this.a).getVideo();
        if (video == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(video.getCover()));
        int[] iArrLIZ = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
        if (iArrLIZ != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.callerId("VisitorProfileAwemeViewHolder");
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C874360YBr(View itemView, Function2<? super View, ? super Aweme, Unit> function2) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4vt_res_0x7f0ac818);
        this.g = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4vv_res_0x7f0ac81a);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4vs_res_0x7f0ac817);
        this.b = smartImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS16S0200000_2(function2, this, 1218));
    }
}
