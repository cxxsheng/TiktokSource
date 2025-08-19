package X;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472290IXg {
    public static final C472300IXh LIZ;
    public static C472300IXh LIZIZ;

    static {
        C472300IXh c472300IXh = new C472300IXh();
        GameEngine gameEngine = GameEngine.Unity;
        Intrinsics.checkNotNullParameter(gameEngine, "<set-?>");
        c472300IXh.LIZIZ = gameEngine;
        GameEngineVersion gameEngineVersion = GameEngineVersion.Unity2019_4_4_LTS;
        Intrinsics.checkNotNullParameter(gameEngineVersion, "<set-?>");
        c472300IXh.LIZJ = gameEngineVersion;
        c472300IXh.LIZ = gameEngineVersion.getEngineCode();
        LIZ = c472300IXh;
        LIZIZ = c472300IXh;
    }

    public static C472300IXh LIZIZ(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        return LIZJ(fileDao.metaInfo);
    }

    public static C472300IXh LIZLLL(JSONObject jSONObject) {
        int engineCode;
        if (jSONObject != null) {
            engineCode = jSONObject.optInt("engine", 1001);
        } else {
            engineCode = GameEngineVersion.Unity2019_4_4_LTS.getEngineCode();
        }
        return LIZ(engineCode);
    }

    public static C472300IXh LIZ(int i) {
        C472300IXh c472300IXh = new C472300IXh();
        c472300IXh.LIZ = i;
        int i2 = i / 1000;
        GameEngine[] gameEngineArrValues = GameEngine.values();
        int length = gameEngineArrValues.length;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                break;
            }
            GameEngine gameEngine = gameEngineArrValues[i4];
            if (gameEngine.getEngineMajorCode() == i2) {
                c472300IXh.LIZIZ = gameEngine;
                break;
            }
            i4++;
        }
        GameEngineVersion[] gameEngineVersionArrValues = GameEngineVersion.values();
        int length2 = gameEngineVersionArrValues.length;
        while (true) {
            if (i3 >= length2) {
                break;
            }
            GameEngineVersion gameEngineVersion = gameEngineVersionArrValues[i3];
            if (gameEngineVersion.getEngineCode() == i) {
                c472300IXh.LIZJ = gameEngineVersion;
                break;
            }
            i3++;
        }
        return c472300IXh;
    }

    public static C472300IXh LIZJ(MetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        int i = metaInfo.mixType;
        String str = "";
        if (i == 3 || i == 4) {
            String strOptString = metaInfo.mixJson.optString("sc_package_json", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "metaInfo.mixJson.optStri…onst.SC_PACKAGE_JSON, \"\")");
            if (strOptString.length() > 0) {
                return LIZLLL(new JSONObject(strOptString));
            }
        }
        String strOptString2 = metaInfo.getOriginData().optString("version_state_json");
        if (strOptString2 != null) {
            str = strOptString2;
        }
        if (TextUtils.isEmpty(str)) {
            return LIZLLL(null);
        }
        return LIZLLL(new JSONObject(str));
    }
}
