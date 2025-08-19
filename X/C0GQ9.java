package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0GQ9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQ9 extends AbstractC678440QcZ {
    public final Activity c;
    public final ShortVideoContext d;
    public final TransmitHandler e;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "AIGCUgcFusionPageCameraFlowControl";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.CAMERA;
    }

    public C0GQ9(FragmentActivity activity, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.c = activity;
        this.d = shortVideoContext;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AigcUgcFusionAlbumEnterCameraFlowControl_<init>_mainThreadHandler");
        this.e = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, final IFlowResultCallback callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C417920GKd.LJI("AigcUgcFusionAlbum", "processFlow");
        if (this.a.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            final String str = this.a;
            this.a = "";
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processFlow 1 photoPath:");
            sb.append(this.a);
            C417920GKd.LJI("AigcUgcFusionAlbum", StringBuilderCache.release(sb));
            final Ref.IntRef intRef = new Ref.IntRef();
            this.e.post(new Runnable() { // from class: X.0GQ8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (intRef.element > 2) {
                        C417920GKd.LJI("AigcUgcFusionAlbum", "processFlow , retry times max");
                        IFlowResultCallback iFlowResultCallback = callback;
                        String shootWay = this.d.getEditReportModel().getShootWay();
                        this.getClass();
                        FlowPage flowPage = FlowPage.CAMERA;
                        this.getClass();
                        IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback, shootWay, flowPage, "AIGCUgcFusionPageCameraFlowControl", false, -1, null, null, 64, null);
                        return;
                    }
                    if (FileUtils.LIZ(str)) {
                        C417920GKd.LJI("AigcUgcFusionAlbum", "processFlow ,photo exist, start checkout image");
                        C0GQ9 c0gq9 = this;
                        String str2 = str;
                        IFlowResultCallback iFlowResultCallback2 = callback;
                        c0gq9.getClass();
                        AIGCUgcFusionChecker.LIZIZ(c0gq9.c, CollectionsKt__CollectionsKt.mutableListOf(str2), new ALambdaS893S0100000_9(c0gq9, 307), new ALambdaS585S0200000_9(iFlowResultCallback2, c0gq9, 4));
                        return;
                    }
                    C417920GKd.LJI("AigcUgcFusionAlbum", "processFlow,photo not exist, retry");
                    intRef.element++;
                    this.e.postDelayed(this, 50L);
                }
            });
        } else {
            C417920GKd.LJI("AigcUgcFusionAlbum", "processFlow 2");
            IFlowResultCallback.DefaultImpls.onResult$default(callback, this.d.getEditReportModel().getShootWay(), FlowPage.CAMERA, "AIGCUgcFusionPageCameraFlowControl", false, -1, null, null, 64, null);
        }
        this.b = "";
        return true;
    }
}
