package com.bytedance.android.live.room.api.report;

import X.C07RW;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes34.dex */
public interface IMiddlewareReportService extends IService {
    ReportObject getReportType(C07RW c07rw);

    String getReportType(String str, String str2, boolean z);

    String getRequestPage(String str, String str2);

    void report(C07RW c07rw);

    @Deprecated(message = "不要用这个方法！！！！，这是方法是为了兼容资料卡的旧逻辑", replaceWith = @ReplaceWith(expression = "report(ReportParamsWrapper())", imports = {}))
    void reportWithUserProfileEvent(ReportConstant$BusinessSource reportConstant$BusinessSource, IBaseUser iBaseUser, IRoom iRoom, UserProfileEvent userProfileEvent);
}
