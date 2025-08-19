package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481960oYh {
    public static String LIZ(String str, String str2, Map extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        if (str != null && Intrinsics.areEqual(Boolean.TRUE, extraInfo.get("open_schema_with_replace"))) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNull(uri);
            String cdn = ExtKt.getCDN(uri, "default_bid");
            if (cdn == null) {
                cdn = str;
            }
            boolean z = false;
            if (Intrinsics.areEqual(str2, "webcast")) {
                ArrayList arrayList = new ArrayList();
                List<? extends String> value = C458501jg.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                arrayList.addAll(value);
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) cdn, (CharSequence) it.next(), false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                    }
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(IConditionCallKt.annieLiteWhiteList());
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) cdn, (CharSequence) it2.next(), false, 2, (Object) null)) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            if (uri.isHierarchical()) {
                if (Intrinsics.areEqual(uri.getQueryParameter("page_type_opt"), "lite_page") || z) {
                    return uri.buildUpon().appendQueryParameter("open_schema_with_replace", ProfileManager.VERSION).build().toString();
                }
                return str;
            }
            return str;
        }
        return str;
    }
}
