package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05wN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1556405wN {
    public final Fragment LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;
    public DataCenter LIZLLL;
    public RoomContext LJ;
    public C1567305y8 LJFF;
    public boolean LJI;
    public boolean LJII;
    public Room LJIIIIZZ;
    public EnterRoomExtra LJIIIZ;
    public LiveMode LJIIJ;
    public Runnable LJIIJJI;
    public AbstractC1554105w0 LJIIL;
    public final List<RadioStateCallback> LJIILIIL;
    public RadioStateCallback LJIILJJIL;
    public boolean LJIILL;
    public C1555205wB LJIILLIIL;

    public final Bundle LIZ() {
        return this.LIZ.getArguments();
    }

    public final DataCenter LIZIZ() {
        DataCenter dataCenter = this.LIZLLL;
        if (dataCenter != null) {
            return dataCenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        return null;
    }

    public final Room LIZJ() {
        Room room = this.LJIIIIZZ;
        if (room != null) {
            return room;
        }
        Intrinsics.throwUninitializedPropertyAccessException("room");
        return null;
    }

    public final RoomContext LIZLLL() {
        RoomContext roomContext = this.LJ;
        if (roomContext != null) {
            return roomContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("roomContext");
        return null;
    }

    public C1556405wN(Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = z;
        this.LIZJ = true;
        this.LJIIJ = LiveMode.VIDEO;
        this.LJIILIIL = new ArrayList();
    }
}
