package X;

import com.bytedance.contactsKit.service.param.ContactsInitParams;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;

/* renamed from: X.10h4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19354710h4 {
    public static final void LIZ(String str, String str2) {
        Function2<String, Map<String, String>, Unit> function2;
        ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
        if (contactsInitParamsLIZ != null && (function2 = contactsInitParamsLIZ.LJII) != null) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("channel", str);
            if (str2 == null) {
                str2 = "";
            }
            pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
            function2.invoke("auto_granted_uid_permission", MapsKt__MapsKt.mapOf(pairArr));
        }
    }
}
