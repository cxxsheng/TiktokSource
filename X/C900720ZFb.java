package X;

import com.alibaba.android.vlayout.layout.LinearLayoutHelper;
import com.ss.ugc.android.cachalot.core.ab.LayoutInfoUpgradeOptimize;
import java.util.Map;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ZFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900720ZFb extends LinearLayoutHelper implements InterfaceC898430Z6g {
    @Override // X.InterfaceC898430Z6g
    public final void LIZ(Map<String, String> map) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        if (map != null) {
            String str = map.get("item_gap");
            if (str != null && (intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                setDividerHeight((int) C886800Yjr.LIZ(intOrNull5.intValue()));
            }
            if (((Boolean) LayoutInfoUpgradeOptimize.LIZ.getValue()).booleanValue()) {
                String str2 = map.get("padding_start");
                if (str2 != null && (intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                    setPaddingLeft((int) C886800Yjr.LIZ(intOrNull4.intValue()));
                }
                String str3 = map.get("padding_end");
                if (str3 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                    setPaddingRight((int) C886800Yjr.LIZ(intOrNull3.intValue()));
                }
                String str4 = map.get("padding_top");
                if (str4 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
                    setPaddingTop((int) C886800Yjr.LIZ(intOrNull2.intValue()));
                }
                String str5 = map.get("padding_bottom");
                if (str5 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str5)) != null) {
                    setPaddingBottom((int) C886800Yjr.LIZ(intOrNull.intValue()));
                }
            }
        }
    }
}
