package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0712, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0712 {
    /* JADX WARN: Type inference failed for: r0v7, types: [X.071h] */
    @JvmStatic
    public static C18370071h LIZ() {
        VSApplicationScope scope = VSScopeUtil.INSTANCE.getScope();
        ScopeManager.LIZ.getClass();
        InterfaceC18371071i interfaceC18371071i = (InterfaceC18371071i) ScopeManager.LJFF(scope, InterfaceC18371071i.class);
        if (interfaceC18371071i != null && interfaceC18371071i.enable()) {
            return new C071S() { // from class: X.071h
                public static final /* synthetic */ int c = 0;
                public final String a = "REPLAY";
                public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(140));

                @Override // X.C071S
                public final void MR(Episode episode) {
                    Map<String, String> mapLIZLLL;
                    Intrinsics.checkNotNullParameter(episode, "episode");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(hashCode());
                    sb.append(":vs enter");
                    ALogger.i("LiveReplayCrashObserver", StringBuilderCache.release(sb));
                    InterfaceC18371071i interfaceC18371071i2 = (InterfaceC18371071i) this.b.getValue();
                    if (interfaceC18371071i2 != null) {
                        interfaceC18371071i2.LIZ(hashCode());
                    }
                    InterfaceC18371071i interfaceC18371071i3 = (InterfaceC18371071i) this.b.getValue();
                    if (interfaceC18371071i3 != null && (mapLIZLLL = interfaceC18371071i3.LIZLLL(episode)) != null) {
                        mapLIZLLL.put("live_room_source", this.a);
                        InterfaceC18371071i interfaceC18371071i4 = (InterfaceC18371071i) this.b.getValue();
                        if (interfaceC18371071i4 != null) {
                            interfaceC18371071i4.LIZJ(mapLIZLLL);
                        }
                    }
                }

                @Override // X.C071S
                public final void tS(long j, String userId, boolean z, Episode episode, RoomError endError) {
                    Intrinsics.checkNotNullParameter(userId, "userId");
                    Intrinsics.checkNotNullParameter(endError, "endError");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(hashCode());
                    sb.append(":vs exit");
                    ALogger.i("LiveReplayCrashObserver", StringBuilderCache.release(sb));
                    InterfaceC18371071i interfaceC18371071i2 = (InterfaceC18371071i) this.b.getValue();
                    if (interfaceC18371071i2 != null) {
                        interfaceC18371071i2.LIZIZ(hashCode());
                    }
                }
            };
        }
        return null;
    }
}
