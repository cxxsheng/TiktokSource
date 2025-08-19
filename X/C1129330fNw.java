package X;

import Y.ACListenerS29S0200000_16;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.bargain.view.GameItemData;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129330fNw extends RecyclerView.Adapter<C1129390fO2> {
    public C0QTC<GameItemData> b;
    public final List<GameItemData> a = new ArrayList();
    public final ArrayList<String> c = new ArrayList<>();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C043J c043j = new C043J(context);
        C1129390fO2 c1129390fO2 = new C1129390fO2(c043j);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c043j, new ACListenerS29S0200000_16(c1129390fO2, this, 71));
        return c1129390fO2;
    }

    public static void LLLLIL(String str, GameItemData gameItemData) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_param_for_special", "micro_game");
        jSONObject.put("mp_id", gameItemData.getGameId());
        jSONObject.put("mp_name", gameItemData.getGameName());
        jSONObject.put(Scene.SCENE_SERVICE, "023035");
        jSONObject.put("launch_from", "homepage_hot");
        jSONObject.put("location", "game_popup");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.bytedance.android.ug.legacy.bargain.view.MiniGameImportDialogViewWrapper", "com.bytedance.android.ug.legacy.bargain.view.MiniGameImportDialogViewWrapper$GameListAdapter", "reportGameEvent", "(Ljava/lang/String;Lcom/bytedance/android/ug/legacy/bargain/view/GameItemData;)V", "0");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1129390fO2 holder = (C1129390fO2) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            GameItemData gameItemData = (GameItemData) ((ArrayList) this.a).get(i);
            if (gameItemData.getGameIconUrl().length() > 0) {
                C043J c043j = holder.a;
                String iconUrl = gameItemData.getGameIconUrl();
                c043j.getClass();
                Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
                FrescoHelper.bindImage(c043j.a, iconUrl);
            }
            if (gameItemData.getGameName().length() > 0) {
                C043J c043j2 = holder.a;
                String gameName = gameItemData.getGameName();
                c043j2.getClass();
                Intrinsics.checkNotNullParameter(gameName, "gameName");
                c043j2.b.setText(gameName);
            }
            if (!this.c.contains(gameItemData.getGameId())) {
                LLLLIL("mp_show", gameItemData);
                this.c.add(gameItemData.getGameId());
            }
        }
    }
}
