package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.model.PublishExtensionModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TeY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756110TeY {
    public static final List<AnchorPublishStruct> LIZ(CommerceModel commerceModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(commerceModel, "<this>");
        Gson optGson = PublishExtensionModel.getOptGson();
        try {
            String recommendAnchor = commerceModel.getRecommendAnchor();
            if (recommendAnchor != null && recommendAnchor.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                return (List) optGson.fromJson(commerceModel.getRecommendAnchor(), new TypeToken<List<? extends AnchorPublishStruct>>() { // from class: X.01n1
                }.getType());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.ui.ipu1", "grec2anc2", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
