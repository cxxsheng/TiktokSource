package X;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.lang.ref.WeakReference;

/* renamed from: X.0M6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567320M6t implements C1EAD<Cursor> {
    public static final int LJIIIZ = 1;
    public WeakReference<Context> LIZ;
    public C1EA7 LIZIZ;
    public boolean LIZJ;
    public C0M79 LIZLLL;
    public boolean LJ;
    public MediaChooseParameters LJFF;
    public C567250M6m LJI;
    public MediaChooseViewModel2 LJII;
    public final C0M77 LJIIIIZZ = new C0M77();

    @Override // X.C1EAD
    public final void LIZ() {
        if (this.LIZ.get() == null) {
            return;
        }
        MediaChooseHelper.LIZIZ("album load onLoaderReset");
        this.LIZLLL.LIZJ();
    }

    public final void LJ() {
        C1EAA c1eaaLIZ;
        Context context;
        C0M77 c0m77 = this.LJIIIIZZ;
        c0m77.LIZ = null;
        c0m77.LIZIZ = null;
        if (!this.LIZJ) {
            this.LIZJ = true;
            this.LIZIZ.LJ(LJIIIZ, null, this);
        } else {
            C1EA7 c1ea7 = this.LIZIZ;
            int i = LJIIIZ;
            if (!c1ea7.LIZIZ.b) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                    C1EA8 c1ea8 = c1ea7.LIZIZ.a.get(i);
                    if (c1ea8 != null) {
                        c1eaaLIZ = c1ea8.LIZ(false);
                    } else {
                        c1eaaLIZ = null;
                    }
                    c1ea7.LIZIZ(i, null, this, c1eaaLIZ);
                } else {
                    throw new IllegalStateException("restartLoader must be called on the main thread");
                }
            } else {
                throw new IllegalStateException("Called while creating a loader");
            }
        }
        if (this.LJII.f.containsType(16) && (context = this.LIZ.get()) != null) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (this.LJI == null) {
                this.LJI = new C567250M6m(this.LJII, 3);
            }
            this.LJI.LJFF(fragmentActivity, new InterfaceC567260M6n() { // from class: X.0M6x
                @Override // X.InterfaceC567260M6n
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC567260M6n
                public final void LIZ(Cursor cursor) {
                    String filePath;
                    Uri uri;
                    cursor.moveToFirst();
                    MediaModel mediaModelFromCursor = MediaModel.fromCursor(cursor);
                    MediaHelper mediaHelper = MediaHelper.INSTANCE;
                    String relativePath = mediaModelFromCursor.getRelativePath();
                    mediaHelper.getClass();
                    if (MediaHelper.LJI(relativePath)) {
                        filePath = mediaModelFromCursor.getRelativePath();
                    } else {
                        filePath = mediaModelFromCursor.getFilePath();
                    }
                    if (C1900090zR6.LJIILL(filePath)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("file://");
                        sb.append(filePath);
                        uri = Uri.parse(StringBuilderCache.release(sb));
                    } else {
                        uri = Uri.parse(filePath);
                    }
                    this.LIZ.LJIIIIZZ.LIZIZ = new MediaAlbum2(0, "-2", uri, "Video", cursor.getCount());
                    C567310M6s c567310M6s = this.LIZ.LJIIIIZZ.LIZ;
                    if (c567310M6s != null) {
                        MatrixCursor matrixCursor = new MatrixCursor(C567300M6r.LJIJJ);
                        this.LIZ.LIZLLL(matrixCursor, c567310M6s.a, c567310M6s.b);
                        this.LIZ.LIZLLL.LJ(new MergeCursor(new Cursor[]{matrixCursor, c567310M6s}), false);
                    }
                    C567250M6m c567250M6m = this.LIZ.LJI;
                    if (c567250M6m != null) {
                        c567250M6m.LJI();
                    }
                }
            });
            this.LJI.LJ(new MediaAlbum2(0, "-2", null, "Video", 0), this.LJII.f);
        }
    }

    @Override // X.C1EAD
    public final C1EAA LIZIZ(Bundle bundle) {
        String str;
        String[] strArr;
        Context context = this.LIZ.get();
        if (context == null) {
            return null;
        }
        this.LJ = false;
        Context applicationContext = context.getApplicationContext();
        MediaChooseParameters mediaChooseParameters = this.LJFF;
        Uri uri = C567300M6r.LJIJI;
        if (mediaChooseParameters.isImageVideoMix()) {
            if (Build.VERSION.SDK_INT < 29) {
                str = "(media_type=? OR media_type=?) AND mime_type<>? AND _size>0) GROUP BY (bucket_id";
            } else {
                str = "(media_type=? OR media_type=?) AND mime_type<>? AND _size>0";
            }
            strArr = C567300M6r.LJJI;
        } else if (mediaChooseParameters.isImageOrGif()) {
            if (Build.VERSION.SDK_INT < 29) {
                str = "media_type=? AND _size>0) GROUP BY (bucket_id";
            } else {
                str = "media_type=? AND _size>0";
            }
            strArr = new String[]{String.valueOf(1)};
        } else {
            if (Build.VERSION.SDK_INT < 29) {
                str = "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id";
            } else {
                str = "(media_type=? OR media_type=?) AND _size>0";
            }
            strArr = C567300M6r.LJJ;
        }
        return new C567300M6r(applicationContext, str, strArr);
    }

    @Override // X.C1EAD
    public final void LIZJ(C1EAA<Cursor> c1eaa, Cursor cursor) {
        Cursor cursor2 = cursor;
        if (this.LIZ.get() == null) {
            MediaChooseHelper.LIZIZ("album load context null");
            return;
        }
        if (!(cursor2 instanceof C567310M6s)) {
            MediaChooseHelper.LIZIZ("album load data not fat cursor");
            return;
        }
        C567310M6s c567310M6s = (C567310M6s) cursor2;
        this.LJIIIIZZ.LIZ = c567310M6s;
        MatrixCursor matrixCursor = new MatrixCursor(C567300M6r.LJIJJ);
        LIZLLL(matrixCursor, this.LJIIIIZZ.LIZ.a, this.LJIIIIZZ.LIZ.b);
        MergeCursor mergeCursor = new MergeCursor(new Cursor[]{matrixCursor, c567310M6s});
        StringBuilder sb = StringBuilderCache.get();
        sb.append("album load finish, count: ");
        sb.append(mergeCursor.getCount());
        MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
        if (this.LJ) {
            return;
        }
        this.LJ = true;
        this.LIZLLL.LJ(mergeCursor, true);
    }

    public final void LIZLLL(MatrixCursor matrixCursor, Uri uri, int i) {
        String string;
        String[] strArr = new String[6];
        String str = MediaAlbum2.h;
        strArr[0] = str;
        strArr[1] = str;
        strArr[2] = MediaAlbum2.i;
        String string2 = null;
        strArr[3] = null;
        if (uri == null) {
            string = null;
        } else {
            string = uri.toString();
        }
        strArr[4] = string;
        strArr[5] = String.valueOf(i);
        matrixCursor.addRow(strArr);
        MediaAlbum2 mediaAlbum2 = this.LJIIIIZZ.LIZIZ;
        if (mediaAlbum2 != null) {
            Uri uri2 = mediaAlbum2.c;
            String[] strArr2 = new String[6];
            String str2 = mediaAlbum2.b;
            strArr2[0] = str2;
            strArr2[1] = str2;
            strArr2[2] = mediaAlbum2.LIZ(C1740710vI2.LIZIZ());
            strArr2[3] = null;
            if (uri2 != null) {
                string2 = uri2.toString();
            }
            strArr2[4] = string2;
            strArr2[5] = String.valueOf(mediaAlbum2.f);
            matrixCursor.addRow(strArr2);
        }
    }
}
