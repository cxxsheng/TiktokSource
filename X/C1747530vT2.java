package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.proto.InsertNoticeContent;
import com.ss.android.ugc.aweme.im.proto.TipsExtra;
import com.ss.android.ugc.aweme.im.proto.TipsTemplate;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vT2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747530vT2 {
    public static C1723280upv LIZ(InsertNoticeContent content) {
        boolean z;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(content, "content");
        String str = content.tips;
        int iIntValue4 = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        List mutableList = null;
        if (z) {
            return null;
        }
        Integer num = content.aweType;
        String str2 = content.tips;
        List<TipsTemplate> list = content.template;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (TipsTemplate tipsTemplate : list) {
                SystemContent.Key key = new SystemContent.Key();
                key.setKey(tipsTemplate.key);
                key.setName(tipsTemplate.name);
                key.setLink(tipsTemplate.link);
                Integer num2 = tipsTemplate.action;
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                } else {
                    iIntValue3 = 0;
                }
                key.setAction(iIntValue3);
                TipsExtra tipsExtra = tipsTemplate.extra;
                if (tipsExtra == null) {
                    linkedHashMap = null;
                } else {
                    linkedHashMap = new LinkedHashMap();
                    String str3 = tipsExtra.link_type;
                    if (str3 != null) {
                        linkedHashMap.put("link_type", str3);
                    }
                    String str4 = tipsExtra.scene;
                    if (str4 != null) {
                        linkedHashMap.put(Scene.SCENE_SERVICE, str4);
                    }
                }
                key.setExtra(linkedHashMap);
                arrayList.add(key);
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        Integer num3 = content.show_position;
        if (num3 != null) {
            iIntValue = num3.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer num4 = content.exit_strategy;
        if (num4 != null) {
            iIntValue2 = num4.intValue();
        } else {
            iIntValue2 = 0;
        }
        Integer numValueOf2 = Integer.valueOf(iIntValue2);
        Integer num5 = content.pre_check_msg_count;
        if (num5 != null) {
            iIntValue4 = num5.intValue();
        }
        return new C1723280upv(num, str2, mutableList, false, false, numValueOf, numValueOf2, null, Integer.valueOf(iIntValue4), content.ext);
    }
}
