package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13aE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20076713aE {
    public static final JSONObject LIZ(InterfaceC20079613ah interfaceC20079613ah) throws JSONException {
        Intrinsics.checkNotNullParameter(interfaceC20079613ah, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("videoKey", interfaceC20079613ah.LIZIZ());
        jSONObject.putOpt("key", interfaceC20079613ah.getKey());
        jSONObject.putOpt("bitrate", Integer.valueOf(interfaceC20079613ah.getBitRate()));
        jSONObject.putOpt("codecType", Integer.valueOf(interfaceC20079613ah.LIZ()));
        jSONObject.putOpt("gearName", interfaceC20079613ah.getGearName());
        jSONObject.putOpt("qualityType", Integer.valueOf(interfaceC20079613ah.getQualityType()));
        return jSONObject;
    }

    public static final JSONObject LIZIZ(InterfaceC20076613aD interfaceC20076613aD) throws JSONException {
        JSONObject jSONObjectLIZ;
        Intrinsics.checkNotNullParameter(interfaceC20076613aD, "<this>");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("videoKey", interfaceC20076613aD.getKey());
            List<InterfaceC20079613ah> listLJIIIIZZ = interfaceC20076613aD.LJIIIIZZ();
            Intrinsics.checkNotNullExpressionValue(listLJIIIIZZ, "getPlayItems(...)");
            InterfaceC20079613ah interfaceC20079613ah = (InterfaceC20079613ah) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIIIZZ);
            ArrayList arrayList = null;
            if (interfaceC20079613ah != null) {
                jSONObjectLIZ = LIZ(interfaceC20079613ah);
            } else {
                jSONObjectLIZ = null;
            }
            jSONObject.putOpt("h264VideoInfo", jSONObjectLIZ);
            List<InterfaceC20079613ah> listLJI = interfaceC20076613aD.LJI();
            if (listLJI != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJI, 10));
                for (InterfaceC20079613ah interfaceC20079613ah2 : listLJI) {
                    Intrinsics.checkNotNull(interfaceC20079613ah2);
                    arrayList.add(LIZ(interfaceC20079613ah2));
                }
            }
            jSONObject.putOpt("bitrateVideoInfos", arrayList);
            jSONObject.putOpt("duration", Long.valueOf(interfaceC20076613aD.getDuration()));
            jSONObject.putOpt("cdnUrlExpired", Long.valueOf(interfaceC20076613aD.LIZJ()));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.sim16.pla97", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
