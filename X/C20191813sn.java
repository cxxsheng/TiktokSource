package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20191813sn {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RouteTabId(tabId='");
        sb.append(this.LIZ);
        sb.append("', topTabFeedListType=");
        sb.append(this.LIZIZ);
        sb.append(", bottomTabTag='");
        sb.append(this.LIZJ);
        sb.append("', xtabChannelName='");
        sb.append(this.LIZLLL);
        sb.append("', eventType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20191813sn(String tabId, int i, String bottomTabTag, String xtabChannelName, String str) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bottomTabTag, "bottomTabTag");
        Intrinsics.checkNotNullParameter(xtabChannelName, "xtabChannelName");
        this.LIZ = tabId;
        this.LIZIZ = i;
        this.LIZJ = bottomTabTag;
        this.LIZLLL = xtabChannelName;
        this.LJ = str;
    }

    public /* synthetic */ C20191813sn(String str, int i, String str2, String str3, String str4, int i2) {
        this(str, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? "" : str2, (i2 & 8) == 0 ? str3 : "", (i2 & 16) != 0 ? null : str4);
    }
}
