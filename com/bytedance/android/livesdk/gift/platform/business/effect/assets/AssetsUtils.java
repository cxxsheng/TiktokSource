package com.bytedance.android.livesdk.gift.platform.business.effect.assets;

import X.C1621630sBy;
import X.C1641000shD;
import X.C1645910sp8;
import X.C1649340suf;
import X.C20470614wf;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC1645930spA;
import X.InterfaceC20992016yZ;
import X.InterfaceC21216617th;
import bytedance.io.BdFileSystem;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class AssetsUtils {
    public static boolean LIZIZ;
    public static long LIZ = -1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ() {
        InterfaceC21216617th interfaceC21216617thLIZIZ;
        String strLIZ;
        if (((Boolean) LIZJ.getValue()).booleanValue()) {
            return;
        }
        Preference preference = C1649340suf.LJ;
        KProperty<?>[] kPropertyArr = C1649340suf.LIZ;
        if (((Boolean) preference.getValue(null, kPropertyArr[3])).booleanValue()) {
            C21223317um.LIZJ(4, "AssetsUtils", "has init local resource", null);
            return;
        }
        HashMap map = (HashMap) C1649340suf.LIZLLL.getValue(null, kPropertyArr[2]);
        if (map == null) {
            map = new HashMap();
        }
        InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
        if (interfaceC1645930spALIZ != null && (interfaceC21216617thLIZIZ = interfaceC1645930spALIZ.LIZIZ()) != null && (strLIZ = interfaceC21216617thLIZIZ.LIZ()) != null) {
            File file = new File(strLIZ);
            if (!file.exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init local resource failed: not found root path: ");
                sb.append(strLIZ);
                C21223317um.LIZJ(4, "AssetsUtils", StringBuilderCache.release(sb), null);
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            HashSet hashSet = new HashSet();
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (file2.exists()) {
                    hashSet.add(file2.getPath());
                    if (map.get(file2.getPath()) == null) {
                        map.put(file2.getPath(), String.valueOf(System.currentTimeMillis()));
                    }
                }
            }
            KProperty<Object>[] kPropertyArr2 = C1649340suf.LIZ;
            Preference preference2 = C1649340suf.LIZLLL;
            KProperty<?>[] kPropertyArr3 = C1649340suf.LIZ;
            preference2.setValue(null, kPropertyArr3[2], map);
            C1649340suf.LJ.setValue(null, kPropertyArr3[3], Boolean.TRUE);
        }
    }

    public static String LIZJ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (StringsKt__StringsKt.endsWith$default((CharSequence) filePath, '/', false, 2, (Object) null)) {
            String strSubstring = filePath.substring(0, filePath.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return filePath;
    }

    public static boolean LIZIZ(boolean z) {
        if (LIZIZ) {
            if (LIZ == -1) {
                LIZ = BdFileSystem.LJII(C1621630sBy.LJI());
            }
            if (LIZ < ((Number) C20470614wf.LJFF.getValue(null, C20470614wf.LIZ[4])).intValue() && C1641000shD.LIZ()) {
                return true;
            }
        } else if (BdFileSystem.LJII(C1621630sBy.LJI()) < ((Number) C20470614wf.LJFF.getValue(null, C20470614wf.LIZ[4])).intValue() && C1641000shD.LIZ()) {
            return true;
        }
        InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
        if (interfaceC20992016yZ != null && interfaceC20992016yZ.isDeepCleanDowngrade() && !z) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (((Boolean) LIZJ.getValue()).booleanValue()) {
            return;
        }
        String strLIZJ = LIZJ(filePath);
        Preference preference = C1649340suf.LIZLLL;
        KProperty<?>[] kPropertyArr = C1649340suf.LIZ;
        HashMap map = (HashMap) preference.getValue(null, kPropertyArr[2]);
        if (map == null) {
            map = new HashMap();
        }
        String str = (String) map.get(strLIZJ);
        if (str == null) {
            str = "sp not record";
        }
        map.put(strLIZJ, String.valueOf(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file ");
        sb.append(strLIZJ);
        sb.append(" update at time ");
        sb.append((String) map.get(strLIZJ));
        sb.append(" (last time : ");
        sb.append(str);
        sb.append(')');
        C21223317um.LIZ("AssetsUtils", StringBuilderCache.release(sb));
        preference.setValue(null, kPropertyArr[2], map);
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLIZJ, "/", 0, false, 6, (Object) null) + 1;
        if (iLastIndexOf$default < strLIZJ.length()) {
            String strSubstring = strLIZJ.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strSubstring.length();
        }
    }
}
