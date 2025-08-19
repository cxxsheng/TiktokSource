package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.audio_metrics_api.FeedAudioMetricsHelper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* renamed from: X.13L9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13L9 implements InterfaceC20065613Wh {
    public final WeakReference<IBaseListFragmentPanel> LIZ;
    public final String LIZIZ;
    public final FeedAudioMetricsHelper LIZJ = FeedAudioMetricsHelper.CC.getFeedAudioMetricsHelper();

    @Override // X.InterfaceC20065613Wh
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC20065613Wh
    public final void LIZJ(String str) {
        this.LIZJ.checkAudioCloseAndReport(str);
    }

    @Override // X.InterfaceC20065613Wh
    public final boolean LIZ(String str) {
        IFeedViewHolder viewHolderByAwemeId;
        Aweme aweme;
        IBaseListFragmentPanel iBaseListFragmentPanel = this.LIZ.get();
        Aweme aweme2 = null;
        if (iBaseListFragmentPanel != null && !TextUtils.isEmpty(str) && (viewHolderByAwemeId = iBaseListFragmentPanel.getViewHolderByAwemeId(str)) != null && (aweme = viewHolderByAwemeId.getAweme()) != null) {
            aweme2 = aweme;
        }
        return this.LIZJ.checkSwitchOpenOnce(aweme2);
    }

    public C13L9(IBaseListFragmentPanel iBaseListFragmentPanel, String str) {
        this.LIZ = new WeakReference<>(iBaseListFragmentPanel);
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC20065613Wh
    public final void LJ(String str, ByteBuffer[] byteBufferArr, int i, long j) {
        this.LIZJ.checkAudioProcess(str, byteBufferArr, i, j);
    }

    @Override // X.InterfaceC20065613Wh
    public final void LIZIZ(int i, int i2, int i3, int i4, String str) {
        IFeedViewHolder viewHolderByAwemeId;
        Aweme aweme;
        IBaseListFragmentPanel iBaseListFragmentPanel = this.LIZ.get();
        if (iBaseListFragmentPanel == null || (viewHolderByAwemeId = iBaseListFragmentPanel.getViewHolderByAwemeId(str)) == null || (aweme = viewHolderByAwemeId.getAweme()) == null) {
            return;
        }
        this.LIZJ.checkAudioOpen(i, i2, i3, i4, aweme, this.LIZIZ);
    }
}
