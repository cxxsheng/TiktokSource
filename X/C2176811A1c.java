package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.core.provider.FontsContractCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.1A1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2176811A1c extends C2176851A1g {
    public static Class<?> LIZ;
    public static Constructor<?> LIZIZ;
    public static Method LIZJ;
    public static Method LIZLLL;
    public static boolean LJ;

    public static void LJII() throws NoSuchMethodException, SecurityException {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (LJ) {
            return;
        }
        LJ = true;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.FontFamily");
            constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(new Class[0]);
            method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        LIZIZ = constructor;
        LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        LIZJ = method2;
        LIZLLL = method;
    }

    public static boolean LJI(int i, Object obj, String str, boolean z) throws NoSuchMethodException, SecurityException {
        LJII();
        try {
            return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ, obj, new Object[]{str, Integer.valueOf(i), Boolean.valueOf(z)})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // X.C2176851A1g
    public Typeface LIZ(Context context, C2176891A1k c2176891A1k, Resources resources, int i) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        LJII();
        try {
            Object objNewInstance = LIZIZ.newInstance(new Object[0]);
            for (C2176881A1j c2176881A1j : c2176891A1k.LIZ) {
                File fileLIZLLL = C2176791A1a.LIZLLL(context);
                if (fileLIZLLL == null) {
                    return null;
                }
                try {
                    if (!C2176791A1a.LIZIZ(fileLIZLLL, resources, c2176881A1j.LJFF)) {
                        return null;
                    }
                    if (!LJI(c2176881A1j.LIZIZ, objNewInstance, fileLIZLLL.getPath(), c2176881A1j.LIZJ)) {
                        return null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZLLL);
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZLLL);
                }
            }
            LJII();
            try {
                Object objNewInstance2 = Array.newInstance(LIZ, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, null, new Object[]{objNewInstance2});
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // X.C2176851A1g
    public Typeface LIZIZ(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) throws IOException {
        File file;
        String str;
        if (fontInfoArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(LJFF(i, fontInfoArr).getUri(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return null;
            }
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("/proc/self/fd/");
                    sb.append(parcelFileDescriptorOpenFileDescriptor.getFd());
                    str = Os.readlink(StringBuilderCache.release(sb));
                } finally {
                }
            } catch (ErrnoException unused) {
            }
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                file = new File(str);
            } else {
                file = null;
            }
            if (file != null && file.canRead()) {
                Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(file);
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                Typeface typefaceLIZJ = LIZJ(context, fileInputStream);
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceLIZJ;
            } finally {
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}
