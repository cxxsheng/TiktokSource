package X;

import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422170GaC {
    public static void LIZ(ShortVideoContext shortVideoContext, String customEventName) {
        BizData bizData;
        BizDataSchemaCompat bizDataSchemaCompat;
        Map<String, Map<String, String>> composerMob;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(customEventName, "customEventName");
        Creation creation = shortVideoContext.U6;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get(customEventName)) != null) {
            CreativeMonitorExperiment.LJII(customEventName, new ALambdaS232S0300000_9(shortVideoContext, (ShortVideoContext) null, map, (Map<String, String>) 103));
        }
    }
}
