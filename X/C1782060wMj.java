package X;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.util.LruCache;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;

/* renamed from: X.0wMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782060wMj {
    public static C1774580wAf LIZ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wAf] */
    public C1782060wMj() {
        final int iMaxMemory = ((int) Runtime.getRuntime().maxMemory()) / 4;
        if (LIZ == null) {
            LIZ = new LruCache<String, Bitmap>(iMaxMemory) { // from class: X.0wAf
                @Override // android.util.LruCache
                public final int sizeOf(String str, Bitmap bitmap) {
                    return bitmap.getByteCount();
                }
            };
        }
    }

    public static void LIZ(final String str, final ImageView imageView) {
        if (LIZ.get(str) == null) {
            imageView.setTag(R.id.nsg, str);
            AsyncTaskHook.execute(new PthreadAsyncTask<String, Void, Bitmap>(imageView, str) { // from class: X.0wND
                public final WeakReference<ImageView> h;
                public final String i;

                @Override // android.os.AsyncTask
                public final void onPreExecute() {
                    super.onPreExecute();
                    ImageView imageView2 = this.h.get();
                    if (imageView2 != null) {
                        imageView2.setImageBitmap(null);
                    }
                }

                @Override // android.os.AsyncTask
                public final void onPostExecute(Object obj) {
                    Bitmap bitmap = (Bitmap) obj;
                    ImageView imageView2 = this.h.get();
                    if (imageView2 != null && this.i.equals(imageView2.getTag(R.id.nsg))) {
                        imageView2.setImageBitmap(bitmap);
                    }
                }

                @Override // android.os.AsyncTask
                public final Object doInBackground(Object[] objArr) {
                    String[] strArr = (String[]) objArr;
                    Bitmap bitmap = null;
                    try {
                        Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(strArr[0], 3);
                        if (bitmapCreateVideoThumbnail == null) {
                            return null;
                        }
                        try {
                            if (C1782060wMj.LIZ.get(strArr[0]) == null) {
                                String str2 = this.i;
                                if (C1782060wMj.LIZ.get(str2) == null) {
                                    C1782060wMj.LIZ.put(str2, bitmapCreateVideoThumbnail);
                                }
                            }
                            return bitmapCreateVideoThumbnail;
                        } catch (Exception e) {
                            e = e;
                            bitmap = bitmapCreateVideoThumbnail;
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.cho3.ada.vid92", "doinba", "java/lang/Exception", ProfileManager.VERSION);
                            AppBrandLogger.stacktrace(6, "VideoThumbLoader", e.getStackTrace());
                            return bitmap;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }

                {
                    this.h = new WeakReference<>(imageView);
                    this.i = str;
                }
            }, str);
        } else {
            imageView.setImageBitmap(LIZ.get(str));
        }
    }
}
