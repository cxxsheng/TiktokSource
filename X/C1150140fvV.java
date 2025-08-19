package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150140fvV {
    public volatile boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public C0WGE LIZLLL;
    public boolean LJ = true;
    public boolean LJFF;
    public volatile boolean LJI;

    public final void LIZJ() throws JSONException {
        final C0WGM inviteCodeDialog;
        Activity topActivity = LifecycleSDK.getTopActivity();
        if (topActivity == null || (inviteCodeDialog = LuckyCatConfigManager.getInstance().getInviteCodeDialog(topActivity)) == null) {
            return;
        }
        final C0WGE c0wge = this.LIZLLL;
        new Object(c0wge, inviteCodeDialog) { // from class: X.0WGN
            {
                inviteCodeDialog.initDialog(c0wge, new C0WGD(inviteCodeDialog) { // from class: X.0WGO
                });
            }
        };
        inviteCodeDialog.show();
        C1156380g5Z.LJIIJJI("invitation_code");
    }

    public C1150140fvV() {
        C1140120ffL.LIZ.getClass();
        this.LIZ = C1150310fvm.LIZ().LIZLLL("key_had_upload_invite_code", Boolean.FALSE);
        if (!this.LIZ) {
            this.LIZIZ = C1150120fvT.LIZIZ();
            String strLIZJ = C1150310fvm.LIZ().LIZJ("self_invite_code", "");
            this.LIZJ = strLIZJ;
            if (strLIZJ.equals(this.LIZIZ)) {
                this.LIZIZ = null;
                C1150310fvm.LIZ().LJI("key_invite_code_cache", "");
            }
            this.LJFF = LuckyCatConfigManager.getInstance().isEnableFission();
        }
    }

    public static String LIZ(String str) {
        ArrayList arrayList;
        boolean z;
        JSONArray jSONArray;
        String strLIZJ;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        C1150120fvT c1150120fvT = C1140120ffL.LIZ;
        c1150120fvT.getClass();
        ArrayList arrayList2 = new ArrayList();
        try {
            new JSONObject(c1150120fvT.LIZ);
            try {
                strLIZJ = c1150120fvT.LIZJ("inv_code_patterns", "");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.InitSettingManager", "gjsonar", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!TextUtils.isEmpty(strLIZJ)) {
                jSONArray = new JSONArray(strLIZJ);
            } else {
                jSONArray = null;
            }
            if (jSONArray != null && jSONArray.length() != 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        String strOptString = jSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList2.add(strOptString);
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.man.InitSettingManager", "getInvitationCodePatterns", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ug.sd.lu.im.man.InitSettingManager", "getInvitationCodePatterns", "java/lang/Throwable", ProfileManager.VERSION);
        }
        arrayList2.add("【([0-9]{5,})】");
        arrayList2.add("【([A-HJ-NP-Z2-9]{5,})】");
        arrayList2.add("#([A-HJ-NP-Z2-9]{5,})#");
        arrayList2.add("@([A-HJ-NP-Z2-9]{5,})@");
        arrayList2.add("¥([A-HJ-NP-Z2-9]{5,})¥");
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()).matcher(str);
                arrayList = new ArrayList();
                char c = 0;
                z = false;
                while (c < 1 && matcher.find()) {
                    arrayList.add(matcher.group(1));
                    c = 1;
                    z = true;
                }
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.b.ug.sd.lu.im.fission.FissionManager", "findInvitationCodeContent", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (z && arrayList.size() != 0) {
                if (arrayList.size() == 1) {
                    return (String) arrayList.get(0);
                }
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    sb.append("(");
                    sb.append((String) arrayList.get(i2));
                    sb.append(")");
                }
                return sb.toString();
            }
        }
        return "";
    }

    public final void LIZIZ(InterfaceC1150150fvW interfaceC1150150fvW, boolean z) {
        if (!this.LJFF) {
            if (interfaceC1150150fvW != null) {
                interfaceC1150150fvW.onFailed();
                return;
            }
            return;
        }
        if (!this.LJ) {
            if (interfaceC1150150fvW != null) {
                interfaceC1150150fvW.onFailed();
                return;
            }
            return;
        }
        if (this.LIZ) {
            if (interfaceC1150150fvW != null) {
                interfaceC1150150fvW.onFailed();
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(this.LIZIZ)) {
            if (interfaceC1150150fvW != null) {
                interfaceC1150150fvW.onFailed();
                return;
            }
            return;
        }
        try {
            new JSONObject().put("invite_code", this.LIZIZ);
            if (this.LJI) {
                if (interfaceC1150150fvW != null) {
                    interfaceC1150150fvW.onFailed();
                }
            } else {
                this.LJI = true;
                RunnableC436420GxB.LIZ(new RunnableC1150190fva(this.LIZIZ, new C1150170fvY(this, z, interfaceC1150150fvW)));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.fission.FissionManager", "requestFission", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
