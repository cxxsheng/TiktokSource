package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.specact.pendant.sync.PendantSyncData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117450f4m {
    public static void LIZ(PendantSyncData lifeNoticeStruct) {
        Intrinsics.checkNotNullParameter(lifeNoticeStruct, "lifeNoticeStruct");
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("msg_id", lifeNoticeStruct.getMsgId());
            eventMapBuilderNewBuilder.appendParam("resource_id", lifeNoticeStruct.getResourceId());
            eventMapBuilderNewBuilder.appendParam("data_type", lifeNoticeStruct.getDataType());
            eventMapBuilderNewBuilder.appendParam("not_pullback", Boolean.valueOf(lifeNoticeStruct.getNotPullBack()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_on_receive_bytesync", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.pendant.sync.PendantStateSync", "com.ss.android.ugc.aweme.specact.pendant.sync.PendantStateSync$Companion", "sendMob", "(Lcom/ss/android/ugc/aweme/specact/pendant/sync/PendantSyncData;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.pen1.sy.pen9", "senm", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        EventBusWrapper.post(lifeNoticeStruct);
    }
}
