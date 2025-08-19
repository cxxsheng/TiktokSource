package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransAPIVersion;
import com.xiaomi.clientreport.data.Config;
import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755520Tdb {
    public static final int LIZ = DraftTransAPIVersion.TWO.getFlag();

    public static final String LIZIZ(AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        String absolutePath = DraftPathService.Companion.LIZ(awemeDraft).LIZ.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static final float LIZ(Long l) {
        if (l != null) {
            l.longValue();
            return new BigDecimal((l.longValue() * 1.0f) / Config.DEFAULT_MAX_FILE_LENGTH).setScale(1, 4).floatValue();
        }
        return 0.0f;
    }
}
