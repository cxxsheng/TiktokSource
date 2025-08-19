package X;

import Y.ACallableS404S0100000_17;
import android.app.Activity;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.pin.StickerPinScene;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733310Sis {
    public final Function0<Boolean> LIZ;
    public final InterfaceC732900SiD LIZIZ;
    public final Function0<String> LIZJ;
    public final InterfaceC679930Qey LIZLLL;
    public String LJ;
    public String LJFF;
    public C733480Sj9 LJI;
    public C0SWY LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public final C733320Sit LJIIJ;

    public static void LIZ(final Function0 function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PinHelperV2_runOnUiThread");
        transmitHandler.post(new Runnable() { // from class: X.0Jbi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Sit] */
    public C733310Sis(Function0 isVisible, InterfaceC732900SiD editor, Function0 workingPack, FragmentActivity context, InterfaceC679930Qey loadingDialog, StickerPinScene scene) {
        Intrinsics.checkNotNullParameter(isVisible, "isVisible");
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(workingPack, "workingPack");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadingDialog, "loadingDialog");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = isVisible;
        this.LIZIZ = editor;
        this.LIZJ = workingPack;
        this.LIZLLL = loadingDialog;
        this.LJ = "";
        Activity activityLIZ = C421590GYg.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C738830Srm.LIZJ((FragmentActivity) activityLIZ, scene).get(C0SWT.class);
        this.LJIIJ = new VECommonCallback() { // from class: X.0Sit
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i != 4098) {
                    if (i == 4132) {
                        final C733310Sis c733310Sis = this.LIZ;
                        c733310Sis.LJIIIIZZ = false;
                        c733310Sis.LIZIZ.LL(c733310Sis.LJ, c733310Sis.LIZJ.invoke());
                        c733310Sis.LIZIZ.LJJLIIIJILLIZJL(c733310Sis.LJIIIZ, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, new InterfaceC730860Sev() { // from class: X.0Siv
                            @Override // X.InterfaceC730860Sev
                            public final void LIZ(int i3) {
                                c733310Sis.LIZIZ.LIZ(100);
                                C0SWY c0swy = c733310Sis.LJII;
                                if (c0swy != null) {
                                    c0swy.onError();
                                }
                            }
                        }, c733310Sis.LIZJ.invoke());
                        return;
                    }
                    return;
                }
                C733310Sis c733310Sis2 = this.LIZ;
                if (!c733310Sis2.LJIIIIZZ) {
                    return;
                }
                Task.call(new ACallableS404S0100000_17(c733310Sis2, 19), Task.UI_THREAD_EXECUTOR);
            }
        };
    }
}
