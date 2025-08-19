package X;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.ss.android.ugc.aweme.playable.BasePlayableRifle;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;

/* renamed from: X.0qOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552730qOq extends BasePlayableRifle {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public final C1552700qOn LJIIL;
    public final WeakReference<BaseBulletActivityDelegate> LJIILIIL;

    @Override // com.ss.android.ugc.aweme.playable.BasePlayableRifle
    public final void LJIIJ(Uri uri) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZLLL.setViewable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1552730qOq(C1552700qOn config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIIL = config;
        this.LJIILIIL = new WeakReference<>(new BaseBulletActivityDelegate() { // from class: X.0qOr
            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final void onPause(Activity activity) throws JSONException {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.a.LJIIIIZZ();
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final void onDestroy(Activity activity) throws JSONException {
                Intrinsics.checkNotNullParameter(activity, "activity");
                C1552730qOq c1552730qOq = this.a;
                c1552730qOq.getClass();
                EventBus.getDefault().unregister(c1552730qOq);
                PlayablePlugin playablePlugin = c1552730qOq.LIZLLL;
                playablePlugin.onDestroy();
                playablePlugin.setIsMute(true);
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final void onResume(Activity activity) throws JSONException {
                Intrinsics.checkNotNullParameter(activity, "activity");
                C1552730qOq c1552730qOq = this.a;
                PlayablePlugin playablePlugin = c1552730qOq.LIZLLL;
                playablePlugin.setViewable(true);
                playablePlugin.setIsMute(c1552730qOq.LJ);
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final void onCreate(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                C1552730qOq c1552730qOq = this.a;
                c1552730qOq.getClass();
                EventBus.getDefault().register(c1552730qOq);
            }
        });
    }
}
