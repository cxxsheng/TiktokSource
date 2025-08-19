package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;

@SettingsKey("im_fe_flame_ai_pet_elf")
/* renamed from: X.0KjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529660KjB {
    public static final C529660KjB LIZ = new C529660KjB();

    @Group(isDefault = true, value = "线上,默认配置")
    public static final JsonObject LIZIZ = new JsonObject();
    public static volatile C1039103v8 LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;

    public final boolean LIZ() {
        if (!LJ) {
            IMLog2.LIZJ(IMModuleTag.PETAI, "im_fe_flame_ai_pet_elf isEnableInCurApp but not updated,direct updateConfig");
            LIZIZ("use-fallback");
        }
        return LIZLLL;
    }

    public final synchronized void LIZIZ(String str) {
        C1039103v8 c1039103v8;
        List<Integer> listLIZ;
        JsonObject jsonObject = (JsonObject) SettingsManager.getInstance().getValueSafely("im_fe_flame_ai_pet_elf", JsonObject.class, LIZIZ);
        if (jsonObject != null) {
            c1039103v8 = (C1039103v8) GsonUtil.LJI(jsonObject, C1039103v8.class);
        } else {
            c1039103v8 = null;
        }
        LIZJ = c1039103v8;
        C1039103v8 c1039103v82 = LIZJ;
        boolean z = false;
        if (c1039103v82 != null && (listLIZ = c1039103v82.LIZ()) != null && listLIZ.contains(Integer.valueOf(C1740710vI2.LIZ())) && C01N7.LIZ) {
            z = true;
        }
        LIZLLL = z;
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_fe_flame_ai_pet_elf updateConfig, isCurAppEnable=");
        sb.append(LIZLLL);
        sb.append(", config=");
        sb.append(LIZJ);
        sb.append(",from=");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LJ = true;
    }
}
