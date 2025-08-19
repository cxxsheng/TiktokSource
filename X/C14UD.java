package X;

import android.util.LruCache;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14UD, reason: invalid class name */
/* loaded from: classes37.dex */
public abstract class C14UD {
    public static final C14UC LIZJ;
    public final String LIZ;
    public final C14UG LIZIZ;

    public abstract C14UG LIZ(String str, String str2);

    /* JADX WARN: Type inference failed for: r0v3, types: [X.14UC] */
    static {
        final int iMaxMemory = (((int) Runtime.getRuntime().maxMemory()) / 1024) / 8;
        LIZJ = new LruCache<String, String>(iMaxMemory) { // from class: X.14UC
            @Override // android.util.LruCache
            public final int sizeOf(String str, String str2) {
                String str3 = str;
                String str4 = str2;
                int length = 0;
                if (str3 == null) {
                    return 0;
                }
                int length2 = str3.length();
                if (str4 != null) {
                    length = str4.length();
                }
                return length + length2;
            }
        };
    }

    public final C14UG LIZIZ(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        return new C14UG(bid, this.LIZ);
    }

    public C14UD(String matcherName) {
        Intrinsics.checkNotNullParameter(matcherName, "matcherName");
        this.LIZ = matcherName;
        String DEFAULT = BidInfo.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.LIZIZ = new C14UG(DEFAULT, "default_bid");
    }
}
