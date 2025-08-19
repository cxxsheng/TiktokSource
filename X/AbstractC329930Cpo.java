package X;

import com.bytedance.android.ec.host.api.player.IPlayAbility;
import com.bytedance.android.ec.host.api.player.PlayListener;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cpo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC329930Cpo {
    public static final boolean LJFF = ECAppInfoService.INSTANCE.isDebugOrLocalTest();
    public final IECVideoPlayer LIZ;
    public final IPlayAbility LIZIZ;
    public Object LIZJ;
    public C330000Cpv LIZLLL;
    public Set<PlayListener> LJ;

    public void LIZLLL(IECVideoPlayer iECVideoPlayer, boolean z) {
    }

    public void LJ() {
    }

    public final boolean LIZIZ() {
        String str;
        if (this.LIZJ != null) {
            if (!LJFF) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已经消费了 ");
            Object obj = this.LIZJ;
            if (!Intrinsics.areEqual(obj, this.LIZIZ)) {
                if (Intrinsics.areEqual(obj, this.LIZ)) {
                    str = "videoPlayer";
                } else {
                    str = "null";
                }
            } else {
                str = "playAbility";
            }
            sb.append(str);
            sb.append("，禁止重复消费。");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return true;
    }

    public final IECVideoPlayer LJI(C330000Cpv record) {
        Intrinsics.checkNotNullParameter(record, "record");
        C330000Cpv c330000Cpv = this.LIZLLL;
        if (c330000Cpv != null) {
            c330000Cpv.LIZ(this);
        }
        if (!LIZIZ()) {
            return null;
        }
        this.LIZJ = this.LIZ;
        this.LIZLLL = record;
        LJ();
        return this.LIZ;
    }

    public final boolean LIZ(Object obj) {
        String str;
        Object obj2 = this.LIZJ;
        if (obj2 == null) {
            if (!LJFF) {
                return false;
            }
            throw new IllegalArgumentException("未消费，无法归还。");
        }
        if (!Intrinsics.areEqual(obj2, obj)) {
            if (!LJFF) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前消费的是 ");
            Object obj3 = this.LIZJ;
            if (!Intrinsics.areEqual(obj3, this.LIZIZ)) {
                if (Intrinsics.areEqual(obj3, this.LIZ)) {
                    str = "videoPlayer";
                } else {
                    str = "null";
                }
            } else {
                str = "playAbility";
            }
            sb.append(str);
            sb.append("，无法归还。");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return true;
    }

    public AbstractC329930Cpo(IECVideoPlayer iECVideoPlayer, IPlayAbility iPlayAbility) {
        this.LIZ = iECVideoPlayer;
        this.LIZIZ = iPlayAbility;
        if (iECVideoPlayer == null && iPlayAbility == null && LJFF) {
            throw new IllegalArgumentException("videoPlayer 和 playAbility 不能都为 null");
        }
    }

    public void LIZJ(IPlayAbility iPlayAbility, boolean z) {
        Set<PlayListener> listeners;
        if (iPlayAbility != null && (listeners = iPlayAbility.getListeners()) != null) {
            Iterator<T> it = listeners.iterator();
            while (it.hasNext()) {
                iPlayAbility.removeListener((PlayListener) it.next());
            }
        }
        Set<PlayListener> set = this.LJ;
        if (set != null) {
            for (PlayListener playListener : set) {
                if (iPlayAbility != null) {
                    iPlayAbility.addListener(playListener);
                }
            }
        }
    }

    public final void LJFF(C330000Cpv record, Boolean bool) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (!Intrinsics.areEqual(record, this.LIZLLL) || !LIZ(this.LIZ)) {
            return;
        }
        this.LIZLLL = null;
        this.LIZJ = null;
        LIZLLL(this.LIZ, !Intrinsics.areEqual(bool, Boolean.FALSE));
    }
}
