package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import com.GlobalProxyLancet;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class bd {
    public static void a(Bitmap bitmap, byte[] bArr) {
        int width = bitmap.getWidth() - 2;
        int[] iArr = new int[width];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr, 0, width, 1, bitmap.getHeight() - 1, width, 1);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= width) {
                break;
            }
            if (-16777216 == iArr[i2]) {
                a(bArr, 12, i2);
                break;
            }
            i2++;
        }
        int i3 = width - 1;
        while (true) {
            if (i3 < 0) {
                break;
            }
            if (-16777216 == iArr[i3]) {
                a(bArr, 16, (width - i3) - 2);
                break;
            }
            i3--;
        }
        int height = bitmap.getHeight() - 2;
        int[] iArr2 = new int[height];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr2, 0, 1, bitmap.getWidth() - 1, 0, 1, height);
        while (true) {
            if (i >= height) {
                break;
            }
            if (-16777216 == iArr2[i]) {
                a(bArr, 20, i);
                break;
            }
            i++;
        }
        for (int i4 = height - 1; i4 >= 0; i4--) {
            if (-16777216 == iArr2[i4]) {
                a(bArr, 24, (height - i4) - 2);
                return;
            }
        }
    }

    public static Bitmap a(InputStream inputStream) {
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream);
            byte[] bArrA = a(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
            if (bArrA != null && NinePatch.isNinePatchChunk(bArrA)) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, 1, 1, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getWidth() - 2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getHeight() - 2);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.recycle();
                if (Build.VERSION.SDK_INT >= 28) {
                    Method declaredMethod = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getClass().getDeclaredMethod("setNinePatchChunk", byte[].class);
                    declaredMethod.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new Object[]{bArrA});
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }
                Field declaredField = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getClass().getDeclaredField("mNinePatchChunk");
                declaredField.setAccessible(true);
                declaredField.set(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bArrA);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] a(Bitmap bitmap) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i = 0; i < 32; i++) {
                byteArrayOutputStream.write(0);
            }
            int i2 = width - 2;
            int[] iArr = new int[i2];
            int i3 = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr, 0, width, 1, 0, i2, 1);
            if (iArr[0] == -16777216) {
                z = true;
            } else {
                z = false;
            }
            if (iArr[i2 - 1] == -16777216) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                if (i3 != iArr[i5]) {
                    i4++;
                    a(byteArrayOutputStream, i5);
                    i3 = iArr[i5];
                }
            }
            if (z2) {
                i4++;
                a(byteArrayOutputStream, i2);
            }
            int i6 = i4 + 1;
            if (z) {
                i6--;
            }
            if (z2) {
                i6--;
            }
            int i7 = height - 2;
            int[] iArr2 = new int[i7];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr2, 0, 1, 0, 1, 1, i7);
            if (iArr2[0] == -16777216) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (iArr2[i7 - 1] == -16777216) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < i7; i10++) {
                if (i8 != iArr2[i10]) {
                    i9++;
                    a(byteArrayOutputStream, i10);
                    i8 = iArr2[i10];
                }
            }
            if (z4) {
                i9++;
                a(byteArrayOutputStream, i7);
            }
            int i11 = i9 + 1;
            if (z3) {
                i11--;
            }
            if (z4) {
                i11--;
            }
            int i12 = 0;
            while (true) {
                int i13 = i6 * i11;
                if (i12 < i13) {
                    a(byteArrayOutputStream, 1);
                    i12++;
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArray[0] = 1;
                    byteArray[1] = (byte) i4;
                    byteArray[2] = (byte) i9;
                    byteArray[3] = (byte) i13;
                    a(bitmap, byteArray);
                    return byteArray;
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Bitmap b(Context context, String str) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open(str);
        Bitmap bitmapA = a(inputStreamOpen);
        inputStreamOpen.close();
        return bitmapA;
    }

    public static void a(OutputStream outputStream, int i) throws IOException {
        outputStream.write((i >> 0) & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    public static void a(byte[] bArr, Rect rect) {
        rect.left = a(bArr, 12);
        rect.right = a(bArr, 16);
        rect.top = a(bArr, 20);
        rect.bottom = a(bArr, 24);
    }

    public static int a(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static Drawable a(Context context, String str) throws IOException {
        Bitmap bitmapB = b(context, str);
        if (bitmapB.getNinePatchChunk() == null) {
            return new BitmapDrawable(bitmapB);
        }
        Rect rect = new Rect();
        a(bitmapB.getNinePatchChunk(), rect);
        return new NinePatchDrawable(context.getResources(), bitmapB, bitmapB.getNinePatchChunk(), rect, null);
    }

    public static void a(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 0);
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) (i2 >> 16);
        bArr[i + 3] = (byte) (i2 >> 24);
    }
}
