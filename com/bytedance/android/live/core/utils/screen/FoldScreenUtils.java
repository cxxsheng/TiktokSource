package com.bytedance.android.live.core.utils.screen;

import X.C12EH;
import X.C12EI;
import X.C1621630sBy;
import X.C19758712Cg;
import X.C19759012Cj;
import X.C690402fz;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class FoldScreenUtils {
    public static IMiddleWareHostContext LIZ = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
    public static final C19759012Cj LIZIZ = new C19758712Cg() { // from class: X.12Cj
        public final String LIZJ = "UnifiedProcessBrand";

        @Override // X.C19758712Cg, X.C12EI
        public final boolean isFoldScreen() {
            IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext != null) {
                return iMiddleWareHostContext.isFoldDevice();
            }
            return super.isFoldScreen();
        }

        @Override // X.C19758712Cg, X.C12EI
        public final int LIZ(Configuration configuration) {
            float fFloatValue;
            Float f;
            if (configuration == null || !isFoldScreen()) {
                return -1;
            }
            ALogger.d(this.LIZJ, new InterfaceC212618182j() { // from class: X.12Ci
                @Override // X.InterfaceC212618182j
                public final String generate() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Build.MODEL);
                    sb.append(" is fold screen!");
                    return StringBuilderCache.release(sb);
                }
            });
            float f2 = (configuration.screenHeightDp * 1.0f) / configuration.screenWidthDp;
            String str = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HegightDp:");
            sb.append(configuration.screenHeightDp);
            sb.append(",WidthDp:");
            sb.append(configuration.screenWidthDp);
            sb.append(",ratio:");
            sb.append(f2);
            ALogger.i(str, StringBuilderCache.release(sb));
            C455501jC c455501jC = new SSettingKey<Map<String, ? extends Float>>() { // from class: X.01jC
                {
                    Float fValueOf = Float.valueOf(0.5f);
                    MapsKt__MapsKt.mutableMapOf(TuplesKt.to("GRL-AL10", fValueOf));
                    MapsKt__MapsKt.mutableMapOf(TuplesKt.to("GRL-AL10", fValueOf));
                }
            };
            Map<String, ? extends Float> value = c455501jC.getValue();
            String str2 = Build.MODEL;
            if (value.containsKey(str2) && (f = c455501jC.getValue().get(str2)) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.75f;
            }
            if (f2 >= fFloatValue && f2 <= 1.5f) {
                return 0;
            }
            return 1;
        }
    };
    public static Boolean LIZJ = null;
    public static boolean LIZLLL = false;
    public static Boolean LJ = null;
    public static final Map<String, C12EI> LJFF = new HashMap<String, C12EI>() { // from class: com.bytedance.android.live.core.utils.screen.FoldScreenUtils.1
        {
            put("HUAWEI", new C12EH());
            put("SAMSUNG", new C12EI() { // from class: X.0aMa
                public final List<String> LIZ = (List) new SettingKey<List<? extends String>>() { // from class: X.0831
                    {
                        new ArrayList();
                        new ArrayList();
                    }
                }.getValue();

                @Override // X.C12EI
                public final boolean isFoldScreen() {
                    if (StringsKt__StringsJVMKt.equals("samsung", Build.BRAND, true) && StringsKt__StringsJVMKt.equals("winner", Build.DEVICE, true)) {
                        return true;
                    }
                    String str = Build.MODEL;
                    if (!TextUtils.isEmpty(str)) {
                        Intrinsics.checkNotNull(str);
                        if (StringsKt__StringsJVMKt.startsWith$default(str, "SM-F9", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "SM-W202", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "SM-W90", false, 2, null) || this.LIZ.contains(str)) {
                            return true;
                        }
                    }
                    return false;
                }

                @Override // X.C12EI
                public final int LIZ(final Configuration configuration) {
                    if (configuration == null || !isFoldScreen()) {
                        return -1;
                    }
                    final float f = (configuration.screenHeightDp * 1.0f) / configuration.screenWidthDp;
                    ALogger.d("ttlive_ratio", new InterfaceC212618182j() { // from class: X.0ZRc
                        @Override // X.InterfaceC212618182j
                        public final String generate() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Samsung height ");
                            sb.append(configuration.screenHeightDp);
                            sb.append(" width: ");
                            sb.append(configuration.screenWidthDp);
                            sb.append(" ratio = ");
                            sb.append(f);
                            return StringBuilderCache.release(sb);
                        }
                    });
                    if (f < 0.75f || f > 1.5f) {
                        return -1;
                    }
                    return 0;
                }
            });
            put("HONOR", new C690402fz());
            put("default_manufacture", new C19758712Cg());
        }
    };

    public static String LIZLLL() {
        return Build.MANUFACTURER.toUpperCase().trim();
    }

    public static boolean LJ() {
        if (LJFF() && LIZ() == 0) {
            return true;
        }
        return false;
    }

    public static int LIZ() {
        Resources resourcesLJIJI = C1621630sBy.LJIJI();
        if (resourcesLJIJI == null) {
            return -1;
        }
        return LIZIZ(C1621630sBy.LJI(), resourcesLJIJI.getConfiguration());
    }

    public static boolean LJFF() {
        Boolean bool;
        Boolean bool2 = LJ;
        if (bool2 == Boolean.TRUE && LIZLLL && (bool = LIZJ) != null) {
            return bool.booleanValue();
        }
        if (bool2 == null) {
            LJ = new SettingKey<Boolean>() { // from class: X.07zM
                {
                    Boolean bool3 = Boolean.FALSE;
                }
            }.getValue();
        }
        if (LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("New API:Is fold screen ");
            sb.append(LIZJ);
            ALogger.i("FoldScreenUtils", StringBuilderCache.release(sb));
            return LIZJ.booleanValue();
        }
        if (LIZ == null) {
            LIZ = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        }
        IMiddleWareHostContext iMiddleWareHostContext = LIZ;
        if (iMiddleWareHostContext != null) {
            LIZJ = Boolean.valueOf(iMiddleWareHostContext.isFoldDevice());
            LIZLLL = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("New API:Is fold screen ");
            sb2.append(LIZJ);
            ALogger.i("FoldScreenUtils", StringBuilderCache.release(sb2));
            return LIZJ.booleanValue();
        }
        String strTrim = Build.MANUFACTURER.toUpperCase().trim();
        Map<String, C12EI> map = LJFF;
        C12EI c12ei = (C12EI) ((HashMap) map).get(strTrim);
        if (c12ei == null && (c12ei = (C12EI) ((HashMap) map).get("default_manufacture")) == null) {
            return false;
        }
        return c12ei.isFoldScreen();
    }

    public static int LIZJ(Configuration configuration) {
        if (configuration == null) {
            return LIZ();
        }
        return LIZIZ(C1621630sBy.LJI(), configuration);
    }

    public static int LIZIZ(Context context, Configuration configuration) {
        if (LJ == Boolean.TRUE && !LJFF()) {
            return -1;
        }
        C19759012Cj c19759012Cj = LIZIZ;
        if (c19759012Cj != null) {
            return c19759012Cj.LIZ(configuration);
        }
        String strTrim = Build.MANUFACTURER.toUpperCase().trim();
        HashMap map = (HashMap) LJFF;
        C12EI c12ei = (C12EI) map.get(strTrim);
        if (c12ei == null && (c12ei = (C12EI) map.get("default_manufacture")) == null) {
            return -1;
        }
        return c12ei.LIZ(configuration);
    }
}
