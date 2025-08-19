package X;

import com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizType;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0sAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620960sAt {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ() {
        C1620930sAq c1620930sAq;
        LivePerfBizLevel livePerfBizLevel;
        if (!((Boolean) C1620950sAs.LJII.c).booleanValue()) {
            if (PlatformExpUtils.LIZJ().LJII()) {
                return "开启后将为你屏蔽礼物特效、进房特效等其他高功耗功能，可大幅提升看播流畅性";
            }
            return "开启后将为你屏蔽礼物特效、进房特效、全服广播等信息，可大幅提升看播流畅性";
        }
        C1620930sAq c1620930sAq2 = C1620950sAs.LIZIZ;
        if (c1620930sAq2 != null && c1620930sAq2.LIZ == LivePerfBizType.Degrade && (c1620930sAq = C1620950sAs.LIZIZ) != null && (livePerfBizLevel = c1620930sAq.LIZIZ) != null && livePerfBizLevel.compareTo(LivePerfBizLevel.P1) >= 0) {
            return "当前性能状态一般，已为你进行极致优化，重启APP将自动关闭极致流畅看播";
        }
        return "当前性能状态优秀，无需极致优化，重启APP将自动关闭极致流畅看播";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ() {
        if (!((Boolean) C1620950sAs.LJFF.c).booleanValue()) {
            return "开启后，将自动为你优化功耗&动画表现，降低性能负载，实现较流畅的看播";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前性能状态一般，已为你进行优化，开关有效期为");
        sb.append(PlatformExpUtils.LIZJ().LJIIIIZZ());
        sb.append((char) 22825);
        return StringBuilderCache.release(sb);
    }
}
