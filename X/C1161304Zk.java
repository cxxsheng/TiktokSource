package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.04Zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1161304Zk extends LiveContext {
    public boolean LIZJ;
    public long LIZLLL;
    public String LJ;
    public String LJFF;
    public Bundle LJI;
    public long LJII;
    public Bundle LJIIIIZZ;
    public Boolean LJIIIZ;
    public Long LJIIJ;
    public Activity LJIIJJI;
    public Fragment LJIIL;
    public Context LJIILIIL;
    public Bundle LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public InterfaceC1161504Zm LJIIZILJ;
    public C1131604Nz LJIJ;
    public final Handler LJIJI;

    public C1161304Zk() {
        this(0);
    }

    public final int LIZLLL() {
        return this.LJIILL;
    }

    public final Activity LJ() {
        return this.LJIIJJI;
    }

    public final Bundle LJII() {
        return this.LJIILJJIL;
    }

    public final Bundle LJFF() {
        Bundle bundle = this.LJI;
        if (bundle == null) {
            return this.LJIIIIZZ;
        }
        return bundle;
    }

    public final long LJI() {
        long j = this.LJII;
        if (j == 0) {
            return this.LIZLLL;
        }
        return j;
    }

    public C1161304Zk(int i) {
        Boolean bool = Boolean.FALSE;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveSessionContext_<init>");
        this.LIZJ = false;
        this.LIZLLL = 0L;
        this.LJ = "";
        this.LJFF = "";
        this.LJI = null;
        this.LJII = 0L;
        this.LJIIIIZZ = null;
        this.LJIIIZ = bool;
        this.LJIIJ = -1L;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = -1;
        this.LJIILLIIL = false;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = transmitHandler;
    }
}
