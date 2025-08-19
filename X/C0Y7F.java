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
import org.json.JSONException;

/* renamed from: X.0Y7F, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7F implements View.OnClickListener {
    public final Context a;
    public final C0Y8U b;
    public final InterfaceC872300Y3t c;
    public Map<String, ? extends Object> d;
    public ItemMobParam e;
    public SearchHorizontalData f;
    public int g;
    public String h;
    public final C892970Yto i;
    public C0Y7E j;
    public List<? extends Aweme> k;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0Y7F.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0226  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C0Y7F r10, android.view.View r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Y7F.LIZ(X.0Y7F, android.view.View):void");
    }

    public C0Y7F(Context context, C0Y8U c0y8u, InterfaceC872300Y3t interfaceC872300Y3t) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = c0y8u;
        this.c = interfaceC872300Y3t;
        this.g = -1;
        C892970Yto c892970Yto = new C892970Yto();
        this.i = c892970Yto;
        c892970Yto.b = interfaceC872300Y3t;
    }
}
