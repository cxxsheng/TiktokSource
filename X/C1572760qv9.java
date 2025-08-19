package X;

import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import java.io.IOException;

/* renamed from: X.0qv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1572760qv9 implements InterfaceC969430bE2<String> {
    public final /* synthetic */ C1572750qv8 LIZ;

    public final Object LIZ() throws IOException {
        if (!this.LIZ.d.booleanValue()) {
            String str = this.LIZ.c;
            String str2 = C939270aRO.LIZ;
            if (NetworkUtils.isNetworkAvailable(ApplicationHolder.getApplication())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C939270aRO.LIZ);
                sb.append("?zhima_token=");
                sb.append(str);
                return NetworkUtils.executeGet(0, StringBuilderCache.release(sb));
            }
            throw new IOException();
        }
        return null;
    }

    public C1572760qv9(C1572750qv8 c1572750qv8) {
        this.LIZ = c1572750qv8;
    }
}
