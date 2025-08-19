package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.07bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1937707bg implements C078W {
    public final IExternalButton a;

    @Override // X.C078W
    public /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public C1937707bg(IExternalButton ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        this.a = ext;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!Intrinsics.areEqual(view, this.a.getView())) {
            this.a.getView().callOnClick();
        }
    }

    public static Rect LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new Rect(MathKt__MathJVMKt.roundToInt(view.getX()), MathKt__MathJVMKt.roundToInt(view.getY()), view.getWidth(), view.getHeight());
    }

    @Override // X.C078W
    public void LLLLLLIL(final View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a.onLoad();
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
            View view2 = this.a.getView();
            this.a.onViewWillAttach(LIZ(view));
            ((ViewGroup) view).addView(view2);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07bl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.onViewAttached(C1937707bg.LIZ(view));
                }
            });
        }
    }

    @Override // X.C078W
    public void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (view instanceof ViewGroup) {
            this.a.onViewWillDetach();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view, this.a.getView());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.r.pla20.beh.ext40", "ounl", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ExternalButtonBehaviorWrapper", e);
            }
            this.a.onViewDetached();
        }
        this.a.onUnload();
    }
}
