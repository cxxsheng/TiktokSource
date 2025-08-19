package Y;

import X.C930970aE0;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.LIVE_BACKEND_FIX;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes16.dex */
public class AObjectS20S0100100_22 implements Observer {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS20S0100100_22 aObjectS20S0100100_22, Object obj) {
        BackendGeneratedData backendGeneratedData = (BackendGeneratedData) obj;
        if (backendGeneratedData != null) {
            long j = aObjectS20S0100100_22.j1;
            MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) aObjectS20S0100100_22.l0;
            if (LIVE_BACKEND_FIX.INSTANCE.getValue().booleanValue() && backendGeneratedData.roomId != j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current room: ");
                sb.append(j);
                sb.append(", get backend data's: ");
                sb.append(backendGeneratedData.roomId);
                ALogger.i("LiveRoomBackendUtils", StringBuilderCache.release(sb));
                return;
            }
            middlewareRoomContext.j50().setValue(backendGeneratedData);
            middlewareRoomContext.f6249X.onNext(backendGeneratedData);
        }
    }

    public static final void onChanged$1(AObjectS20S0100100_22 aObjectS20S0100100_22, Object obj) {
        C930970aE0 c930970aE0 = (C930970aE0) obj;
        if (c930970aE0 == null) {
            VSProgramViewModel vSProgramViewModel = (VSProgramViewModel) aObjectS20S0100100_22.l0;
            vSProgramViewModel.z = 0L;
            vSProgramViewModel.k.setValue(Boolean.FALSE);
            return;
        }
        List<? extends AlbumItem> list = c930970aE0.LIZ;
        if (list != null && !list.isEmpty()) {
            List<? extends AlbumItem> list2 = c930970aE0.LIZ;
            if (list2 != null) {
                long j = aObjectS20S0100100_22.j1;
                VSProgramViewModel vSProgramViewModel2 = (VSProgramViewModel) aObjectS20S0100100_22.l0;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    Episode episode = ((AlbumItem) it.next()).episode;
                    if (episode != null && episode.getId() == j) {
                        vSProgramViewModel2.z = 0L;
                        vSProgramViewModel2.k.setValue(Boolean.TRUE);
                        return;
                    }
                }
            }
            if (!c930970aE0.LIZJ) {
                VSProgramViewModel vSProgramViewModel3 = (VSProgramViewModel) aObjectS20S0100100_22.l0;
                vSProgramViewModel3.z = 0L;
                vSProgramViewModel3.k.setValue(Boolean.FALSE);
                return;
            }
            ((VSProgramViewModel) aObjectS20S0100100_22.l0).loadMore();
            return;
        }
        VSProgramViewModel vSProgramViewModel4 = (VSProgramViewModel) aObjectS20S0100100_22.l0;
        vSProgramViewModel4.z = 0L;
        vSProgramViewModel4.k.setValue(Boolean.FALSE);
    }

    public AObjectS20S0100100_22(long j, Object obj, int i) {
        this.$t = i;
        this.j1 = j;
        this.l0 = obj;
    }
}
