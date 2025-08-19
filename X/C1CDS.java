package X;

import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import org.json.JSONObject;

/* renamed from: X.1CDS, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CDS extends GameAdModel {
    public final GameAdModel LIZ;

    public C1CDS(GameAdModel gameAdModel) {
        super(gameAdModel);
        this.LIZ = gameAdModel;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel
    public void onAdStateChanged(String str, JSONObject jSONObject) {
        GameAdModel gameAdModel = this.LIZ;
        if (gameAdModel != null) {
            gameAdModel.onAdStateChanged(str, jSONObject);
        }
    }
}
