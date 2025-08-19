package X;

import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06TI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06TI {
    public static final PluginProperty<String> LIZ = new PluginProperty<>("key_room_enter_clear_screen_guide_show_counts", "");

    public static List LIZIZ() {
        String strLIZ = LIZ.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getValue(...)");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(Long.parseLong((String) it.next())));
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if ((!r6.isEmpty()) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        r1 = r6.size();
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            X.06TJ r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJIIJJI()
            boolean r0 = r0.LIZJ()
            r7 = 1
            if (r0 == 0) goto Lc
            return r7
        Lc:
            java.util.List r6 = LIZIZ()
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            int r1 = r6.size()
            X.06T7 r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJIIJ()
            int r0 = r0.LJIILIIL()
            if (r1 >= r0) goto L84
            r3 = 1
        L21:
            java.util.Iterator r5 = r6.iterator()
            r4 = 0
        L26:
            boolean r0 = r5.hasNext()
            r2 = -1
            if (r0 == 0) goto L82
            java.lang.Object r0 = r5.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            boolean r0 = X.C1911507Ty.LIZ(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L7f
            if (r4 != r2) goto L7c
        L41:
            boolean r0 = r6.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L7c
            int r1 = r6.size()
        L4d:
            X.06T7 r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJIIJ()
            int r0 = r0.LJIIL()
            if (r1 >= r0) goto L7a
            r2 = 1
        L58:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isLessMaxShowCount="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", todayCanShow="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "EnterRoomClickClearGuideInterval"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            if (r3 == 0) goto L86
            if (r2 == 0) goto L86
            return r7
        L7a:
            r2 = 0
            goto L58
        L7c:
            int r1 = r4 + 1
            goto L4d
        L7f:
            int r4 = r4 + 1
            goto L26
        L82:
            r4 = -1
            goto L41
        L84:
            r3 = 0
            goto L21
        L86:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06TI.LIZ():boolean");
    }
}
