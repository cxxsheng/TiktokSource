package X;

import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1937807bh extends C1937707bg {
    public final IExternalButton b;
    public final C1938107bk c;

    @Override // X.C1937707bg, X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        this.b.onShow(c1888507Lc);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.07bk] */
    public C1937807bh(IExternalButton ext) {
        super(ext);
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.b = ext;
        this.c = new InterfaceC1940407c7() { // from class: X.07bk
            @Override // X.InterfaceC1940407c7
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1940407c7
            public final ToolbarButton LIZIZ() {
                return ToolbarButton.COMMERCE_LIVE_AD;
            }

            @Override // X.InterfaceC1940407c7
            public final AbstractC1938307bm getInfo() {
                return new AbstractC1938307bm() { // from class: X.07bp
                };
            }

            @Override // X.InterfaceC1940407c7
            public final boolean LIZ(long j) {
                ALogger.i("AnimationCenterScheduler", "start live ad windmill");
                return this.LIZ.b.onTriggerAnimation(j);
            }
        };
    }

    @Override // X.C1937707bg, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZIZ()) {
            ALogger.i("AnimationCenterScheduler", "register live ad windmill");
            IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
            if (iAnimationSchedulerLIZ != null) {
                iAnimationSchedulerLIZ.Yj(this.c);
            }
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.j0(view, dataCenter);
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZIZ()) {
            ALogger.i("AnimationCenterScheduler", "unregister live ad windmill");
            IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
            if (iAnimationSchedulerLIZ != null) {
                iAnimationSchedulerLIZ.F11(this.c);
            }
        }
    }
}
