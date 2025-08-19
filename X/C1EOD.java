package X;

import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1EOD, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EOD implements C1EOL {
    public final /* synthetic */ C1EOA LIZ;

    public C1EOD(C1EOA c1eoa) {
        this.LIZ = c1eoa;
    }

    public final String LIZ(boolean z) {
        String str;
        C1EOG c1eog = this.LIZ.v;
        if (c1eog != null) {
            return c1eog.Bx(z);
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str2 = "";
        if (filter == null) {
            return "";
        }
        if (!filter.getMap().containsKey("enter_from_merge")) {
            str = "";
        } else {
            str = filter.getMap().get("enter_from_merge");
        }
        if (filter.getMap().containsKey("enter_method")) {
            str2 = filter.getMap().get("enter_method");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
