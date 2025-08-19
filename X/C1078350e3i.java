package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.campus2023.verify.VerifySchoolManager;
import com.ss.android.ugc.aweme.school.detail.data.model.SchoolDetailFlowParam;

/* renamed from: X.0e3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078350e3i {
    public static final /* synthetic */ int LIZ = 0;

    public static EventMapBuilder LIZ(int i, SchoolDetailFlowParam schoolDetailFlowParam) {
        boolean zBooleanValue;
        String schoolId;
        String schoolId2;
        String str;
        User curUser = AccountProxyService.userService().getCurUser();
        VerifySchoolManager.LIZ.getClass();
        Boolean bool = (Boolean) ((LiveData) VerifySchoolManager.LIZLLL.getValue()).getValue();
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("first_enter_from", schoolDetailFlowParam.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("enter_method", schoolDetailFlowParam.getEnterMethod());
        eventMapBuilderNewBuilder.appendParam("group_id", schoolDetailFlowParam.getAid());
        eventMapBuilderNewBuilder.appendParam("school_detail_id", schoolDetailFlowParam.getSchoolId());
        eventMapBuilderNewBuilder.appendParam("school_detail_name", schoolDetailFlowParam.getSchoolName());
        String str2 = "";
        if (curUser == null || (schoolId = curUser.getSchoolId()) == null) {
            schoolId = "";
        }
        eventMapBuilderNewBuilder.appendParam("user_school_id", schoolId);
        if (curUser != null && (str = curUser.schoolName) != null) {
            str2 = str;
        }
        eventMapBuilderNewBuilder.appendParam("user_school_name", str2);
        eventMapBuilderNewBuilder.appendParam("bottom_button_type", i);
        if (zBooleanValue) {
            eventMapBuilderNewBuilder.appendParam("user_type", 5);
            String schoolId3 = schoolDetailFlowParam.getSchoolId();
            if (curUser != null) {
                schoolId2 = curUser.getSchoolId();
            } else {
                schoolId2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("is_match_school", TextUtils.equals(schoolId3, schoolId2) ? 1 : 0);
            return eventMapBuilderNewBuilder;
        }
        eventMapBuilderNewBuilder.appendParam("user_type", 4);
        return eventMapBuilderNewBuilder;
    }

    public static void LIZIZ(Context context, String str, String str2) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C1078400e3n c1078400e3n = (C1078400e3n) ViewModelProviders.of(fragmentActivity).get(C1078400e3n.class);
            if (str2 != null) {
                c1078400e3n.getClass();
                c1078400e3n.d = str2;
            }
            if (str != null) {
                c1078400e3n.getClass();
                c1078400e3n.e = str;
            }
        }
    }
}
