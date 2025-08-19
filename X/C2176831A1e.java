package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.provider.FontsContractCompat;
import com.GlobalProxyLancet;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* renamed from: X.1A1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176831A1e extends C2176851A1g {
    public static final Class<?> LIZ;
    public static final Constructor<?> LIZIZ;
    public static final Method LIZJ;
    public static final Method LIZLLL;

    static {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.FontFamily");
            constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(new Class[0]);
            Class<?> cls = Integer.TYPE;
            method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("addFontWeightStyle", ByteBuffer.class, cls, List.class, cls, Boolean.TYPE);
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

    @Override // X.C2176851A1g
    public final Typeface LIZIZ(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) throws IllegalAccessException, InstantiationException, IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        Object objNewInstance;
        Typeface typeface;
        try {
            objNewInstance = LIZIZ.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        RenamedSimpleArrayMap renamedSimpleArrayMap = new RenamedSimpleArrayMap();
        for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
            Uri uri = fontInfo.getUri();
            ByteBuffer byteBufferLJ = (ByteBuffer) renamedSimpleArrayMap.get(uri);
            if (byteBufferLJ == null) {
                byteBufferLJ = C2176791A1a.LJ(context, cancellationSignal, uri);
                renamedSimpleArrayMap.put(uri, byteBufferLJ);
            }
            if (byteBufferLJ == null || !LJI(objNewInstance, byteBufferLJ, fontInfo.getTtcIndex(), fontInfo.getWeight(), fontInfo.isItalic())) {
                return null;
            }
        }
        try {
            Object objNewInstance2 = Array.newInstance(LIZ, 1);
            Array.set(objNewInstance2, 0, objNewInstance);
            typeface = (Typeface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, null, new Object[]{objNewInstance2});
        } catch (IllegalAccessException | InvocationTargetException unused2) {
            typeface = null;
        }
        if (typeface == null) {
            return null;
        }
        return Typeface.create(typeface, i);
    }

    @Override // X.C2176851A1g
    public final Typeface LIZ(Context context, C2176891A1k c2176891A1k, Resources resources, int i) throws IllegalAccessException, InstantiationException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException, NegativeArraySizeException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = LIZIZ.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (C2176881A1j c2176881A1j : c2176891A1k.LIZ) {
            int i2 = c2176881A1j.LJFF;
            File fileLIZLLL = C2176791A1a.LIZLLL(context);
            if (fileLIZLLL != null) {
                try {
                    if (C2176791A1a.LIZIZ(fileLIZLLL, resources, i2)) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileLIZLLL);
                            try {
                                FileChannel channel = fileInputStream.getChannel();
                                map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                fileInputStream.close();
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (IOException unused2) {
                            map = null;
                        }
                    } else {
                        map = null;
                    }
                } finally {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZLLL);
                }
            } else {
                map = null;
            }
            if (map == null || !LJI(objNewInstance, map, c2176881A1j.LJ, c2176881A1j.LIZIZ, c2176881A1j.LIZJ)) {
                return null;
            }
        }
        try {
            Object objNewInstance2 = Array.newInstance(LIZ, 1);
            Array.set(objNewInstance2, 0, objNewInstance);
            return (Typeface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, null, new Object[]{objNewInstance2});
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }

    public static boolean LJI(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ, obj, new Object[]{byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z)})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }
}
