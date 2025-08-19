package X;

import androidx.core.util.Pools;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ga3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175280ga3 {
    public TabFeedModel LIZ;
    public int LIZIZ;
    public float LIZJ;

    static {
        new Pools.SynchronizedPool(10);
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabFeedConfig(tabFeedModel=");
        TabFeedModel tabFeedModel = this.LIZ;
        if (tabFeedModel != null) {
            str = tabFeedModel.tabType;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", currentState=");
        sb.append(this.LIZIZ);
        sb.append(", percent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(TabFeedModel tabFeedModel, int i, float f) {
        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
        this.LIZ = tabFeedModel;
        this.LIZIZ = i;
        this.LIZJ = f;
    }
}
