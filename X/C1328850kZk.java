package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.SimpleAdInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328850kZk extends Fragment implements SceneInterface {
    public final Activity c;
    public final CommerceChallengeTask d;
    public final Challenge e;
    public final Lifecycle f;
    public final String g;
    public final List<Aweme> h;
    public final SimpleAdInfo j;
    public final Function1<Integer, Unit> k;
    public final InterfaceC2050207tp l;

    /* renamed from: m, reason: collision with root package name */
    public View f3195m;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce_challenge_impl/view/ChallengeTaskDescFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChallengeTaskDescFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0UaF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function1<Integer, Unit> function1;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ptn);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (function1 = this.k) != null) {
                    function1.invoke(Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight()));
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.f3195m == null) {
            this.f3195m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0714, viewGroup, false);
            Context context = getContext();
            if (context != null) {
                C1328860kZl c1328860kZl = new C1328860kZl(context, this.c, this.d, this.e);
                c1328860kZl.LJII(this.f3195m, this.f, this.l);
                String str = this.g;
                List<Aweme> list = this.h;
                SimpleAdInfo simpleAdInfo = this.j;
                c1328860kZl.LJJJJLI = str;
                c1328860kZl.LJJJJLL = list;
                c1328860kZl.LJJJJZ = simpleAdInfo;
            }
        }
        return this.f3195m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1328850kZk(Activity activity, CommerceChallengeTask task, Challenge challenge, Lifecycle lifecycle, String str, List<? extends Aweme> list, SimpleAdInfo simpleAdInfo, Function1<? super Integer, Unit> function1, InterfaceC2050207tp interfaceC2050207tp) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        this.c = activity;
        this.d = task;
        this.e = challenge;
        this.f = lifecycle;
        this.g = str;
        this.h = list;
        this.j = simpleAdInfo;
        this.k = function1;
        this.l = interfaceC2050207tp;
    }
}
