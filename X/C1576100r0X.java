package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.event.SendTextEvent;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r0X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576100r0X {
    public static final HashMap<String, List<String>> LIZ = (HashMap) new SSettingKey<HashMap<String, List<? extends String>>>() { // from class: X.07JI
        {
            MapsKt__MapsKt.hashMapOf(TuplesKt.to(GeckoXAdapter.DEFAULT_BUCKET_ID, CollectionsKt__CollectionsJVMKt.listOf("lottery")), TuplesKt.to("10", CollectionsKt__CollectionsJVMKt.listOf("super_lottery")));
            MapsKt__MapsKt.hashMapOf(TuplesKt.to(GeckoXAdapter.DEFAULT_BUCKET_ID, CollectionsKt__CollectionsJVMKt.listOf("lottery")), TuplesKt.to("10", CollectionsKt__CollectionsJVMKt.listOf("super_lottery")));
        }
    }.getValue();

    public static boolean LIZJ(SendTextEvent event) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.getArgs().get("is_from_comment_operate_copy");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static boolean LJFF(SendTextEvent event) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.getArgs().get("from_voice_panel");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static boolean LIZIZ(SendTextEvent event) {
        Integer num;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.getArgs().get("input_comment_type");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null && num.intValue() == 11) {
            return true;
        }
        return false;
    }

    public static int LIZ(SendTextEvent event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LIZJ(event)) {
            return 8;
        }
        if (LJFF(event)) {
            return 4;
        }
        if (LIZLLL(event)) {
            return 9;
        }
        if (LJ(event)) {
            return 10;
        }
        if (LIZIZ(event)) {
            return 11;
        }
        Object obj = event.getArgs().get("request_source");
        if ((obj instanceof String) && (str = (String) obj) != null && str.equals("comment_topic")) {
            return 13;
        }
        return 0;
    }

    public static boolean LIZLLL(SendTextEvent event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.getArgs().get("request_source");
        if (!(obj instanceof String)) {
            obj = null;
        }
        if (obj == null) {
            return false;
        }
        HashMap<String, List<String>> CommentTypeMap = LIZ;
        Intrinsics.checkNotNullExpressionValue(CommentTypeMap, "CommentTypeMap");
        for (Map.Entry<String, List<String>> entry : CommentTypeMap.entrySet()) {
            if (Intrinsics.areEqual(GeckoXAdapter.DEFAULT_BUCKET_ID, entry.getKey()) && entry.getValue().contains(obj)) {
                return true;
            }
        }
        Object obj2 = event.getArgs().get("request_source");
        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
            return false;
        }
        return str.equals("lottery");
    }

    public static boolean LJ(SendTextEvent event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.getArgs().get("request_source");
        if (!(obj instanceof String)) {
            obj = null;
        }
        if (obj == null) {
            return false;
        }
        HashMap<String, List<String>> CommentTypeMap = LIZ;
        Intrinsics.checkNotNullExpressionValue(CommentTypeMap, "CommentTypeMap");
        for (Map.Entry<String, List<String>> entry : CommentTypeMap.entrySet()) {
            if (Intrinsics.areEqual("10", entry.getKey()) && entry.getValue().contains(obj)) {
                return true;
            }
        }
        Object obj2 = event.getArgs().get("request_source");
        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
            return false;
        }
        return str.equals("super_lottery");
    }
}
