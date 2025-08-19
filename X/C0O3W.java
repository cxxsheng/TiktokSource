package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.comment.experiment.CommentBtmPageMapSettings;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0O3W, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O3W {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(View view) {
        if (view == null) {
            return null;
        }
        return BtmSDK.INSTANCE.getPageId(PageFinder.via(view));
    }

    public static String LIZIZ(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        return BtmSDK.INSTANCE.getPageId(PageFinder.via(fragment));
    }

    public static String LIZLLL(String str) {
        String strSubstring;
        if (str == null) {
            return null;
        }
        Map map = (Map) CommentBtmPageMapSettings.LIZIZ.getValue();
        if (StringsKt__StringsKt.indexOf$default((CharSequence) str, 'c', 0, false, 6, (Object) null) >= 1) {
            strSubstring = str.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) str, 'c', 0, false, 6, (Object) null) - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = str;
        }
        String str2 = (String) map.get(strSubstring);
        if (str2 == null) {
            return str;
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZJ(java.lang.String r7) {
        /*
            java.lang.String r0 = "btmPageId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r7)
            java.lang.String r0 = "via(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "c0.d0"
            java.util.Map r0 = r2.createReportParams(r0, r1)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r7 = r0.iterator()
        L23:
            boolean r0 = r7.hasNext()
            java.lang.String r6 = "enter_from_cmt"
            java.lang.String r4 = "previous_page_cmt"
            if (r0 == 0) goto L6e
            java.lang.Object r5 = r7.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r1 = r5.getKey()
            java.lang.String r0 = "btm_pre"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 0
            if (r0 == 0) goto L53
            java.lang.Object r1 = r5.getValue()
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L4b
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2
        L4b:
            java.lang.String r0 = LIZLLL(r2)
            r3.put(r6, r0)
            goto L23
        L53:
            java.lang.String r0 = "btm_ppre"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L23
            java.lang.Object r1 = r5.getValue()
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L66
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2
        L66:
            java.lang.String r0 = LIZLLL(r2)
            r3.put(r4, r0)
            goto L23
        L6e:
            boolean r0 = r3.containsKey(r4)
            if (r0 == 0) goto L8c
            java.lang.Object r2 = r3.get(r6)
            java.lang.Object r1 = r3.get(r4)
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L91
            java.lang.String r0 = "others_homepage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L91
        L8c:
            java.lang.String r0 = ""
            r3.put(r4, r0)
        L91:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0O3W.LIZJ(java.lang.String):java.util.HashMap");
    }
}
