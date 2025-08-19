package X;

import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;

/* renamed from: X.15HO, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15HO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j) {
        PushGuideManager.LIZ.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("reply_fiends_push_guide");
        if (pushGuideLJIIJ == null) {
            return;
        }
        PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = pushGuideLJIIJ.LJIIL();
        noticeGuideShowInfoLJIIL.setLastShowTimeS(j);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("open_push_guide_repo_name", 1).storeString(pushGuideLJIIJ.LJIIIZ(), GsonProtectorUtils.toJson(new Gson(), noticeGuideShowInfoLJIIL));
    }
}
