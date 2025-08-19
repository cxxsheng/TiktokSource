package X;

import X.C1EAA;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Looper;
import androidx.core.os.OperationCanceledException;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;

/* renamed from: X.1EA9, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EA9 extends C1EAB<Cursor> {
    public final C1EAA<Cursor>.a LJIIJJI;
    public final Uri LJIIL;
    public final String[] LJIILIIL;
    public final String LJIILJJIL;
    public final String[] LJIILL;
    public final String LJIILLIIL;
    public Cursor LJIIZILJ;
    public C567980M9h LJIJ;

    @Override // X.C1EAB
    public void LIZLLL() {
        synchronized (this) {
            C567980M9h c567980M9h = this.LJIJ;
            if (c567980M9h != null) {
                c567980M9h.LIZ();
            }
        }
    }

    @Override // X.C1EAA
    public void LIZJ() {
        LIZ();
        Cursor cursor = this.LJIIZILJ;
        if (cursor != null && !cursor.isClosed()) {
            this.LJIIZILJ.close();
        }
        this.LJIIZILJ = null;
    }

    @Override // X.C1EAB
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public Cursor LJFF() {
        boolean z;
        synchronized (this) {
            if (this.LJIIJ != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                this.LJIJ = new C567980M9h();
            } else {
                throw new OperationCanceledException();
            }
        }
        try {
            Cursor cursorLIZ = C0M9Z.LIZ(this.LIZJ.getContentResolver(), this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIJ);
            if (cursorLIZ != null) {
                try {
                    cursorLIZ.getCount();
                    cursorLIZ.registerContentObserver(this.LJIIJJI);
                } catch (RuntimeException e) {
                    cursorLIZ.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.LJIJ = null;
            }
            return cursorLIZ;
        } catch (Throwable th) {
            synchronized (this) {
                this.LJIJ = null;
                throw th;
            }
        }
    }

    public final void LJI(Cursor cursor) {
        Object obj;
        if (this.LJFF) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.LJIIZILJ;
        this.LJIIZILJ = cursor;
        if (this.LIZLLL && (obj = this.LIZIZ) != null) {
            LiveData liveData = (LiveData) obj;
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                liveData.setValue(cursor);
            } else {
                liveData.postValue(cursor);
            }
        }
        if (cursor2 != null && cursor2 != cursor && !cursor2.isClosed()) {
            cursor2.close();
        }
    }

    public C1EA9(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.LJIIJJI = new C1EAA.a();
        this.LJIIL = uri;
        this.LJIILIIL = strArr;
        this.LJIILJJIL = str;
        this.LJIILL = strArr2;
        this.LJIILLIIL = str2;
    }
}
