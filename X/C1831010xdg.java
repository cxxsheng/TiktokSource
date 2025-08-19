package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831010xdg {
    public final Context LIZ;
    public final View LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1831010xdg) {
            return CheckNpe.checkEqual(((C1831010xdg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IGroupMsgPublishService$CheckEnterPublishParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1831010xdg(Context context, View loadingRootView, String conversationId, String enterFrom, String enterMethod, Map<String, String> mobExt) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadingRootView, "loadingRootView");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        this.LIZ = context;
        this.LIZIZ = loadingRootView;
        this.LIZJ = conversationId;
        this.LIZLLL = enterFrom;
        this.LJ = enterMethod;
        this.LJFF = mobExt;
    }
}
