package X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0M6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567290M6q extends C1EA9 {
    public static final Uri LJJII = MediaStore.Files.getContentUri("external");
    public static final String[] LJJIII = {"_id", "_data", "_display_name", "mime_type", "_size", "width", "height", "date_added", "date_modified", "duration"};
    public static final String[] LJJIIJ = {"_id", "_data", "_display_name", "mime_type", "_size", "width", "height", "date_added", "date_modified", "orientation", "duration"};
    public static final String[] LJJIIJZLJL = {String.valueOf(1), String.valueOf(3)};
    public static final String[] LJJIIZ = {String.valueOf(1), String.valueOf(3), "image/gif"};
    public static final String[] LJJIIZI = {String.valueOf(1), "image/gif"};
    public final String LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public final int LJIL;
    public final String LJJ;
    public final String[] LJJI;
    public InterfaceC567270M6o LJJIFFI;

    @Override // X.C1EAA
    public final void LIZIZ() {
    }

    @Override // X.C1EA9, X.C1EAA
    public final void LIZJ() {
        LIZ();
    }

    @Override // X.C1EA9, X.C1EAB
    public final /* bridge */ /* synthetic */ Cursor LJFF() {
        return LJFF();
    }

    @Override // X.C1EA9, X.C1EAB
    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("album media load canceled, preload model alive? ");
        sb.append(C567340M6v.isAlive());
        MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
        if (!C567340M6v.isAlive()) {
            super.LIZLLL();
        }
    }

    @Override // X.C1EA9
    /* renamed from: LJII */
    public final Cursor LJFF() {
        Cursor cursorLJFF;
        boolean z;
        String[] strArr;
        if (!C459910Hty.LIZ()) {
            MediaChooseHelper.LIZIZ("album media load return 非前台");
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                ContentResolver contentResolver = C1740710vI2.LIZIZ().getContentResolver();
                Uri uri = LJJII;
                if (i >= 29) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    strArr = LJJIIJ;
                } else {
                    strArr = LJJIII;
                }
                cursorLJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(contentResolver, uri, strArr, LJIIIIZZ(this.LJIL, this.LJJ, this.LJJI), null);
            } else {
                cursorLJFF = super.LJFF();
            }
            InterfaceC567270M6o interfaceC567270M6o = this.LJJIFFI;
            if (interfaceC567270M6o != null) {
                cursorLJFF = ((C567250M6m) interfaceC567270M6o).LIZLLL(cursorLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("album media load interceptor time = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(" result.count = ");
                sb.append(cursorLJFF.getCount());
                MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
            }
            if (cursorLJFF != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("album media load success time = ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb2.append(" result.count = ");
                sb2.append(cursorLJFF.getCount());
                MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb2));
                return cursorLJFF;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("album media load fail time = ");
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb3.append(" result is null ");
            MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb3));
            return cursorLJFF;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.loa.alb15", "loinba", "java/lang/Throwable", ProfileManager.VERSION);
            MediaChooseHelper.LIZJ("album media load error", th);
            return null;
        }
    }

    public static Bundle LJIIIIZZ(int i, String str, String[] strArr) {
        if (str != null && strArr != null) {
            Bundle bundle = new Bundle();
            bundle.putString("android:query-arg-sql-selection", str);
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
            bundle.putString("android:query-arg-sql-sort-order", "date_modified DESC");
            if (i > 0) {
                bundle.putString("android:query-arg-sql-limit", String.valueOf(i));
            }
            return bundle;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selection=");
        sb.append(str);
        sb.append(", selectionArgs=");
        sb.append(strArr);
        IMLog.i(StringBuilderCache.release(sb));
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C567290M6q(Context context, String str, String[] strArr, String str2, int i) {
        String[] strArr2;
        Uri uri = LJJII;
        if (Build.VERSION.SDK_INT >= 29) {
            strArr2 = LJJIIJ;
        } else {
            strArr2 = LJJIII;
        }
        super(context, uri, strArr2, str, strArr, "date_modified DESC");
        this.LJIL = -1;
        this.LJIJI = str2;
        this.LJIL = i;
        this.LJJ = str;
        this.LJJI = strArr;
    }
}
