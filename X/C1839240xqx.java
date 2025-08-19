package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupTokenMigrateSetting;
import com.ss.android.ugc.aweme.im.sdk.detail.model.GroupPasswordDetail;
import com.ss.android.ugc.aweme.im.sdk.detail.model.GroupPasswordInfo;
import com.ss.android.ugc.aweme.im.sdk.detail.model.GroupShareInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0xqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839240xqx {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final GroupShareInfo LIZ(Command command) {
        long jValueOf;
        if (command == null) {
            return null;
        }
        GroupShareInfo groupShareInfo = new GroupShareInfo();
        groupShareInfo.status_code = command.getStatusCode();
        groupShareInfo.status_msg = command.getStatusMsg();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share command statusCode: ");
        sb.append(command.getStatusCode());
        sb.append(", statusMsg: ");
        sb.append(command.getStatusMsg());
        IMLog.i(StringBuilderCache.release(sb));
        GroupPasswordInfo groupPasswordInfo = new GroupPasswordInfo();
        groupPasswordInfo.setType(((Number) IMGroupTokenMigrateSetting.LIZ.getValue()).intValue());
        new JSONObject();
        try {
            String bizData = command.getBizData();
            if (bizData == null) {
                bizData = "";
            }
            String string = JSONObjectProtectorUtils.getString(new JSONObject(bizData), "last_item_id");
            if (string != null) {
                jValueOf = Long.valueOf(Long.parseLong(string));
            } else {
                jValueOf = -1L;
            }
            groupPasswordInfo.setLastItemid(jValueOf);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.gro76", "cov1grshi", "java/lang/Exception", ProfileManager.VERSION);
        }
        groupPasswordInfo.setExpireTime(Long.valueOf((command.getExpireTime() - System.currentTimeMillis()) / 1000));
        ArrayList arrayList = new ArrayList();
        GroupPasswordDetail groupPasswordDetail = new GroupPasswordDetail();
        groupPasswordDetail.setShareChannel(20);
        groupPasswordDetail.setToken(command.getCommand());
        groupPasswordDetail.setDescription(command.getTokenTemplate());
        arrayList.add(groupPasswordDetail);
        GroupPasswordDetail groupPasswordDetail2 = new GroupPasswordDetail();
        groupPasswordDetail2.setShareChannel(19);
        groupPasswordDetail2.setToken(command.getCommand());
        groupPasswordDetail2.setDescription(command.getTokenTemplate());
        arrayList.add(groupPasswordDetail2);
        GroupPasswordDetail groupPasswordDetail3 = new GroupPasswordDetail();
        groupPasswordDetail3.setShareChannel(4);
        groupPasswordDetail3.setToken(command.getCommand());
        groupPasswordDetail3.setDescription(command.getTokenTemplate());
        arrayList.add(groupPasswordDetail3);
        GroupPasswordDetail groupPasswordDetail4 = new GroupPasswordDetail();
        groupPasswordDetail4.setShareChannel(1);
        groupPasswordDetail4.setToken(command.getCommand());
        groupPasswordDetail4.setDescription(command.getTokenTemplate());
        arrayList.add(groupPasswordDetail4);
        GroupPasswordDetail groupPasswordDetail5 = new GroupPasswordDetail();
        groupPasswordDetail5.setShareChannel(3);
        groupPasswordDetail5.setToken(command.getCommand());
        groupPasswordDetail5.setDescription(command.getTokenTemplate());
        arrayList.add(groupPasswordDetail5);
        groupPasswordInfo.setGroupPasswordDetailList(arrayList);
        groupShareInfo.setGroupPasswordInfo(groupPasswordInfo);
        return groupShareInfo;
    }
}
