package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mRD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400440mRD extends C20193613t5 implements LifecycleEventObserver {
    @Override // X.C20193613t5
    public final void onDestroy() {
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1400440mRD(C20140313kU feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.C20193613t5
    public final void LIZJ(Bundle bundle) {
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277560AnX.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ListenAwemeNewPlayer.LJIIIIZZ(this.a.getPlayer(), null, "0", 3);
                ALog.d("BackgroundPlayTimeComponent", "onStateChanged: ON_STOP");
                return;
            }
            return;
        }
        ListenAwemeNewPlayer.LJIIIIZZ(this.a.getPlayer(), null, ProfileManager.VERSION, 3);
        ALog.d("BackgroundPlayTimeComponent", "onStateChanged: ON_START");
    }
}
