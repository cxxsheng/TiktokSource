package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionManager;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Hwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461590Hwg {
    public static final Map<String, C461590Hwg> LIZIZ = new HashMap();
    public final SharedPreferences LIZ;

    public C461590Hwg() {
        Context context = TokenUnionManager.getInstance().LJII;
        if (context != null) {
            this.LIZ = KevaSpAopHook.getSharedPreferences(context, "token_union_sdk_config.prefs", 0);
        }
    }

    public static C461590Hwg LIZ() {
        C461590Hwg c461590Hwg;
        Map<String, C461590Hwg> map = LIZIZ;
        C461590Hwg c461590Hwg2 = (C461590Hwg) ((HashMap) map).get("token_union_sdk_config.prefs");
        if (c461590Hwg2 == null) {
            synchronized (C461590Hwg.class) {
                c461590Hwg = (C461590Hwg) ((HashMap) map).get("token_union_sdk_config.prefs");
                if (c461590Hwg == null) {
                    c461590Hwg = new C461590Hwg();
                    ((HashMap) map).put("token_union_sdk_config.prefs", c461590Hwg);
                }
            }
            return c461590Hwg;
        }
        return c461590Hwg2;
    }

    public final String LIZIZ(String str) {
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            iLuckyDogService.LJJJJL("token_union_sdk_config.prefs", str);
        }
        SharedPreferences sharedPreferences = this.LIZ;
        if (sharedPreferences == null) {
            return "";
        }
        return sharedPreferences.getString(str, "");
    }

    public final void LIZJ(String str, String str2) {
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            iLuckyDogService.LJJJJL("token_union_sdk_config.prefs", str);
        }
        SharedPreferences sharedPreferences = this.LIZ;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        }
    }
}
