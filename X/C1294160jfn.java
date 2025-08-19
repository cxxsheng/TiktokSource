package X;

import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.proto.ReferenceInfo;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294160jfn {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        ArrayList arrayList = new ArrayList();
        String name = Byte.TYPE.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        arrayList.add(name);
        String name2 = Boolean.TYPE.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        arrayList.add(name2);
        String name3 = Short.TYPE.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
        arrayList.add(name3);
        String name4 = Integer.TYPE.getName();
        Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
        arrayList.add(name4);
        String name5 = Long.TYPE.getName();
        Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
        arrayList.add(name5);
        String name6 = Float.TYPE.getName();
        Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
        arrayList.add(name6);
        String name7 = Double.TYPE.getName();
        Intrinsics.checkNotNullExpressionValue(name7, "getName(...)");
        arrayList.add(name7);
        String name8 = String.class.getName();
        Intrinsics.checkNotNullExpressionValue(name8, "getName(...)");
        arrayList.add(name8);
        LIZ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        String name9 = List.class.getName();
        Intrinsics.checkNotNullExpressionValue(name9, "getName(...)");
        arrayList2.add(name9);
        String name10 = Map.class.getName();
        Intrinsics.checkNotNullExpressionValue(name10, "getName(...)");
        arrayList2.add(name10);
        String name11 = ConcurrentHashMap.class.getName();
        Intrinsics.checkNotNullExpressionValue(name11, "getName(...)");
        arrayList2.add(name11);
        String name12 = Attachment.class.getName();
        Intrinsics.checkNotNullExpressionValue(name12, "getName(...)");
        arrayList2.add(name12);
        String name13 = ConcurrentHashMap.class.getName();
        Intrinsics.checkNotNullExpressionValue(name13, "getName(...)");
        arrayList2.add(name13);
        String name14 = ReferenceInfo.class.getName();
        Intrinsics.checkNotNullExpressionValue(name14, "getName(...)");
        arrayList2.add(name14);
        String name15 = ConversationSettingInfo.class.getName();
        Intrinsics.checkNotNullExpressionValue(name15, "getName(...)");
        arrayList2.add(name15);
        LIZIZ = arrayList2;
    }

    public static boolean LIZ(String text, Field field) {
        String name;
        Class<?> type;
        Class<?> type2;
        Intrinsics.checkNotNullParameter(text, "text");
        List<String> list = LIZ;
        String name2 = null;
        if (field != null && (type2 = field.getType()) != null) {
            name = type2.getName();
        } else {
            name = null;
        }
        if (CollectionsKt___CollectionsKt.contains(list, name)) {
            if (C1294150jfm.LIZ(text, field) != null) {
                return true;
            }
            return false;
        }
        List<String> list2 = LIZIZ;
        if (field != null && (type = field.getType()) != null) {
            name2 = type.getName();
        }
        if (CollectionsKt___CollectionsKt.contains(list2, name2) && C1294150jfm.LIZJ(text, field) != null) {
            return true;
        }
        return false;
    }
}
