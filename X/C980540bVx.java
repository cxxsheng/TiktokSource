package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980540bVx {
    public static final /* synthetic */ int LJ = 0;
    public final C966090b8e LIZ;
    public final String LIZIZ;
    public final HashMap<String, Float> LIZJ;
    public final HashMap<String, Float> LIZLLL;

    public C980540bVx(C966090b8e rateInfo) {
        JsonObject jsonObject;
        JsonObject jsonObject2;
        Intrinsics.checkNotNullParameter(rateInfo, "rateInfo");
        this.LIZ = rateInfo;
        this.LIZIZ = "CountdownRateHelper";
        CampaignLogger.INSTANCE.i("CountdownRateHelper", "receive coin rate");
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new HashMap<>();
        try {
            JsonElement jsonElementLIZ = rateInfo.LIZ();
            if (jsonElementLIZ instanceof JsonObject) {
                jsonObject = (JsonObject) jsonElementLIZ;
            } else {
                jsonObject = null;
            }
            if (jsonObject != null) {
                C1025390cgI.LIZIZ.getClass();
                Iterator<String> it = C1025390cgI.LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    String next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    String str = next;
                    if (jsonObject.has(str)) {
                        float asFloat = jsonObject.get(str).getAsFloat();
                        CampaignLogger.INSTANCE.i(this.LIZIZ, "page rate:[" + str + ',' + asFloat + ']');
                        this.LIZJ.put(str, Float.valueOf(asFloat));
                    }
                }
            }
            JsonElement jsonElementLIZIZ = this.LIZ.LIZIZ();
            if ((jsonElementLIZIZ instanceof JsonObject) && (jsonObject2 = (JsonObject) jsonElementLIZIZ) != null) {
                C1104270ejW.LJFF.getClass();
                Iterator<String> it2 = C1104270ejW.LJI.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    String next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    String str2 = next2;
                    if (jsonObject2.has(str2)) {
                        float asFloat2 = jsonObject2.get(str2).getAsFloat();
                        CampaignLogger.INSTANCE.i(this.LIZIZ, "videoType rate:[" + str2 + ',' + asFloat2 + ']');
                        this.LIZLLL.put(str2, Float.valueOf(asFloat2));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.new91.cou31", "<i", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e(this.LIZIZ, "parse error");
        }
    }

    public final float LIZ(C1025390cgI pageinfo, C1104270ejW type) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(pageinfo, "pageinfo");
        Intrinsics.checkNotNullParameter(type, "type");
        Float f2 = this.LIZJ.get(pageinfo.LIZ);
        float fFloatValue2 = 1.0f;
        if (f2 != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        if (this.LIZLLL.containsKey(type.LIZIZ) && (f = this.LIZLLL.get(type.LIZIZ)) != null) {
            fFloatValue2 = f.floatValue();
        }
        return fFloatValue * fFloatValue2;
    }
}
