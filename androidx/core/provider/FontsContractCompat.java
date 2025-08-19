package androidx.core.provider;

import X.AbstractC2177011A1w;
import X.C1A1Z;
import X.C2176791A1a;
import X.C2176911A1m;
import X.C2176931A1o;
import X.C2176941A1p;
import X.C2176971A1s;
import X.C2176981A1t;
import Y.ACallableS4S1201000_45;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes41.dex */
public class FontsContractCompat {
    public static final String PARCEL_FONT_RESULTS = "font_results";
    public static final int RESULT_CODE_PROVIDER_NOT_FOUND = -1;
    public static final int RESULT_CODE_WRONG_CERTIFICATES = -2;

    public static final class Columns implements BaseColumns {
    }

    public static class FontRequestCallback {
        public static final int RESULT_OK = 0;

        public void onTypefaceRequestFailed(int i) {
        }

        public void onTypefaceRetrieved(Typeface typeface) {
        }
    }

    public static class FontFamilyResult {
        public final FontInfo[] mFonts;
        public final int mStatusCode;

        public FontInfo[] getFonts() {
            return this.mFonts;
        }

        public int getStatusCode() {
            return this.mStatusCode;
        }

        public FontFamilyResult(int i, FontInfo[] fontInfoArr) {
            this.mStatusCode = i;
            this.mFonts = fontInfoArr;
        }

        public static FontFamilyResult create(int i, FontInfo[] fontInfoArr) {
            return new FontFamilyResult(i, fontInfoArr);
        }
    }

    public static class FontInfo {
        public final boolean mItalic;
        public final int mResultCode;
        public final int mTtcIndex;
        public final Uri mUri;
        public final int mWeight;

        public int getResultCode() {
            return this.mResultCode;
        }

        public int getTtcIndex() {
            return this.mTtcIndex;
        }

        public Uri getUri() {
            return this.mUri;
        }

        public int getWeight() {
            return this.mWeight;
        }

        public boolean isItalic() {
            return this.mItalic;
        }

        public static FontInfo create(Uri uri, int i, int i2, boolean z, int i3) {
            return new FontInfo(uri, i, i2, z, i3);
        }

        public FontInfo(Uri uri, int i, int i2, boolean z, int i3) {
            uri.getClass();
            this.mUri = uri;
            this.mTtcIndex = i;
            this.mWeight = i2;
            this.mItalic = z;
            this.mResultCode = i3;
        }
    }

    public static void resetCache() {
        C2176931A1o.LIZ.evictAll();
    }

    public static void resetTypefaceCache() {
        C2176931A1o.LIZ.evictAll();
    }

    public static Typeface buildTypeface(Context context, CancellationSignal cancellationSignal, FontInfo[] fontInfoArr) {
        return C2176911A1m.LIZ.LIZIZ(context, cancellationSignal, fontInfoArr, 0);
    }

    public static FontFamilyResult fetchFonts(Context context, CancellationSignal cancellationSignal, FontRequest fontRequest) {
        return C1A1Z.LIZIZ(context, cancellationSignal, fontRequest);
    }

    public static ProviderInfo getProvider(PackageManager packageManager, FontRequest fontRequest, Resources resources) {
        return C1A1Z.LIZJ(packageManager, fontRequest, resources);
    }

    public static Map<Uri, ByteBuffer> prepareFontData(Context context, FontInfo[] fontInfoArr, CancellationSignal cancellationSignal) {
        return C2176791A1a.LJFF(context, fontInfoArr, cancellationSignal);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0LWU] */
    public static void requestFont(Context context, FontRequest fontRequest, FontRequestCallback fontRequestCallback, final Handler handler) {
        C2176941A1p c2176941A1p = new C2176941A1p(fontRequestCallback);
        C2176931A1o.LIZIZ(context.getApplicationContext(), fontRequest, 0, new Executor(handler) { // from class: X.0LWU
            public final Handler a;

            {
                handler.getClass();
                this.a = handler;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Handler handler2 = this.a;
                runnable.getClass();
                if (handler2.post(runnable)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append(" is shutting down");
                throw new RejectedExecutionException(StringBuilderCache.release(sb));
            }
        }, c2176941A1p);
    }

    public static Typeface getFontSync(Context context, FontRequest fontRequest, AbstractC2177011A1w abstractC2177011A1w, Handler handler, boolean z, int i, int i2) {
        return requestFont(context, fontRequest, i2, z, i, AbstractC2177011A1w.getHandler(handler), new C2176981A1t(abstractC2177011A1w));
    }

    public static Typeface requestFont(Context context, FontRequest fontRequest, int i, boolean z, int i2, Handler handler, FontRequestCallback fontRequestCallback) {
        C2176941A1p c2176941A1p = new C2176941A1p(fontRequestCallback, handler);
        if (z) {
            RenamedLruCache<String, Typeface> renamedLruCache = C2176931A1o.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fontRequest.getId());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            Typeface typeface = C2176931A1o.LIZ.get(strRelease);
            if (typeface != null) {
                c2176941A1p.LIZ(new C2176971A1s(typeface));
                return typeface;
            }
            if (i2 == -1) {
                C2176971A1s c2176971A1sLIZ = C2176931A1o.LIZ(strRelease, context, fontRequest, i);
                c2176941A1p.LIZ(c2176971A1sLIZ);
                return c2176971A1sLIZ.LIZ;
            }
            try {
                try {
                    try {
                        C2176971A1s c2176971A1s = (C2176971A1s) C2176931A1o.LIZIZ.submit(new ACallableS4S1201000_45(strRelease, context, fontRequest, i, 0)).get(i2, TimeUnit.MILLISECONDS);
                        c2176941A1p.LIZ(c2176971A1s);
                        return c2176971A1s.LIZ;
                    } catch (TimeoutException unused) {
                        throw new InterruptedException("timeout");
                    }
                } catch (InterruptedException e) {
                    throw e;
                } catch (ExecutionException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (InterruptedException unused2) {
                c2176941A1p.LIZ(new C2176971A1s(-3));
                return null;
            }
        }
        return C2176931A1o.LIZIZ(context, fontRequest, i, null, c2176941A1p);
    }
}
