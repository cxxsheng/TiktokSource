package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0AKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265050AKe {
    public static final String LIZ(String anchorId, String guestAnchorId, List anchorUsers, List anchorOppoUsers) throws JSONException {
        boolean z;
        String idString;
        String idString2;
        Intrinsics.checkNotNullParameter(anchorUsers, "anchorUsers");
        Intrinsics.checkNotNullParameter(anchorOppoUsers, "anchorOppoUsers");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(guestAnchorId, "guestAnchorId");
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            boolean z2 = true;
            if (anchorId.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Iterator it = anchorUsers.iterator();
                while (it.hasNext()) {
                    IBaseUser user = ((LinkPlayerInfo) it.next()).getUser();
                    if (user == null || (idString2 = user.getIdString()) == null) {
                        idString2 = "";
                    }
                    jSONArray.put(idString2);
                }
                jSONObject.put(anchorId, jSONArray);
            }
            if (guestAnchorId.length() <= 0) {
                z2 = false;
            }
            if (z2) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = anchorOppoUsers.iterator();
                while (it2.hasNext()) {
                    IBaseUser user2 = ((LinkPlayerInfo) it2.next()).getUser();
                    if (user2 == null || (idString = user2.getIdString()) == null) {
                        idString = "";
                    }
                    jSONArray2.put(idString);
                }
                jSONObject.put(guestAnchorId, jSONArray2);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv93.ut.gam94", "obtlygued", "org/json/JSONException", ProfileManager.VERSION);
            return "";
        }
    }
}
