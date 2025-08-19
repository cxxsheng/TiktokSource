package X;

import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* renamed from: X.16d4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20858716d4 extends AbstractC1321470kNq<ShareCompleteEvent> {
    public C20858716d4() {
        throw null;
    }

    @Override // X.AbstractC1321470kNq, androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        super.onChanged(obj);
    }

    @Override // X.AbstractC1321470kNq
    public final void LIZ(ShareCompleteEvent shareCompleteEvent) {
        SharePackage sharePackage;
        ShareCompleteEvent shareCompleteEvent2 = shareCompleteEvent;
        C1GPY c1gpy = C1GPY.LIZIZ;
        if (!c1gpy.isFeedShareDecoupleOptEnable() && c1gpy.isTaskDoing(shareCompleteEvent2.aid) && (sharePackage = shareCompleteEvent2.sharePackage) != null && c1gpy.showDyliteSocialGold(sharePackage.getExtras())) {
            throw null;
        }
    }
}
