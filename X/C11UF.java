package X;

import com.bytedance.android.gamecp.bridge.BaseDownloadParams;
import com.ss.android.ad.applinksdk.model.BizLineType;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11UF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11UF {
    public static C11UI LIZ(BaseDownloadParams params) throws JSONException {
        long jLongValue;
        long jLongValue2;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(params, "params");
        String cid = params.getCid();
        if (cid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(cid)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(params.getGroupId());
        if (longOrNull2 != null) {
            jLongValue2 = longOrNull2.longValue();
        } else {
            jLongValue2 = 0;
        }
        boolean zIsAd = params.isAd();
        String logExtra = params.getLogExtra();
        String downloadUrl = params.getDownloadUrl();
        String appQuickAppUrl = params.getAppQuickAppUrl();
        C11UK adDeepLink = params.getAdDeepLink();
        String downloadAppPackageName = params.getDownloadAppPackageName();
        String downloadAppName = params.getDownloadAppName();
        String downloadAppIcon = params.getDownloadAppIcon();
        String downloadAppVersion = params.getDownloadAppVersion();
        boolean autoInstall = params.getAutoInstall();
        int modelType = params.getModelType();
        LinkedList<String> clickTrackUrlList = params.getClickTrackUrlList();
        JSONObject extra = params.getExtra();
        String downloadToast = params.getDownloadToast();
        String sourceAvatar = params.getSourceAvatar();
        params.isStarMapLink();
        C11XA c11xaLJIIJ = C11MF.LIZ.LJIIJ(downloadUrl);
        if (c11xaLJIIJ != null) {
            C11UI c11ui = c11xaLJIIJ.LIZ;
            Intrinsics.checkNotNullExpressionValue(c11ui, "getModel(...)");
            return c11ui;
        }
        if (extra == null) {
            extra = new JSONObject();
        }
        JSONObject jSONObjectPutOpt = extra.putOpt("ext_value", Long.valueOf(jLongValue2));
        C11P8 c11p8 = new C11P8();
        C11UI c11ui2 = c11p8.LIZ;
        c11ui2.LIZ = jLongValue;
        c11ui2.LIZJ = zIsAd;
        c11ui2.LIZIZ = jLongValue2;
        c11ui2.LJIIIIZZ = clickTrackUrlList;
        c11ui2.LIZLLL = modelType;
        c11ui2.LJ = logExtra;
        c11ui2.LJIIJ = downloadUrl;
        c11ui2.LJFF = downloadAppPackageName;
        c11ui2.LJIILIIL = downloadAppName;
        if (downloadAppIcon == null) {
            downloadAppIcon = sourceAvatar;
        }
        c11ui2.LJI = downloadAppIcon;
        c11ui2.LJIIIZ = jSONObjectPutOpt;
        c11ui2.LJIJ = autoInstall;
        c11ui2.LJII = adDeepLink;
        c11ui2.LJJIFFI = downloadAppVersion;
        c11ui2.LJIILJJIL = null;
        c11ui2.LJIILL = null;
        c11ui2.LJJJJ = 0L;
        c11ui2.LJJIIZI = downloadToast;
        c11ui2.LJJIJ = "game_promote_download";
        c11ui2.LJJJJLL = BizLineType.GAME;
        Intrinsics.checkNotNull(c11p8);
        C11UH c11uh = new C11UH();
        c11uh.LIZ = appQuickAppUrl;
        C11UG c11ug = new C11UG(c11uh);
        C11UI c11ui3 = c11p8.LIZ;
        c11ui3.LJJII = c11ug;
        return c11ui3;
    }
}
