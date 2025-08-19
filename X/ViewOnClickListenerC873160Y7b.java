package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.discover.alading.SearchSpotInfo;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Y7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ViewOnClickListenerC873160Y7b implements View.OnClickListener {
    public final Context a;
    public final C0Y8U b;
    public final InterfaceC872300Y3t c;
    public final C0B3T d;
    public final View e;
    public Map<String, ? extends Object> f;
    public ItemMobParam g;
    public SearchHorizontalData h;
    public int i;
    public int j;
    public final C892970Yto k;
    public C0Y7P l;

    /* renamed from: m, reason: collision with root package name */
    public List<? extends Aweme> f2535m;
    public SearchSpotInfo n;

    @Subscribe
    public void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC873160Y7b.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.ViewOnClickListenerC873160Y7b r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC873160Y7b.LIZ(X.0Y7b, android.view.View):void");
    }

    public ViewOnClickListenerC873160Y7b(Context context, C0Y8U c0y8u, InterfaceC872300Y3t interfaceC872300Y3t, C0B3T lynxCallback, View itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = context;
        this.b = c0y8u;
        this.c = interfaceC872300Y3t;
        this.d = lynxCallback;
        this.e = itemView;
        this.i = -1;
        this.j = -1;
        C892970Yto c892970Yto = new C892970Yto();
        this.k = c892970Yto;
        c892970Yto.b = interfaceC872300Y3t;
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y7c
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.register(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.unregister(this.a);
            }
        });
    }
}
