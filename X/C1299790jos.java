package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.request.ApplyCouponScene;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0jos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299790jos implements InterfaceC1694420u5N {
    public final /* synthetic */ Ref.ObjectRef<String> LIZ;
    public final /* synthetic */ PlayletVideoPlayActivity LIZIZ;

    @Override // X.InterfaceC1694420u5N
    public final void onClose() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Popup_ initPopupInfo ready show shareTicket:");
        sb.append(this.LIZ.element);
        ALog.e("playlet_video", StringBuilderCache.release(sb));
        InterfaceC1297420jl3 interfaceC1297420jl3 = this.LIZIZ.P1;
        if (interfaceC1297420jl3 != null) {
            interfaceC1297420jl3.LIZIZ(ApplyCouponScene.SeriesAwemeEnter, Boolean.TRUE, ApplyCouponScene.SeriesAwemeLeave);
        }
    }

    public C1299790jos(Ref.ObjectRef<String> objectRef, PlayletVideoPlayActivity playletVideoPlayActivity) {
        this.LIZ = objectRef;
        this.LIZIZ = playletVideoPlayActivity;
    }
}
