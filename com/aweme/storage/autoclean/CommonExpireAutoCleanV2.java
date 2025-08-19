package com.aweme.storage.autoclean;

import X.C02R2;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class CommonExpireAutoCleanV2 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Pattern>() { // from class: com.aweme.storage.autoclean.CommonExpireAutoCleanV2$PATTERN_AUTO_CLEAN_RENAME$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Pattern invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^.*(?<!_auto_clean_rename)_auto_clean_rename$");
        }
    });

    public static Pattern LJII() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Pattern) value;
    }

    public static String LJI(File file) {
        String name = file.getName();
        if (LJIIIIZZ(file, LJII())) {
            Intrinsics.checkNotNull(name);
            String strSubstring = name.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) name, "_auto_clean_rename", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        Intrinsics.checkNotNull(name);
        return name;
    }

    public static void LJIIIZ(File file) {
        if (!file.exists()) {
            return;
        }
        if (file.isFile()) {
            LJIIJ(file);
            return;
        }
        LJIIJ(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
        while (it.hasNext()) {
            File file2 = (File) it.next();
            Intrinsics.checkNotNull(file2);
            LJIIJ(file2);
        }
    }

    public static void LJIIJ(File file) {
        if (LJIIIIZZ(file, LJII())) {
            String name = file.getName();
            file.getAbsolutePath();
            File parentFile = file.getParentFile();
            Intrinsics.checkNotNull(name);
            String strSubstring = name.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) name, "_auto_clean_rename", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            File file2 = new File(parentFile, strSubstring);
            file.renameTo(file2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recover file ");
            sb.append(file.getAbsolutePath());
            sb.append(" --> ");
            sb.append(file2.getAbsolutePath());
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("can not recover file ");
        sb2.append(file.getAbsolutePath());
        StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01ea  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(android.content.Context r16) {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aweme.storage.autoclean.CommonExpireAutoCleanV2.LIZLLL(android.content.Context):void");
    }

    public static boolean LJIIIIZZ(File file, Pattern pattern) {
        return pattern.matcher(file.getName()).find();
    }

    public static boolean LIZ(File file, long j) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return true;
        }
        Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
        while (it.hasNext()) {
            File file2 = (File) it.next();
            if (file2.isDirectory()) {
                Intrinsics.checkNotNull(file2);
                if (!LIZ(file2, j)) {
                    return false;
                }
            } else if (file2.lastModified() > j) {
                return false;
            }
        }
        return true;
    }

    public static void LJ(File file, CommonAutoCleanFileConfig commonAutoCleanFileConfig) {
        boolean z;
        File parentFile = file.getParentFile();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getName());
        sb.append("_auto_clean_rename");
        File file2 = new File(parentFile, StringBuilderCache.release(sb));
        boolean z2 = true;
        if (file2.exists()) {
            Integer target = commonAutoCleanFileConfig.getTarget();
            int value = AutoCleanTargetType.SELF.getValue();
            if (target != null && target.intValue() == value) {
                z = true;
            } else {
                z = false;
            }
            LIZJ(file2, commonAutoCleanFileConfig, z);
        }
        if (file.exists()) {
            Integer target2 = commonAutoCleanFileConfig.getTarget();
            int value2 = AutoCleanTargetType.SELF.getValue();
            if (target2 == null || target2.intValue() != value2) {
                z2 = false;
            }
            LIZJ(file, commonAutoCleanFileConfig, z2);
        }
    }

    public static void LIZIZ(File file, CommonAutoCleanFileConfig commonAutoCleanFileConfig) {
        Integer operate = commonAutoCleanFileConfig.getOperate();
        int value = AutoCleanOperateMode.DELETE.getValue();
        if (operate != null && operate.intValue() == value) {
            if (file.exists()) {
                if (file.isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    return;
                } else {
                    FilesKt__UtilsKt.deleteRecursively(file);
                    return;
                }
            }
            return;
        }
        int value2 = AutoCleanOperateMode.RENAME_DELETE.getValue();
        if (operate != null && operate.intValue() == value2) {
            if (!file.exists()) {
                return;
            }
            if (file.isFile()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            if (!LJIIIIZZ(file, LJII())) {
                File parentFile = file.getParentFile();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(file.getName());
                sb.append("_auto_clean_rename");
                File file2 = new File(parentFile, StringBuilderCache.release(sb));
                file.renameTo(file2);
                FilesKt__UtilsKt.deleteRecursively(file2);
                return;
            }
            FilesKt__UtilsKt.deleteRecursively(file);
            return;
        }
        int value3 = AutoCleanOperateMode.RENAME.getValue();
        if (operate != null && operate.intValue() == value3) {
            if (!LJIIIIZZ(file, LJII())) {
                String name = file.getName();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(name);
                sb2.append("_auto_clean_rename");
                File file3 = new File(file.getParentFile(), StringBuilderCache.release(sb2));
                if (file.renameTo(file3)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("rename file ");
                    sb3.append(file.getAbsolutePath());
                    sb3.append(" --> ");
                    sb3.append(file3.getAbsolutePath());
                    StringBuilderCache.release(sb3);
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("rename file failed ");
                sb4.append(file.getAbsolutePath());
                StringBuilderCache.release(sb4);
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(file.getAbsolutePath());
            sb5.append(" has renamed");
            StringBuilderCache.release(sb5);
            return;
        }
        int value4 = AutoCleanOperateMode.RECOVER.getValue();
        if (operate == null || operate.intValue() != value4) {
            return;
        }
        LJIIIZ(file);
    }

    public static void LIZJ(File directory, CommonAutoCleanFileConfig commonAutoCleanFileConfig, boolean z) {
        int length;
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(commonAutoCleanFileConfig, "commonAutoCleanFileConfig");
        Integer operate = commonAutoCleanFileConfig.getOperate();
        int value = AutoCleanOperateMode.RECOVER.getValue();
        if (operate != null && operate.intValue() == value) {
            LJIIIZ(directory);
            return;
        }
        Long expire = commonAutoCleanFileConfig.getExpire();
        if (expire != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(expire.longValue());
            if (!directory.isDirectory()) {
                if (directory.lastModified() <= jCurrentTimeMillis) {
                    LIZIZ(directory, commonAutoCleanFileConfig);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clean file: ");
                    sb.append(directory.getAbsolutePath());
                    StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cant clean file: ");
                    sb2.append(directory.getAbsolutePath());
                    StringBuilderCache.release(sb2);
                }
            }
            if (z) {
                if (LIZ(directory, jCurrentTimeMillis)) {
                    LIZIZ(directory, commonAutoCleanFileConfig);
                    return;
                }
                return;
            }
            File[] fileArrListFiles = directory.listFiles();
            if (fileArrListFiles != null) {
                length = fileArrListFiles.length;
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it.hasNext()) {
                    File file = (File) it.next();
                    if (file.isDirectory()) {
                        Integer target = commonAutoCleanFileConfig.getTarget();
                        int value2 = AutoCleanTargetType.CHILD_FILE.getValue();
                        if (target == null || target.intValue() != value2) {
                            Intrinsics.checkNotNull(file);
                            if (LIZ(file, jCurrentTimeMillis)) {
                                LIZIZ(file, commonAutoCleanFileConfig);
                            }
                        }
                    } else if (file.lastModified() <= jCurrentTimeMillis) {
                        Intrinsics.checkNotNull(file);
                        LIZIZ(file, commonAutoCleanFileConfig);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("clean child file: ");
                        sb3.append(file.getAbsolutePath());
                        StringBuilderCache.release(sb3);
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("cant clean child file: ");
                        sb4.append(file.getAbsolutePath());
                        StringBuilderCache.release(sb4);
                    }
                }
            } else {
                length = 0;
            }
            if (directory.isDirectory()) {
                File[] fileArrListFiles2 = directory.listFiles();
                if ((fileArrListFiles2 == null || fileArrListFiles2.length == 0) && length > 0 && ((Boolean) CommonAutoCleanSettingsBugfix.LIZ.getValue()).booleanValue()) {
                    FilesKt__UtilsKt.deleteRecursively(directory);
                }
            }
        }
    }

    public static void LJFF(File file, int i, List list, CommonAutoCleanFileConfig commonAutoCleanFileConfig) {
        if (!file.exists()) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        if (i >= arrayList.size()) {
            LJ(file, commonAutoCleanFileConfig);
            return;
        }
        C02R2 c02r2 = (C02R2) arrayList.get(i);
        if (!c02r2.LIZ) {
            LJFF(new File(file, c02r2.LIZIZ), i + 1, list, commonAutoCleanFileConfig);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(c02r2.LIZIZ);
        Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
        while (it.hasNext()) {
            File file2 = (File) it.next();
            Intrinsics.checkNotNull(file2);
            String strLJI = LJI(file2);
            if (!StringsKt__StringsKt.isBlank(strLJI) && patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(strLJI).find()) {
                LJFF(file2, i + 1, list, commonAutoCleanFileConfig);
            }
        }
    }

    public static final void LJIIJJI(StringBuilder sb, List<C02R2> list, StringBuilder sb2, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2) {
        boolean z;
        if (sb.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ((ArrayList) list).add(new C02R2(true, string));
        }
        if (sb2.length() > 0) {
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            ((ArrayList) list).add(new C02R2(false, string2));
        }
        StringsKt.clear(sb);
        StringsKt.clear(sb2);
        booleanRef.element = false;
        booleanRef2.element = false;
    }
}
