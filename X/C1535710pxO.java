package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.container.IPopupContainer;
import com.bytedance.android.anniex.container.ui.AnnieXDialog;
import com.bytedance.android.anniex.lite.container.AnnieXFlowPopupContainer;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535710pxO extends AbstractC1535700pxN {
    public final C1535480px1 LIZ;
    public AnnieXDialog LIZIZ;
    public final IPopupContainer LIZJ;
    public final C1535470px0 LIZLLL;

    @Override // X.AbstractC1535700pxN
    public final IContainer LIZ() {
        return this.LIZJ;
    }

    public final DialogFragment LIZJ() {
        Bundle bundle = this.LIZ.LIZJ;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("__x_session_id");
        if (string != null) {
            long j = bundle.getLong("open_time", 0L);
            if (j > 0) {
                MonitorManager monitorManager = MonitorManager.LIZ;
                Long lValueOf = Long.valueOf(j);
                monitorManager.getClass();
                MonitorManager.LJ(lValueOf, string);
            } else {
                MonitorManager monitorManager2 = MonitorManager.LIZ;
                Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
                monitorManager2.getClass();
                MonitorManager.LJ(lValueOf2, string);
            }
        }
        Context systemContext = this.LIZJ.getSystemContext();
        if (systemContext != null) {
            BulletSdk.INSTANCE.ensureDefaultBidReady(systemContext);
        }
        AnnieXDialog annieXDialog = this.LIZIZ;
        if (annieXDialog == null) {
            annieXDialog = new AnnieXDialog();
            annieXDialog.setArguments(this.LIZ.LIZJ);
            annieXDialog.setPopupContainer$anniex_release(this.LIZJ);
            C1535470px0 c1535470px0 = this.LIZLLL;
            if (c1535470px0 != null) {
                annieXDialog.setListener$anniex_release(c1535470px0);
            }
            this.LIZIZ = annieXDialog;
        }
        return annieXDialog;
    }

    public C1535710pxO(C1535480px1 builder) {
        IPopupContainer c1539930q4C;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        if (builder.LJIIIZ) {
            c1539930q4C = new AnnieXFlowPopupContainer(builder);
        } else {
            c1539930q4C = new C1539930q4C(builder);
        }
        this.LIZJ = c1539930q4C;
        this.LIZLLL = builder.LJIIJJI;
    }

    public final void LIZLLL(String str) {
        DialogFragment dialogFragmentLIZJ = LIZJ();
        FragmentActivity fragmentActivity = this.LIZ.LJIIJ;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentActivity");
            fragmentActivity = null;
        }
        dialogFragmentLIZJ.show(fragmentActivity.getSupportFragmentManager(), str);
    }
}
