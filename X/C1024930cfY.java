package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0cfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024930cfY {
    public static final C1024930cfY LIZ = new C1024930cfY();
    public static final TransmitHandler LIZIZ;
    public static final HashMap<String, C1023960cdz> LIZJ;
    public static final HashSet<String> LIZLLL;
    public static final HashSet<String> LJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RecommendDuplicateConsumptionHelper_<clinit>_mHandler");
        LIZIZ = transmitHandler;
        LIZJ = new HashMap<>();
        LIZLLL = new HashSet<>();
        LJ = new HashSet<>();
    }

    public static void LIZIZ(Aweme aweme, String str) {
        C1023940cdx.LIZ.getClass();
        if (C1023940cdx.LIZIZ && C170400eJ.LIZ && TextUtils.equals(str, "homepage_hot")) {
            String aid = aweme.getAid();
            if (aid != null) {
                LIZLLL.add(aid);
            }
            if (CollectionsKt___CollectionsKt.contains(LJ, aweme.getAid())) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("aid", aweme.getAid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_feed_duplicate_again_consume", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.data.repeat.RecommendDuplicateConsumptionHelper", "com.ss.android.ugc.aweme.feed.data.repeat.RecommendDuplicateConsumptionHelper", "recordRecommendAlreadyConsumeAid", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final X.InterfaceC1659530tB6 r11, final java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1024930cfY.LIZ(X.0tB6, java.lang.String):void");
    }
}
