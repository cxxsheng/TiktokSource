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

/* renamed from: X.0ci6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026510ci6 {
    public static final String LIZ(Aweme aweme) {
        List list;
        C1027160cj9 c1027160cj9;
        List<String> listLJIILJJIL;
        ShopAnchorInfoExtra shopAnchorInfoExtra;
        String strLIZ;
        AnchorInfo anchorInfo;
        String extra;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                list = (List) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<List<? extends ShopAnchorInfoExtra>>() { // from class: X.0ci7
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ext5.AwemeExtensionsKt", "getCartProductCnt", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        } else {
            list = null;
        }
        if (list != null && (shopAnchorInfoExtra = (ShopAnchorInfoExtra) CollectionsKt___CollectionsKt.firstOrNull(list)) != null && (strLIZ = shopAnchorInfoExtra.LIZ()) != null) {
            try {
                c1027160cj9 = (C1027160cj9) GsonProtectorUtils.fromJson(new Gson(), strLIZ, new TypeToken<C1027160cj9>() { // from class: X.0ci8
                }.getType());
            } catch (JsonSyntaxException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ext5.AwemeExtensionsKt", "getCartProductCnt", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2);
            }
        } else {
            c1027160cj9 = null;
        }
        if (c1027160cj9 == null || (listLJIILJJIL = c1027160cj9.LJIILJJIL()) == null) {
            return null;
        }
        return Integer.valueOf(listLJIILJJIL.size()).toString();
    }
}
