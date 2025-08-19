package X;

import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1835370xki extends IMMobEvent {
    public List<String> LJI() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(LJI());
        arrayList.add("enter_method");
        arrayList.add("enter_from");
        arrayList.add("group_owner_user_id");
        arrayList.add("group_category");
        arrayList.add("group_create_type_new");
        arrayList.add("conversation_id");
        arrayList.add("group_user_cnt");
        arrayList.add("group_threshold");
        arrayList.add("group_name");
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1835370xki(String eventName, String enterFrom, String enterMethod) {
        super(eventName, enterFrom, enterMethod);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }
}
