package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.147d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202550147d extends C202556147j {
    public Map<Integer, FeedShareAwemeSimpleInfo> LIZLLL = new TreeMap();
    public int LJ = -1;
    public List<FeedShareAwemeSimpleInfo> LJFF = new ArrayList();

    @Override // X.C202556147j
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(",awemeIds:");
        sb.append(this.LIZLLL);
        sb.append(", nextRequestPosition:");
        sb.append(this.LJ);
        sb.append(",nextRequestAwemeIds:");
        sb.append(this.LJFF);
        sb.append(",requestHostAwemeList:");
        sb.append(false);
        return StringBuilderCache.release(sb);
    }
}
