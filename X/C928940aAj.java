package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928940aAj {
    public static final ShopAnchorInfoExtra LIZIZ(AnchorInfo anchorInfo) {
        Intrinsics.checkNotNullParameter(anchorInfo, "<this>");
        Integer type = anchorInfo.getType();
        Object objFirstOrNull = null;
        if (type == null || type.intValue() != 3) {
            return null;
        }
        try {
            if (anchorInfo.getExtra() != null) {
                Object objFromJson = new Gson().fromJson(anchorInfo.getExtra(), new TypeToken<List<? extends ShopAnchorInfoExtra>>() { // from class: X.0aAk
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) objFromJson);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.ut.goo52", "forsho1ext1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        return (ShopAnchorInfoExtra) objFirstOrNull;
    }

    public static final void LIZ(Aweme aweme, Function2<? super String, ? super String, Unit> callback) {
        String strLJII;
        String str;
        AnchorInfo anchorInfo;
        ShopAnchorInfoExtra shopAnchorInfoExtraLIZIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (shopAnchorInfoExtraLIZIZ = LIZIZ(anchorInfo)) == null || (strLJII = shopAnchorInfoExtraLIZIZ.LJII()) == null) {
            strLJII = "";
        }
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(strLJII)) {
            callback.invoke("product_id", strLJII);
        }
        if (loaderUtil.isNotNullOrEmpty(strLJII)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        callback.invoke("show_cart", str);
    }
}
