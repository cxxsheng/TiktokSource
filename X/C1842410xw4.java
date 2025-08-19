package X;

import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0xw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842410xw4 implements Callback<RelationPanelData> {
    public volatile boolean LIZ;
    public final /* synthetic */ Callback<RelationPanelData> LIZIZ;

    public C1842410xw4(Callback<RelationPanelData> callback) {
        this.LIZIZ = callback;
    }

    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
    public final void run(RelationPanelData relationPanelData) {
        if (!this.LIZ) {
            Callback<RelationPanelData> callback = this.LIZIZ;
            if (callback != null) {
                callback.run(relationPanelData);
            }
            this.LIZ = true;
            return;
        }
        IMLog.i("CreateGroupAndShareSelectFragment", "Callback has been invoked");
    }
}
