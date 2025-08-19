package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0j4B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270840j4B {
    public static boolean LIZ(MicroAppModel microAppModel) {
        boolean zBooleanValue;
        if (microAppModel != null && TextUtils.equals(microAppModel.getAppId(), "ttae82d83f31b94206")) {
            JSONObject jSONObject = new JSONObject(microAppModel.getExtra());
            boolean zAreEqual = Intrinsics.areEqual(jSONObject.optString("bind_status"), ProfileManager.VERSION);
            Boolean bool = C1270860j4D.LIZ;
            C1270860j4D.LIZ = Boolean.valueOf(zAreEqual);
            if (!zAreEqual) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can't show anchor extension: bind_status:");
                sb.append(jSONObject.optString("bind_status"));
                ALog.i("HotSpotPublishTrack", StringBuilderCache.release(sb));
            }
            return zAreEqual;
        }
        Boolean bool2 = C1270860j4D.LIZ;
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
            if (!zBooleanValue) {
            }
            return zBooleanValue;
        }
        if (!SettingsManager.getInstance().getBooleanValue("can_only_bind_hotspot", false) && !SettingsManager.getInstance().getBooleanValue("can_bind_hot_sentence", false)) {
            zBooleanValue = false;
        } else {
            return true;
        }
        ALog.i("HotSpotPublishTrack", "can't show anchor extension: helper:" + C1270860j4D.LIZ + ", canOnlyBindHotSpot:" + SettingsManager.getInstance().getBooleanValue("can_only_bind_hotspot", false) + ", canBindHotSentence:" + SettingsManager.getInstance().getBooleanValue("can_bind_hot_sentence", false));
        return zBooleanValue;
    }
}
