package X;

import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.0pYO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520210pYO {
    public Pattern LIZ;
    public PermissionGroup LIZIZ;
    public List<String> LIZJ;
    public List<String> LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteConfig{pattern=");
        sb.append(this.LIZ);
        sb.append(", permissionGroup=");
        sb.append(this.LIZIZ);
        sb.append(", includedMethods=");
        sb.append(this.LIZJ);
        sb.append(", excludedMethods=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
