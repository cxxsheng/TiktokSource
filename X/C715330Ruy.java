package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VECommonCallback;
import dmt.av.video.editorfactory.VEVideoEditor;

/* renamed from: X.0Ruy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715330Ruy implements VECommonCallback {
    public final /* synthetic */ VEVideoEditor LIZ;

    public C715330Ruy(VEVideoEditor vEVideoEditor) {
        this.LIZ = vEVideoEditor;
    }

    @Override // com.ss.android.vesdk.VECommonCallback
    public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
        VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
    }

    @Override // com.ss.android.vesdk.VECommonCallback
    public final void onCallback(int i, int i2, float f, String str) {
        FilterBean filterBean;
        if (i == 4143 && (filterBean = this.LIZ.LJJIII) != null && C1369560ldP.LJ(filterBean)) {
            VEVideoEditor vEVideoEditor = this.LIZ;
            if (vEVideoEditor.LJIILL == null) {
                HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this.LIZ.LJIJ);
                QmiHandler.setName2(handlerC285110Azi, "VEVideoEditor$setComposerFilterInCallBack$composerFilterAppendCallback$1_onCallback_mHandler");
                vEVideoEditor.LJIILL = handlerC285110Azi;
            }
            final VEVideoEditor vEVideoEditor2 = this.LIZ;
            HandlerC285110Azi handlerC285110Azi2 = vEVideoEditor2.LJIILL;
            if (handlerC285110Azi2 != null) {
                handlerC285110Azi2.post(new Runnable() { // from class: X.0Ruv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        vEVideoEditor2.LJJIIJ();
                    }
                });
            }
        }
    }
}
