package X;

import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.scene.ui.SceneContainerActivity;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;

/* renamed from: X.1DkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2268851DkW extends Scene {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C2268911Dkc<? extends Class<? extends Scene>, Bundle> c2268911DkcW3 = SceneContainerActivity.W3(requireActivity().getIntent());
        NavigationScene navigationSceneLIZIZ = C682030QiM.LIZIZ(this);
        Class<? extends Scene> cls = (Class) c2268911DkcW3.LIZ;
        Bundle bundle2 = c2268911DkcW3.LIZIZ;
        C2268861DkX c2268861DkX = new C2268861DkX();
        final int i = 0;
        c2268861DkX.LIZJ = new AbstractC2275091Dua(i) { // from class: X.1Duc
            @Override // X.AbstractC2275091Dua
            public final void LJ(Class cls2, Class cls3) {
            }

            @Override // X.AbstractC2275091Dua
            public final void LIZLLL(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2, Runnable runnable, C2275201Dul c2275201Dul) {
                runnable.run();
            }

            @Override // X.AbstractC2275091Dua
            public final void LIZIZ(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2, Runnable runnable, C2275201Dul c2275201Dul) {
                View view = c2275191Duk.LIZ;
                View view2 = c2275191Duk2.LIZ;
                C2276281DwV.LJ(view);
                C2276281DwV.LJ(view2);
                view.setVisibility(0);
                this.LIZ.getOverlay().add(view);
                runnable.run();
            }
        };
        c2268861DkX.LIZIZ = new InterfaceC2276261DwT() { // from class: X.1DkV
            @Override // X.InterfaceC2276261DwT
            public final void onResult(Object obj) {
                C2268831DkU c2268831DkU;
                Messenger messenger = (Messenger) this.LIZ.requireActivity().getIntent().getParcelableExtra("SingeProcessMessengerHandler");
                if (messenger != null) {
                    c2268831DkU = new C2268831DkU(messenger);
                } else {
                    c2268831DkU = null;
                }
                c2268831DkU.getClass();
                Message messageObtain = Message.obtain();
                messageObtain.obj = obj;
                try {
                    AsyncStackHandler.send(c2268831DkU.LIZ, messageObtain);
                } catch (RemoteException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sce.SingeProcessMessengerHandler", "senres", "android/os/RemoteException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.LIZ.requireActivity().finish();
            }
        };
        navigationSceneLIZIZ.LLLILZJ(cls, bundle2, c2268861DkX.LIZ());
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return new View(requireActivity());
    }
}
