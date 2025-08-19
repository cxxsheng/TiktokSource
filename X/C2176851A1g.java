package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.core.provider.FontsContractCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1A1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2176851A1g {
    public Typeface LIZ(Context context, C2176891A1k c2176891A1k, Resources resources, int i) {
        throw null;
    }

    public Typeface LIZIZ(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        throw null;
    }

    public C2176851A1g() {
        new ConcurrentHashMap();
    }

    public FontsContractCompat.FontInfo LJFF(int i, FontsContractCompat.FontInfo[] fontInfoArr) {
        return (FontsContractCompat.FontInfo) LJ(fontInfoArr, i, new InterfaceC2176861A1h<FontsContractCompat.FontInfo>() { // from class: X.1A1i
            @Override // X.InterfaceC2176861A1h
            public final int LIZ(FontsContractCompat.FontInfo fontInfo) {
                return fontInfo.getWeight();
            }

            @Override // X.InterfaceC2176861A1h
            public final boolean LIZIZ(FontsContractCompat.FontInfo fontInfo) {
                return fontInfo.isItalic();
            }
        });
    }

    public Typeface LIZJ(Context context, InputStream inputStream) {
        File fileLIZLLL = C2176791A1a.LIZLLL(context);
        if (fileLIZLLL == null) {
            return null;
        }
        try {
            if (!C2176791A1a.LIZJ(fileLIZLLL, inputStream)) {
                return null;
            }
            return GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(fileLIZLLL.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZLLL);
        }
    }

    public static <T> T LJ(T[] tArr, int i, InterfaceC2176861A1h<T> interfaceC2176861A1h) {
        int i2;
        boolean z;
        int i3;
        if ((i & 1) == 0) {
            i2 = 400;
        } else {
            i2 = 700;
        }
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        T t2 = null;
        int i4 = UserPublishActiveness.INVALID_VALUE;
        for (T t3 : tArr) {
            int iAbs = Math.abs(interfaceC2176861A1h.LIZ(t3) - i2) * 2;
            if (interfaceC2176861A1h.LIZIZ(t3) == z) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            int i5 = iAbs + i3;
            if (t2 == null || i4 > i5) {
                t2 = t3;
                i4 = i5;
            }
        }
        return t2;
    }

    public Typeface LIZLLL(Context context, Resources resources, int i, String str, int i2) {
        File fileLIZLLL = C2176791A1a.LIZLLL(context);
        if (fileLIZLLL == null) {
            return null;
        }
        try {
            if (!C2176791A1a.LIZIZ(fileLIZLLL, resources, i)) {
                return null;
            }
            return GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(fileLIZLLL.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZLLL);
        }
    }
}
