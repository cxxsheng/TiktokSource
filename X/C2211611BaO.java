package X;

import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.bean.MediaInfo;
import com.byted.cast.common.bean.StatusInfo;
import com.byted.cast.common.source.ServiceInfo;
import com.ss.cast.command.bean.impl.request.GetStatusInfoRequest;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1BaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211611BaO implements IResultListener {
    public final /* synthetic */ IResultListener LIZ;
    public final /* synthetic */ ServiceInfo LIZIZ;
    public final /* synthetic */ AbstractC2211781Baf LIZJ;

    @Override // com.byted.cast.common.api.IResultListener
    public final void onSuccess() {
    }

    @Override // com.byted.cast.common.api.IResultListener
    public final void onSuccess(Object obj) {
        String string;
        if (!(obj instanceof MediaInfo)) {
            this.LIZ.onFail(31000004, " is not media info");
            return;
        }
        final MediaInfo mediaInfo = (MediaInfo) obj;
        if (this.LIZIZ != null) {
            string = UUID.randomUUID().toString();
        } else {
            string = null;
        }
        GetStatusInfoRequest getStatusInfoRequest = new GetStatusInfoRequest(string);
        IResultListener iResultListener = new IResultListener() { // from class: X.1BaP
            @Override // com.byted.cast.common.api.IResultListener
            public final void onSuccess() {
            }

            @Override // com.byted.cast.common.api.IResultListener
            public final void onSuccess(Object obj2) {
                if (!(obj2 instanceof StatusInfo)) {
                    this.LIZIZ.LIZ.onFail(31000003, " is not status info");
                    return;
                }
                StatusInfo statusInfo = (StatusInfo) obj2;
                statusInfo.setMediaInfo(mediaInfo);
                this.LIZIZ.LIZ.onSuccess(statusInfo);
            }

            @Override // com.byted.cast.common.api.IResultListener
            public final void onFail(int i, String str) {
                this.LIZIZ.LIZ.onFail(i, str);
            }
        };
        ServiceInfo serviceInfo = this.LIZIZ;
        if (serviceInfo != null) {
            C2211511BaE c2211511BaE = new C2211511BaE(getStatusInfoRequest, iResultListener);
            c2211511BaE.LIZJ = serviceInfo;
            ((ConcurrentHashMap) this.LIZJ.LJIJ).put(string, c2211511BaE);
            this.LIZJ.LJIILJJIL(string);
            this.LIZJ.LJIIL(this.LIZIZ, getStatusInfoRequest, false);
            return;
        }
        this.LIZJ.LJIILIIL(getStatusInfoRequest, iResultListener);
    }

    @Override // com.byted.cast.common.api.IResultListener
    public final void onFail(int i, String str) {
        this.LIZ.onFail(i, str);
    }

    public C2211611BaO(C2211651BaS c2211651BaS, IResultListener iResultListener, ServiceInfo serviceInfo) {
        this.LIZJ = c2211651BaS;
        this.LIZ = iResultListener;
        this.LIZIZ = serviceInfo;
    }
}
