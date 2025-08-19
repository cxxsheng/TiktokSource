package X;

import com.ss.ugc.aweme.ImSocialBaseData;
import com.ss.ugc.aweme.ImSocialRequestType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bF8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970110bF8 {
    public Map<ImSocialRequestType, ImSocialBaseData> LIZ;
    public int LIZIZ;

    public final boolean LIZIZ() {
        int i = this.LIZIZ;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public final ImSocialBaseData LIZ(ImSocialRequestType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Map<ImSocialRequestType, ImSocialBaseData> map = this.LIZ;
        if (map != null) {
            return map.get(type);
        }
        return null;
    }
}
