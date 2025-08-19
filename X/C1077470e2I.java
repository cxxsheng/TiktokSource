package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextSwitcher;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e2I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077470e2I implements InterfaceC1077550e2Q {
    public static final C1077620e2X Companion = new Object() { // from class: X.0e2X
    };
    public final InterfaceC1077600e2V<AsyncQuery, InterfaceC1077550e2Q> LIZ;

    @Override // X.InterfaceC1077550e2Q, X.InterfaceC547400LSd
    public Map<String, Integer> providePriorityInfo() {
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC1077550e2Q, X.InterfaceC547400LSd
    public Map<String, String> providePrioritySceneInfo() {
        return new LinkedHashMap();
    }

    public ViewGroup container() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (ViewGroup) asyncQueryQuery.LJIIJ(R.id.comment_container).LJJIJL();
        }
        return null;
    }

    public TextSwitcher countContainer() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (TextSwitcher) asyncQueryQuery.LJIIJ(R.id.d_k).LJJIJL();
        }
        return null;
    }

    public ViewStub guideAnimStub() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (ViewStub) asyncQueryQuery.LJIIJ(R.id.d_r_res_0x7f0a2035).LJJIJL();
        }
        return null;
    }

    public LottieAnimationView guideLottie() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (LottieAnimationView) asyncQueryQuery.LJIIJ(R.id.d_v_res_0x7f0a2039).LJJIJL();
        }
        return null;
    }

    public DuxImageView image() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (DuxImageView) asyncQueryQuery.LJIIJ(R.id.d_j_res_0x7f0a2055).LJJIJL();
        }
        return null;
    }

    @Override // X.InterfaceC1077550e2Q
    public void onClickAfterShowCommentList() {
        Iterator<InterfaceC1077550e2Q> it = this.LIZ.LJIJJLI().iterator();
        while (it.hasNext()) {
            it.next().onClickAfterShowCommentList();
        }
    }

    @Override // X.InterfaceC1077550e2Q
    public void onClickBeforeShowCommentList() {
        Iterator<InterfaceC1077550e2Q> it = this.LIZ.LJIJJLI().iterator();
        while (it.hasNext()) {
            it.next().onClickBeforeShowCommentList();
        }
    }

    public ViewGroup root() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (ViewGroup) asyncQueryQuery.LJIIJ(R.id.eez).LJJIJL();
        }
        return null;
    }

    public C1077470e2I(InterfaceC1077600e2V<AsyncQuery, InterfaceC1077550e2Q> depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LIZ = depend;
    }

    @Override // X.InterfaceC1077550e2Q
    public boolean interceptClick(View view) {
        for (InterfaceC1077550e2Q interfaceC1077550e2Q : this.LIZ.LJIJJLI()) {
            if (interfaceC1077550e2Q.interceptClick(view)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptClick by: ");
                sb.append(interfaceC1077550e2Q);
                ALog.i("FeedCommentDecoupleHelper", StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1077550e2Q
    public boolean interceptLongClick(View view) {
        for (InterfaceC1077550e2Q interfaceC1077550e2Q : this.LIZ.LJIJJLI()) {
            if (interfaceC1077550e2Q.interceptLongClick(view)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptLongClick by: ");
                sb.append(interfaceC1077550e2Q);
                ALog.i("FeedCommentDecoupleHelper", StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }
}
