package X;

import Y.AObjectS338S0200000_33;
import Y.AObjectS512S0100000_33;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;

/* renamed from: X.0tT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1670670tT4 extends AbstractC1321470kNq<C1672530tW4> {
    public final /* synthetic */ TagLayout a;
    public final /* synthetic */ C2253651D2q b;

    @Override // X.AbstractC1321470kNq
    public final void LIZ(C1672530tW4 c1672530tW4) {
        C1672530tW4 c1672530tW42 = c1672530tW4;
        VideoItemParams videoItemParams = this.b.k;
        if (videoItemParams != null && videoItemParams.LJJJJIZL() && !C19452010wl.LIZIZ.LIZLLL().LJ()) {
            return;
        }
        UrlModel urlModelLJJLIIIJLJLI = c1672530tW42.LIZ.LJJLIIIJLJLI();
        if (SharePrefCache.inst().getIsPrivateAvailable().getCache().booleanValue() && urlModelLJJLIIIJLJLI != null && !CollectionUtils.isEmpty(urlModelLJJLIIIJLJLI.getUrlList())) {
            this.b.b.LJJ(new AObjectS338S0200000_33(this.a, this, 3));
        } else {
            this.b.b.LJJ(new AObjectS512S0100000_33(this.a, 9));
        }
    }

    public C1670670tT4(C2253651D2q c2253651D2q, TagLayout tagLayout) {
        this.b = c2253651D2q;
        this.a = tagLayout;
    }
}
