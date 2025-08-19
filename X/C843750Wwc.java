package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.UserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843750Wwc {
    public final HashMap<String, String> LIZ = new HashMap<>();
    public String LIZIZ = "";
    public boolean LIZJ;

    public final void LIZ(Course course) {
        String str;
        UserInfo userInfo;
        Intrinsics.checkNotNullParameter(course, "course");
        HashMap<String, String> map = this.LIZ;
        String courseIdStr = course.getCourseIdStr();
        String str2 = "";
        if (courseIdStr == null) {
            courseIdStr = "";
        }
        map.put("course_id", courseIdStr);
        HashMap<String, String> map2 = this.LIZ;
        String title = course.getTitle();
        if (title == null) {
            title = "";
        }
        map2.put("course_name", title);
        HashMap<String, String> map3 = this.LIZ;
        boolean zLIZIZ = C843810Wwi.LIZIZ(course);
        String str3 = ProfileManager.VERSION;
        if (!zLIZIZ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map3.put("if_bought", str);
        HashMap<String, String> map4 = this.LIZ;
        Integer bizType = course.getBizType();
        if (bizType == null || bizType.intValue() != 1) {
            str3 = "0";
        }
        map4.put("is_ep", str3);
        List<UserInfo> teacherList = course.getTeacherList();
        if (teacherList != null && (userInfo = (UserInfo) CollectionsKt___CollectionsKt.firstOrNull((List) teacherList)) != null) {
            HashMap<String, String> map5 = this.LIZ;
            String epUIDStr = userInfo.getEpUIDStr();
            if (epUIDStr == null) {
                epUIDStr = "";
            }
            map5.put("teacher_id", epUIDStr);
            HashMap<String, String> map6 = this.LIZ;
            String userName = userInfo.getUserName();
            if (userName != null) {
                str2 = userName;
            }
            map6.put("teacher_name", str2);
        }
        this.LIZJ = !C843810Wwi.LIZIZ(course);
    }

    public final void LIZIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("更新业务埋点 key ");
        sb.append(key);
        sb.append(" value ");
        sb.append(value);
        sb.append(" 当前业务埋点 ");
        sb.append(this.LIZ);
        C844080Wx9.LIZ("MobHelper", StringBuilderCache.release(sb));
    }
}
