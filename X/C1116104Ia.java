package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.04Ia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1116104Ia extends LiveContext {
    public Bundle LIZLLL;
    public Bundle LJ;
    public String LJFF;
    public String LJI;
    public Fragment LJII;
    public Long LJIIIIZZ;
    public Activity LJIIIZ;
    public Context LJIIJ;
    public View LJIIJJI;
    public boolean LJIIL;
    public final TransmitHandler LJIILLIIL;
    public Long LIZJ = 0L;
    public Long LJIILIIL = -1L;
    public Long LJIILJJIL = Long.valueOf(System.currentTimeMillis());
    public Long LJIILL = 0L;

    public C1116104Ia() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveBaseRoomContext_<init>_mainHandler");
        this.LJIILLIIL = transmitHandler;
    }
}
