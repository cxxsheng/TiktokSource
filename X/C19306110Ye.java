package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashSet;

/* renamed from: X.10Ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19306110Ye {
    public static AdDownloadModel LIZ(User user, String str, String str2, String str3) throws NumberFormatException {
        String str4;
        long j;
        MobClick mobClick = new MobClick();
        mobClick.setValue(user.getUid());
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        if (TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId())) {
            str4 = "personal_homepage";
        } else {
            str4 = "others_homepage";
        }
        eventJsonBuilder.addValuePair("homepage_type", str4);
        mobClick.setJsonObject(eventJsonBuilder.build());
        try {
            j = Long.parseLong(mobClick.getValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ent65", "cdowmod", "java/lang/Exception", ProfileManager.VERSION);
            j = 0;
        }
        AdDownloadModel adDownloadModelLJIILLIIL = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIILLIIL(str, str2, str3, j, mobClick.getExtValueLong(), mobClick.getExtJson());
        adDownloadModelLJIILLIIL.setSdkMonitorScene("enterprise_transform");
        if (C1559550qZq.LIZIZ == null) {
            synchronized (C1559550qZq.class) {
                if (C1559550qZq.LIZIZ == null) {
                    C1559550qZq.LIZIZ = new C1559550qZq();
                }
            }
        }
        C1559550qZq c1559550qZq = C1559550qZq.LIZIZ;
        c1559550qZq.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((HashSet) c1559550qZq.LIZ).add(str);
            return adDownloadModelLJIILLIIL;
        }
        ((HashSet) c1559550qZq.LIZ).remove(str);
        return adDownloadModelLJIILLIIL;
    }
}
