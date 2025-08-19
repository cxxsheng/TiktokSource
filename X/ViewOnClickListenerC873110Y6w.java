package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ViewOnClickListenerC873110Y6w implements View.OnClickListener {
    public final Context a;
    public final C0Y8U b;
    public final InterfaceC872300Y3t c;
    public Map<String, ? extends Object> d;
    public ItemMobParam e;
    public List<? extends Aweme> f;
    public SearchHorizontalData g;
    public int h;
    public C873120Y6x i;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC873110Y6w.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x024b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.ViewOnClickListenerC873110Y6w r18, android.view.View r19) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC873110Y6w.LIZ(X.0Y6w, android.view.View):void");
    }

    public ViewOnClickListenerC873110Y6w(Context context, C0Y8U c0y8u, InterfaceC872300Y3t interfaceC872300Y3t) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = c0y8u;
        this.c = interfaceC872300Y3t;
        this.h = -1;
    }
}
