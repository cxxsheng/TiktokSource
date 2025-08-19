package X;

import com.alibaba.android.vlayout.CachalotLayoutHelperCodeAB;
import com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper;
import java.util.Map;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ZFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C900730ZFc extends StaggeredGridLayoutHelper implements InterfaceC898430Z6g {
    public Map<String, String> LIZ;

    public C900730ZFc() {
        super(2);
        this.fixSpanEndCalculate = true;
        this.runNewCode = CachalotLayoutHelperCodeAB.runNewCode;
        this.fixEndLinePadding = true;
    }

    public void LIZ(Map<String, String> map) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        this.LIZ = map;
        if (map != null) {
            String str = map.get("padding_start");
            if (str != null && (intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                setPaddingLeft((int) C886800Yjr.LIZ(intOrNull5.intValue()));
            }
            String str2 = map.get("padding_end");
            if (str2 != null && (intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                setPaddingRight((int) C886800Yjr.LIZ(intOrNull4.intValue()));
            }
            String str3 = map.get("padding_top");
            if (str3 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                setPaddingTop((int) C886800Yjr.LIZ(intOrNull3.intValue()));
            }
            String str4 = map.get("padding_bottom");
            if (str4 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
                setPaddingBottom((int) C886800Yjr.LIZ(intOrNull2.intValue()));
            }
            String str5 = map.get("item_gap");
            if (str5 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str5)) != null) {
                setGap((int) C886800Yjr.LIZ(intOrNull.intValue()));
            }
        }
    }
}
