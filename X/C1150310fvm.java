package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0fvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150310fvm {
    public static final Map<String, C1150310fvm> LIZJ = new HashMap();
    public final SharedPreferences LIZ;
    public final String LIZIZ;

    public static C1150310fvm LIZ() {
        return LIZIZ(LuckyCatConfigManager.getInstance().getAppContext(), "luckycat_product_configs.prefs");
    }

    public final void LJ(String str) {
        ILuckyDogService iLuckyDogService;
        if (!TextUtils.isEmpty(this.LIZIZ) && (iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class)) != null) {
            iLuckyDogService.LJJJJL(this.LIZIZ, str);
        }
    }

    public C1150310fvm(Context context, String str) {
        this.LIZ = KevaSpAopHook.getSharedPreferences(context, str, 0);
        this.LIZIZ = str;
    }

    public final String LIZJ(String str, String str2) {
        LJ(str);
        return this.LIZ.getString(str, str2);
    }

    public final boolean LIZLLL(String str, Boolean bool) {
        LJ(str);
        return this.LIZ.getBoolean(str, bool.booleanValue());
    }

    public final void LJFF(String str, int i) {
        LJ(str);
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public final void LJI(String str, String str2) {
        LJ(str);
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public final void LJII(String str, boolean z) {
        LJ(str);
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public static C1150310fvm LIZIZ(Context context, String str) {
        C1150310fvm c1150310fvm;
        Map<String, C1150310fvm> map = LIZJ;
        C1150310fvm c1150310fvm2 = (C1150310fvm) ((HashMap) map).get(str);
        if (c1150310fvm2 == null) {
            synchronized (C1150310fvm.class) {
                c1150310fvm = (C1150310fvm) ((HashMap) map).get(str);
                if (c1150310fvm == null) {
                    c1150310fvm = new C1150310fvm(context, str);
                    ((HashMap) map).put(str, c1150310fvm);
                }
            }
            return c1150310fvm;
        }
        return c1150310fvm2;
    }
}
