package X;

import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import kotlin.jvm.JvmStatic;

/* renamed from: X.061t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15834061t {
    @JvmStatic
    public static final boolean LIZ() {
        InterfaceC1162704Zy<ITemplateContext> interfaceC1162704ZyXm1;
        ITemplateContext value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyXm1 = roomContextLIZLLL.Xm1()) != null && (value = interfaceC1162704ZyXm1.getValue()) != null) {
            return value.canUseTemplate();
        }
        return false;
    }
}
