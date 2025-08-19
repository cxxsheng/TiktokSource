package X;

import com.bytedance.android.gamecp.business.gamedetail.legacy.viewmodel.BaseGamePromoteDetailViewModel;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import java.util.HashMap;

/* renamed from: X.11fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19602311fu extends BaseGamePromoteDetailViewModel {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f3982J;
    public String K;
    public String L;
    public HashMap<String, String> M;
    public int e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f3983m;
    public String n;
    public String o;
    public String p;
    public int q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f3984t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    public C19602311fu() {
        InterfaceC19642211mL interfaceC19642211mLUser;
        String currentUserId;
        IHostUserService userService = HostProxy.getHostService().getUserService();
        this.f = (userService == null || (interfaceC19642211mLUser = userService.user()) == null || (currentUserId = interfaceC19642211mLUser.getCurrentUserId()) == null) ? null : currentUserId;
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f3983m = "click_label";
        this.n = "video_anchor";
        this.o = "";
        this.p = "";
        this.r = "";
        this.s = "";
        this.f3984t = "0";
        this.u = "0";
        this.v = "0";
        this.w = "0";
        this.x = "";
        this.y = "";
        this.z = "";
        this.H = "";
        this.I = "";
        this.f3982J = "";
        this.K = "";
        this.L = "";
    }
}
