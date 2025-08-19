package X;

import O.O;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.ListView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.alog.TTLiveALogTag;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0BhN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299220BhN {
    public static volatile C299220BhN LIZ;
    public static final LiveTraceLogger LIZIZ = LiveTraceLogger.inst();

    public static C299220BhN LIZIZ() {
        if (LIZ == null) {
            synchronized (C299220BhN.class) {
                if (LIZ == null) {
                    LIZ = new C299220BhN();
                }
            }
        }
        return LIZ;
    }

    public static JSONObject LIZJ(Map map) throws JSONException {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.log.alo.ttl1", "matj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public static String LJFF(LiveVerticalViewPager liveVerticalViewPager) {
        if (liveVerticalViewPager != null && liveVerticalViewPager.getId() > 0 && liveVerticalViewPager.getContext() != null) {
            try {
                return O.C("R.id.", liveVerticalViewPager.getContext().getResources().getResourceEntryName(liveVerticalViewPager.getId()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.log.alo.ttl1", "safgidna", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(int r6, android.view.ViewGroup r7) {
        /*
            java.lang.StringBuffer r4 = new java.lang.StringBuffer
            r4.<init>()
            if (r7 != 0) goto Lc
            java.lang.String r0 = r4.toString()
            return r0
        Lc:
            r3 = 0
        Ld:
            int r0 = r7.getChildCount()
            if (r3 >= r0) goto L86
            android.view.View r5 = r7.getChildAt(r3)
            java.lang.String r0 = "|index:"
            r4.append(r0)
            r4.append(r6)
            r4.append(r3)
            boolean r0 = r5 instanceof android.widget.TextView
            java.lang.String r1 = ""
            if (r0 == 0) goto L84
            r0 = r5
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r2 = r0.toString()
        L33:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L41
            java.lang.String r0 = "|text:"
            r4.append(r0)
            r4.append(r2)
        L41:
            if (r5 == 0) goto L7e
            java.lang.Object r0 = r5.getTag()
            if (r0 != 0) goto L7f
            r0 = r1
        L4a:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L58
            java.lang.String r0 = "|tag:"
            r4.append(r0)
            r4.append(r2)
        L58:
            if (r5 == 0) goto L60
            java.lang.CharSequence r1 = r5.getContentDescription()
            java.lang.String r1 = (java.lang.String) r1
        L60:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L6e
            java.lang.String r0 = "|description:"
            r4.append(r0)
            r4.append(r1)
        L6e:
            boolean r0 = r5 instanceof android.view.ViewGroup
            if (r0 == 0) goto L7b
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            java.lang.String r0 = LIZ(r3, r5)
            r4.append(r0)
        L7b:
            int r3 = r3 + 1
            goto Ld
        L7e:
            r0 = r1
        L7f:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L4a
        L84:
            r2 = r1
            goto L33
        L86:
            java.lang.String r0 = r4.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C299220BhN.LIZ(int, android.view.ViewGroup):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(int i, LiveVerticalViewPager liveVerticalViewPager) {
        boolean z;
        String string;
        if (liveVerticalViewPager != 0 && i != -1) {
            HashMap map = new HashMap();
            try {
                map.put("type", "action");
                map.put("action", "ViewPage#onPageSelected()");
                map.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, liveVerticalViewPager.toString());
                StringBuffer stringBuffer = new StringBuffer();
                String str = (String) liveVerticalViewPager.getTag(-16777215);
                if (str != null) {
                    stringBuffer.append("page_name:");
                    stringBuffer.append(str);
                }
                ViewParent parent = liveVerticalViewPager.getParent();
                while (true) {
                    if (parent.getParent() == null || !(parent instanceof View) || !TextUtils.isEmpty(str)) {
                        break;
                    }
                    View view = (View) parent;
                    if (view.getTag(-16777215) != null) {
                        String str2 = (String) view.getTag(-16777215);
                        stringBuffer.append("page_name:");
                        stringBuffer.append(str2);
                        break;
                    }
                    parent = parent.getParent();
                }
                JSONObject jSONObject = new JSONObject();
                String strLJFF = LJFF(liveVerticalViewPager);
                if (!TextUtils.isEmpty(strLJFF)) {
                    map.put("id", strLJFF);
                    stringBuffer.append("|id:");
                    stringBuffer.append(strLJFF);
                    z = false;
                } else {
                    z = true;
                }
                if (liveVerticalViewPager.getParent() != null) {
                    if (!(liveVerticalViewPager.getParent() instanceof RecyclerView)) {
                        if (liveVerticalViewPager.getParent() instanceof ListView) {
                            int iIndexOfChild = ((ListView) liveVerticalViewPager.getParent()).indexOfChild(liveVerticalViewPager);
                            stringBuffer.append("|ListView");
                            stringBuffer.append("|position:");
                            stringBuffer.append(iIndexOfChild);
                            LJI(jSONObject, "position", iIndexOfChild);
                            LJII(jSONObject, "children_info", LIZ(0, liveVerticalViewPager));
                        }
                    } else {
                        int iIndexOfChild2 = ((RecyclerView) liveVerticalViewPager.getParent()).indexOfChild(liveVerticalViewPager);
                        stringBuffer.append("|RecyclerView");
                        stringBuffer.append("|position:");
                        stringBuffer.append(iIndexOfChild2);
                        LJI(jSONObject, "position", iIndexOfChild2);
                        LJII(jSONObject, "children_info", LIZ(0, liveVerticalViewPager));
                    }
                }
                String strValueOf = "";
                if (!(liveVerticalViewPager instanceof TextView)) {
                    string = "";
                } else {
                    string = ((TextView) liveVerticalViewPager).getText().toString();
                }
                if (!TextUtils.isEmpty(string)) {
                    LJII(jSONObject, "text", string);
                    stringBuffer.append("|text:");
                    stringBuffer.append(string);
                    z = false;
                }
                Object tag = liveVerticalViewPager.getTag();
                if (tag != null) {
                    strValueOf = String.valueOf(tag);
                }
                if (!TextUtils.isEmpty(strValueOf)) {
                    LJII(jSONObject, "tag", strValueOf);
                    stringBuffer.append("|tag:");
                    stringBuffer.append(strValueOf);
                    z = false;
                }
                String str3 = (String) liveVerticalViewPager.getContentDescription();
                if (!TextUtils.isEmpty(str3)) {
                    LJII(jSONObject, MiPushMessage.KEY_DESC, str3);
                    stringBuffer.append("|description:");
                    stringBuffer.append(str3);
                    z = false;
                }
                if (jSONObject.length() <= 0 && z) {
                    LJII(jSONObject, "children_info", LIZ(0, liveVerticalViewPager));
                }
                map.put("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, stringBuffer.toString());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.log.alo.ttl1", "bucomi", "java/lang/Throwable", ProfileManager.VERSION);
            }
            JSONObject jSONObjectLIZJ = LIZJ(map);
            LJI(jSONObjectLIZJ, "position", i);
            LJII(jSONObjectLIZJ, MiPushMessage.KEY_DESC, "room scroll change");
            LIZIZ.LIZJ(TTLiveALogTag.Page.info, jSONObjectLIZJ);
        }
    }

    public static void LJI(JSONObject jSONObject, String str, int i) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.log.alo.ttl1", "safpu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJII(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.log.alo.ttl1", "safpu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(int i, String str, String str2, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            LJII(jSONObject2, "service", str2);
            LJI(jSONObject2, "status_code", i);
            LIZIZ.LIZJ(str, jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.log.alo.ttl1", "saf6json", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
