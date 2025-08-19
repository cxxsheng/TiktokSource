package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U7M, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U7M {
    public static final Map<String, C0U7U> LIZ = new LinkedHashMap();

    public static void LIZ() {
        Iterator it = ((LinkedHashMap) LIZ).values().iterator();
        while (it.hasNext()) {
            ((C0U7U) it.next()).cancel();
        }
        ((LinkedHashMap) LIZ).clear();
    }

    public static C0U7U LIZIZ(LifecycleOwner lifecycleOwner, InterfaceC741680SwN pack, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Map<String, C0U7U> map = LIZ;
        if (!map.containsKey(pack.getData().getUuid())) {
            map.put(pack.getData().getUuid(), new PixelTemplateApplyTaskV2(lifecycleOwner, pack, diContainer));
        }
        Object obj = ((LinkedHashMap) map).get(pack.getData().getUuid());
        Intrinsics.checkNotNull(obj);
        return (C0U7U) obj;
    }
}
