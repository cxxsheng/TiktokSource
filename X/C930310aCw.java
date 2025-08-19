package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0aCw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930310aCw {
    public static final ShopAnchorInfoExtra LIZ(Aweme aweme) {
        AnchorInfo anchorInfo;
        String extra;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                List list = (List) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<List<? extends ShopAnchorInfoExtra>>() { // from class: X.0aCx
                }.getType());
                if (list != null) {
                    return (ShopAnchorInfoExtra) CollectionsKt___CollectionsKt.firstOrNull(list);
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.ext1.eca3", "gsho1anciex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        return null;
    }
}
