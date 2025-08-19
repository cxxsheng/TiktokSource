package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.05aG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class ViewOnClickListenerC1419305aG extends RecyclerView.ViewHolder implements View.OnClickListener {
    public int a;
    public Room b;
    public final ViewGroup c;
    public final HSImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final /* synthetic */ C0B3O h;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1419305aG.class.getName());
            h2(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h2(X.ViewOnClickListenerC1419305aG r9, android.view.View r10) {
        /*
            r9.getClass()
            com.bytedance.android.livesdk.rxbus.RxBus r7 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            X.05aH r6 = new X.05aH
            com.bytedance.android.livesdkapi.depend.model.live.Room r5 = r9.b
            X.0B3O r0 = r9.h
            X.0XEz r0 = r0.a
            java.util.List<?> r1 = r0.a
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r1)
            r4 = 0
            if (r0 != 0) goto L5f
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r1.iterator()
        L21:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.bytedance.android.livesdkapi.depend.model.live.Room
            if (r0 == 0) goto L21
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
            long r0 = r1.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.add(r0)
            goto L21
        L3d:
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r3)
            if (r0 != 0) goto L5f
            int r0 = r3.size()
            long[] r8 = new long[r0]
            r2 = 0
        L4a:
            int r0 = r3.size()
            if (r2 >= r0) goto L60
            java.lang.Object r0 = r3.get(r2)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r8[r2] = r0
            int r2 = r2 + 1
            goto L4a
        L5f:
            r8 = r4
        L60:
            r6.<init>(r5, r8)
            r7.LIZ(r6)
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb2
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto Lbe
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb2
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto Lbe
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lb2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb2
            r2.<init>()     // Catch: java.lang.Exception -> Lb2
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb2
            r2.append(r0)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r0 = r9.toString()     // Catch: java.lang.Exception -> Lb2
            r2.append(r0)     // Catch: java.lang.Exception -> Lb2
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lb2
            if (r10 == 0) goto L9f
            java.lang.Class r0 = r10.getClass()     // Catch: java.lang.Exception -> Lb2
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lb2
        L9f:
            r2.append(r4)     // Catch: java.lang.Exception -> Lb2
            r2.append(r1)     // Catch: java.lang.Exception -> Lb2
            r2.append(r3)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lb2
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lb2
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lb2
            return
        Lb2:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.off4.f.LiveRoomItemViewBinder$LiveRoomItemViewHolder"
            java.lang.String r2 = "com_bytedance_android_livesdk_official_feed_LiveRoomItemViewBinder$LiveRoomItemViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1419305aG.h2(X.05aG, android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1419305aG(C0B3O c0b3o, View view, ViewGroup viewGroup) {
        super(view);
        this.h = c0b3o;
        this.a = -1;
        this.c = viewGroup;
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o3n);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pzo);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a6r);
    }
}
