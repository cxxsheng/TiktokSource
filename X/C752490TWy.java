package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0TWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752490TWy {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final MagicReportData LIZ(Uri uri) {
        String queryParameter = null;
        String queryParameter2 = null;
        MagicReportData magicReportData = new MagicReportData(null, null, null);
        String queryParameter3 = null;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("magic3_compid");
        }
        magicReportData.setMagicCompid(queryParameter);
        if (uri != null) {
            queryParameter2 = uri.getQueryParameter("magic3_source");
        }
        magicReportData.setMagicSource(queryParameter2);
        if (uri != null) {
            queryParameter3 = uri.getQueryParameter("magic3_activityId");
        }
        magicReportData.setMagicActivityId(queryParameter3);
        return magicReportData;
    }

    @JvmStatic
    public static final HashMap<String, String> LIZIZ(MagicReportData magicReportData) {
        HashMap<String, String> map = new HashMap<>();
        if (magicReportData != null) {
            String magicCompid = magicReportData.getMagicCompid();
            if (magicCompid != null) {
                map.put("magic3_compid", magicCompid);
            }
            String magicSource = magicReportData.getMagicSource();
            if (magicSource != null) {
                map.put("magic3_source", magicSource);
            }
            String magicActivityId = magicReportData.getMagicActivityId();
            if (magicActivityId != null) {
                map.put("magic3_activityId", magicActivityId);
            }
        }
        return map;
    }
}
