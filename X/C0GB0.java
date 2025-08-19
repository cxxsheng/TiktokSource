package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0GB0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GB0 extends ViewModel {
    public boolean b;
    public boolean c;
    public boolean d;
    public Integer f;
    public Integer g;
    public final MutableLiveData<C415540GAz> a = new MutableLiveData<>();
    public String e = "";

    public final void Zk1() {
        String strCurrentShowTab;
        if (this.d) {
            PandaLog.LIZLLL("OrderCenterSideBarViewModel", "already report show event");
            return;
        }
        this.d = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag_type", this.f);
        eventMapBuilderNewBuilder.appendParam("biz_id", this.g);
        eventMapBuilderNewBuilder.appendParam("order_id", this.e);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "homepage_home";
        }
        eventMapBuilderNewBuilder.appendParam("show_page", strCurrentShowTab);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("order_center_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterSideBarViewModel", "com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterSideBarViewModel", "mobOrderCenterShow", "()V", "0");
    }

    public static JSONArray Yk1(Integer num, Integer num2, String str, int i) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str);
            jSONObject.put("type", num);
            jSONObject.put("biz_id", num2);
            jSONObject.put("action", i);
            jSONArray.put(jSONObject);
            return jSONArray;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ord37.OrderCenterSideBarViewModel", "getRecordArrayList", "java/lang/Throwable", ProfileManager.VERSION);
            PandaLog.LIZJ("OrderCenter", "record report error from list", th);
            return jSONArray;
        }
    }
}
