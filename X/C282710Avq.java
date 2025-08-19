package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.distribution.preload.PreloadModelState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0Avq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282710Avq {
    public String LIZ;
    public RunnableC282690Avo LIZIZ;
    public RunnableC282800Avz LIZJ;
    public C282700Avp LIZLLL;
    public C281670AuA LJ;
    public PreloadModelState LJFF = PreloadModelState.INIT;

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VirtualContainerPreloadModel directRemovePreloadContainer , uniqueKey: ");
        sb.append(this.LIZ);
        C282830Aw2.LIZ(StringBuilderCache.release(sb));
        C282700Avp c282700Avp = this.LIZLLL;
        if (c282700Avp != null) {
            c282700Avp.LIZLLL();
        }
        LIZJ();
    }

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VirtualContainerPreloadModel reset , uniqueKey: ");
        sb.append(this.LIZ);
        C282830Aw2.LIZ(StringBuilderCache.release(sb));
        this.LJFF = PreloadModelState.INIT;
        this.LJ = null;
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public final void LIZIZ() {
        FrameLayout frameLayout;
        int id;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (this.LIZLLL == null && this.LJFF == PreloadModelState.PENDING_ADD) {
            if (C281630Au6.LIZ.getValue().booleanValue()) {
                try {
                    C281670AuA c281670AuA = this.LJ;
                    if (c281670AuA != null && (frameLayout = c281670AuA.LIZJ) != null && (id = frameLayout.getId()) > 0) {
                        C281670AuA c281670AuA2 = this.LJ;
                        Context context = null;
                        if (c281670AuA2 != null) {
                            context = c281670AuA2.LIZ;
                        }
                        Activity activity = (Activity) context;
                        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, id) != null) {
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } else {
                            C282830Aw2.LIZ("VirtualContainerPreloadModel invokeAddPreloadContainerTask error, view == null , uniqueKey: " + this.LIZ);
                            return;
                        }
                    } else {
                        C282830Aw2.LIZ("VirtualContainerPreloadModel invokeAddPreloadContainerTask error, containerId <= 0 , uniqueKey: " + this.LIZ);
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.dis10.pre1.VirtualContainerPreloadModel", "isViewValid", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VirtualContainerPreloadModel invokeAddPreloadContainerTask , uniqueKey: ");
            sb.append(this.LIZ);
            C282830Aw2.LIZ(StringBuilderCache.release(sb));
            RunnableC282690Avo runnableC282690Avo = this.LIZIZ;
            if (runnableC282690Avo != null) {
                runnableC282690Avo.run();
            }
            this.LJFF = PreloadModelState.ADDED;
        }
    }
}
