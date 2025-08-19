package X;

import Y.AObjectS12S0000000_2;
import Y.ARunnableS75S0300000_2;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_DISPOSE_ROOM_CONTEXT_ON_END_ROOM_SCENES;
import com.bytedance.kmp.live.base.RoomBaseContextKmpExt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.04IE, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04IE implements InterfaceC1119404Jh {
    public Pair<RoomContext, Disposable> a;
    public Pair<Object, Disposable> b;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1119404Jh
    public final boolean q01() {
        if (this.a == null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1119404Jh
    public final Boolean b90() {
        RoomContext first;
        boolean z;
        Pair<RoomContext, Disposable> pair = this.a;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (this.a != null && !first.isCleared()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final void LIZ() {
        if (this.a != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DisposeRoomContext this=");
            sb.append(hashCode());
            sb.append(" context=");
            sb.append(this.a.getFirst().hashCode());
            ALogger.i("RoomContextService", StringBuilderCache.release(sb));
            this.a.getSecond().dispose();
            this.a = null;
        }
        Pair<Object, Disposable> pair = this.b;
        if (pair != null) {
            pair.getSecond().dispose();
            this.b = null;
        }
    }

    @Override // X.InterfaceC1119404Jh
    public final RoomContext Rz() {
        if (this.a == null) {
            if (C04OL.LIZ && C04OL.LIZJ) {
                this.a = (Pair) C2273021DrF.b.lookup(C04OL.LJI, Pair.class, new AObjectS12S0000000_2(11));
            } else {
                this.a = C183P.LIZ(new AObjectS12S0000000_2(12));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CreateRoomContext this=");
            sb.append(hashCode());
            sb.append(" context=");
            sb.append(this.a.getFirst().hashCode());
            ALogger.i("RoomContextService", StringBuilderCache.release(sb));
        }
        return this.a.getFirst();
    }

    @Override // X.InterfaceC1119404Jh
    public final Object tm0() {
        if (!C1130304Nm.LIZ.getValue().booleanValue()) {
            return null;
        }
        if (this.b == null) {
            this.b = RoomBaseContextKmpExt.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CreateRoomContext this=");
            sb.append(hashCode());
            sb.append(" context=");
            sb.append(this.a.getFirst().hashCode());
            ALogger.i("RoomContextService", StringBuilderCache.release(sb));
        }
        Pair<Object, Disposable> pair = this.b;
        if (pair == null) {
            return null;
        }
        return pair.getFirst();
    }

    @Override // X.InterfaceC1119404Jh
    public final void xt0(C1116204Ib c1116204Ib, C04JE c04je) {
        Bundle bundle;
        Bundle enterLiveExtra;
        if (c1116204Ib == null || (bundle = c1116204Ib.LIZLLL) == null || (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) == null) {
            return;
        }
        String string = enterLiveExtra.getString("enter_from_merge", "");
        List<? extends String> value = LIVE_DISPOSE_ROOM_CONTEXT_ON_END_ROOM_SCENES.INSTANCE.getValue();
        if (value != null && value.contains(string)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Disposing room context because enter_from_merge is ");
            sb.append(string);
            ALogger.w("RoomContextService", StringBuilderCache.release(sb));
            c1116204Ib.LJIILLIIL.post(new ARunnableS75S0300000_2(this, this.a, c04je, 3));
        }
    }
}
