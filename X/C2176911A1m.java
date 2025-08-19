package X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import androidx.collection.RenamedLruCache;
import androidx.core.provider.FontsContractCompat;
import com.GlobalProxyLancet;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.1A1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176911A1m {
    public static final C2176851A1g LIZ;
    public static final RenamedLruCache<String, Typeface> LIZIZ;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            LIZ = new C2176851A1g() { // from class: X.1A1f
                @Override // X.C2176851A1g
                public final Typeface LIZJ(Context context, InputStream inputStream) {
                    throw new RuntimeException("Do not use this function in API 29 or later.");
                }

                @Override // X.C2176851A1g
                public final FontsContractCompat.FontInfo LJFF(int i2, FontsContractCompat.FontInfo[] fontInfoArr) {
                    throw new RuntimeException("Do not use this function in API 29 or later.");
                }

                public static int LJII(FontStyle fontStyle, FontStyle fontStyle2) {
                    int i2;
                    int iAbs = Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100;
                    if (fontStyle.getSlant() == fontStyle2.getSlant()) {
                        i2 = 0;
                    } else {
                        i2 = 2;
                    }
                    return iAbs + i2;
                }

                public static Font LJI(FontFamily fontFamily, int i2) {
                    int i3;
                    int i4;
                    if ((i2 & 1) != 0) {
                        i3 = 700;
                    } else {
                        i3 = 400;
                    }
                    if ((i2 & 2) != 0) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    FontStyle fontStyle = new FontStyle(i3, i4);
                    Font font = fontFamily.getFont(0);
                    int iLJII = LJII(fontStyle, font.getStyle());
                    for (int i5 = 1; i5 < fontFamily.getSize(); i5++) {
                        Font font2 = fontFamily.getFont(i5);
                        int iLJII2 = LJII(fontStyle, font2.getStyle());
                        if (iLJII2 < iLJII) {
                            font = font2;
                            iLJII = iLJII2;
                        }
                    }
                    return font;
                }

                @Override // X.C2176851A1g
                public final Typeface LIZ(Context context, C2176891A1k c2176891A1k, Resources resources, int i2) throws IOException {
                    int i3;
                    try {
                        FontFamily.Builder builder = null;
                        for (C2176881A1j c2176881A1j : c2176891A1k.LIZ) {
                            try {
                                Font.Builder weight = new Font.Builder(resources, c2176881A1j.LJFF).setWeight(c2176881A1j.LIZIZ);
                                if (c2176881A1j.LIZJ) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                Font fontBuild = weight.setSlant(i3).setTtcIndex(c2176881A1j.LJ).setFontVariationSettings(c2176881A1j.LIZLLL).build();
                                if (builder == null) {
                                    builder = new FontFamily.Builder(fontBuild);
                                } else {
                                    builder.addFont(fontBuild);
                                }
                            } catch (IOException unused) {
                            }
                        }
                        if (builder == null) {
                            return null;
                        }
                        FontFamily fontFamilyBuild = builder.build();
                        return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(LJI(fontFamilyBuild, i2).getStyle()).build();
                    } catch (Exception unused2) {
                        return null;
                    }
                }

                @Override // X.C2176851A1g
                public final Typeface LIZIZ(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i2) throws IOException {
                    int i3;
                    ContentResolver contentResolver = context.getContentResolver();
                    try {
                        FontFamily.Builder builder = null;
                        for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
                            try {
                                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(fontInfo.getUri(), "r", cancellationSignal);
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    try {
                                        Font.Builder weight = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(fontInfo.getWeight());
                                        if (fontInfo.isItalic()) {
                                            i3 = 1;
                                        } else {
                                            i3 = 0;
                                        }
                                        Font fontBuild = weight.setSlant(i3).setTtcIndex(fontInfo.getTtcIndex()).build();
                                        if (builder == null) {
                                            builder = new FontFamily.Builder(fontBuild);
                                        } else {
                                            builder.addFont(fontBuild);
                                        }
                                        parcelFileDescriptorOpenFileDescriptor.close();
                                    } catch (Throwable th) {
                                        try {
                                            parcelFileDescriptorOpenFileDescriptor.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                        throw th;
                                    }
                                } else {
                                    continue;
                                }
                            } catch (IOException unused) {
                            }
                        }
                        if (builder == null) {
                            return null;
                        }
                        FontFamily fontFamilyBuild = builder.build();
                        return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(LJI(fontFamilyBuild, i2).getStyle()).build();
                    } catch (Exception unused2) {
                        return null;
                    }
                }

                @Override // X.C2176851A1g
                public final Typeface LIZLLL(Context context, Resources resources, int i2, String str, int i3) throws IOException {
                    try {
                        Font fontBuild = new Font.Builder(resources, i2).build();
                        return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
                    } catch (Exception unused) {
                        return null;
                    }
                }
            };
        } else if (i >= 28) {
            LIZ = new C2176821A1d() { // from class: X.19sM
                @Override // X.C2176821A1d
                public final Typeface LJIIIZ(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
                    try {
                        Object objNewInstance = Array.newInstance(this.LJFF, 1);
                        Array.set(objNewInstance, 0, obj);
                        return (Typeface) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIIJJI, null, new Object[]{objNewInstance, "sans-serif", -1, -1});
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        throw new RuntimeException(e);
                    }
                }

                @Override // X.C2176821A1d
                public final Method LJIILIIL(Class<?> cls) throws NoSuchMethodException, SecurityException {
                    Class cls2 = Integer.TYPE;
                    Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), String.class, cls2, cls2);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                }
            };
        } else if (i >= 26) {
            LIZ = new C2176821A1d();
        } else if (i >= 24 && C2176831A1e.LIZJ != null) {
            LIZ = new C2176831A1e();
        } else {
            LIZ = new C2176811A1c();
        }
        LIZIZ = new RenamedLruCache<>(16);
    }

    public static String LIZIZ(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface LIZ(Context context, InterfaceC2176901A1l interfaceC2176901A1l, Resources resources, int i, String str, int i2, int i3, AbstractC2177011A1w abstractC2177011A1w, Handler handler, boolean z) {
        Typeface typefaceLIZ;
        int i4;
        if (interfaceC2176901A1l instanceof C2176921A1n) {
            C2176921A1n c2176921A1n = (C2176921A1n) interfaceC2176901A1l;
            String str2 = c2176921A1n.LIZLLL;
            boolean z2 = false;
            if (str2 != null && !str2.isEmpty()) {
                Typeface typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                    if (abstractC2177011A1w != null) {
                        abstractC2177011A1w.callbackSuccessAsync(typefaceCreate, handler);
                    }
                    return typefaceCreate;
                }
            }
            if (z) {
                if (c2176921A1n.LIZJ == 0) {
                }
                i4 = c2176921A1n.LIZIZ;
                typefaceLIZ = FontsContractCompat.requestFont(context, c2176921A1n.LIZ, i3, z2, i4, AbstractC2177011A1w.getHandler(handler), new C2176981A1t(abstractC2177011A1w));
            } else {
                if (abstractC2177011A1w == null) {
                }
                i4 = -1;
                typefaceLIZ = FontsContractCompat.requestFont(context, c2176921A1n.LIZ, i3, z2, i4, AbstractC2177011A1w.getHandler(handler), new C2176981A1t(abstractC2177011A1w));
            }
            z2 = true;
            if (z) {
                i4 = c2176921A1n.LIZIZ;
            } else {
                i4 = -1;
            }
            typefaceLIZ = FontsContractCompat.requestFont(context, c2176921A1n.LIZ, i3, z2, i4, AbstractC2177011A1w.getHandler(handler), new C2176981A1t(abstractC2177011A1w));
        } else {
            typefaceLIZ = LIZ.LIZ(context, (C2176891A1k) interfaceC2176901A1l, resources, i3);
            if (abstractC2177011A1w != null) {
                if (typefaceLIZ != null) {
                    abstractC2177011A1w.callbackSuccessAsync(typefaceLIZ, handler);
                } else {
                    abstractC2177011A1w.callbackFailAsync(-3, handler);
                    return typefaceLIZ;
                }
            }
            LIZIZ.put(LIZIZ(resources, i, str, i2, i3), typefaceLIZ);
            return typefaceLIZ;
        }
        if (typefaceLIZ != null) {
            LIZIZ.put(LIZIZ(resources, i, str, i2, i3), typefaceLIZ);
        }
        return typefaceLIZ;
    }
}
