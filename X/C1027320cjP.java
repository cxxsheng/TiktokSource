package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0cjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027320cjP {
    public static final C1027320cjP LIZ = new C1027320cjP();

    public static C1027160cj9 LIZ(Aweme aweme) {
        SimplePromotion promotion;
        String anchorContent;
        if (aweme != null && (promotion = aweme.getPromotion()) != null && (anchorContent = promotion.getAnchorContent()) != null) {
            try {
                return (C1027160cj9) GsonProtectorUtils.fromJson(new Gson(), anchorContent, new TypeToken<C1027160cj9>() { // from class: X.0cjQ
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.utl.RedPacketUtils", "ganccon2", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        return null;
    }

    public static String LIZJ(ShopAnchorInfoExtra shopAnchorInfoExtra, C1027160cj9 c1027160cj9) {
        Object objCreateFailure;
        try {
            objCreateFailure = new Gson().toJson(LIZIZ(shopAnchorInfoExtra, c1027160cj9));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.an.utl.RedPacketUtils", "getSecondUILineBuryingTagsJson", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public static List LIZIZ(ShopAnchorInfoExtra shopAnchorInfoExtra, C1027160cj9 c1027160cj9) {
        List<String> listLJIIJ;
        List<String> listTake;
        List<C1027190cjC> listLJIIL;
        if (shopAnchorInfoExtra != null && (listLJIIJ = shopAnchorInfoExtra.LJIIJ()) != null && (listTake = CollectionsKt___CollectionsKt.take(listLJIIJ, 2)) != null && c1027160cj9 != null && (listLJIIL = c1027160cj9.LJIIL()) != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : listTake) {
                for (C1027190cjC c1027190cjC : listLJIIL) {
                    if (TextUtils.equals(c1027190cjC.LIZLLL(), str)) {
                        arrayList.add(c1027190cjC);
                    }
                }
            }
            return arrayList;
        }
        return null;
    }
}
