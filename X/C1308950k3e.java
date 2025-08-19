package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SharePressGuideEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308950k3e extends AbstractC1308970k3g {
    public final String LIZ = "teen_share_press_guide_repo";
    public final String LIZIZ = "teen_share_press_guide_key";
    public final int LIZJ = 5000;

    @Override // X.AbstractC1308970k3g
    public final void LIZ() {
        Keva.getRepo(this.LIZ).storeBoolean(this.LIZIZ, false);
    }

    @Override // X.AbstractC1308970k3g
    public final boolean LIZIZ(long j, long j2, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (j2 - j > this.LIZJ) {
            return false;
        }
        EventBusWrapper.post(new SharePressGuideEvent(aid));
        C2337808z7.LIZ.add(-1);
        LIZ();
        return true;
    }
}
