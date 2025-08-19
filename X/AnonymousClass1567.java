package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1567, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1567 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, List multiNoticeResultList) {
        Intrinsics.checkNotNullParameter(multiNoticeResultList, "multiNoticeResultList");
        Iterator it = multiNoticeResultList.iterator();
        while (it.hasNext()) {
            AnonymousClass1561 anonymousClass1561 = (AnonymousClass1561) it.next();
            IMLog2.LJIIJ(IMModuleTag.NOTICE_LIST, "NoticeDataProcessor_transformMultiNoticeToSession", MapsKt__MapsKt.mapOf(TuplesKt.to("group", Integer.valueOf(anonymousClass1561.LJ())), TuplesKt.to("groupKind", Integer.valueOf(anonymousClass1561.LJFF())), TuplesKt.to(Scene.SCENE_SERVICE, str)));
            boolean z = false;
            for (Map.Entry entry : C205078156j.LIZ().entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "general") && ((InterfaceC205077156i) entry.getValue()).LLLI(anonymousClass1561.LJ(), anonymousClass1561)) {
                    IMLog2.LJIIJ(IMModuleTag.NOTICE_LIST, "NoticeHandlerManager_handleMultiNotice", MapsKt__MapsKt.mapOf(TuplesKt.to("group", Integer.valueOf(anonymousClass1561.LJ())), TuplesKt.to("bizType", entry.getKey()), TuplesKt.to(Scene.SCENE_SERVICE, str)));
                    ((InterfaceC205077156i) entry.getValue()).LLL(anonymousClass1561, str);
                    z = true;
                }
            }
            if (!z) {
                IMLog2.LJIIJ(IMModuleTag.NOTICE_LIST, "NoticeHandlerManager_handleMultiNotice", MapsKt__MapsKt.mapOf(TuplesKt.to("group", Integer.valueOf(anonymousClass1561.LJ())), TuplesKt.to(Scene.SCENE_SERVICE, str)));
                InterfaceC205077156i interfaceC205077156i = (InterfaceC205077156i) C205078156j.LIZ().get("general");
                if (interfaceC205077156i != null) {
                    interfaceC205077156i.LLL(anonymousClass1561, str);
                }
            }
        }
    }
}
