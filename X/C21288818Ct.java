package X;

import android.net.Uri;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("china_music_lynx_schema")
/* renamed from: X.18Ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21288818Ct {
    public static final C21288818Ct LIZ = new C21288818Ct();
    public static final C21288918Cu LIZIZ;
    public static final String LIZJ;

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("need_personal_recommend=");
        sb.append(ComplianceServiceProvider.businessService().isPersonalRecommendOn() ? 1 : 0);
        return StringBuilderCache.release(sb);
    }

    static {
        C21288918Cu c21288918Cu = new C21288918Cu();
        c21288918Cu.LIZLLL(C21289018Cv.LIZJ);
        c21288918Cu.LJFF();
        c21288918Cu.LJ(new C21289318Cy());
        LIZIZ = c21288918Cu;
        LIZJ = "need_personal_recommend";
    }

    public static C21288918Cu LIZIZ() {
        C21289018Cv c21289018CvLIZ;
        String strLIZ;
        String strLIZ2 = null;
        C21288918Cu c21288918Cu = (C21288918Cu) SettingsManager.getInstance().getValueSafely("china_music_lynx_schema", C21288918Cu.class, null);
        if (c21288918Cu != null && (c21289018CvLIZ = c21288918Cu.LIZ()) != null && c21289018CvLIZ.LIZ() != null) {
            C21289018Cv c21289018CvLIZ2 = c21288918Cu.LIZ();
            if (c21289018CvLIZ2 != null) {
                strLIZ = c21289018CvLIZ2.LIZ();
            } else {
                strLIZ = null;
            }
            Uri uri = Uri.parse(strLIZ);
            String str = LIZJ;
            if (uri.getQueryParameter(str) != null) {
                C21289018Cv c21289018CvLIZ3 = c21288918Cu.LIZ();
                if (c21289018CvLIZ3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    C21288818Ct c21288818Ct = LIZ;
                    Intrinsics.checkNotNull(uri);
                    c21288818Ct.getClass();
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    for (String str2 : uri.getQueryParameterNames()) {
                        if (!Intrinsics.areEqual(str2, str)) {
                            builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                        }
                    }
                    String string = builderClearQuery.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb.append(string);
                    sb.append('&');
                    LIZ.getClass();
                    sb.append(LIZ());
                    c21289018CvLIZ3.LIZIZ(StringBuilderCache.release(sb));
                }
            } else {
                C21289018Cv c21289018CvLIZ4 = c21288918Cu.LIZ();
                if (c21289018CvLIZ4 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    C21289018Cv c21289018CvLIZ5 = c21288918Cu.LIZ();
                    if (c21289018CvLIZ5 != null) {
                        strLIZ2 = c21289018CvLIZ5.LIZ();
                    }
                    sb2.append(strLIZ2);
                    sb2.append('&');
                    LIZ.getClass();
                    sb2.append(LIZ());
                    c21289018CvLIZ4.LIZIZ(StringBuilderCache.release(sb2));
                    return c21288918Cu;
                }
            }
            return c21288918Cu;
        }
        return LIZIZ;
    }
}
