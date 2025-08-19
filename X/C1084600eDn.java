package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0eDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084600eDn {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZJ(SharePackage sharePackage) {
        boolean z;
        String string = sharePackage.getExtras().getString("im_extra");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return TuplesKt.to(0, null);
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            int iOptInt = jSONObject.optInt("msgType");
            if (iOptInt != 110) {
                return TuplesKt.to(Integer.valueOf(iOptInt), null);
            }
            return TuplesKt.to(Integer.valueOf(iOptInt), jSONObject.optJSONObject("logExtra"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sha.bul.bul13", "paimexfol", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            return TuplesKt.to(0, null);
        }
    }

    public static void LIZ(IMContact iMContact, SharePackage sharePackage, String shareWay) {
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Intrinsics.checkNotNullParameter(shareWay, "shareWay");
        if (iMContact == null) {
            return;
        }
        Pair pairLIZJ = LIZJ(sharePackage);
        int iIntValue = ((Number) pairLIZJ.getFirst()).intValue();
        JSONObject jSONObject = (JSONObject) pairLIZJ.getSecond();
        if (iIntValue != 110) {
            return;
        }
        String str2 = "";
        if (iMContact instanceof IMUser) {
            String uid = ((IMUser) iMContact).getUid();
            if (uid != null) {
                str2 = uid;
            }
            str = "private";
        } else if (iMContact instanceof IMConversation) {
            str = "group";
        } else {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("chat_type", str);
            jSONObject.put("to_user_id", str2);
            jSONObject.put("share_way", shareWay);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sha.bul.bul13", "lshcar", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
        C1866710yZG.LJI("share_card", jSONObject);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:15|(4:42|17|(1:19)|20)(2:35|(2:43|37)(2:45|44))|(1:22)(1:23)|39|24|(1:26)(1:27)|28|(1:32)(1:34)|33|46|44|13) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.s.a.u.aw.i.sha.bul.bul13", "lshcartcha3", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C559630LqQ.LJI(r3, false, false, 14);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r10, java.util.Collection r11, java.lang.String r12, boolean r13, java.util.Map r14, int r15) {
        /*
            r0 = r15 & 4
            r4 = 0
            if (r0 == 0) goto L6
            r13 = 0
        L6:
            r0 = r15 & 8
            r9 = 0
            if (r0 == 0) goto Lc
            r14 = r9
        Lc:
            java.lang.String r5 = "1"
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "shareWay"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            if (r11 == 0) goto Lb0
            kotlin.Pair r2 = LIZJ(r10)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r6 = r2.getSecond()
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            r0 = 110(0x6e, float:1.54E-43)
            if (r1 != r0) goto Lb0
            java.util.Iterator r8 = r11.iterator()
        L36:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lb0
            java.lang.Object r1 = r8.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r1 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            java.lang.String r3 = ""
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.im.service.model.IMUser r1 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r1
            java.lang.String r0 = r1.getUid()
            if (r0 != 0) goto L51
            r0 = r3
        L51:
            java.lang.String r2 = "private"
            r1 = r3
            r3 = r0
        L55:
            if (r6 != 0) goto L5d
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            goto L5e
        L5d:
            r7 = r6
        L5e:
            java.lang.String r0 = "chat_type"
            r7.put(r0, r2)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = "to_user_id"
            r7.put(r0, r3)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = "conversation_id"
            r7.put(r0, r1)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r1 = "is_add_text"
            if (r13 == 0) goto L73
            r0 = r5
            goto L75
        L73:
            java.lang.String r0 = "0"
        L75:
            r7.put(r1, r0)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = "share_way"
            r7.put(r0, r12)     // Catch: java.lang.Throwable -> L7e
            goto L8d
        L7e:
            r3 = move-exception
            java.lang.String r2 = "c.s.a.u.aw.i.sha.bul.bul13"
            java.lang.String r1 = "lshcartcha3"
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r5)
            r0 = 14
            X.C559630LqQ.LJI(r3, r4, r4, r0)
        L8d:
            if (r14 == 0) goto L9c
            org.json.JSONObject r0 = com.bytedance.android.btm.api.util.BtmExtKt.toJSONObject(r14)
        L93:
            com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJL(r7, r0)
            java.lang.String r0 = "share_card_to_chat"
            X.C1866710yZG.LJI(r0, r7)
            goto L36
        L9c:
            r0 = r9
            goto L93
        L9e:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.im.service.model.IMConversation r1 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r1
            java.lang.String r1 = r1.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r2 = "group"
            goto L55
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1084600eDn.LIZIZ(com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.util.Collection, java.lang.String, boolean, java.util.Map, int):void");
    }
}
