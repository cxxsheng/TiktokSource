package X;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.LinkedHashMapWithCapacity;
import java.io.File;
import java.io.RandomAccessFile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445820HTl {
    public static final int[] LIZ = {0, 0, 0, 0, 73, 69, 78, 68, 174, 66, 96, 130};
    public static final LinkedHashMapWithCapacity<String, Boolean> LIZIZ = new LinkedHashMapWithCapacity<>(16);

    public static void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            TypeIntrinsics.asMutableMap(LIZIZ).remove(str);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00a5 -> B:49:0x00ab). Please report as a decompilation issue!!! */
    public static boolean LIZ(String str) {
        RandomAccessFile randomAccessFile;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        LinkedHashMapWithCapacity<String, Boolean> linkedHashMapWithCapacity = LIZIZ;
        if (linkedHashMapWithCapacity.containsKey(str) && linkedHashMapWithCapacity.get(str) != null) {
            Boolean bool = linkedHashMapWithCapacity.get(str);
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        String str2 = options.outMimeType;
        if (!TextUtils.isEmpty(str2)) {
            Intrinsics.checkNotNull(str2);
            RandomAccessFile randomAccessFile2 = null;
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.ima16", "chpngfor", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "png", false, 2, (Object) null)) {
                try {
                    try {
                        randomAccessFile = new RandomAccessFile(new File(str), "r");
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                    }
                    throw th;
                }
                try {
                    long filePointer = (randomAccessFile.getFilePointer() + randomAccessFile.length()) - 1;
                    randomAccessFile.seek(filePointer);
                    int i = 11;
                    while (true) {
                        if (randomAccessFile.read() != LIZ[i]) {
                            break;
                        }
                        filePointer--;
                        i--;
                        randomAccessFile.seek(filePointer);
                        if (i < 0) {
                            z = true;
                            break;
                        }
                    }
                    randomAccessFile.close();
                } catch (Exception e3) {
                    e = e3;
                    randomAccessFile2 = randomAccessFile;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.ima16", "chpngfor", "java/lang/Exception", ProfileManager.VERSION);
                    if (randomAccessFile2 != null) {
                        randomAccessFile2.close();
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    LinkedHashMapWithCapacity<String, Boolean> linkedHashMapWithCapacity2 = LIZIZ;
                    Intrinsics.checkNotNull(str);
                    linkedHashMapWithCapacity2.put(str, boolValueOf);
                    return z;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        randomAccessFile.close();
                        throw th;
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ut.ima16", "chpngfor", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        throw th;
                    }
                }
                Boolean boolValueOf2 = Boolean.valueOf(z);
                LinkedHashMapWithCapacity<String, Boolean> linkedHashMapWithCapacity22 = LIZIZ;
                Intrinsics.checkNotNull(str);
                linkedHashMapWithCapacity22.put(str, boolValueOf2);
                return z;
            }
        }
        Intrinsics.checkNotNull(str);
        linkedHashMapWithCapacity.put(str, Boolean.TRUE);
        return true;
    }
}
