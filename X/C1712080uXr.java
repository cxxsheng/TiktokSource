package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712080uXr implements InterfaceC1727300uwP {
    public final Message LIZ;

    @Override // X.InterfaceC1727300uwP
    public final List<InterfaceC1727360uwV> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1727340uwT() { // from class: X.0uXq
            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                String str;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("message_id", String.valueOf(this.LIZ.LIZ.getMsgId()));
                linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, C1736770vBg.LJFF(this.LIZ.LIZ.getMsgType(), C576640Mcl.LIZ(this.LIZ.LIZ), this.LIZ.LIZ.getExt(), this.LIZ.LIZ.getLocalExt()));
                if (this.LIZ.LIZ.isSelf()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_self", str);
                return linkedHashMap;
            }
        });
    }

    @Override // X.InterfaceC1727300uwP
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PushMessageHelper.MESSAGE_TYPE);
        arrayList.add("is_self");
        return arrayList;
    }

    public C1712080uXr(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
    }
}
