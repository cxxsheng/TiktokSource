package Y;

import X.C1GS9;
import X.C1GSS;
import X.C2343191Gh8;
import X.C2343201Gh9;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class ACListenerS26S0400000_51 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1 = null;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS26S0400000_51 aCListenerS26S0400000_51, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS26S0400000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS26S0400000_51.class.getName());
            LIZ$0(aCListenerS26S0400000_51, view);
        }
    }

    public static final void onClick$1(ACListenerS26S0400000_51 aCListenerS26S0400000_51, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS26S0400000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS26S0400000_51.class.getName());
            LIZ$1(aCListenerS26S0400000_51, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e5 A[Catch: Exception -> 0x0100, TryCatch #0 {Exception -> 0x0100, blocks: (B:6:0x0022, B:8:0x002a, B:10:0x0048, B:13:0x004e, B:15:0x0062, B:16:0x0066, B:18:0x006c, B:19:0x0070, B:22:0x007f, B:25:0x0087, B:28:0x008f, B:33:0x009a, B:34:0x009e, B:36:0x00af, B:45:0x00be, B:47:0x00c4, B:48:0x00c8, B:51:0x00d2, B:53:0x00db, B:56:0x00e1, B:58:0x00e5, B:59:0x00e9, B:50:0x00ce), top: B:96:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS26S0400000_51 r30, android.view.View r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS26S0400000_51.LIZ$0(Y.ACListenerS26S0400000_51, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e5 A[Catch: Exception -> 0x0100, TryCatch #0 {Exception -> 0x0100, blocks: (B:6:0x0022, B:8:0x002a, B:10:0x0048, B:13:0x004e, B:15:0x0062, B:16:0x0066, B:18:0x006c, B:19:0x0070, B:22:0x007f, B:25:0x0087, B:28:0x008f, B:33:0x009a, B:34:0x009e, B:36:0x00af, B:45:0x00be, B:47:0x00c4, B:48:0x00c8, B:51:0x00d2, B:53:0x00db, B:56:0x00e1, B:58:0x00e5, B:59:0x00e9, B:50:0x00ce), top: B:96:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS26S0400000_51 r30, android.view.View r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS26S0400000_51.LIZ$1(Y.ACListenerS26S0400000_51, android.view.View):void");
    }

    public ACListenerS26S0400000_51(C2343201Gh9 c2343201Gh9, FragmentActivity fragmentActivity, C1GS9 c1gs9, int i) {
        this.$t = i;
        this.l0 = c2343201Gh9;
        this.l2 = fragmentActivity;
        this.l3 = c1gs9;
    }

    public ACListenerS26S0400000_51(C2343191Gh8 c2343191Gh8, FragmentActivity fragmentActivity, C1GSS c1gss, int i) {
        this.$t = i;
        this.l0 = c2343191Gh8;
        this.l2 = fragmentActivity;
        this.l3 = c1gss;
    }
}
