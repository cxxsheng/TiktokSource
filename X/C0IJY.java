package X;

import android.app.Application;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IJY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJY extends AbstractC468680IJj {
    public static final String[] LJ = {"cap", "shot", "record", "截", "录", "movies"};
    public static final Set<String> LJFF = SetsKt__SetsKt.setOf((Object[]) new String[]{".mp4", ".avi", ".mkv", ".mov", ".wmv", ".flv", ".webm", ".mpeg", ".mpg", ".3gp", ".m4v"});
    public final C468670IJi LIZJ;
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
        int columnIndexOrThrow2;
        boolean z2;
        Application application = ReplayContext.LIZ;
        Uri uri = this.LIZLLL;
        Intrinsics.checkNotNullParameter(uri, "uri");
        ArrayList arrayList = new ArrayList();
        if (application != null) {
            Cursor cursorLIZ = null;
            try {
                cursorLIZ = C0HER.LIZ(uri, application, 1, C0HER.LIZJ, C0HER.LIZLLL);
                if (cursorLIZ != null) {
                    int columnIndexOrThrow3 = cursorLIZ.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow4 = cursorLIZ.getColumnIndexOrThrow("_display_name");
                    int columnIndexOrThrow5 = cursorLIZ.getColumnIndexOrThrow("date_modified");
                    int columnIndexOrThrow6 = cursorLIZ.getColumnIndexOrThrow("date_added");
                    int columnIndexOrThrow7 = cursorLIZ.getColumnIndexOrThrow("mime_type");
                    int columnIndexOrThrow8 = cursorLIZ.getColumnIndexOrThrow("_size");
                    int columnIndexOrThrow9 = cursorLIZ.getColumnIndexOrThrow("width");
                    int columnIndexOrThrow10 = cursorLIZ.getColumnIndexOrThrow("height");
                    int columnIndexOrThrow11 = cursorLIZ.getColumnIndexOrThrow("duration");
                    int columnIndexOrThrow12 = cursorLIZ.getColumnIndexOrThrow("datetaken");
                    int columnIndexOrThrow13 = cursorLIZ.getColumnIndexOrThrow("resolution");
                    if (Build.VERSION.SDK_INT >= 29) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        columnIndexOrThrow = 0;
                        columnIndexOrThrow2 = 0;
                    } else {
                        columnIndexOrThrow = cursorLIZ.getColumnIndexOrThrow("relative_path");
                        columnIndexOrThrow2 = cursorLIZ.getColumnIndexOrThrow("orientation");
                    }
                    int columnIndexOrThrow14 = cursorLIZ.getColumnIndexOrThrow("_data");
                    while (cursorLIZ.moveToNext()) {
                        C0IJZ c0ijz = new C0IJZ();
                        long j = cursorLIZ.getLong(columnIndexOrThrow3);
                        c0ijz.LIZ = j;
                        int i = cursorLIZ.getInt(columnIndexOrThrow9);
                        int i2 = cursorLIZ.getInt(columnIndexOrThrow10);
                        c0ijz.LIZIZ = cursorLIZ.getString(columnIndexOrThrow4);
                        c0ijz.LIZJ = cursorLIZ.getLong(columnIndexOrThrow5);
                        c0ijz.LIZLLL = cursorLIZ.getLong(columnIndexOrThrow6);
                        c0ijz.LJ = cursorLIZ.getString(columnIndexOrThrow7);
                        c0ijz.LJI = cursorLIZ.getLong(columnIndexOrThrow8);
                        c0ijz.LJII = i;
                        c0ijz.LJIIIIZZ = i2;
                        c0ijz.LJFF = cursorLIZ.getLong(columnIndexOrThrow11);
                        c0ijz.LJIIJJI = cursorLIZ.getLong(columnIndexOrThrow12);
                        c0ijz.LJIILIIL = cursorLIZ.getString(columnIndexOrThrow13);
                        if (Build.VERSION.SDK_INT >= 29) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            String string = cursorLIZ.getString(columnIndexOrThrow);
                            int i3 = cursorLIZ.getInt(columnIndexOrThrow2);
                            if (string == null) {
                                string = cursorLIZ.getString(columnIndexOrThrow14);
                            }
                            c0ijz.LJIIJ = string;
                            c0ijz.LJIIL = i3;
                            if (i3 == 90 || i3 == 270) {
                                c0ijz.LJII = i2;
                                c0ijz.LJIIIIZZ = i;
                            }
                        } else {
                            String string2 = cursorLIZ.getString(columnIndexOrThrow14);
                            try {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(string2);
                                sb.append(File.separator);
                                c0ijz.LJIIJ = StringBuilderCache.release(sb);
                            } catch (IndexOutOfBoundsException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.rep2.bu.screencapter.CursorUtil", "getVideos", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                                c0ijz.LJIIJ = "";
                            }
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
        return C468600IJb.LIZ(str);
    }

    public C0IJY(Uri mediaUri) {
        Intrinsics.checkNotNullParameter(mediaUri, "mediaUri");
        this.LIZLLL = mediaUri;
        this.LIZJ = C468670IJi.LIZ;
    }

    @Override // X.AbstractC468680IJj
    public final int LIZJ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (Build.VERSION.SDK_INT >= 33 && ctx.getApplicationInfo().targetSdkVersion >= 33) {
            return ContextCompat.checkSelfPermission(ctx, "android.permission.READ_MEDIA_VIDEO");
        }
        return ContextCompat.checkSelfPermission(ctx, "android.permission.READ_EXTERNAL_STORAGE");
    }
}
