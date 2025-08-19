package com.bytedance.android.live.room.api;

import X.C076L;
import X.C07RW;
import X.C1954907eS;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.room.api.report.IMiddlewareReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@ServiceLookup("com.bytedance.android.live.room.report.ReportService")
/* loaded from: classes34.dex */
public interface IReportService extends IMiddlewareReportService {
    @Override // com.bytedance.android.live.room.api.report.IMiddlewareReportService
    String getReportType(String str, String str2, boolean z);

    @Override // com.bytedance.android.live.room.api.report.IMiddlewareReportService
    String getRequestPage(String str, String str2);

    @Override // com.bytedance.android.live.room.api.report.IMiddlewareReportService
    void report(C07RW c07rw);

    void report(ReportConstant$BusinessSource reportConstant$BusinessSource, User user, Room room, String str, String str2, String str3, C076L c076l);

    void reportWithReportAnchorEvent(ReportConstant$BusinessSource reportConstant$BusinessSource, C1954907eS c1954907eS, Room room);

    @Override // com.bytedance.android.live.room.api.report.IMiddlewareReportService
    void reportWithUserProfileEvent(ReportConstant$BusinessSource reportConstant$BusinessSource, IBaseUser iBaseUser, IRoom iRoom, UserProfileEvent userProfileEvent);

    @Deprecated(message = "不要用这个方法！！！！，这是方法是为了兼容资料卡的旧逻辑", replaceWith = @ReplaceWith(expression = "report(ReportParamsWrapper())", imports = {}))
    void reportWithUserProfileEvent(ReportConstant$BusinessSource reportConstant$BusinessSource, User user, IRoom iRoom, UserProfileEvent userProfileEvent);

    void screenShotReport(ReportConstant$BusinessSource reportConstant$BusinessSource, Context context, User user, Room room, DialogInterface.OnDismissListener onDismissListener);
}
