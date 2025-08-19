package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0quX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1572380quX extends AbstractC1572350quU {
    @Override // X.AbstractC1572370quW
    public final int LIZJ() {
        return R.layout.__res_0x7f0d10ff;
    }

    public final void LJIIIIZZ(Aweme aweme) {
        C0YSZ.LIZ(aweme, "othershow", "support_area", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sub_refer", "sticker")));
    }

    @Override // X.AbstractC1572350quU, X.AbstractC1572370quW
    public final void LJ(ViewGroup viewContainer, JSONObject componentData, Aweme aweme, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        super.LJ(viewContainer, componentData, aweme, onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewContainer, new ACListenerS16S0200000_2(this, aweme, 1266));
    }

    @Override // X.AbstractC1572350quU
    public final void LJI(ViewGroup viewContainer, JSONObject componentData, boolean z, Aweme aweme) {
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        super.LJI(viewContainer, componentData, z, aweme);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer, R.id.b8m);
        if (textView != null) {
            JSONArray jSONArrayOptJSONArray = componentData.optJSONArray("attach_text");
            if (z && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                textView.setMaxEms(10);
            } else {
                textView.setMaxEms(componentData.optString("card_title").length());
            }
        }
    }
}
