package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;

/* renamed from: X.1ELs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2284091ELs implements InterfaceC20609615dz {
    public final /* synthetic */ C1EM5 LIZ;

    @Override // X.InterfaceC20609615dz
    public final void LIZ(Throwable th) {
    }

    public C2284091ELs(C1EM5 c1em5) {
        this.LIZ = c1em5;
    }

    @Override // X.InterfaceC20609615dz
    public final void LIZIZ(User user) {
        C1606010rmm.LIZIZ.user().requestLivePermission(new InterfaceC2322331Foa() { // from class: X.1ELt
            @Override // X.InterfaceC2322331Foa
            public final void onFailed(Throwable th) {
                ALogger.e("BaseTabFeedFragment", th.toString());
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_FEED_TO_START_LIVE;
                Boolean bool = Boolean.FALSE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                this.LIZ.LIZ.FV();
            }

            @Override // X.InterfaceC2322331Foa
            public final void onSuccess(boolean z) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_FEED_TO_START_LIVE;
                Boolean boolValueOf = Boolean.valueOf(z);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
                ALogger.e("BaseTabFeedFragment", "Success");
                this.LIZ.LIZ.FV();
            }
        });
    }
}
