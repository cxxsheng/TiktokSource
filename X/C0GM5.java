package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateList;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0GM5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GM5 {
    public static MultiLoraTemplateList LIZJ(String str) {
        ArrayList arrayList;
        JSONArray jSONArrayLJI = C699860RQn.LJI(str);
        if (jSONArrayLJI == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArrayLJI.length();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayLJI, i3);
            int i4 = JSONObjectProtectorUtils.getInt(jSONObject, "person_number");
            if (i4 < i || i == 0) {
                i = i4;
            }
            if (i4 > i2 || i2 == 0) {
                i2 = i4;
            }
            String strOptString = jSONObject.optString("preview_image", "");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("preview_image_c");
            if (jSONArrayOptJSONArray != null) {
                int length2 = jSONArrayOptJSONArray.length();
                arrayList = new ArrayList(length2);
                for (int i5 = 0; i5 < length2; i5++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i5));
                }
            } else {
                arrayList = null;
            }
            int i6 = JSONObjectProtectorUtils.getInt(jSONObject, "aigc_generate_time_consuming");
            boolean zOptBoolean = jSONObject.optBoolean("is_async", false);
            Intrinsics.checkNotNull(strOptString);
            arrayList2.add(new MultiLoraTemplateItem(i4, i6, strOptString, zOptBoolean, arrayList));
        }
        return new MultiLoraTemplateList(arrayList2, i, i2);
    }

    public static int LIZ(Effect effect, String str) {
        String extra;
        int iLIZIZ = LIZIZ(effect, str);
        if (iLIZIZ == -1) {
            if (effect != null) {
                extra = effect.getExtra();
            } else {
                extra = null;
            }
            return C699860RQn.LJ(-1, extra, "aigc_generate_time_consuming");
        }
        return iLIZIZ;
    }

    public static int LIZIZ(Effect effect, String str) {
        String extra;
        if (effect == null) {
            extra = null;
        } else {
            try {
                extra = effect.getExtra();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.AICreationStickerUtil$Companion", "getAIGCGenerateTimeConsumingWithMediaType", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    return -1;
                }
                throw new KotlinNothingValueException();
            }
        }
        String strLJII = C699860RQn.LJII(extra, "aigc_generate_time_consuming_all");
        if (strLJII == null || StringsKt__StringsKt.isBlank(strLJII)) {
            return -1;
        }
        JSONObject jSONObject = new JSONObject(strLJII);
        int iOptInt = jSONObject.optInt("default", -1);
        int iOptInt2 = jSONObject.optInt("livephoto", -1);
        int iOptInt3 = jSONObject.optInt(UGCMonitor.TYPE_VIDEO, -1);
        if (Intrinsics.areEqual(str, AigcMediaEnum.LivePhoto.getValue())) {
            return iOptInt2;
        }
        if (Intrinsics.areEqual(str, AigcMediaEnum.Video.getValue())) {
            return iOptInt3;
        }
        return iOptInt;
    }
}
