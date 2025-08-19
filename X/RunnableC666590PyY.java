package X;

import android.view.View;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.empty.MultiLinkAudioCommonEmptyMicSeatBasicLayer;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0PyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC666590PyY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MultiLinkAudioCommonEmptyMicSeatBasicLayer a;
    public final /* synthetic */ View b;

    public RunnableC666590PyY(MultiLinkAudioCommonEmptyMicSeatBasicLayer multiLinkAudioCommonEmptyMicSeatBasicLayer, View view) {
        this.a = multiLinkAudioCommonEmptyMicSeatBasicLayer;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C666560PyV c666560PyV = this.a.i;
        if (c666560PyV != null) {
            int width = this.b.getWidth();
            if (c666560PyV.LJ) {
                c666560PyV.LJII = width;
                if (c666560PyV.LIZ()) {
                    UIUtils.updateLayout(c666560PyV.LIZIZ, width, width);
                }
            }
        }
        this.a.LJJII(true);
    }
}
