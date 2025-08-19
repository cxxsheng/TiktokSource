package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.basicpanel.CreatorFeedbackPanelViewHolder;
import com.ss.android.ugc.aweme.im.service.model.FansDiggInfoResponse;
import java.util.TimeZone;

/* renamed from: X.15aM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20587115aM implements InterfaceC20587015aL<FansDiggInfoResponse> {
    public final /* synthetic */ CreatorFeedbackPanelViewHolder LIZ;

    @Override // X.InterfaceC20587015aL
    public final void onFailure() {
        this.LIZ.LJIIIIZZ().setVisibility(8);
        this.LIZ.LJIILIIL(3, null);
    }

    public C20587115aM(CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder) {
        this.LIZ = creatorFeedbackPanelViewHolder;
    }

    @Override // X.InterfaceC20587015aL
    public final void onSuccess(FansDiggInfoResponse fansDiggInfoResponse) {
        FansDiggInfoResponse fansDiggInfoResponse2 = fansDiggInfoResponse;
        if (fansDiggInfoResponse2 != null) {
            this.LIZ.LJIIIIZZ().setVisibility(8);
            if (!fansDiggInfoResponse2.LJJLIIJ()) {
                Keva keva = C20459714uu.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (((jCurrentTimeMillis - ((TimeZone.getDefault().getRawOffset() + jCurrentTimeMillis) % 86400000)) - C20459714uu.LIZIZ) / 86400000 != 0) {
                    if (fansDiggInfoResponse2.getDiggCount() <= 0) {
                        this.LIZ.LJIILIIL(4, fansDiggInfoResponse2);
                        return;
                    } else {
                        this.LIZ.LJIILIIL(1, fansDiggInfoResponse2);
                        return;
                    }
                }
            }
            this.LIZ.LJIILIIL(2, fansDiggInfoResponse2);
        }
    }
}
