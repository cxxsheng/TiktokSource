package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.paramtransfer.produce.RoomParamsProduceManager;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a1P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923160a1P implements InterfaceC923220a1V {
    public final AbstractC923170a1Q LIZ;
    public final AbstractC922680a0d LIZIZ;
    public final Context LIZJ;
    public View LIZLLL;
    public boolean LJ;

    public final Bundle LIZIZ() {
        RoomParamsProduceManager roomParamsProduceManager;
        Function2<Set<?>, Bundle, Unit> onPutRoomParams;
        Bundle bundle = this.LIZIZ.LJII;
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L) < 0) {
            bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
        }
        bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_no_feed");
        ALogger.i("LiveEnterRoom", "builder.build()");
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_room_params_transfer", Boolean.TRUE)).booleanValue() && (roomParamsProduceManager = this.LIZIZ.LJIIJ) != null && (onPutRoomParams = roomParamsProduceManager.getOnPutRoomParams()) != null) {
            onPutRoomParams.invoke(this.LIZIZ.LJIILJJIL, bundle);
        }
        this.LIZIZ.LIZ(bundle);
        return bundle;
    }

    public final void LIZJ(Bundle bundle) {
        this.LIZIZ.LJII = bundle;
    }

    public final void LIZ(EntranceTag entranceTag) {
        if (entranceTag != null) {
            this.LIZIZ.LJIILJJIL.add(entranceTag);
        }
    }

    public final void LIZLLL(String str, String str2) {
        if (str2 == null) {
            return;
        }
        this.LIZIZ.LIZIZ.put(str, str2);
    }

    public C923160a1P(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZJ = context;
        C923210a1U c923210a1U = new C923210a1U(j);
        this.LIZ = c923210a1U;
        LiveOuterService.LLLLLLIL().LJJLIL();
        AbstractC922670a0c abstractC922670a0cLIZIZ = C620150ODy.LIZ.LIZIZ(c923210a1U, null, null);
        Intrinsics.checkNotNullExpressionValue(abstractC922670a0cLIZIZ, "createEnterParam(...)");
        this.LIZIZ = abstractC922670a0cLIZIZ;
    }

    public C923160a1P(Context context, Room room) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZJ = context;
        C923190a1S c923190a1S = new C923190a1S(room);
        this.LIZ = c923190a1S;
        LiveOuterService.LLLLLLIL().LJJLIL();
        AbstractC922670a0c abstractC922670a0cLIZIZ = C620150ODy.LIZ.LIZIZ(c923190a1S, null, null);
        Intrinsics.checkNotNullExpressionValue(abstractC922670a0cLIZIZ, "createEnterParam(...)");
        this.LIZIZ = abstractC922670a0cLIZIZ;
    }

    public C923160a1P(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = context;
        C923180a1R c923180a1R = new C923180a1R(aweme);
        this.LIZ = c923180a1R;
        LiveOuterService.LLLLLLIL().LJJLIL();
        AbstractC922670a0c abstractC922670a0cLIZIZ = C620150ODy.LIZ.LIZIZ(c923180a1R, null, null);
        Intrinsics.checkNotNullExpressionValue(abstractC922670a0cLIZIZ, "createEnterParam(...)");
        this.LIZIZ = abstractC922670a0cLIZIZ;
    }

    public C923160a1P(Context context, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZJ = context;
        C923200a1T c923200a1T = new C923200a1T(user);
        this.LIZ = c923200a1T;
        String str = user.ecSchemaBusiness;
        String str2 = user.ecSchemaEvent;
        LiveOuterService.LLLLLLIL().LJJLIL();
        AbstractC922670a0c abstractC922670a0cLIZIZ = C620150ODy.LIZ.LIZIZ(c923200a1T, str, str2);
        Intrinsics.checkNotNullExpressionValue(abstractC922670a0cLIZIZ, "createEnterParam(...)");
        this.LIZIZ = abstractC922670a0cLIZIZ;
    }
}
