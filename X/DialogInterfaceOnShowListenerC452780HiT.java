package X;

import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.example.ug.explore.api.widget.guide.configsystem.TSysActivity;

/* renamed from: X.0HiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class DialogInterfaceOnShowListenerC452780HiT implements DialogInterface.OnShowListener {
    public final /* synthetic */ Window a;
    public final /* synthetic */ View b;
    public final /* synthetic */ TSysActivity c;

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver(), new ViewTreeObserverOnPreDrawListenerC452710HiM(this, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView));
    }

    public DialogInterfaceOnShowListenerC452780HiT(TSysActivity tSysActivity, Window window, View view) {
        this.c = tSysActivity;
        this.a = window;
        this.b = view;
    }
}
