package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;

/* renamed from: X.0T4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745100T4n {
    public static EventJsonBuilder LIZ(SynthetiseResult synthetiseResult) {
        if (synthetiseResult == null) {
            return new EventJsonBuilder();
        }
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("is_fast_import", Boolean.valueOf(synthetiseResult.isFastImport));
        eventJsonBuilder.addValuePair("support_max_resolution", synthetiseResult.fastImportResolution);
        eventJsonBuilder.addValuePair("is_new_framework", Boolean.valueOf(synthetiseResult.isNewFramework));
        eventJsonBuilder.addValuePair("has_subtitle", Boolean.valueOf(synthetiseResult.hasSubtitle));
        eventJsonBuilder.addValuePair("segment_count", Integer.valueOf(synthetiseResult.segmentCount));
        return eventJsonBuilder;
    }
}
