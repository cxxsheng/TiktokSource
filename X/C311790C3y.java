package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311790C3y {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ() {
        IRoomEventHub eventHub;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        Pair<Integer, Integer> value;
        ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
        if (currentClient != null && (eventHub = currentClient.getEventHub()) != null && (videoSizeChanged = eventHub.getVideoSizeChanged()) != null && (value = videoSizeChanged.getValue()) != null) {
            return new Pair(value.getFirst(), value.getSecond());
        }
        return new Pair(0, 0);
    }

    public static boolean LIZJ(LinkWindowLayoutConfig layoutConfig) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        C668670Q4o c668670Q4oLIZLLL = layoutConfig.LIZLLL();
        if (c668670Q4oLIZLLL != null && c668670Q4oLIZLLL.LJ() == 2) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{9, 6, 3});
            C668670Q4o c668670Q4oLIZLLL2 = layoutConfig.LIZLLL();
            if (c668670Q4oLIZLLL2 != null) {
                numValueOf = Integer.valueOf(c668670Q4oLIZLLL2.LIZIZ());
            } else {
                numValueOf = null;
            }
            if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf)) {
                return true;
            }
        }
        return false;
    }

    public static Pair LIZIZ(int i, int i2, int i3, int i4) {
        boolean z;
        int iMin;
        Integer numValueOf;
        float f = i4;
        boolean z2 = true;
        if (i3 / f > 0.5625f) {
            z = true;
        } else {
            z = false;
        }
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        boolean zLJIIIZ = C668690Q4q.LJIIIZ(i, i2);
        if (!FoldScreenUtils.LJ() && !PadConfigUtils.LIZJ() && !z) {
            z2 = false;
        }
        if (zLJIIIZ && z2 && !C0BP5.LIZ(Integer.valueOf(i), Integer.valueOf(i2))) {
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).needSpecialAdjustScreen(i, i2)) {
                iMin = Math.min(i3, (int) (f * 0.5f));
            } else {
                iMin = Math.min(i3, (int) (f * 0.5625f));
            }
        } else {
            iMin = i3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustUIForXScreen, screen[");
        sb.append(C1621630sBy.LJJI());
        sb.append(", ");
        sb.append(C1621630sBy.LJIL());
        sb.append("], livePlayerParent[");
        C662830PsU c662830PsU = C662830PsU.a;
        View currentLivePlayerParent = c662830PsU.getCurrentLivePlayerParent();
        Integer numValueOf2 = null;
        if (currentLivePlayerParent != null) {
            numValueOf = Integer.valueOf(currentLivePlayerParent.getWidth());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        View currentLivePlayerParent2 = c662830PsU.getCurrentLivePlayerParent();
        if (currentLivePlayerParent2 != null) {
            numValueOf2 = Integer.valueOf(currentLivePlayerParent2.getHeight());
        }
        sb.append(numValueOf2);
        sb.append("], containerWH[");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        sb.append("], adjustWH[");
        sb.append(iMin);
        sb.append(", ");
        sb.append(i4);
        sb.append(']');
        C1484260ocP.LIZIZ("ScreenAdjust", StringBuilderCache.release(sb), false);
        return new Pair(Integer.valueOf(iMin), Integer.valueOf(i4));
    }
}
