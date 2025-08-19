package X;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.core.os.TraceCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0zXZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904100zXZ {
    public static final Object LJI = new Object();
    public final Context LIZ;
    public final String LIZIZ;
    public ImageAssetDelegate LIZJ;
    public final Map<String, LottieImageAsset> LIZLLL;
    public boolean LJ;
    public boolean LJFF = true;

    public final void LIZJ() {
        if (this.LJ) {
            return;
        }
        try {
            synchronized (LJI) {
                Iterator<Map.Entry<String, LottieImageAsset>> it = this.LIZLLL.entrySet().iterator();
                while (it.hasNext()) {
                    LottieImageAsset value = it.next().getValue();
                    if (value != null && !value.isFromZip()) {
                        value.setBitmap(null);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final Bitmap LIZ(String str) throws IOException {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        Bitmap bitmapCopy;
        LottieImageAsset lottieImageAsset = this.LIZLLL.get(str);
        if (lottieImageAsset == null) {
            return null;
        }
        Bitmap bitmap = lottieImageAsset.getBitmap();
        if (bitmap != null) {
            return bitmap;
        }
        lottieImageAsset.bitmapHasBeenOptMemory = false;
        lottieImageAsset.canDownSampleBitmap = false;
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        boolean z = true;
        if (c2368311HgY.LIZ && c2368311HgY.LJFF && C2367691HfY.LIZIZ()) {
            int width = lottieImageAsset.getWidth();
            int height = lottieImageAsset.getHeight();
            if (width >= 32 && height >= 32) {
                lottieImageAsset.canDownSampleBitmap = true;
            }
        }
        if (this.LIZJ != null) {
            TraceCompat.beginSection("lottie.fetchBitmap");
            Bitmap bitmapFetchBitmap = this.LIZJ.fetchBitmap(lottieImageAsset);
            TraceCompat.endSection();
            if (bitmapFetchBitmap != null) {
                ImageAssetDelegate imageAssetDelegate = this.LIZJ;
                if (!(imageAssetDelegate instanceof ImageAssetDelegateOpt) || !((ImageAssetDelegateOpt) imageAssetDelegate).forbidBitmapCopy()) {
                    z = false;
                }
                if (!z && c2368311HgY.LIZ && c2368311HgY.LIZLLL && c2368311HgY.LJIILL && this.LJFF) {
                    TraceCompat.beginSection("lottie.copyBitmap");
                    bitmapCopy = bitmapFetchBitmap.copy(bitmapFetchBitmap.getConfig(), false);
                    TraceCompat.endSection();
                } else {
                    bitmapCopy = bitmapFetchBitmap;
                }
                if (bitmapCopy != null) {
                    bitmapFetchBitmap = bitmapCopy;
                }
                LIZIZ(bitmapFetchBitmap, str);
            }
            return bitmapFetchBitmap;
        }
        String fileName = lottieImageAsset.getFileName();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = BalanceExecutionNormalLow.ID;
        if (fileName.startsWith("data:") && fileName.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(fileName.substring(fileName.indexOf(44) + 1), 0);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, str);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.LIZIZ)) {
                IllegalStateException illegalStateException = new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fileName=");
                sb.append(fileName);
                sb.append(" id=");
                sb.append(str);
                C2368341Hgb.LIZ(illegalStateException, StringBuilderCache.release(sb));
                return null;
            }
            Context context = this.LIZ;
            if (context == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("context is null!");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fileName=");
                sb2.append(fileName);
                sb2.append(" id=");
                sb2.append(str);
                C2368341Hgb.LIZ(illegalStateException2, StringBuilderCache.release(sb2));
                return null;
            }
            AssetManager assets = context.getAssets();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZIZ);
            sb3.append(fileName);
            InputStream inputStreamOpen = assets.open(StringBuilderCache.release(sb3));
            if (c2368311HgY.LIZ) {
                if (lottieImageAsset.canDownSampleBitmap) {
                    options.inSampleSize = 2;
                }
                try {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = C2367371Hf2.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpen, null, options), lottieImageAsset.getWidth(), lottieImageAsset.getHeight(), lottieImageAsset);
                } catch (IllegalArgumentException e) {
                    if (!C2368421Hgj.LIZ) {
                        return null;
                    }
                    throw e;
                } catch (OutOfMemoryError e2) {
                    if (!C2368421Hgj.LIZ) {
                        return null;
                    }
                    throw e2;
                }
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpen, null, options);
            }
            LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, str);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        } catch (IOException unused2) {
            return null;
        }
    }

    public final void LIZIZ(Bitmap bitmap, String str) {
        synchronized (LJI) {
            this.LIZLLL.get(str).setBitmap(bitmap);
        }
    }

    public C1904100zXZ(Drawable.Callback callback, String str, ImageAssetDelegate imageAssetDelegate, Map<String, LottieImageAsset> map) {
        this.LIZIZ = str;
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('/');
            this.LIZIZ = StringBuilderCache.release(sb);
        }
        if (!(callback instanceof View)) {
            this.LIZLLL = new HashMap();
            this.LIZ = null;
        } else {
            this.LIZ = ((View) callback).getContext();
            this.LIZLLL = map;
            this.LIZJ = imageAssetDelegate;
        }
    }
}
