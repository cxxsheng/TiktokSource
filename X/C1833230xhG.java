package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0xhG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833230xhG {
    public static final C1833230xhG LIZ = new C1833230xhG();

    public final boolean LIZLLL(Bundle bundle) {
        if (LIZJ(this, bundle, "biz_line") > 0) {
            return true;
        }
        return false;
    }

    public static Map LIZIZ(String str) {
        boolean z;
        LinkedHashMap linkedHashMap;
        boolean z2;
        boolean z3;
        if (str == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                linkedHashMap = null;
            } else {
                linkedHashMap = new LinkedHashMap();
                try {
                    JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(str, JsonObject.class);
                    Set<String> setKeySet = jsonObject.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                    for (String str2 : setKeySet) {
                        String asString = jsonObject.get(str2).getAsString();
                        if (str2 != null && str2.length() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            if (asString != null && asString.length() != 0) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (!z3) {
                                linkedHashMap.put(str2, asString);
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.ope1.sc.fra1.OpenGroupHelper", "str8ma", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("str2Map", "str2Map, e=" + th);
                }
            }
            if (linkedHashMap == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static void LIZ(Bundle params, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.containsKey(key) && (params.get(key) instanceof String)) {
            String string = params.getString(key);
            params.remove(key);
            if (string != null) {
                try {
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string);
                    if (intOrNull != null) {
                        params.putInt(key, intOrNull.intValue());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.ope1.sc.fra1.OpenGroupHelper", "cor2partytint3", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog2.LJFF(IMModuleTag.GROUP_CREATE, th);
                }
            }
        }
    }

    public static int LIZJ(C1833230xhG c1833230xhG, Bundle bundle, String key) {
        String string;
        c1833230xhG.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle == null || (string = bundle.getString(key)) == null) {
            return 0;
        }
        return C522410KUa.LIZIZ(0, string);
    }

    public static void LJ(int i, int i2, String name, String str, String str2) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("name", name);
        c1849320y7D.LJIL(0, "invoke_channel");
        c1849320y7D.LJIL(i, "biz_line");
        if (str == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("biz_scene", str);
        c1849320y7D.LJIL(i2, "result");
        c1849320y7D.LJJIFFI(PushMessageHelper.ERROR_MESSAGE, str2);
        C1866710yZG.LJFF("invoke_im_group_open_capability", c1849320y7D.builder());
    }
}
