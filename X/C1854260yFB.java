package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854260yFB implements InterfaceC530330KkG {
    public final ConcurrentHashMap<String, InterfaceC530330KkG> a = new ConcurrentHashMap<>();

    @Override // X.InterfaceC530330KkG
    public final void eH0(UserActiveFetchScene scene, Set<String> updateKeyList) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(updateKeyList, "updateKeyList");
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("数据变更，通知监听: ");
        sb.append(scene.getValue());
        sb.append(", size: ");
        sb.append(updateKeyList.size());
        sb.append(", list: ");
        sb.append(updateKeyList);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        for (Map.Entry<String, InterfaceC530330KkG> entry : this.a.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), scene.getValue())) {
                entry.getValue().eH0(scene, updateKeyList);
            }
        }
    }
}
