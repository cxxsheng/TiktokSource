package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0YjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886510YjO {
    @JvmStatic
    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg: ");
        sb.append(msg);
        C1181120gjT.LIZLLL("popular_recommend", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZ(int i, Integer num, String str, String str2) {
        String str3;
        String strRelease;
        SearchCommonMobParam searchCommonMobParamLIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
            str3 = searchCommonMobParamLIZ.LIZ;
        } else {
            str3 = null;
        }
        switch (i) {
            case 2:
                strRelease = "intercepted by server";
                break;
            case 3:
                strRelease = "intercepted by libra";
                break;
            case 4:
                strRelease = "intercepted by card";
                break;
            case 5:
                strRelease = "request param is incomplete";
                break;
            case 6:
                strRelease = "response is null";
                break;
            case 7:
                strRelease = "request has error";
                break;
            case 8:
                strRelease = "request has canceled";
                break;
            case 9:
                strRelease = "hit mask word";
                break;
            case 10:
                strRelease = "span count <= 0";
                break;
            case 11:
                strRelease = "words size < 2";
                break;
            default:
                strRelease = "unknown error";
                break;
        }
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(": ");
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("popular recommend show failed, docType: ");
        sb2.append(num);
        sb2.append(", awemeId: ");
        sb2.append(str);
        sb2.append(", searchId: ");
        sb2.append(str3);
        sb2.append(", reason: ");
        sb2.append(strRelease);
        C1181120gjT.LIZJ("popular_recommend", StringBuilderCache.release(sb2), null);
    }
}
