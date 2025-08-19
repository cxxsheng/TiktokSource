package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import kotlin.coroutines.Continuation;

/* renamed from: X.0hED, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200180hED {
    /* JADX WARN: Multi-variable type inference failed */
    public static Object LIZ(SearchAiApi.RealApi realApi, long j, long j2, int i, String str, String str2, String str3, Continuation continuation, int i2) {
        int i3;
        int i4;
        int i5;
        String str4 = str2;
        String str5 = str;
        int i6 = 0;
        if ((i2 & 8) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        if ((i2 & 16) != 0) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        String str6 = "";
        if ((i2 & 64) != 0) {
            str4 = "";
        }
        if ((i2 & 128) == 0) {
            str6 = str3;
        }
        if ((i2 & 256) != 0) {
            i5 = C942103fU.LIZ;
        } else {
            i5 = 0;
        }
        if ((i2 & 512) != 0) {
            i6 = 10485760;
        }
        return realApi.getAiHistory(j, j2, i, i3, i4, str5, str4, str6, i5, i6, continuation);
    }
}
