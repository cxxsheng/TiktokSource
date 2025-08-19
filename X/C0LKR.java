package X;

import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.ThreadInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LKR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LKR {
    public final int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public ThreadInfo LJ;
    public String LJFF;
    public EnterChatParamsV2.BusinessExtra LJIIIIZZ;
    public String LJI = "";
    public String LJII = "";
    public final Map<String, String> LJIIIZ = new LinkedHashMap();

    public final EnterChatParamsV2 LIZ() {
        int i = this.LIZ;
        String str = this.LIZIZ;
        String str2 = this.LIZJ;
        String str3 = this.LIZLLL;
        ThreadInfo threadInfo = this.LJ;
        String str4 = this.LJFF;
        String str5 = this.LJI;
        String str6 = this.LJII;
        EnterChatParamsV2.BusinessExtra businessExtra = this.LJIIIIZZ;
        if (businessExtra == null) {
            businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        }
        return new EnterChatParamsV2(i, str, str2, str3, str4, threadInfo, str5, str6, businessExtra, this.LJIIIZ, null);
    }

    public final void LIZIZ(Map mobExtra) {
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        this.LJIIIZ.putAll(mobExtra);
    }

    public C0LKR(int i) {
        this.LIZ = i;
    }
}
