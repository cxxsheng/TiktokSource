package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.livehostimpl.settings.LiveAPIAbilitySettings;

/* renamed from: X.0Zrs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917250Zrs extends VHWidget {
    public static long o;

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        Wh();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        if (LiveAPIAbilitySettings.LIZ().LIZ() && LiveAPIAbilitySettings.LIZ().LIZLLL() && System.currentTimeMillis() - o > LiveAPIAbilitySettings.LIZ().LIZJ()) {
            try {
                TTNetInit.preconnectUrl("https://" + Live.getLiveDomain());
                o = System.currentTimeMillis();
                C1EWD.LIZJ(4, "LivePreLoadInnerWidget", "preconnectUrl");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.liv662", "ostpre4", "java/lang/Exception", ProfileManager.VERSION);
                C1EWD.LIZJ(3, "LivePreLoadInnerWidget", "preconnectUrl error " + e);
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Wh();
    }
}
