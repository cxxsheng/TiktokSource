package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterAndroidDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCInnerException;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.MixRowData;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.UCBaseSyncResp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0En2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379170En2 {
    public static final AbstractC380560EpH LIZIZ(UCTable table, MixRowData mixRowData) {
        Intrinsics.checkNotNullParameter(mixRowData, "<this>");
        Intrinsics.checkNotNullParameter(table, "table");
        return C379880EoB.LIZIZ(table, mixRowData);
    }

    public static final void LIZ(UCBaseSyncResp uCBaseSyncResp, C379160En1 param) {
        Intrinsics.checkNotNullParameter(uCBaseSyncResp, "<this>");
        Intrinsics.checkNotNullParameter(param, "param");
        String currentUserId = uCBaseSyncResp.getCurrentUserId();
        if (currentUserId != null && currentUserId.length() != 0 && !Intrinsics.areEqual(uCBaseSyncResp.getCurrentUserId(), param.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error, local uid not match with remote, ");
            sb.append(param);
            C379350EnK.LJFF(StringBuilderCache.release(sb));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("type", "uid_not_match");
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, param.LIZ);
            eventMapBuilderNewBuilder.appendParam("method", param.LIZJ);
            eventMapBuilderNewBuilder.appendParam("new_arch", 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("user_center_data_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.usercenter.internal.utils.UCMobUtils", "com.ss.android.ugc.aweme.usercenter.internal.utils.UCMobUtils", "mobUserDataErrorForUidNotMatch", "(Lcom/ss/android/ugc/aweme/usercenter/internal/model/UCRespUidCheckParam;)V", "0");
            if (UserCenterAndroidDowngradeSettings.LIZ().LIZ()) {
                UCInnerException.Companion.getClass();
                throw new UCInnerException(2, "local uid not match with remote", null);
            }
        }
    }
}
