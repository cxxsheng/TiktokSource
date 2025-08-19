package X;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import androidx.core.provider.FontsContractCompat;
import com.GlobalProxyLancet;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: X.1A1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2176821A1d extends C2176811A1c {
    public final Class<?> LJFF;
    public final Constructor<?> LJI;
    public final Method LJII;
    public final Method LJIIIIZZ;
    public final Method LJIIIZ;
    public final Method LJIIJ;
    public final Method LJIIJJI;

    public C2176821A1d() throws NoSuchMethodException, SecurityException {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Method method;
        Constructor<?> constructor;
        Method methodLJIIJJI;
        Method methodLJIIL;
        Method method2;
        Method methodLJIILIIL;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.FontFamily");
            constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(new Class[0]);
            methodLJIIJJI = LJIIJJI(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            methodLJIIL = LJIIL(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("freeze", new Class[0]);
            method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("abortCreation", new Class[0]);
            methodLJIILIIL = LJIILIIL(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
            method = null;
            constructor = null;
            methodLJIIJJI = null;
            methodLJIIL = null;
            method2 = null;
            methodLJIILIIL = null;
        }
        this.LJFF = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        this.LJI = constructor;
        this.LJII = methodLJIIJJI;
        this.LJIIIIZZ = methodLJIIL;
        this.LJIIIZ = method2;
        this.LJIIJ = method;
        this.LJIIJJI = methodLJIILIIL;
    }

    public static Method LJIIL(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public final boolean LJIIJ(Object obj) {
        try {
            return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIIIZ, obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Method LJIIJJI(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public Typeface LJIIIZ(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        try {
            Object objNewInstance = Array.newInstance(this.LJFF, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIIJJI, null, new Object[]{objNewInstance, -1, -1});
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method LJIILIIL(Class<?> cls) throws NoSuchMethodException, SecurityException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // X.C2176811A1c, X.C2176851A1g
    public final Typeface LIZ(Context context, C2176891A1k c2176891A1k, Resources resources, int i) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        Object objNewInstance;
        if (this.LJII != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return super.LIZ(context, c2176891A1k, resources, i);
        }
        try {
            objNewInstance = this.LJI.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (C2176881A1j c2176881A1j : c2176891A1k.LIZ) {
            if (!LJIIIIZZ(context, objNewInstance, c2176881A1j.LIZ, c2176881A1j.LJ, c2176881A1j.LIZIZ, c2176881A1j.LIZJ ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c2176881A1j.LIZLLL))) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIIJ, objNewInstance, new Object[0]);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
                return null;
            }
        }
        if (!LJIIJ(objNewInstance)) {
            return null;
        }
        return LJIIIZ(objNewInstance);
    }

    @Override // X.C2176811A1c, X.C2176851A1g
    public final Typeface LIZIZ(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) throws IllegalAccessException, InstantiationException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        Object objNewInstance;
        Typeface typefaceLJIIIZ;
        boolean zBooleanValue;
        if (fontInfoArr.length < 1) {
            return null;
        }
        if (this.LJII != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            FontsContractCompat.FontInfo fontInfoLJFF = LJFF(i, fontInfoArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(fontInfoLJFF.getUri(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(fontInfoLJFF.getWeight()).setItalic(fontInfoLJFF.isItalic()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> mapLJFF = C2176791A1a.LJFF(context, fontInfoArr, cancellationSignal);
        try {
            objNewInstance = this.LJI.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused2) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        boolean z2 = false;
        for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
            ByteBuffer byteBuffer = mapLJFF.get(fontInfo.getUri());
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIIIIZZ, objNewInstance, new Object[]{byteBuffer, Integer.valueOf(fontInfo.getTtcIndex()), null, Integer.valueOf(fontInfo.getWeight()), Integer.valueOf(fontInfo.isItalic() ? 1 : 0)})).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused3) {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    z2 = true;
                } else {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIIJ, objNewInstance, new Object[0]);
                    } catch (IllegalAccessException | InvocationTargetException unused4) {
                    }
                    return null;
                }
            }
        }
        if (!z2) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIIJ, objNewInstance, new Object[0]);
            } catch (IllegalAccessException | InvocationTargetException unused5) {
            }
            return null;
        }
        if (!LJIIJ(objNewInstance) || (typefaceLJIIIZ = LJIIIZ(objNewInstance)) == null) {
            return null;
        }
        return Typeface.create(typefaceLJIIIZ, i);
    }

    @Override // X.C2176851A1g
    public final Typeface LIZLLL(Context context, Resources resources, int i, String str, int i2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        Object objNewInstance;
        if (this.LJII != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return super.LIZLLL(context, resources, i, str, i2);
        }
        try {
            objNewInstance = this.LJI.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        if (!LJIIIIZZ(context, objNewInstance, str, 0, -1, -1, null)) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIIJ, objNewInstance, new Object[0]);
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
            return null;
        }
        if (!LJIIJ(objNewInstance)) {
            return null;
        }
        return LJIIIZ(objNewInstance);
    }

    public final boolean LJIIIIZZ(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJII, obj, new Object[]{context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }
}
