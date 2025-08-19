package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.Map;

/* renamed from: X.0zX1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903760zX1 {
    public static void LIZIZ(String str, Map<String, String> map) {
        C1002310c54.LIZJ(str, map);
    }

    public static String LIZ(String str, PoiStruct poiStruct) {
        if (poiStruct == null) {
            return "";
        }
        return (String) poiStruct.get(str);
    }

    public static void LIZJ(RemoteImageView remoteImageView, PoiStruct poiStruct) {
        UrlModel urlModel;
        if (remoteImageView == null || remoteImageView.getContext() == null || poiStruct == null || (urlModel = poiStruct.iconOnEntry) == null) {
            return;
        }
        try {
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(remoteImageView.getContext().getResources());
            genericDraweeHierarchyBuilder.setPlaceholderImage(R.drawable.__res_0x7f084d6f);
            genericDraweeHierarchyBuilder.setFailureImage(R.drawable.__res_0x7f084d6f);
            remoteImageView.setHierarchy(genericDraweeHierarchyBuilder.build());
            FrescoHelper.LJIIJJI(urlModel, remoteImageView);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.PoiUtils", "setupLocationIcon", "java/lang/Exception", ProfileManager.VERSION);
            remoteImageView.setImageResource(R.drawable.__res_0x7f084d6f);
        }
    }
}
