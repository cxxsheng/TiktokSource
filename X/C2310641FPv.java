package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.TimeLimitedCountDown;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310641FPv {
    public static final MutableLiveData<C1FQS> LIZ = new MutableLiveData<>();
    public static final List<InterfaceC2310831FQo> LIZIZ = new ArrayList();
    public static final C1FPV LIZJ;
    public static CompositeDisposable LIZLLL;

    public static C1FQS LIZ() {
        return LIZ.getValue();
    }

    static {
        FragmentActivity fragmentActivity;
        ViewModelProvider viewModelProviderOf;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        C1FPV c1fpv = null;
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (viewModelProviderOf = ViewModelProviders.of(fragmentActivity)) != null) {
            c1fpv = (C1FPV) viewModelProviderOf.get(C1FPV.class);
        }
        LIZJ = c1fpv;
        LIZLLL = new CompositeDisposable();
    }

    public static int LIZIZ(C1FQS c1fqs) {
        if (c1fqs instanceof C1FQ2) {
            return 1;
        }
        if (c1fqs instanceof C1FQ3) {
            return 2;
        }
        if (c1fqs instanceof TimeLimitedCountDown) {
            return 3;
        }
        if (c1fqs instanceof C2310681FPz) {
            return 4;
        }
        if (c1fqs == null) {
            return 5;
        }
        return -1;
    }

    public static void LIZLLL(final C1FQS state) {
        Intrinsics.checkNotNullParameter(state, "state");
        MutableLiveData<C1FQS> mutableLiveData = LIZ;
        final C1FQS value = mutableLiveData.getValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set State: state = ");
        sb.append(state);
        sb.append(", origin state = ");
        sb.append(mutableLiveData);
        campaignLogger.d("MultiState", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(mutableLiveData, state)) {
            C1149970fvE.LJI(new Runnable() { // from class: X.1FPu
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 269
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2310631FPu.run():void");
                }
            });
        }
    }
}
