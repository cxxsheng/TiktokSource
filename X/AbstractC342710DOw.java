package X;

import Y.ASListenerS3S0100000_7;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC342710DOw implements C0DP1 {
    public int b;
    public final Set<C0DP7> a = new LinkedHashSet();
    public final ASListenerS3S0100000_7 c = new ASListenerS3S0100000_7(this, 22);

    public abstract RecyclerView LIZLLL();

    @Override // X.C0DOW
    public final void onLoad() {
    }

    @Override // X.C0DOW
    public final void onUnload() {
    }

    @Override // X.C0DOW
    public void onDestroy() {
        LIZLLL().removeOnScrollListener(this.c);
    }

    @Override // X.C0DOW
    public final void onInit() {
        LIZLLL().addOnScrollListener(this.c);
    }

    @Override // X.C0DP1
    public final int findFirstVisibleItemPosition() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager = LIZLLL().getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            return linearLayoutManager.findFirstVisibleItemPosition();
        }
        return -1;
    }

    @Override // X.C0DP1
    public final void di(C0DP7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // X.C0DP1
    public final void u7(boolean z) {
        if (z) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZLLL(), null);
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZLLL(), new View.OnTouchListener() { // from class: X.0DP6
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
    }

    @Override // X.C0DP1
    public final void mi(int i, boolean z) {
        LIZLLL().scrollToPosition(0);
    }
}
