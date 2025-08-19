package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.message.model.AnchorStatusPanelMessage;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07Ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1919107Ww extends C04YA implements InterfaceC1918907Wu {
    public static final /* synthetic */ int j = 0;
    public final HybridCard c;
    public final int d;
    public String e;
    public ViewGroup f;
    public boolean g;
    public int h;

    @Override // X.InterfaceC1918907Wu
    public final void LJJZZI() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/tabs/LiveHybridTabFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveHybridTabFragment";
    }

    @Override // X.InterfaceC1918907Wu
    public final String Ua() {
        return this.e;
    }

    @Override // X.InterfaceC1918907Wu
    public final int getType() {
        return this.d;
    }

    @Override // X.InterfaceC1918907Wu
    public final void LLJJI() {
        UtilityKotlinExtentionsKt.removeFromParent(this.c);
    }

    @Override // X.InterfaceC1918907Wu
    public final void onTabSelected() throws JSONException {
        if (Intrinsics.areEqual(this.c.getParent(), this.f)) {
            if (this.h != 1) {
                HybridCard hybridCard = this.c;
                JSONObject jSONObjectPut = new JSONObject().put("tab_key", this.e);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                hybridCard.sendJsEvent("RealTime_State_Center_Tab_Switch", jSONObjectPut);
                return;
            }
            return;
        }
        if (this.f == null) {
            this.g = true;
            return;
        }
        if (this.c.getParent() != null) {
            UtilityKotlinExtentionsKt.removeFromParent(this.c);
        }
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            viewGroup.addView(this.c);
        }
        if (this.h == 1) {
            return;
        }
        HybridCard hybridCard2 = this.c;
        JSONObject jSONObjectPut2 = new JSONObject().put("tab_key", this.e);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        hybridCard2.sendJsEvent("RealTime_State_Center_Tab_Switch", jSONObjectPut2);
    }

    public C1919107Ww(HybridCard hybridView) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        this.c = hybridView;
        this.d = 1;
        this.e = "";
    }

    @Override // X.InterfaceC1918907Wu
    public final void LLLILZ(C09V6 bizMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(bizMessage, "bizMessage");
        HybridCard hybridCard = this.c;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tab_key", bizMessage.b);
        jSONObject.put(MiPushMessage.KEY_CONTENT, bizMessage.c);
        hybridCard.sendJsEvent("anchor_status_center_update_biz_message", jSONObject);
    }

    @Override // X.InterfaceC1918907Wu
    public final void V1(AnchorStatusPanelMessage panelData) throws JSONException {
        Intrinsics.checkNotNullParameter(panelData, "panelData");
        HybridCard hybridCard = this.c;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tab_key", panelData.getTabKey());
        jSONObject.put(MiPushMessage.KEY_CONTENT, panelData.getContent());
        jSONObject.put("params", panelData.getParams());
        hybridCard.sendJsEvent("RealTime_Panel_Data", jSONObject);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d38b3, viewGroup, false);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dv9);
        if (this.g) {
            UtilityKotlinExtentionsKt.removeFromParent(this.c);
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 != null) {
                viewGroup2.addView(this.c);
            }
            if (this.h != 1) {
                HybridCard hybridCard = this.c;
                JSONObject jSONObjectPut = new JSONObject().put("tab_key", this.e);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                hybridCard.sendJsEvent("RealTime_State_Center_Tab_Switch", jSONObjectPut);
            }
            this.g = false;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
