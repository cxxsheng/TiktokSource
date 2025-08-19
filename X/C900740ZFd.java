package X;

import com.alibaba.android.vlayout.layout.StickyLayoutHelper;
import java.util.Map;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ZFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900740ZFd extends StickyLayoutHelper implements InterfaceC898430Z6g {
    @Override // X.InterfaceC898430Z6g
    public final void LIZ(Map<String, String> map) {
        String str;
        Integer intOrNull;
        if (map != null && (str = map.get("item_gap")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            setDividerHeight((int) C886800Yjr.LIZ(intOrNull.intValue()));
        }
    }
}
