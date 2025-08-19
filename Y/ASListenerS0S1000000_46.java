package Y;

import X.C21331418Td;
import X.C2203401B5j;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ASListenerS0S1000000_46 extends RecyclerView.OnScrollListener {
    public final int $t;
    public String s0 = "";

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS0S1000000_46(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS0S1000000_46 aSListenerS0S1000000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged, newState: ");
        sb.append(i);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (i != 0) {
            if (i == 1) {
                C2203401B5j.LJFF();
            }
        } else {
            aSListenerS0S1000000_46.s0 = "";
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1B5s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2203401B5j.LJII();
                }
            });
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS0S1000000_46 aSListenerS0S1000000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        MLVideoChannelCacheManager.LIZ.getClass();
        MLVideoChannelCacheManager.LIZJ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged, newState: ");
        sb.append(i);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (i == 0) {
            aSListenerS0S1000000_46.s0 = "";
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1B5t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2203401B5j.LJII();
                }
            });
        }
    }

    public static final void onScrolled$0(ASListenerS0S1000000_46 aSListenerS0S1000000_46, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            if (!Intrinsics.areEqual(aSListenerS0S1000000_46.s0, "down")) {
                aSListenerS0S1000000_46.s0 = "down";
                C2203401B5j.LJIIIIZZ("down");
                Lazy lazy = PageMonitor.LIZ;
                PageMonitor.LJJLIIIJLLLLLLLZ += i2;
            }
        } else if (i2 < 0 && !Intrinsics.areEqual(aSListenerS0S1000000_46.s0, "up")) {
            aSListenerS0S1000000_46.s0 = "up";
            C2203401B5j.LJIIIIZZ("up");
        }
        Lazy lazy2 = PageMonitor.LIZ;
        PageMonitor.LJJLIIJ += Math.abs(i2);
    }

    public static final void onScrolled$1(ASListenerS0S1000000_46 aSListenerS0S1000000_46, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            if (!Intrinsics.areEqual(aSListenerS0S1000000_46.s0, "down")) {
                aSListenerS0S1000000_46.s0 = "down";
                C2203401B5j.LJIIIIZZ("down");
                Lazy lazy = PageMonitor.LIZ;
                PageMonitor.LJJLIIIJLLLLLLLZ += i2;
            }
        } else if (i2 < 0 && !Intrinsics.areEqual(aSListenerS0S1000000_46.s0, "up")) {
            aSListenerS0S1000000_46.s0 = "up";
            C2203401B5j.LJIIIIZZ("up");
        }
        Lazy lazy2 = PageMonitor.LIZ;
        PageMonitor.LJJLIIJ += Math.abs(i2);
    }
}
