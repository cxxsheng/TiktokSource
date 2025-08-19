package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.rxbus.RxBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS0S1310200_32;
import kotlin.jvm.internal.ALambdaS0S3110100_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576990r1y extends C1577000r1z {
    public static final C1576990r1y LIZ = new C1576990r1y();

    public static Pair LIZJ(String str) {
        List<String> list;
        Intrinsics.checkNotNullParameter(str, "str");
        List listLIZ = GsonHelper.LIZ(FusionEmoji.class, str);
        Intrinsics.checkNotNullExpressionValue(listLIZ, "fromJsonArray(...)");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) listLIZ).iterator();
        while (it.hasNext()) {
            String str2 = ((FusionEmoji) it.next()).d;
            if (str2 == null) {
                str2 = "";
            }
            arrayList.add(str2);
        }
        FusionEmoji fusionEmoji = (FusionEmoji) CollectionsKt___CollectionsKt.firstOrNull(listLIZ);
        if (fusionEmoji != null && (list = fusionEmoji.h) != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next());
            }
        }
        return new Pair(CollectionsKt___CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, null, 62, null), CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "|", null, null, 0, null, null, 62, null));
    }

    @JvmStatic
    public static final void LIZLLL(C1581080r8Z item, String entranceType, boolean z, String content, long j, String str) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(content, "content");
        C1576990r1y c1576990r1y = LIZ;
        ALambdaS0S3110100_32 aLambdaS0S3110100_32 = new ALambdaS0S3110100_32(item, entranceType, z, str, j, content, 0);
        c1576990r1y.getClass();
        C1577000r1z.LIZ("livesdk_comment_association_entrance_click", aLambdaS0S3110100_32);
    }

    public static void LJI(String entranceType, boolean z, String content, long j, String str, FusionEmoji fusionEmoji) {
        Intrinsics.checkNotNullParameter(fusionEmoji, "fusionEmoji");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(content, "content");
        C1577000r1z.LIZ("livesdk_comment_association_entrance_click", new ALambdaS0S3110100_32(entranceType, z, str, j, content, fusionEmoji, 1));
    }

    @JvmStatic
    public static final void LJ(List associationResultList, List entranceTypes, boolean z, String str, long j, List contents, long j2) {
        Intrinsics.checkNotNullParameter(associationResultList, "associationResultList");
        Intrinsics.checkNotNullParameter(entranceTypes, "entranceTypes");
        Intrinsics.checkNotNullParameter(contents, "contents");
        C1576990r1y c1576990r1y = LIZ;
        ALambdaS0S1310200_32 aLambdaS0S1310200_32 = new ALambdaS0S1310200_32(entranceTypes, (List<String>) z, (boolean) str, (String) j, (long) contents, (List<String>) j2, (long) associationResultList, (List<? extends C1581080r8Z>) 0);
        c1576990r1y.getClass();
        C1577000r1z.LIZ("livesdk_comment_association_entrance_hide", aLambdaS0S1310200_32);
    }

    @JvmStatic
    public static final void LJFF(List associationResultList, List entranceTypes, boolean z, String str, long j, List contents, long j2) {
        Intrinsics.checkNotNullParameter(associationResultList, "associationResultList");
        Intrinsics.checkNotNullParameter(entranceTypes, "entranceTypes");
        Intrinsics.checkNotNullParameter(contents, "contents");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        if (rxBusLIZJ != null) {
            rxBusLIZJ.LIZ(new C314120CCx(entranceTypes, false));
        }
        C1576990r1y c1576990r1y = LIZ;
        ALambdaS0S1310200_32 aLambdaS0S1310200_32 = new ALambdaS0S1310200_32(associationResultList, (List<? extends C1581080r8Z>) entranceTypes, (List<String>) z, (boolean) str, (String) j2, (long) contents, (List<String>) j, 1L);
        c1576990r1y.getClass();
        C1577000r1z.LIZ("livesdk_comment_association_entrance_show", aLambdaS0S1310200_32);
    }
}
