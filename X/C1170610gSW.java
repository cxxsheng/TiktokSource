package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.api.SearchComponentApi;
import com.ss.android.ugc.aweme.search.common.skin.IEcomSearchSkinApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0gSW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170610gSW implements InterfaceC1164140gI5 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final MutableLiveData<C1170640gSZ> LJ;

    @Override // X.InterfaceC1164140gI5
    public final MutableLiveData<C1170640gSZ> LIZ() {
        return this.LJ;
    }

    public final void LJ() {
        if (SettingsManager.getInstance().getIntValue("ecom_search_server_skin_enable", 1) == 1) {
            this.LJ.setValue(null);
            ((IEcomSearchSkinApi) SearchComponentApi.LIZ("https://ecom.snssdk.com", null, true).create(IEcomSearchSkinApi.class)).requestSkin("search_schema", this.LIZLLL, this.LIZ, this.LIZIZ).enqueue(new Callback<String>() { // from class: X.0gSX
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable t2) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    this.a.LJ.setValue(null);
                    this.a.LIZLLL(-1, "", false);
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> response) {
                    JSONObject jSONObject;
                    C1170640gSZ c1170640gSZ;
                    boolean z;
                    String strLIZLLL;
                    C1170660gSb c1170660gSbLIZJ;
                    C1170650gSa c1170650gSaLIZ;
                    String strLIZ;
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        jSONObject = new JSONObject(response.body());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ski.EcomSearchSkinHelper$prefetchSkinData$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    int iOptInt = jSONObject.optInt("status_code", -1);
                    if (iOptInt == 0) {
                        try {
                            c1170640gSZ = (C1170640gSZ) GsonUtil.fromJson(jSONObject.optString("search_background_config"), C1170640gSZ.class);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.ski.EcomSearchSkinHelper$prefetchSkinData$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (c1170640gSZ == null || (c1170660gSbLIZJ = c1170640gSZ.LIZJ()) == null || (c1170650gSaLIZ = c1170660gSbLIZJ.LIZ()) == null || (strLIZ = c1170650gSaLIZ.LIZ()) == null || StringsKt__StringsKt.isBlank(strLIZ)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        c1170640gSZ = null;
                        z = true;
                    }
                    boolean z2 = !z;
                    C1170610gSW c1170610gSW = this.a;
                    if (c1170640gSZ == null || (strLIZLLL = c1170640gSZ.LIZLLL()) == null) {
                        strLIZLLL = "";
                    }
                    c1170610gSW.LIZLLL(iOptInt, strLIZLLL, z2);
                    if (c1170640gSZ != null && z2) {
                        Keva keva = C8295035u.LIZ;
                        String channel = this.a.LIZLLL;
                        Intrinsics.checkNotNullParameter(channel, "channel");
                        C8295035u.LIZ.storeString(C8295035u.LIZ(channel), GsonUtil.toJson(c1170640gSZ));
                        this.a.LJ.setValue(c1170640gSZ);
                        return;
                    }
                    this.a.LJ.setValue(null);
                }
            });
        }
    }

    @Override // X.InterfaceC1164140gI5
    public final C1170640gSZ LIZJ() {
        C1170660gSb c1170660gSbLIZJ;
        C1170650gSa c1170650gSaLIZ;
        String strLIZ;
        if (SettingsManager.getInstance().getIntValue("ecom_search_server_skin_enable", 1) == 1) {
            Keva keva = C8295035u.LIZ;
            String channel = this.LIZLLL;
            Intrinsics.checkNotNullParameter(channel, "channel");
            String string = C8295035u.LIZ.getString(C8295035u.LIZ(channel), "");
            Intrinsics.checkNotNull(string);
            if (string.length() > 0 && 1 != 0) {
                try {
                    C1170640gSZ c1170640gSZ = (C1170640gSZ) GsonUtil.fromJson(string, C1170640gSZ.class);
                    if (c1170640gSZ != null && (c1170660gSbLIZJ = c1170640gSZ.LIZJ()) != null && (c1170650gSaLIZ = c1170660gSbLIZJ.LIZ()) != null && (strLIZ = c1170650gSaLIZ.LIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZ) && (c1170640gSZ.LIZ() <= 0 || c1170640gSZ.LIZ() >= System.currentTimeMillis() / 1000)) {
                        c1170640gSZ.LIZLLL = true;
                        return c1170640gSZ;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ski.eco26", "gca", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return C1170630gSY.LIZIZ();
        }
        return C1170630gSY.LIZIZ();
    }

    @Override // X.InterfaceC1164140gI5
    public final void LIZIZ(String id, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(id, "id");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from_second", this.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("channel", this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("is_saas", this.LIZJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("id", id);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_cache", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_search_skin_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.common.skin.EcomSearchSkinHelper", "com.ss.android.ugc.aweme.search.common.skin.EcomSearchSkinHelper", "reportSkinShow", "(ZLjava/lang/String;)V", "0");
    }

    public final void LIZLLL(int i, String str, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from_second", this.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("channel", this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("is_saas", this.LIZJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("code", i);
        eventMapBuilderNewBuilder.appendParam("id", str);
        eventMapBuilderNewBuilder.appendParam("has_skin", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_search_skin_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.common.skin.EcomSearchSkinHelper", "com.ss.android.ugc.aweme.search.common.skin.EcomSearchSkinHelper", "monitor", "(ILjava/lang/String;Z)V", "0");
    }

    public C1170610gSW(String channel, String enterFrom, String enterFromSecond, boolean z) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        this.LIZ = enterFrom;
        this.LIZIZ = enterFromSecond;
        this.LIZJ = z;
        this.LJ = new MutableLiveData<>();
        this.LIZLLL = channel.length() == 0 ? enterFrom : channel;
    }
}
