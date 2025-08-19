package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1471805ij {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(BaseNotice baseNotice) {
        String strLJIILLIIL;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C205137158q generalNoticeStruct = baseNotice.getGeneralNoticeStruct();
        String strLJIIIZ = null;
        if (generalNoticeStruct != null) {
            strLJIILLIIL = generalNoticeStruct.LJIILLIIL();
        } else {
            strLJIILLIIL = null;
        }
        eventMapBuilderNewBuilder.appendParam("account_type", strLJIILLIIL);
        C205137158q generalNoticeStruct2 = baseNotice.getGeneralNoticeStruct();
        if (generalNoticeStruct2 != null) {
            strLJIIIZ = generalNoticeStruct2.LJIIIZ();
        }
        eventMapBuilderNewBuilder.appendParam("message_extra", strLJIIIZ);
        eventMapBuilderNewBuilder.appendParam("message_id", baseNotice.getNid());
        eventMapBuilderNewBuilder.appendParam("group", 480);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }
}
