package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.Message;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0uc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1714740uc9 {
    public static final /* synthetic */ int LIZ = 0;

    public abstract String LIZIZ();

    public abstract List<Message> LIZJ();

    public abstract List<Message> LIZLLL();

    public abstract void LJ(Message message, boolean z, C1711000uW7 c1711000uW7);

    public abstract int LJFF();

    public abstract void LJII(int i, String str, boolean z);

    public abstract void LJIIIIZZ(String str, boolean z, IRequestListener iRequestListener, int i);

    public abstract void LJIIIZ(long j);

    public abstract void LJIIJ(long j, IRequestListener iRequestListener, String str);

    public abstract boolean LJIIJJI();

    public abstract boolean LJIIL();

    public abstract boolean LJIILIIL();

    public abstract void LJIILJJIL();

    public abstract void LJIILL();

    public abstract void LJIILLIIL(String str, String str2, C1715260ucz c1715260ucz);

    public abstract void LJIIZILJ(String str, String str2, Map map, C1715260ucz c1715260ucz);

    public abstract void LJIJ();

    public abstract void LJIJI(InterfaceC534120KqN interfaceC534120KqN);

    public abstract void LJIJJ();

    public abstract void LJIJJLI(IP2PMessageObserver iP2PMessageObserver);

    public abstract void LJIL(C1710980uW5 c1710980uW5);

    public abstract void LJJ();

    public abstract void LJJI(boolean z);

    public abstract void LJJIFFI();

    public abstract void LJJII(int i);

    public abstract void LJJIII(int i, long j);

    public abstract void LJJIIJ();

    public abstract void LJJIIJZLJL();

    public abstract void LJJIIZ(Message message);

    @JvmStatic
    public static final long LJI(Message message) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(message, "message");
        C1730040v0p.LIZ.getClass();
        String conversationId = message.getConversationId();
        if (conversationId != null && conversationId.length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) conversationId, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 4 && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(2))) != null) {
                long jLongValue = longOrNull.longValue();
                Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(3));
                if (longOrNull2 != null) {
                    long jLongValue2 = longOrNull2.longValue();
                    long sender = message.getSender();
                    if (sender == jLongValue) {
                        return jLongValue2;
                    }
                    if (sender == jLongValue2) {
                        return jLongValue;
                    }
                    return -1L;
                }
                return -1L;
            }
            return -1L;
        }
        return -1L;
    }
}
