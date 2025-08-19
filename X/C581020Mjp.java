package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIMsgQuickAtBlockSetting;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0Mjp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581020Mjp {
    public static final /* synthetic */ C581020Mjp LIZ = new C581020Mjp();

    public static boolean LIZ(Message message) {
        if (message == null || message.isSelf() || !C1709040uSx.LJIILL(message) || CommonExtKt.LJJJLL(message) || C1731290v2q.LJIIL(message) || ArraysKt___ArraysKt.contains((int[]) IMPetAIMsgQuickAtBlockSetting.LIZIZ.getValue(), message.getMsgType()) || !C1732790v5G.LJIIIIZZ(message)) {
            return false;
        }
        return true;
    }
}
