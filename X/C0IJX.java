package X;

import android.app.Application;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IJX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJX extends AbstractC468680IJj {
    public static final String[] LJ = {"tmp.png"};
    public static final String[] LJFF = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏", "截屏录屏"};
    public static final Set<String> LJI = SetsKt__SetsKt.setOf((Object[]) new String[]{".jpg", ".jpeg", ".png", ".gif", ".bmp", ".tiff", ".tif", ".webp", ".heic", ".heif"});
    public final C468610IJc LIZJ;
    public final Uri LIZLLL;
    public AsyncContext _async_context;

    @Override // X.AbstractC468680IJj
    public final InterfaceC851870XNe LJFF() {
        return this.LIZJ;
    }

    @Override // X.AbstractC468680IJj
    public final List<C0IJZ> LJ() {
        boolean z;
        int columnIndexOrThrow;
        boolean z2;
        Application application = ReplayContext.LIZ;
        Uri uri = this.LIZLLL;
        Intrinsics.checkNotNullParameter(uri, "uri");
        ArrayList arrayList = new ArrayList();
        if (application == null) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "context is null getImages");
        } else {
            Cursor cursorLIZ = null;
            try {
                cursorLIZ = C0HER.LIZ(uri, application, 10, C0HER.LIZ, C0HER.LIZIZ);
                if (cursorLIZ != null) {
                    int columnIndexOrThrow2 = cursorLIZ.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow3 = cursorLIZ.getColumnIndexOrThrow("_display_name");
                    int columnIndexOrThrow4 = cursorLIZ.getColumnIndexOrThrow("date_modified");
                    int columnIndexOrThrow5 = cursorLIZ.getColumnIndexOrThrow("date_added");
                    int columnIndexOrThrow6 = cursorLIZ.getColumnIndexOrThrow("mime_type");
                    int columnIndexOrThrow7 = cursorLIZ.getColumnIndexOrThrow("_size");
                    int columnIndexOrThrow8 = cursorLIZ.getColumnIndexOrThrow("width");
                    int columnIndexOrThrow9 = cursorLIZ.getColumnIndexOrThrow("height");
                    int columnIndexOrThrow10 = cursorLIZ.getColumnIndexOrThrow("datetaken");
                    int columnIndexOrThrow11 = cursorLIZ.getColumnIndexOrThrow("orientation");
                    if (Build.VERSION.SDK_INT >= 29) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        columnIndexOrThrow = 0;
                    } else {
                        columnIndexOrThrow = cursorLIZ.getColumnIndexOrThrow("relative_path");
                    }
                    int columnIndexOrThrow12 = cursorLIZ.getColumnIndexOrThrow("_data");
                    StringBuilder sb = StringBuilderCache.get();
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory();
                    Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory, "Environment.getExternalStorageDirectory()");
                    sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory.getPath());
                    sb.append("/");
                    StringBuilderCache.release(sb).getClass();
                    while (cursorLIZ.moveToNext()) {
                        C0IJZ c0ijz = new C0IJZ();
                        long j = cursorLIZ.getLong(columnIndexOrThrow2);
                        c0ijz.LIZ = j;
                        c0ijz.LIZIZ = cursorLIZ.getString(columnIndexOrThrow3);
                        c0ijz.LIZJ = cursorLIZ.getLong(columnIndexOrThrow4);
                        c0ijz.LIZLLL = cursorLIZ.getLong(columnIndexOrThrow5);
                        c0ijz.LJ = cursorLIZ.getString(columnIndexOrThrow6);
                        c0ijz.LJI = cursorLIZ.getLong(columnIndexOrThrow7);
                        c0ijz.LJII = cursorLIZ.getInt(columnIndexOrThrow8);
                        c0ijz.LJIIIIZZ = cursorLIZ.getInt(columnIndexOrThrow9);
                        c0ijz.LJIIJJI = cursorLIZ.getLong(columnIndexOrThrow10);
                        c0ijz.LJIIL = cursorLIZ.getInt(columnIndexOrThrow11);
                        if (Build.VERSION.SDK_INT >= 29) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            String string = cursorLIZ.getString(columnIndexOrThrow);
                            if (string == null) {
                                string = cursorLIZ.getString(columnIndexOrThrow12);
                            }
                            c0ijz.LJIIJ = string;
                        } else {
                            c0ijz.LJIIJ = cursorLIZ.getString(columnIndexOrThrow12);
                        }
                        c0ijz.LJIIIZ = ContentUris.withAppendedId(uri, j);
                        arrayList.add(c0ijz);
                    }
                    cursorLIZ.close();
                    return arrayList;
                }
            } catch (Throwable th) {
                if (cursorLIZ != null) {
                    cursorLIZ.close();
                }
                throw th;
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC468680IJj
    public final boolean LIZ(String str) {
        return C468590IJa.LIZ(str);
    }

    public C0IJX(Uri mediaUri) {
        Intrinsics.checkNotNullParameter(mediaUri, "mediaUri");
        this.LIZLLL = mediaUri;
        this.LIZJ = C468610IJc.LIZ;
    }

    @Override // X.AbstractC468680IJj
    public final int LIZJ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (Build.VERSION.SDK_INT >= 33 && ctx.getApplicationInfo().targetSdkVersion >= 33) {
            return ContextCompat.checkSelfPermission(ctx, "android.permission.READ_MEDIA_IMAGES");
        }
        return ContextCompat.checkSelfPermission(ctx, "android.permission.READ_EXTERNAL_STORAGE");
    }
}
