package X;

import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0xqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838960xqV {
    public static /* synthetic */ EnterRelationEntrance LIZIZ(InterfaceC1838950xqU interfaceC1838950xqU, CreateGroupParams createGroupParams, Function2 function2, ChatEnterParams chatEnterParams, boolean z, Map map, int i) {
        if ((i & 1) != 0) {
            createGroupParams = null;
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        if ((i & 4) != 0) {
            chatEnterParams = null;
        }
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            map = null;
        }
        return interfaceC1838950xqU.LJIIL(createGroupParams, function2, chatEnterParams, z, map);
    }
}
