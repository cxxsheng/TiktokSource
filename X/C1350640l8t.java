package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350640l8t implements InterfaceC1350650l8u {
    public static final C1350670l8w Companion = new Object() { // from class: X.0l8w
    };
    public final InterfaceC1077600e2V<AsyncQuery, InterfaceC1350650l8u> LIZ;

    @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
    public Map<String, Integer> providePriorityInfo() {
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
    public Map<String, String> providePrioritySceneInfo() {
        return new LinkedHashMap();
    }

    public ViewGroup container() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (ViewGroup) asyncQueryQuery.LJIIJ(R.id.share_container).LJJIJL();
        }
        return null;
    }

    public DuxTextView countText() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (DuxTextView) asyncQueryQuery.LJIIJ(R.id.x1__res_0x7f0a9cee).LJJIJL();
        }
        return null;
    }

    public RemoteImageView image() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (RemoteImageView) asyncQueryQuery.LJIIJ(R.id.x37).LJJIJL();
        }
        return null;
    }

    @Override // X.InterfaceC1350650l8u
    public void onClick() {
        Iterator<InterfaceC1350650l8u> it = this.LIZ.LJIJJLI().iterator();
        while (it.hasNext()) {
            it.next().onClick();
        }
    }

    public ViewGroup root() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (ViewGroup) asyncQueryQuery.LJIIJ(R.id.x62).LJJIJL();
        }
        return null;
    }

    public DuxTextView shareFissionAwardText() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (DuxTextView) asyncQueryQuery.LJIIJ(R.id.x20).LJJIJL();
        }
        return null;
    }

    public ViewGroup shareFissionAwardTextContainer() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (ViewGroup) asyncQueryQuery.LJIIJ(R.id.x21).LJJIJL();
        }
        return null;
    }

    public ViewGroup shareFissionRightShareButtonContainer() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (ViewGroup) asyncQueryQuery.LJIIJ(R.id.x28).LJJIJL();
        }
        return null;
    }

    public DuxImageView shareFissionRightShareButtonRedPacketIcon() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (DuxImageView) asyncQueryQuery.LJIIJ(R.id.x29).LJJIJL();
        }
        return null;
    }

    public DuxImageView shareFissionRightShareButtonShareIcon() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (DuxImageView) asyncQueryQuery.LJIIJ(R.id.x2__res_0x7f0a9d14).LJJIJL();
        }
        return null;
    }

    public ViewStub shareFissionStub() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (ViewStub) asyncQueryQuery.LJIIJ(R.id.x2_).LJJIJL();
        }
        return null;
    }

    public ViewStub shareGuideAnimStub() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (ViewStub) asyncQueryQuery.LJIIJ(R.id.x3e).LJJIJL();
        }
        return null;
    }

    public LottieAnimationView shareGuideLottieView() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return (LottieAnimationView) asyncQueryQuery.LJIIJ(R.id.x3f).LJJIJL();
        }
        return null;
    }

    public View shareIncentiveView() {
        AsyncQuery asyncQueryQuery = this.LIZ.query();
        if (asyncQueryQuery != null) {
            return asyncQueryQuery.LJIIJ(R.id.x3p).LJJIJL();
        }
        return null;
    }

    public C1350640l8t(InterfaceC1077600e2V<AsyncQuery, InterfaceC1350650l8u> depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LIZ = depend;
    }

    @Override // X.InterfaceC1350650l8u
    public boolean interceptClick(View view) {
        for (InterfaceC1350650l8u interfaceC1350650l8u : this.LIZ.LJIJJLI()) {
            if (interfaceC1350650l8u.interceptClick(view)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptClick by: ");
                sb.append(interfaceC1350650l8u);
                ALog.i("FeedShareDecoupleHelper", StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1350650l8u
    public boolean interceptLongClick(View view) {
        for (InterfaceC1350650l8u interfaceC1350650l8u : this.LIZ.LJIJJLI()) {
            if (interfaceC1350650l8u.interceptLongClick(view)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptLongClick by: ");
                sb.append(interfaceC1350650l8u);
                ALog.i("FeedShareDecoupleHelper", StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }
}
