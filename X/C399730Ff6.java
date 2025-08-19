package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AdAlphaVideoResource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Ff6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399730Ff6 {
    @JvmStatic
    public static final AdAlphaVideoResource LIZ(Aweme aweme) {
        if (aweme != null) {
            try {
                List<CommerceConfigData> commerceConfigDataList = aweme.getCommerceConfigDataList();
                if (commerceConfigDataList != null && (!commerceConfigDataList.isEmpty())) {
                    for (CommerceConfigData commerceConfigData : commerceConfigDataList) {
                        if (commerceConfigData != null && commerceConfigData.getType() == 16) {
                            return (AdAlphaVideoResource) commerceConfigData.getData(AdAlphaVideoResource.class);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ad3.adf10", "gadalpvires2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
