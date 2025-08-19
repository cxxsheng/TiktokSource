package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchPopInfo;

/* renamed from: X.16cR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20854816cR {
    public final /* synthetic */ C20854516cO LIZ;

    public C20854816cR(C20854516cO c20854516cO) {
        this.LIZ = c20854516cO;
    }

    public final void LIZ(String str) {
        String popName;
        C20854516cO c20854516cO = this.LIZ;
        C856600XcF stateWrapper = c20854516cO.getStateWrapper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popName=");
        SearchPopInfo searchPopInfoLJFF = this.LIZ.LJFF();
        if (searchPopInfoLJFF != null) {
            popName = searchPopInfoLJFF.getPopName();
        } else {
            popName = null;
        }
        sb.append(popName);
        sb.append(": poiCouponLoadCallback onFailed, ");
        sb.append(str);
        c20854516cO.LJI(stateWrapper, StringBuilderCache.release(sb));
    }
}
