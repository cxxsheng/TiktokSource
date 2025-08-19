package X;

import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.ComponentData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.18ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21503518ys {
    public static final C21503518ys LIZ = new C21503518ys();

    public static void LJ(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(0, textView.getTextSize() * 1.15f);
    }

    @JvmStatic
    public static final C21509918zu LIZ(C21505818zF contextHolder, String type) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(type, "type");
        ComponentData componentData = (ComponentData) ((LinkedHashMap) contextHolder.LJI).get(type);
        if (componentData == null || (numValueOf = Integer.valueOf(componentData.getRenderType())) == null) {
            return null;
        }
        if (numValueOf.intValue() != 3 && numValueOf.intValue() != 4 && numValueOf.intValue() != 2 && numValueOf.intValue() != 5) {
            return null;
        }
        return new C21509918zu(contextHolder, componentData, type);
    }

    public static void LIZIZ(C21505818zF mannorContextHolder, String trackLabel) {
        Long creativeId;
        String string;
        Long adId;
        Long groupId;
        JSONObject jSONObject;
        String clickTrackUrlList;
        String trackUrlList;
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        Intrinsics.checkNotNullParameter(mannorContextHolder, "mannorContextHolder");
        boolean zAreEqual = Intrinsics.areEqual(trackLabel, "show");
        boolean zAreEqual2 = Intrinsics.areEqual(trackLabel, "click");
        if (!zAreEqual && !zAreEqual2) {
            C21504918z6.LJ(Intrinsics.stringPlus("return because of trackLabel: label=", trackLabel));
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = "";
        try {
            if (zAreEqual) {
                AdData adData = mannorContextHolder.LIZIZ;
                if (adData != null && (trackUrlList = adData.getTrackUrlList()) != null) {
                    str = trackUrlList;
                }
                jSONObject = new JSONObject(str);
            } else {
                AdData adData2 = mannorContextHolder.LIZIZ;
                if (adData2 != null && (clickTrackUrlList = adData2.getClickTrackUrlList()) != null) {
                    str = clickTrackUrlList;
                }
                jSONObject = new JSONObject(str);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("url_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "jsonArray.optString(i)");
                    arrayList.add(strOptString);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.CommonComponentUtils", "senTrack", "java/lang/Exception", ProfileManager.VERSION);
        }
        AdData adData3 = mannorContextHolder.LIZIZ;
        String string2 = null;
        if (adData3 == null) {
            creativeId = null;
        } else {
            creativeId = adData3.getCreativeId();
        }
        String str2 = mannorContextHolder.LJ;
        AdData adData4 = mannorContextHolder.LIZIZ;
        if (adData4 != null && (groupId = adData4.getGroupId()) != null) {
            string = groupId.toString();
        } else {
            string = null;
        }
        AdData adData5 = mannorContextHolder.LIZIZ;
        if (adData5 != null && (adId = adData5.getAdId()) != null) {
            string2 = adId.toString();
        }
        C21502618yj.LIZJ(trackLabel, arrayList, creativeId, str2, string, string2);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C21505818zF r7, android.view.View r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, org.json.JSONObject r12) {
        /*
            java.lang.String r0 = "mannorContextHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "jsonObject"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            if (r8 != 0) goto Ld
            return
        Ld:
            if (r9 != 0) goto L10
            return
        L10:
            java.lang.String r0 = "show"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            java.lang.String r0 = "click"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            java.lang.String r4 = ", extra="
            java.lang.String r3 = ", life="
            java.lang.String r2 = ", view="
            if (r6 != 0) goto L4c
            if (r5 != 0) goto L4c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "return because of life: type="
            r1.append(r0)
            r1.append(r9)
            r1.append(r2)
            r1.append(r10)
            r1.append(r3)
            r1.append(r11)
            r1.append(r4)
            r1.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21504918z6.LJ(r0)
            return
        L4c:
            boolean r0 = r7.LJFF(r9, r10, r11)
            if (r0 != 0) goto L78
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "return because of atp: type="
            r1.append(r0)
            r1.append(r9)
            r1.append(r2)
            r1.append(r10)
            r1.append(r3)
            r1.append(r11)
            r1.append(r4)
            r1.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21504918z6.LJ(r0)
            return
        L78:
            r0 = 4
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "key_type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r9)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "key_view"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r10)
            r0 = 1
            r2[r0] = r1
            java.lang.String r0 = "key_life"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r11)
            r0 = 2
            r2[r0] = r1
            java.lang.String r0 = "key_extra"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r12)
            r0 = 3
            r2[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r2 = "Spider_Mannor_SDK_ParseConfig"
            if (r6 == 0) goto Lcd
            java.lang.String r0 = "default"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r0 == 0) goto Lee
            X.18zP r1 = r7.LIZJ(r9)
            if (r1 == 0) goto Lc8
            java.util.Map<java.lang.String, X.18z3> r0 = r7.LJIIIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r9)
            X.18z3 r0 = (X.InterfaceC21504618z3) r0
            if (r0 == 0) goto Lc8
            r0.LJIIIZ(r1, r12)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto Lcd
        Lc8:
            java.lang.String r0 = "default component binded is in show callback, but find no component!"
            X.C21504918z6.LIZIZ(r2, r0)
        Lcd:
            if (r5 == 0) goto Led
            X.18zP r1 = r7.LIZJ(r9)
            if (r1 == 0) goto Le8
            java.util.Map<java.lang.String, X.18z3> r0 = r7.LJIIIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r9)
            X.18z3 r0 = (X.InterfaceC21504618z3) r0
            if (r0 == 0) goto Le8
            r0.LIZLLL(r1, r10, r12)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto Led
        Le8:
            java.lang.String r0 = "default component binded is in click callback, but find no component!"
            X.C21504918z6.LIZIZ(r2, r0)
        Led:
            return
        Lee:
            X.C21502818yl.LJI(r7, r1)
            goto Lcd
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21503518ys.LIZJ(X.18zF, android.view.View, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject):void");
    }
}
