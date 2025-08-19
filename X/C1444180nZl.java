package X;

import com.bytedance.android.live.broadcast.api.model.ConfigItemPre;
import com.bytedance.android.live.broadcast.api.model.GroupConfigPre;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444180nZl {
    public static RoomCreateInfo.ConfigItem LIZ(ConfigItemPre configItemPre) {
        Intrinsics.checkNotNullParameter(configItemPre, "configItemPre");
        RoomCreateInfo.ConfigItem configItem = new RoomCreateInfo.ConfigItem();
        configItem.a = configItemPre.a;
        configItem.i = configItemPre.i;
        configItem.c = configItemPre.c;
        configItem.j = configItemPre.j;
        configItem.k = configItemPre.k;
        configItem.d = configItemPre.d;
        configItem.e = configItemPre.e;
        configItem.f = configItemPre.f;
        configItem.b = configItemPre.b;
        configItem.f5577m = configItemPre.f5566m;
        configItem.g = configItemPre.g;
        configItem.l = configItemPre.l;
        configItem.o = configItemPre.o;
        configItem.LIZIZ(configItemPre.LIZ());
        configItem.q = configItemPre.q;
        configItem.r = configItemPre.r;
        configItem.f5578t = configItemPre.f5567t;
        configItem.u = configItemPre.u;
        ArrayList arrayList = new ArrayList();
        List<GroupConfigPre> list = configItemPre.n;
        if (list != null) {
            for (GroupConfigPre groupConfigPre : list) {
                RoomCreateInfo.GroupConfig groupConfig = new RoomCreateInfo.GroupConfig();
                groupConfig.a = groupConfigPre.a;
                groupConfig.b = new ArrayList();
                List<ConfigItemPre> list2 = groupConfigPre.b;
                if (list2 != null) {
                    for (ConfigItemPre configItemPre2 : list2) {
                        List<RoomCreateInfo.ConfigItem> list3 = groupConfig.b;
                        if (list3 != null) {
                            list3.add(LIZ(configItemPre2));
                        }
                    }
                }
                arrayList.add(groupConfig);
            }
        }
        configItem.n = arrayList;
        return configItem;
    }
}
