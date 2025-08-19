package X;

import Y.ACListenerS557S0100000_35;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.0wBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775360wBv {
    public final Activity LIZ;
    public final DecoratedBarcodeView LIZIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public final C0H0K LJFF;
    public final C1807510x1m LJI;
    public final TransmitHandler LJII;
    public boolean LJIIIZ;
    public int LIZJ = -1;
    public final C1775310wBq LJIIIIZZ = new C1775310wBq(this);

    public final void LIZ() {
        if (!this.LIZ.isFinishing() && !this.LJ) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.LIZ);
            builder.setTitle(this.LIZ.getString(R.string.app_name));
            builder.setMessage(this.LIZ.getString(R.string.__res_0x7f11bc58));
            builder.setPositiveButton(R.string.__res_0x7f11bc57, new ACListenerS557S0100000_35(this, 0));
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0wBw
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.LIZ.finish();
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0wBt] */
    public C1775360wBv(Activity activity, DecoratedBarcodeView decoratedBarcodeView) {
        InterfaceC1775190wBe interfaceC1775190wBe = new InterfaceC1775190wBe() { // from class: X.0wBu
            @Override // X.InterfaceC1775190wBe
            public final void LIZ() {
            }

            @Override // X.InterfaceC1775190wBe
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1775190wBe
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1775190wBe
            public final void LIZJ(Exception exc) {
                this.LIZ.LIZ();
            }
        };
        this.LJIIIZ = false;
        this.LIZ = activity;
        this.LIZIZ = decoratedBarcodeView;
        ((ArrayList) decoratedBarcodeView.getBarcodeView().j).add(interfaceC1775190wBe);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "CaptureManager_<init>_handler");
        this.LJII = transmitHandler;
        this.LJFF = new C0H0K(activity, new Runnable() { // from class: X.0wBt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.finish();
            }
        });
        this.LJI = new C1807510x1m(activity);
    }
}
