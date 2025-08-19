package X;

import Y.ADListenerS727S0100000_48;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ccr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238621Ccr implements InterfaceC2243381CkX {
    public final Dialog a;
    public final List<DialogInterface.OnShowListener> b;
    public final List<DialogInterface.OnDismissListener> c;

    @Override // X.InterfaceC856300Xbl
    public final void dismissPopView() {
        this.a.dismiss();
    }

    @Override // X.InterfaceC856300Xbl
    public final View getRootView() {
        Window window = this.a.getWindow();
        if (window != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    @Override // X.InterfaceC2243381CkX
    public final void PB(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.a);
    }

    @Override // X.InterfaceC2243381CkX
    public final void SQ(DialogInterface.OnShowListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.b).add(listener);
    }

    @Override // X.InterfaceC2243381CkX
    public final void addOnDismissListener(DialogInterface.OnDismissListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.c).add(listener);
    }

    public C2238621Ccr(Dialog popView) {
        Intrinsics.checkNotNullParameter(popView, "popView");
        this.a = popView;
        this.b = new ArrayList();
        this.c = new ArrayList();
        popView.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1Ccq
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Iterator<DialogInterface.OnShowListener> it = this.a.b.iterator();
                while (it.hasNext()) {
                    it.next().onShow(dialogInterface);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(popView, new ADListenerS727S0100000_48(this, 6));
    }
}
