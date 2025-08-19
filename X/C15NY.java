package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakSceneRefreshEveryMoment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NY {
    public final View LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final StreakUIConfigParams LJ;
    public final WeakReference<InterfaceC1082350eAA> LJFF;
    public final boolean LJI;
    public final WeakReference<Context> LJII;
    public final WeakReference<View> LJIIIIZZ;
    public final boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15NY)) {
            return false;
        }
        C15NY c15ny = (C15NY) obj;
        return Intrinsics.areEqual(this.LIZ, c15ny.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15ny.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15ny.LIZJ) && this.LIZLLL == c15ny.LIZLLL && Intrinsics.areEqual(this.LJ, c15ny.LJ) && Intrinsics.areEqual(this.LJFF, c15ny.LJFF);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (((((((((view == null ? 0 : view.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31;
        WeakReference<InterfaceC1082350eAA> weakReference = this.LJFF;
        return iHashCode + (weakReference != null ? weakReference.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SContext(parentView=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", shouldShowAnimation=");
        sb.append(this.LIZLLL);
        sb.append(", streakUIConfig=");
        sb.append(this.LJ);
        sb.append(", callback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Context LIZ() {
        WeakReference<Context> weakReference = this.LJII;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C15NY(View view, String str, String str2, boolean z, StreakUIConfigParams streakUIConfigParams, int i) {
        if ((i & 16) != 0) {
            StreakUIConfigParams.Companion.getClass();
            streakUIConfigParams = StreakUIConfigParams.DEFAULT_PARAMS;
        }
        this(view, str, str2, z, streakUIConfigParams, (WeakReference<InterfaceC1082350eAA>) null);
    }

    public C15NY(View view, String conversationId, String enterFrom, boolean z, StreakUIConfigParams streakUIConfig, WeakReference<InterfaceC1082350eAA> weakReference) {
        Context context;
        boolean zIsGroupChat;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(streakUIConfig, "streakUIConfig");
        this.LIZ = view;
        this.LIZIZ = conversationId;
        this.LIZJ = enterFrom;
        this.LIZLLL = z;
        this.LJ = streakUIConfig;
        this.LJFF = weakReference;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        this.LJII = new WeakReference<>(context);
        this.LJIIIZ = IMStreakSceneRefreshEveryMoment.LIZ(enterFrom);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null) {
            zIsGroupChat = conversationLJII.isGroupChat();
        } else {
            zIsGroupChat = false;
        }
        this.LJI = zIsGroupChat;
        this.LJIIIIZZ = new WeakReference<>(this.LIZ);
        this.LIZ = null;
    }
}
