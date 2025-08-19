package X;

import com.bytedance.android.livesdk.model.RevSeiRegion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.17Ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21041817Ft {
    /* JADX WARN: Removed duplicated region for block: B:27:0x0161 A[Catch: all -> 0x0228, TryCatch #2 {all -> 0x0228, blocks: (B:24:0x013a, B:25:0x0159, B:27:0x0161, B:28:0x018e, B:31:0x01a3, B:32:0x01b7, B:34:0x01c3), top: B:57:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01a3 A[Catch: all -> 0x0228, LOOP:0: B:29:0x019f->B:31:0x01a3, LOOP_END, TRY_ENTER, TryCatch #2 {all -> 0x0228, blocks: (B:24:0x013a, B:25:0x0159, B:27:0x0161, B:28:0x018e, B:31:0x01a3, B:32:0x01b7, B:34:0x01c3), top: B:57:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01c3 A[Catch: all -> 0x0228, TryCatch #2 {all -> 0x0228, blocks: (B:24:0x013a, B:25:0x0159, B:27:0x0161, B:28:0x018e, B:31:0x01a3, B:32:0x01b7, B:34:0x01c3), top: B:57:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0204 A[Catch: all -> 0x022c, TryCatch #4 {all -> 0x022c, blocks: (B:41:0x01f6, B:42:0x01fc, B:44:0x0204, B:36:0x01c9, B:38:0x01dd, B:39:0x01f1), top: B:53:0x01c9, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C21042017Fv LIZ(org.json.JSONObject r16) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21041817Ft.LIZ(org.json.JSONObject):X.17Fv");
    }

    public static RevSeiRegion LIZIZ(JSONObject jSONObject, boolean z) {
        RevSeiRegion revSeiRegion = new RevSeiRegion();
        revSeiRegion.setType(jSONObject.optInt("type"));
        revSeiRegion.setX(jSONObject.optDouble("x"));
        revSeiRegion.setY(jSONObject.optDouble("y"));
        revSeiRegion.setWidth(jSONObject.optDouble("w"));
        revSeiRegion.setHeight(jSONObject.optDouble("h"));
        try {
            revSeiRegion.setAccount(String.valueOf(jSONObject.optLong("account")));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.ut.liv71", "parseRevSeiRegion", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (jSONObject.has("p")) {
            revSeiRegion.setPosition(jSONObject.optInt("p"));
        }
        if (jSONObject.has("uid")) {
            revSeiRegion.setUid(jSONObject.optInt("uid"));
        }
        if (jSONObject.has("uid_str")) {
            revSeiRegion.setUidStr(jSONObject.optString("uid_str"));
        }
        if (jSONObject.has("talk")) {
            revSeiRegion.setTalk(jSONObject.optInt("talk"));
        }
        if (jSONObject.has("mute_audio")) {
            revSeiRegion.setMuteAudio(jSONObject.optInt("mute_audio"));
        }
        if (jSONObject.has("loading")) {
            boolean z2 = true;
            if (jSONObject.optInt("loading") != 1) {
                z2 = false;
            }
            revSeiRegion.setLocal(z2);
        }
        revSeiRegion.setStatus(jSONObject.optInt("stat"));
        if (z) {
            revSeiRegion.setWindowType(jSONObject.optInt("w_type"));
        }
        return revSeiRegion;
    }
}
