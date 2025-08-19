package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.app.ActivityCompat;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.121o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197309121o {
    public static final Map<String, Integer> LIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        Integer numValueOf = Integer.valueOf(R.string.__res_0x7f11aa24);
        map.put("android.permission.READ_CALENDAR", numValueOf);
        map.put("android.permission.WRITE_CALENDAR", numValueOf);
        map.put("android.permission.CAMERA", Integer.valueOf(R.string.__res_0x7f11aa27));
        Integer numValueOf2 = Integer.valueOf(R.string.__res_0x7f11aa2d);
        map.put("android.permission.ACCESS_COARSE_LOCATION", numValueOf2);
        map.put("android.permission.ACCESS_FINE_LOCATION", numValueOf2);
        map.put("android.permission.RECORD_AUDIO", Integer.valueOf(R.string.__res_0x7f11aa2f));
        map.put("android.permission.READ_PHONE_STATE", Integer.valueOf(R.string.__res_0x7f11aa2e));
        Integer numValueOf3 = Integer.valueOf(R.string.__res_0x7f11aa25);
        map.put("android.permission.CALL_PHONE", numValueOf3);
        Integer numValueOf4 = Integer.valueOf(R.string.__res_0x7f11aa26);
        map.put("android.permission.READ_CALL_LOG", numValueOf4);
        map.put("android.permission.WRITE_CALL_LOG", numValueOf4);
        map.put("com.android.voicemail.permission.ADD_VOICEMAIL", numValueOf3);
        map.put("android.permission.USE_SIP", numValueOf3);
        map.put("android.permission.PROCESS_OUTGOING_CALLS", numValueOf3);
        Integer numValueOf5 = Integer.valueOf(R.string.__res_0x7f11aa30);
        map.put("android.permission.BODY_SENSORS", numValueOf5);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            map.put("android.permission.BODY_SENSORS_BACKGROUND", numValueOf5);
        }
        map.put("android.permission.SEND_SMS", Integer.valueOf(R.string.__res_0x7f11aa31));
        map.put("android.permission.RECEIVE_SMS", Integer.valueOf(R.string.__res_0x7f11aa31));
        map.put("android.permission.READ_SMS", Integer.valueOf(R.string.__res_0x7f11aa31));
        map.put("android.permission.RECEIVE_WAP_PUSH", Integer.valueOf(R.string.__res_0x7f11aa31));
        map.put("android.permission.RECEIVE_MMS", Integer.valueOf(R.string.__res_0x7f11aa31));
        map.put("android.permission.READ_EXTERNAL_STORAGE", Integer.valueOf(R.string.__res_0x7f11aa2c));
        if (i >= 33) {
            map.put("android.permission.READ_MEDIA_IMAGES", Integer.valueOf(R.string.__res_0x7f11aa2c));
            map.put("android.permission.READ_MEDIA_VIDEO", Integer.valueOf(R.string.__res_0x7f11aa2c));
            map.put("android.permission.READ_MEDIA_AUDIO", Integer.valueOf(R.string.__res_0x7f11aa2c));
            if (i >= 34) {
                map.put("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", Integer.valueOf(R.string.__res_0x7f11aa2c));
            }
        }
        map.put("android.permission.BLUETOOTH_CONNECT", Integer.valueOf(R.string.__res_0x7f11aa23));
    }

    public static boolean LIZLLL(Context context, List<String> list) {
        if (list == null) {
            return true;
        }
        return LJ(context, (String[]) list.toArray(new String[list.size()]));
    }

    public static boolean LJFF(Activity activity, String... strArr) {
        if (strArr == null) {
            return false;
        }
        RenamedSimpleArrayMap<String, Integer> renamedSimpleArrayMap = C19591211e7.LIZ;
        for (String str : strArr) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                return true;
            }
        }
        return false;
    }

    public static String[] LIZ(Activity activity, String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!LJ(activity, str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean LIZIZ(Context context, TokenCert tokenCert) {
        if (LiveInfraSettingKeys.LIVE_EZPERMISSION_QUERY.getValue().booleanValue() && !C442650HHg.LIZIZ()) {
            return ((IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)).isGranted(context, "android.permission.RECORD_AUDIO");
        }
        Map<String, InterfaceC454930Hlw> map = C454900Hlt.LIZIZ;
        if (!C454940Hlx.LIZ.LIZIZ()) {
            return C19591211e7.LIZ(context, "android.permission.RECORD_AUDIO");
        }
        return C1776970wEW.LIZIZ(tokenCert);
    }

    public static boolean LIZJ(Context context, TokenCert tokenCert) {
        if (LiveInfraSettingKeys.LIVE_EZPERMISSION_QUERY.getValue().booleanValue() && !C442650HHg.LIZIZ()) {
            return ((IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)).isGranted(context, "android.permission.CAMERA");
        }
        Map<String, InterfaceC454930Hlw> map = C454900Hlt.LIZIZ;
        if (!C454940Hlx.LIZ.LIZIZ()) {
            return C19591211e7.LIZ(context, "android.permission.CAMERA");
        }
        return C1776960wEV.LIZIZ(tokenCert);
    }

    public static boolean LJ(Context context, String... strArr) {
        if (strArr == null) {
            return true;
        }
        if (LiveInfraSettingKeys.LIVE_EZPERMISSION_QUERY.getValue().booleanValue() && !C442650HHg.LIZIZ()) {
            return ((IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)).isGranted(context, strArr);
        }
        Map<String, InterfaceC454930Hlw> map = C454900Hlt.LIZIZ;
        if (!C454940Hlx.LIZ.LIZIZ()) {
            return C19591211e7.LIZ(context, strArr);
        }
        C1776980wEX c1776980wEX = C1427240n8R.LIZ;
        c1776980wEX.getClass();
        for (String str : strArr) {
            if (!c1776980wEX.LIZ(context, str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LJI(Activity activity, String[] strArr, int[] iArr) {
        if (iArr.length == 0) {
            return false;
        }
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        Map<String, InterfaceC454930Hlw> map = C454900Hlt.LIZIZ;
        if (C454940Hlx.LIZ.LIZIZ()) {
            return LJ(activity, strArr);
        }
        return true;
    }
}
