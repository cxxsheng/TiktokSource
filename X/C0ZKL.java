package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZKL, reason: invalid class name */
/* loaded from: classes16.dex */
public abstract class C0ZKL extends AbstractC904960ZVj {
    public final List<String> LJJZZI;
    public List<String> LJJZZIII;
    public final List<String> LJL;
    public boolean LJLI;
    public boolean LJLIIIL;
    public boolean LJLIIL;
    public int LJLIL;
    public boolean LJLILLLLZI;
    public int LJLJI;
    public boolean LJLJJI;
    public VSCameraInfo LJLJJL;
    public boolean LJLJJLL;
    public List<String> LJLJL;
    public boolean LJLJLJ;
    public final boolean LJLJLLL;
    public final boolean LJLL;

    public abstract void LJIJJ(String str);

    public abstract void LJIJJLI(IBaseStreamUrl iBaseStreamUrl);

    public abstract void LJIL(VSCameraInfo vSCameraInfo);

    public abstract Context LJJ();

    public abstract LiveZygoteEventHub LJJI();

    public abstract Bundle LJJIFFI();

    public abstract List<String> LJJII();

    public abstract List<String> LJJIII();

    public abstract int LJJIIJ();

    public abstract int LJJIIJZLJL();

    public abstract boolean LJJIIZ();

    public abstract LiveRoomMetrics LJJIJIIJI();

    public abstract List<String> LJJIJIIJIL();

    public abstract Observer<Boolean> LJJIJIL();

    public abstract boolean LJJIJL();

    public abstract boolean LJJIJLIJ();

    public abstract boolean LJJIL();

    public abstract boolean LJJIZ();

    public abstract Room LJJJ();

    public abstract long LJJJI();

    public abstract void LJJJIL(List<String> list);

    public abstract void LJJJJ();

    public final boolean LJJIIZI() {
        return LivePlatformPlayerManager.curRoomPlayer(LJJJI(), false).LJJZZI();
    }

    public final ILivePlayerClient LJJIJ() {
        return LivePlatformPlayerManager.curRoomPlayer(LJJJI(), LJJIZ()).player();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZKL(Context context, Bundle inExtra, C1135004Ph roomLog) {
        super(context, inExtra, roomLog);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inExtra, "inExtra");
        Intrinsics.checkNotNullParameter(roomLog, "roomLog");
        this.LJJZZI = CollectionsKt__CollectionsKt.emptyList();
        this.LJJZZIII = CollectionsKt__CollectionsKt.emptyList();
        this.LJL = CollectionsKt__CollectionsKt.emptyList();
        Boolean value = C274750Aj0.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LJLJLLL = value.booleanValue();
        Boolean value2 = new SSettingKey<Boolean>() { // from class: X.0OkU
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        this.LJLL = value2.booleanValue();
    }
}
