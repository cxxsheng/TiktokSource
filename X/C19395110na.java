package X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19395110na extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "user";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) throws NumberFormatException {
        String str;
        String encodedQuery;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        InterfaceC2360521HLr interfaceC2360521HLr = data.LJIIIIZZ;
        String str2 = "scan_album";
        if (interfaceC2360521HLr != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (data.LIZJ == ScanFrom.SCAN_ALBUM) {
                str = "scan_album";
            } else {
                str = "scan_cam";
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str);
            eventMapBuilderNewBuilder.appendParam("user_id", this.LIZ);
            eventMapBuilderNewBuilder.appendParam("to_user_id", this.LIZ);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Uri uri = Uri.parse(data.getResult());
            if (uri != null && (encodedQuery = uri.getEncodedQuery()) != null) {
                String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"event_map_json="}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (strArr.length > 1 && !TextUtils.isEmpty(strArr[1])) {
                    linkedHashMap.put("event_map_json", URLDecoder.decode(strArr[1]));
                }
            }
            if ((!linkedHashMap.isEmpty()) && linkedHashMap.containsKey("event_map_json")) {
                try {
                    C19395010nZ c19395010nZ = (C19395010nZ) new Gson().fromJson(String.valueOf(linkedHashMap.get("event_map_json")), C19395010nZ.class);
                    if (c19395010nZ != null && c19395010nZ.LIZ() != null) {
                        C19394910nY c19394910nYLIZ = c19395010nZ.LIZ();
                        Intrinsics.checkNotNull(c19394910nYLIZ);
                        if (!TextUtils.isEmpty(c19394910nYLIZ.LIZIZ())) {
                            C19394910nY c19394910nYLIZ2 = c19395010nZ.LIZ();
                            Intrinsics.checkNotNull(c19394910nYLIZ2);
                            eventMapBuilderNewBuilder.appendParam("shop_id", c19394910nYLIZ2.LIZIZ());
                        }
                        C19394910nY c19394910nYLIZ3 = c19395010nZ.LIZ();
                        Intrinsics.checkNotNull(c19394910nYLIZ3);
                        if (!TextUtils.isEmpty(c19394910nYLIZ3.LIZ())) {
                            C19394910nY c19394910nYLIZ4 = c19395010nZ.LIZ();
                            Intrinsics.checkNotNull(c19394910nYLIZ4);
                            if (TextUtils.equals(c19394910nYLIZ4.LIZ(), "daren_square_homepage")) {
                                C19394910nY c19394910nYLIZ5 = c19395010nZ.LIZ();
                                Intrinsics.checkNotNull(c19394910nYLIZ5);
                                eventMapBuilderNewBuilder.appendParam("enter_from", c19394910nYLIZ5.LIZ());
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.f.sha.sca1.act1.use110", "bumbui", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("Event_map_json", linkedHashMap.toString());
                }
            } else {
                String str3 = "familiar_scan";
                if (!TextUtils.equals(data.LJ, "familiar_scan")) {
                    str3 = data.LJII;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str3);
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            if (interfaceC2360521HLr.LIZIZ(this.LIZ, C782690UgK.LIZ(data.LJI, data.getResult()), eventMapBuilderNewBuilder)) {
                return true;
            }
        }
        String result = data.getResult();
        if (result != null) {
            IProfileService iProfileServiceLIZ = ProfileServiceImpl.LIZ();
            RenamedArrayMap<String, Object> renamedArrayMap = new RenamedArrayMap<>();
            renamedArrayMap.put("scan_from", data.LIZJ.getSourceType());
            renamedArrayMap.put("previous_page", data.LJ);
            if (data.LIZJ != ScanFrom.SCAN_ALBUM) {
                str2 = "scan_cam";
            }
            renamedArrayMap.put("previous_page_position", str2);
            renamedArrayMap.put("second_previous_page", data.LJII);
            renamedArrayMap.put("schema_type", data.LJFF);
            renamedArrayMap.put("object_id", data.LJI);
            renamedArrayMap.put("activity_id", data.LJIIJJI.getString("activity_id"));
            renamedArrayMap.put(MiPushMessage.KEY_TOPIC, data.LJIIJJI.getString(MiPushMessage.KEY_TOPIC));
            renamedArrayMap.put("task_token", data.LJIIJJI.getString("task_token"));
            Boolean boolValueOf = Boolean.valueOf(iProfileServiceLIZ.handleScannedUserProfileUrl(result, renamedArrayMap));
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            return false;
        }
        return false;
    }
}
