package X;

import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.scoreboard.EventName;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0oN8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474790oN8 implements InterfaceC1474810oNA {
    public final /* synthetic */ C1474780oN7 LIZ;

    public C1474790oN8(C1474780oN7 c1474780oN7) {
        this.LIZ = c1474780oN7;
    }

    public final void LIZ(CompositeDisposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        RxUtilKt.LIZIZ(d, this.LIZ.LIZJ);
    }

    @Override // X.InterfaceC1474810oNA
    public void onEvent(EventName name, C1474770oN6 message) throws JSONException {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on score counting event message = ");
        sb.append(message);
        C1465310o7q.LJFF("OpenAPI", StringBuilderCache.release(sb));
        int i = C0UNN.LIZ[name.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    System.out.println();
                    return;
                } else {
                    this.LIZ.LIZ(3, message);
                    return;
                }
            }
            if (message.LIZIZ() == -1) {
                return;
            }
            if (this.LIZ.LIZ.isAnchor() && (!message.LIZLLL().isEmpty())) {
                Iterator<C944240aZP> it = message.LIZLLL().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C944240aZP next = it.next();
                    if (!next.LIZ() && Long.parseLong(next.LIZJ()) == this.LIZ.LIZ.getRoomId()) {
                        MainThreadPostUtils.LIZJ(this.LIZ.LIZLLL, message.LIZIZ() * 1000);
                        break;
                    }
                }
            }
            this.LIZ.LIZ(2, message);
            return;
        }
        MainThreadPostUtils.LIZLLL(this.LIZ.LIZLLL);
        this.LIZ.LIZ(1, message);
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
        if (c1929207aJLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1929207aJLIZ.v.LIZ(c1929207aJLIZ, C1929207aJ.x[5])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            C1465310o7q.LJFF("OpenAPI", "ON_ROUND_MESSAGE_START abort by EnterRoomMessageReceiver.disableEntrance");
        } else {
            ((InterfaceC1474600oMp) C1486650ogG.LIZJ(InterfaceC1474600oMp.class)).H(this.LIZ.LIZ.getPluginInfo().LIZIZ);
        }
    }
}
