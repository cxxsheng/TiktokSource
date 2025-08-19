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

/* renamed from: X.0Y7I, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7I implements View.OnClickListener {
    public final Context a;
    public final C0Y8U b;
    public final InterfaceC872300Y3t c;
    public final C0B3T d;
    public Map<String, ? extends Object> e;
    public ItemMobParam f;
    public SearchHorizontalData g;
    public int h;
    public int i;
    public final C892970Yto j;
    public C0Y7H k;
    public List<? extends Aweme> l;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0Y7I.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C0Y7I r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Y7I.LIZ(X.0Y7I, android.view.View):void");
    }

    public C0Y7I(Context context, C0Y8U c0y8u, InterfaceC872300Y3t interfaceC872300Y3t, C0B3T lynxCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.a = context;
        this.b = c0y8u;
        this.c = interfaceC872300Y3t;
        this.d = lynxCallback;
        this.h = -1;
        this.i = -1;
        C892970Yto c892970Yto = new C892970Yto();
        this.j = c892970Yto;
        c892970Yto.b = interfaceC872300Y3t;
    }
}
