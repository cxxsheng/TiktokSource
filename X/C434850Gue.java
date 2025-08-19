package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Gue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434850Gue {
    public final String LIZ;
    public final List<String> LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\"");
        sb.append(this.LIZ);
        sb.append("\":[");
        String strRelease = StringBuilderCache.release(sb);
        if (this.LIZIZ != null) {
            for (int i = 0; i < ((ArrayList) this.LIZIZ).size(); i++) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("\"");
                sb2.append((String) ((ArrayList) this.LIZIZ).get(i));
                sb2.append("\"");
                strRelease = StringBuilderCache.release(sb2);
                if (i != ((ArrayList) this.LIZIZ).size() - 1) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    strRelease = StringBuilderCache.release(sb3);
                }
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("]");
        return StringBuilderCache.release(sb4);
    }

    public C434850Gue(String str, List list) {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZ = str;
        if (list != null) {
            arrayList.addAll(list);
        }
    }
}
