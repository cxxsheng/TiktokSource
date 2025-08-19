package X;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848490y5s implements InterfaceC1727300uwP {
    public final SharePackage LIZ;
    public final Map<String, String> LIZIZ;

    @Override // X.InterfaceC1727300uwP
    public final List<InterfaceC1727360uwV> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1727340uwT() { // from class: X.0y5r
            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1848490y5s c1848490y5s = this.LIZ;
                String str = c1848490y5s.LIZIZ.get(c1848490y5s.LIZ.getItemType());
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, str);
                HashMap<String, String> mobMap = this.LIZ.LIZ.getMobMap();
                if (mobMap != null) {
                    linkedHashMap.putAll(mobMap);
                }
                linkedHashMap.putAll(C1837340xnt.LIZIZ(this.LIZ.LIZ.getExtras(), "share_icon_flip_params"));
                return linkedHashMap;
            }
        });
    }

    @Override // X.InterfaceC1727300uwP
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PushMessageHelper.MESSAGE_TYPE);
        return arrayList;
    }

    public C1848490y5s(SharePackage sharePackage) {
        Pair pair;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.LIZ = sharePackage;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("aweme", "share_video");
        pairArr[1] = TuplesKt.to("long_video", "share_video");
        pairArr[2] = TuplesKt.to("user", "share_person");
        pairArr[3] = TuplesKt.to("group", "group_card");
        pairArr[4] = TuplesKt.to("game", "share_mp");
        if (Intrinsics.areEqual(sharePackage.getDescription(), "hamlet_world")) {
            pair = TuplesKt.to("pic", "pic");
        } else {
            pair = TuplesKt.to("pic", "qr_code_pic");
        }
        pairArr[5] = pair;
        this.LIZIZ = MapsKt__MapsKt.mutableMapOf(pairArr);
    }
}
