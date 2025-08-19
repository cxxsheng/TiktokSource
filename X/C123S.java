package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameAnnouncementDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.123S, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C123S implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CloudGameDialogHelper a;

    public C123S(CloudGameDialogHelper cloudGameDialogHelper) {
        this.a = cloudGameDialogHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        InterfaceC197421125w interfaceC197421125w = this.a.a.LIZ;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            CloudGameAnnouncementDialog cloudGameAnnouncementDialog = this.a.f;
            if (cloudGameAnnouncementDialog != null) {
                cloudGameAnnouncementDialog.dismissAllowingStateLoss();
                this.a.f = null;
            }
            CloudGameDialogHelper cloudGameDialogHelper = this.a;
            C123T c123t = new C123T();
            c123t.LIZ = this.a.a;
            CloudGameAnnouncementDialog cloudGameAnnouncementDialog2 = new CloudGameAnnouncementDialog();
            cloudGameAnnouncementDialog2.setBuilder(c123t);
            ((ArrayList) this.a.h).add(cloudGameAnnouncementDialog2);
            C0X58.LIZ(supportFragmentManager, cloudGameAnnouncementDialog2);
            cloudGameDialogHelper.f = cloudGameAnnouncementDialog2;
        }
    }
}
