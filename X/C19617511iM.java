package X;

import com.bytedance.android.gamecp.business.gamedetail.legacy.viewmodel.BaseGamePromoteDetailViewModel;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.11iM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19617511iM extends BaseGamePromoteDetailViewModel {
    public static final /* synthetic */ KProperty<Object>[] u;
    public int e;
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String j;
    public String k;
    public Map<String, String> l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f3985m;
    public boolean n;
    public GameStageType o;
    public final C951570alE p;
    public C19626811jr q;
    public String r;
    public JSONObject s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, Integer> f3986t;

    public final InterfaceC1162204Zt<String> al1() {
        return (InterfaceC1162204Zt) this.f3985m.LIZ(this, u[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C19617511iM.class, "detailTabChangeTo", "getDetailTabChangeTo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C19617511iM.class, "currentTab", "getCurrentTab()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C19617511iM.class, "popupTip", "getPopupTip()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public C19617511iM() {
        String string;
        String ownerUserId;
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        this.j = (roomLIZJ == null || (ownerUserId = roomLIZJ.getOwnerUserId()) == null) ? "" : ownerUserId;
        Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
        this.k = (roomLIZJ2 == null || (string = Long.valueOf(roomLIZJ2.getId()).toString()) == null) ? "" : string;
        C1606420rnR.LIZ(this, "tab_game_detail", AFLambdaS390S0000000_32.get$arr$(332));
        this.f3985m = C1606420rnR.LIZ(this, "tab_game_detail", AFLambdaS390S0000000_32.get$arr$(332));
        this.o = GameStageType.DOWNLOAD;
        this.p = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.r = "";
        this.s = new JSONObject();
        this.f3986t = new LinkedHashMap();
    }
}
