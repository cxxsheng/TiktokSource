package X;

import Y.AObjectS170S0100000_33;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelLifecycleOwner;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688690tw8 extends C1B6Z {
    public boolean b;
    public final C1688680tw7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tw7] */
    public C1688690tw8(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new ByteXGenericLifecycleObserver() { // from class: X.0tw7
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                C1688690tw8 c1688690tw8 = this.a;
                if (c1688690tw8.b) {
                    c1688690tw8.LJIIIIZZ().wM(new C0YXF(false));
                    c1688690tw8.b = false;
                }
            }
        };
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((MLVideoChannelLifecycleOwner) LJI()).b.addObserver(this.c);
        C1686790tt4.LIZJ.observe(LJI(), new AObjectS170S0100000_33(this, 307));
        MuteModeService.LIZIZ.addMuteStatusChangeListener(new IMuteModeChangeListener() { // from class: X.0tw9
            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeHearVoiceStatusChanged(boolean z) {
                IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z);
            }

            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeStatusChanged(int i) {
                if (i == 0) {
                    this.a.b = true;
                    MuteModeService.LIZIZ.removeMuteStatusChangeListener(this);
                }
            }
        });
    }
}
