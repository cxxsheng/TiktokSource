package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0N2N, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0N2N implements C0N2I, C0N2M, C0N2V, View.OnClickListener {
    public final /* synthetic */ C0N2M a;
    public final C0N15 b;
    public final C0N2V c;
    public final ViewOnAttachStateChangeListenerC589540MxZ d;
    public View e;
    public boolean f;
    public C0N2H g;
    public final String h;

    @Override // X.C0N2V
    public int LIZ() {
        return this.c.LIZ();
    }

    @Override // X.C0N2V
    public boolean LIZJ() {
        return this.c.LIZJ();
    }

    @Override // X.C0N2V
    public int LIZLLL() {
        return this.c.LIZLLL();
    }

    @Override // X.C0N2V
    public boolean LJ() {
        return this.c.LJ();
    }

    @Override // X.C0N2V
    public int LJFF() {
        return this.c.LJFF();
    }

    @Override // X.C0N2V
    public boolean LJI() {
        return this.c.LJI();
    }

    @Override // X.C0N2V
    public boolean LJII() {
        return this.c.LJII();
    }

    @Override // X.C0N2V
    public boolean LJIIIIZZ() {
        return this.c.LJIIIIZZ();
    }

    @Override // X.C0N2V
    public boolean LJIIIZ() {
        return this.c.LJIIIZ();
    }

    @Override // X.C0N2V
    public JSONObject getBcm() {
        return this.c.getBcm();
    }

    @Override // X.C0N2V
    public String getBtm() {
        return this.c.getBtm();
    }

    @Override // X.C0N2M
    public final InterfaceC589560Mxb getGroup() {
        return this.a.getGroup();
    }

    @Override // X.C0N2M
    public final int getPriority() {
        return this.a.getPriority();
    }

    @Override // X.C0N2V
    public int getType() {
        return this.c.getType();
    }

    @Override // X.C0N2M
    public final int getZIndex() {
        return this.a.getZIndex();
    }

    @Override // X.C0N2M
    public final boolean isGlobal() {
        return this.a.isGlobal();
    }

    @Override // X.C0N2I
    public final String getId() {
        return this.h;
    }

    @Override // X.C0N2I
    public final boolean isActive() {
        return this.f;
    }

    public final void LJIIJ() {
        final FrameLayout frameLayoutLIZIZ;
        final View view = this.e;
        if (view == null) {
            return;
        }
        view.removeOnAttachStateChangeListener(this.d);
        C0N2H c0n2h = this.g;
        if (c0n2h != null && (frameLayoutLIZIZ = c0n2h.LIZIZ()) != null) {
            TimonTransmit.android_view_View_post(frameLayoutLIZIZ, new Runnable() { // from class: X.04WS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLIZIZ, view);
                }
            });
        }
    }

    @Override // X.C0N2I
    public long stop() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C589400MxL c589400MxL = C589400MxL.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" stop invoked");
        ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
        this.f = false;
        if (LJI()) {
            return 300L;
        }
        return 0L;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task[ID:");
        sb.append(this.h);
        sb.append(" priority:");
        sb.append(getPriority());
        sb.append(" zIndex:");
        sb.append(getZIndex());
        sb.append(" isGlobal:");
        sb.append(isGlobal());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0N2I
    public boolean start() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C589400MxL c589400MxL = C589400MxL.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" start invoked");
        ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
        C0N2H c0n2h = this.g;
        if (c0n2h == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this);
            sb2.append(" have not been attached to task-group");
            ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb2));
            return false;
        }
        this.f = true;
        View view = new View(c0n2h.LIZIZ().getContext());
        this.e = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
        view.setBackgroundColor(LJFF());
        if (LJ() || LJII()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        }
        view.addOnAttachStateChangeListener(this.d);
        c0n2h.LIZIZ().addView(view);
        return true;
    }

    @Override // X.C0N2I
    public final void LIZIZ(C0N2H group) {
        Intrinsics.checkNotNullParameter(group, "group");
        this.g = null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (LJII()) {
            this.b.LIZLLL(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0MxZ] */
    public C0N2N(C0N15 manager, C0N2L taskConfig, C0N2V popupConfig) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(popupConfig, "popupConfig");
        this.a = taskConfig;
        this.b = manager;
        this.c = popupConfig;
        this.d = new View.OnAttachStateChangeListener() { // from class: X.0MxZ
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                String name;
                Intrinsics.checkNotNullParameter(v, "v");
                Lazy lazy = ECMallLogUtil.LIZ;
                C589400MxL c589400MxL = C589400MxL.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this);
                sb.append(" on popup view attached");
                ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
                long jCurrentTimeMillis = System.currentTimeMillis();
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("container_id", this.a.h);
                C0N2H c0n2h = this.a.g;
                if (c0n2h == null || (name = c0n2h.getName()) == null) {
                    name = "";
                }
                pairArr[1] = TuplesKt.to("group", name);
                ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.on_popup_show", "", MapsKt__MapsKt.mapOf(pairArr), true, false));
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                String name;
                Intrinsics.checkNotNullParameter(v, "v");
                Lazy lazy = ECMallLogUtil.LIZ;
                C589400MxL c589400MxL = C589400MxL.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this);
                sb.append(" on popup view detached");
                ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
                long jCurrentTimeMillis = System.currentTimeMillis();
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("container_id", this.a.h);
                C0N2H c0n2h = this.a.g;
                if (c0n2h == null || (name = c0n2h.getName()) == null) {
                    name = "";
                }
                pairArr[1] = TuplesKt.to("group", name);
                ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.on_popup_dismiss", "", MapsKt__MapsKt.mapOf(pairArr), true, false));
            }
        };
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.h = string;
    }
}
