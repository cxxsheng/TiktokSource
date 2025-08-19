package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.onecardpreviewpage.OneCardMethodStatus;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14vc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20464114vc {
    public static final C20464114vc LIZ = new C20464114vc();

    public static Pair LIZ() throws JSONException {
        String str;
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        OneCardMethodStatus oneCardMethodStatus = OneCardMethodStatus.NORMAL;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("skin_mode", str);
        return new Pair(oneCardMethodStatus, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[Catch: Exception -> 0x0085, TRY_LEAVE, TryCatch #1 {Exception -> 0x0085, blocks: (B:33:0x006f, B:35:0x0080), top: B:71:0x006f, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c8 A[Catch: Exception -> 0x0115, TryCatch #2 {Exception -> 0x0115, blocks: (B:4:0x0014, B:8:0x0025, B:15:0x0033, B:19:0x003d, B:21:0x0043, B:24:0x004f, B:29:0x0060, B:31:0x0067, B:38:0x008d, B:37:0x0086, B:40:0x0092, B:42:0x0098, B:45:0x00ad, B:48:0x00b6, B:52:0x00be, B:54:0x00c8, B:56:0x00d3, B:60:0x00e5, B:64:0x010a, B:63:0x0107, B:44:0x00a2, B:58:0x00db, B:33:0x006f, B:35:0x0080), top: B:73:0x0014, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3 A[Catch: Exception -> 0x0115, TryCatch #2 {Exception -> 0x0115, blocks: (B:4:0x0014, B:8:0x0025, B:15:0x0033, B:19:0x003d, B:21:0x0043, B:24:0x004f, B:29:0x0060, B:31:0x0067, B:38:0x008d, B:37:0x0086, B:40:0x0092, B:42:0x0098, B:45:0x00ad, B:48:0x00b6, B:52:0x00be, B:54:0x00c8, B:56:0x00d3, B:60:0x00e5, B:64:0x010a, B:63:0x0107, B:44:0x00a2, B:58:0x00db, B:33:0x006f, B:35:0x0080), top: B:73:0x0014, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(kotlin.jvm.functions.Function1 r17, org.json.JSONObject r18) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20464114vc.LIZIZ(kotlin.jvm.functions.Function1, org.json.JSONObject):void");
    }
}
