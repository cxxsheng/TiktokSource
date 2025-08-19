package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.app.ActivityCompat;
import com.bytedance.android.gamecp.common.setting.LiveInfraSettingKeys;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.121n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197308121n {
    public static final Map<String, Integer> LIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        Integer numValueOf = Integer.valueOf(R.string.__res_0x7f1135ad);
        map.put("android.permission.READ_CALENDAR", numValueOf);
        map.put("android.permission.WRITE_CALENDAR", numValueOf);
        map.put("android.permission.CAMERA", Integer.valueOf(R.string.__res_0x7f1135b0));
        Integer numValueOf2 = Integer.valueOf(R.string.__res_0x7f1135b5);
        map.put("android.permission.ACCESS_COARSE_LOCATION", numValueOf2);
        map.put("android.permission.ACCESS_FINE_LOCATION", numValueOf2);
        map.put("android.permission.RECORD_AUDIO", Integer.valueOf(R.string.__res_0x7f1135bb));
        map.put("android.permission.READ_PHONE_STATE", Integer.valueOf(R.string.__res_0x7f1135b9));
        Integer numValueOf3 = Integer.valueOf(R.string.__res_0x7f1135ae);
        map.put("android.permission.CALL_PHONE", numValueOf3);
        Integer numValueOf4 = Integer.valueOf(R.string.__res_0x7f1135af);
        map.put("android.permission.READ_CALL_LOG", numValueOf4);
        map.put("android.permission.WRITE_CALL_LOG", numValueOf4);
        map.put("com.android.voicemail.permission.ADD_VOICEMAIL", numValueOf3);
        map.put("android.permission.USE_SIP", numValueOf3);
        map.put("android.permission.PROCESS_OUTGOING_CALLS", numValueOf3);
        Integer numValueOf5 = Integer.valueOf(R.string.__res_0x7f1135bc);
        map.put("android.permission.BODY_SENSORS", numValueOf5);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            map.put("android.permission.BODY_SENSORS_BACKGROUND", numValueOf5);
            map.put("android.permission.READ_MEDIA_IMAGES", Integer.valueOf(R.string.__res_0x7f1135b8));
            map.put("android.permission.READ_MEDIA_VIDEO", Integer.valueOf(R.string.__res_0x7f1135ba));
            map.put("android.permission.READ_MEDIA_AUDIO", Integer.valueOf(R.string.__res_0x7f1135b7));
            if (i >= 34) {
                map.put("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", Integer.valueOf(R.string.__res_0x7f1135b6));
            }
        }
        map.put("android.permission.SEND_SMS", Integer.valueOf(R.string.__res_0x7f1135bd));
        map.put("android.permission.RECEIVE_SMS", Integer.valueOf(R.string.__res_0x7f1135bd));
        map.put("android.permission.READ_SMS", Integer.valueOf(R.string.__res_0x7f1135bd));
        map.put("android.permission.RECEIVE_WAP_PUSH", Integer.valueOf(R.string.__res_0x7f1135bd));
        map.put("android.permission.RECEIVE_MMS", Integer.valueOf(R.string.__res_0x7f1135bd));
        map.put("android.permission.READ_EXTERNAL_STORAGE", Integer.valueOf(R.string.__res_0x7f1135b4));
        map.put("android.permission.WRITE_EXTERNAL_STORAGE", Integer.valueOf(R.string.__res_0x7f1135b4));
    }

    public static boolean LIZLLL(Activity activity, String... strArr) {
        if (strArr == null) {
            return false;
        }
        RenamedSimpleArrayMap<String, Integer> renamedSimpleArrayMap = C19591111e6.LIZ;
        for (String str : strArr) {
            Intrinsics.checkNotNull(activity);
            Intrinsics.checkNotNull(str);
            if (ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                return true;
            }
        }
        return false;
    }

    public static String[] LIZIZ(Activity activity, String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!LIZJ(activity, str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String LIZ(Context context, String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Map<String, Integer> map = LIZ;
            if (((HashMap) map).containsKey(str)) {
                Object obj = ((HashMap) map).get(str);
                if (!arrayList.contains(obj)) {
                    arrayList.add(obj);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(context.getString(num.intValue()));
        }
        return sb.toString();
    }

    public static boolean LIZJ(Context context, String... strArr) {
        if (strArr == null) {
            return true;
        }
        if (LiveInfraSettingKeys.LIVE_EZPERMISSION_QUERY.getValue().booleanValue() && !C936210aMS.LIZ()) {
            return HostProxy.getHostService().getHostAction().isGranted(context, strArr);
        }
        Map<String, InterfaceC1791350wbi> map = C1791320wbf.LIZIZ;
        if (!C1791360wbj.LIZ.LIZIZ()) {
            return C19591111e6.LJ(context, strArr);
        }
        C1777020wEb c1777020wEb = C1777040wEd.LIZ;
        c1777020wEb.getClass();
        for (String str : strArr) {
            if (!c1777020wEb.LIZ(context, str)) {
                return false;
            }
        }
        return true;
    }
}
