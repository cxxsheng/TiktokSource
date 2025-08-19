package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xdf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831000xdf {
    public final Context LIZ;
    public final View LIZIZ;
    public final InterfaceC1705040uMV LIZJ;
    public final String LIZLLL;
    public final List<Message> LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Map<String, String> LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1831000xdf) {
            return CheckNpe.checkEqual(((C1831000xdf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IGroupMsgPublishService$CheckAndEnterParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1831000xdf(Context context, View loadingRootView, SessionInfo sessionInfo, String conversationId, List msgList, String enterFrom, Map mobExt) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadingRootView, "loadingRootView");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        this.LIZ = context;
        this.LIZIZ = loadingRootView;
        this.LIZJ = sessionInfo;
        this.LIZLLL = conversationId;
        this.LJ = msgList;
        this.LJFF = "long_press_multi_publish";
        this.LJI = enterFrom;
        this.LJII = "long_press_multi_publish";
        this.LJIIIIZZ = "long_press_multi_publish";
        this.LJIIIZ = mobExt;
    }
}
