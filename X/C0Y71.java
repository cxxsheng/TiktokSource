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

/* renamed from: X.0Y71, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y71 implements View.OnClickListener {
    public final Context a;
    public final C0Y8U b;
    public final InterfaceC872300Y3t c;
    public final C0B3T d;
    public Map<String, ? extends Object> e;
    public ItemMobParam f;
    public List<? extends Aweme> g;
    public SearchHorizontalData h;
    public int i;
    public C0Y79 j;
    public int k;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0Y71.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C0Y71 r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Y71.LIZ(X.0Y71, android.view.View):void");
    }

    public C0Y71(Context context, C0Y8U c0y8u, InterfaceC872300Y3t interfaceC872300Y3t, C0B3T lynxCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.a = context;
        this.b = c0y8u;
        this.c = interfaceC872300Y3t;
        this.d = lynxCallback;
        this.i = -1;
        this.k = -1;
    }
}
