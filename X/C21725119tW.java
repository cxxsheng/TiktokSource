package X;

import android.app.Application;
import android.content.ClipData;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19tW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21725119tW {
    public final Application LIZ;
    public final Map<String, InterfaceC21728519u4> LIZIZ;

    public C21725119tW(Application application) {
        HashMap map = new HashMap();
        this.LIZIZ = map;
        this.LIZ = application;
        map.put("scheme", C21724219tN.LJI());
        InterfaceC21728619u5 interfaceC21728619u5 = (InterfaceC21728619u5) C21722819t9.LIZIZ(InterfaceC21728619u5.class);
        if (interfaceC21728619u5 != null) {
            map.put("fission", interfaceC21728619u5.LIZ());
        }
    }

    public static List LIZIZ(ClipData clipData) {
        if (clipData != null && clipData.getItemCount() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < clipData.getItemCount(); i++) {
                ClipData.Item itemAt = clipData.getItemAt(i);
                if (itemAt != null && !TextUtils.isEmpty(itemAt.getText())) {
                    arrayList.add(itemAt.getText().toString());
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public final boolean LIZ(ClipData clipData) {
        boolean z;
        InterfaceC21728519u4 interfaceC21728519u4;
        List listLIZIZ = LIZIZ(clipData);
        if (C1255740ifp.LIZ(listLIZIZ)) {
            C462750HyY.LJI(new Runnable() { // from class: X.19ta
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    boolean z2;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        C21724619tR c21724619tR = C21728919u8.LIZ;
                        if (c21724619tR.LIZ() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_hasWindowFocus(c21724619tR.LIZ())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        jSONObject.put("is_focus", z2);
                        C462750HyY.LIZJ(new RunnableC21727219tr("clipboard_invoke", "clipboard text is null", jSONObject, C21724519tQ.LIZ));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGZlinkLogger$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            C21729219uB.LIZ.LIZ(C21722719t8.LIZ(), "");
            C21722019t1.LIZ(clipData, "", "", false);
            return false;
        }
        Iterator it = listLIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str) && (interfaceC21728519u4 = (InterfaceC21728519u4) ((HashMap) this.LIZIZ).get("scheme")) != null && interfaceC21728519u4.LIZJ(this.LIZ, str, clipData)) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                C21729219uB.LIZ.LIZ(C21722719t8.LIZ(), "");
                C21722019t1.LIZ(null, "", "", false);
                break;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_match", z);
            C21727119tq.LIZJ("check clipboard end", "clipboard_invoke", jSONObject, C21724519tQ.LIZ);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onClipBoardCheckEnd", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }
}
