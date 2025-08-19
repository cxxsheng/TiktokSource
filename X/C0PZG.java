package X;

import com.bytedance.android.live.broadcast.live.newstream.LiveStream4Holder;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PZG, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PZG {
    public final C0PZK LIZ;
    public final PropertyOwner<AbstractC656170Phk> LIZIZ;
    public final PropertyOwner LIZJ;
    public final PropertyOwner<Boolean> LIZLLL;
    public final PropertyOwner LJ;
    public final StateMachine<AbstractC656170Phk, AbstractC638890Ouy, C0PZL> LJFF;

    public C0PZG(LiveStream4Holder liveStream4Holder) {
        Intrinsics.checkNotNullParameter(liveStream4Holder, "liveStream4Holder");
        this.LIZ = liveStream4Holder;
        PropertyOwner<AbstractC656170Phk> propertyOwner = new PropertyOwner<>(C656150Phi.c);
        this.LIZIZ = propertyOwner;
        this.LIZJ = propertyOwner;
        PropertyOwner<Boolean> propertyOwner2 = new PropertyOwner<>(Boolean.FALSE);
        this.LIZLLL = propertyOwner2;
        this.LJ = propertyOwner2;
        this.LJFF = C909600ZfX.LIZ(new ALambdaS899S0100000_15(this, 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(AbstractC638890Ouy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start transition: event ");
        sb.append(event.LIZ);
        sb.append(": from ");
        sb.append(this.LJFF.LIZIZ().a);
        ALogger.i("NewLiveStreamStateMachine", StringBuilderCache.release(sb));
        String str = null;
        AbstractC909630Zfa<AbstractC656170Phk, AbstractC638890Ouy, C0PZL> abstractC909630ZfaTransition = this.LJFF.transition(event, null);
        if (abstractC909630ZfaTransition instanceof C909610ZfY) {
            C909610ZfY c909610ZfY = (C909610ZfY) abstractC909630ZfaTransition;
            if (!(c909610ZfY.LIZLLL instanceof C0PZR)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("transition: event ");
                sb2.append(event.LIZ);
                sb2.append(": from ");
                sb2.append(((AbstractC656170Phk) c909610ZfY.LIZ).a);
                sb2.append(" to ");
                sb2.append(((AbstractC656170Phk) c909610ZfY.LIZJ).a);
                sb2.append(" by ");
                C0PZL c0pzl = (C0PZL) c909610ZfY.LIZLLL;
                if (c0pzl != null) {
                    str = c0pzl.LIZ;
                }
                sb2.append(str);
                ALogger.i("NewLiveStreamStateMachine", StringBuilderCache.release(sb2));
                return true;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("transition Error: event ");
        sb3.append(event.LIZ);
        sb3.append(": from ");
        sb3.append(abstractC909630ZfaTransition.LIZIZ().a);
        ALogger.e("NewLiveStreamStateMachine", StringBuilderCache.release(sb3));
        return false;
    }
}
