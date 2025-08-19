package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rrt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1609180rrt extends View implements InterfaceC958000avb {
    public final DataCenter a;
    public final List<InterfaceC1609200rrv> b;
    public boolean c;

    public abstract /* synthetic */ View getTapView();

    public abstract /* synthetic */ View getView();

    public final List<InterfaceC1609200rrv> getControllerList() {
        return this.b;
    }

    public final DataCenter getDataCenter() {
        return this.a;
    }

    public final boolean getHasReportDiggDisable() {
        return this.c;
    }

    public void clear() {
        Iterator<InterfaceC1609200rrv> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
    }

    public void init() {
        Iterator<InterfaceC1609200rrv> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(this.a);
        }
    }

    public void load() {
        Iterator<InterfaceC1609200rrv> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().load();
        }
    }

    public void unload() {
        Iterator<InterfaceC1609200rrv> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().unload();
        }
    }

    public final void setHasReportDiggDisable(boolean z) {
        this.c = z;
    }

    @Override // X.InterfaceC958000avb
    public final void LIZIZ(InterfaceC1609200rrv controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        ((ArrayList) this.b).add(controller);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.lik.v.BaseLikeView", "com_bytedance_android_livesdk_interactivity_like_view_BaseLikeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AbstractC1609180rrt(Context context, DataCenter dataCenter) {
        super(context);
        this.a = dataCenter;
        this.b = new ArrayList();
    }
}
