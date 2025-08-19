package X;

import android.text.TextUtils;
import com.byted.mgl.merge.service.api.share.BdpShareBaseInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.GameRecordVideoService;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1805840wz5 extends BdpShareBaseInfo.ShareExtraInfo {
    public boolean LIZ;
    public final String LIZIZ;
    public ArrayList<String> LIZJ;

    public final void LJIIIZ() {
        this.extraJson.remove("cutTemplateId");
    }

    public final void LJIIJ() {
        this.extraJson.remove("shareImagePath");
    }

    public final void LJIIJJI() {
        this.extraJson.remove("sticker_id");
    }

    public final String LIZ() {
        return this.extraJson.optString("alias_id", null);
    }

    public final String LIZLLL() {
        return this.extraJson.optString("shareImagePath", null);
    }

    public final String LJ() {
        return this.extraJson.optString("sticker_id", null);
    }

    public final String LJFF() {
        return this.extraJson.optString("videoPath", null);
    }

    public final int LJI() {
        if (this.extraJson.optString("defaultBgm", null) != null) {
            return 1;
        }
        return 0;
    }

    public final boolean LJII() {
        return this.extraJson.optBoolean("abortWhenCutTemplateUnavailable", false);
    }

    public final boolean LJIIIIZZ() {
        return this.extraJson.optBoolean("abortWhenStickIdUnavailable", false);
    }

    public final String LIZIZ() {
        String strOptString = this.extraJson.optString("cutTemplateId", null);
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public final ArrayList<String> LIZJ() {
        JSONArray jSONArrayOptJSONArray = this.extraJson.optJSONArray("picturePath");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            this.LIZJ = new ArrayList<>();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.LIZJ.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        return this.LIZJ;
    }

    public C1805840wz5(BdpAppContext bdpAppContext, JSONObject jSONObject) throws JSONException {
        int i;
        super(jSONObject);
        String strOptString = this.extraJson.optString("videoPath");
        if (!TextUtils.isEmpty(strOptString)) {
            String realPath = ((PathService) bdpAppContext.getService(PathService.class)).toRealPath(strOptString);
            if (!TextUtils.isEmpty(realPath)) {
                if (!TextUtils.equals(realPath, ((GameRecordVideoService) bdpAppContext.getService(GameRecordVideoService.class)).getVideoFilePath()) && !TextUtils.equals(realPath, ((GameRecordVideoService) bdpAppContext.getService(GameRecordVideoService.class)).getMergeVideoFilePath()) && !TextUtils.equals(realPath, ((GameRecordVideoService) bdpAppContext.getService(GameRecordVideoService.class)).getPreEditVideoPath())) {
                    i = 0;
                } else {
                    i = 1;
                }
                try {
                    this.extraJson.put("videoPath", realPath);
                    this.extraJson.put("videoType", i);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.opt1.sha.sha134", "<i", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.e("ShareInfoModel", "ShareInfoModelExtra", e);
                }
            }
        }
        if (this.extraJson.has("sticker_id")) {
            this.LIZIZ = this.extraJson.optString("sticker_id");
        }
    }
}
