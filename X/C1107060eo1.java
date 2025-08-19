package X;

import Y.AObjectS144S0100000_4;
import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@SingleCreationIgnoreTag
/* renamed from: X.0eo1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107060eo1 extends AbstractC1103300ehx<C1104270ejW> implements InterfaceC1107040enz, InterfaceC2137908Ja {
    public Aweme c;

    @Override // X.InterfaceC1107040enz
    public final Aweme getCurrentAweme() {
        return this.c;
    }

    public C1107060eo1(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        AbstractC21647719h2.w.getClass();
        C565630M0g.LIZ(fragmentActivity);
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        InterfaceC1106670enO interfaceC1106670enO = (InterfaceC1106670enO) (obj instanceof InterfaceC1106670enO ? obj : null);
        if (interfaceC1106670enO != null) {
            interfaceC1106670enO.LIZ(fragmentActivity, new InterfaceC1106700enR() { // from class: X.0eo2
                @Override // X.InterfaceC1106700enR
                public final void LIZLLL(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1106700enR
                public final void onPause(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1106700enR
                public final void LIZ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (activity instanceof FragmentActivity) {
                        this.LIZ.Uj(C2002107m4.al1((FragmentActivity) activity));
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1106700enR
                public final void onResume(final Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if ((activity instanceof FragmentActivity) && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                        FragmentActivity fragmentActivity2 = (FragmentActivity) activity;
                        this.LIZ.Uj(C2002107m4.al1(fragmentActivity2));
                        if (!(activity instanceof IMainActivity)) {
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("add Listener ");
                            sb2.append(activity.getClass().getSimpleName());
                            campaignLogger2.i("VideoLiveData", StringBuilderCache.release(sb2));
                            final AObjectS144S0100000_4 aObjectS144S0100000_4Zk1 = C2002107m4.Zk1(fragmentActivity2, (LifecycleOwner) activity, this.LIZ);
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.03jy
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Lifecycle lifecycle = ((ComponentActivity) activity).getLifecycle();
                                    final Activity activity2 = activity;
                                    final Observer<Aweme> observer = aObjectS144S0100000_4Zk1;
                                    lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03jx
                                        @Override // androidx.lifecycle.LifecycleEventObserver
                                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                            if (event == Lifecycle.Event.ON_PAUSE) {
                                                onPause();
                                            }
                                        }

                                        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                                        public void onPause() {
                                            ((ComponentActivity) activity2).getLifecycle().removeObserver(this);
                                            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("remove Listener ");
                                            sb3.append(activity2.getClass().getSimpleName());
                                            campaignLogger3.i("VideoLiveData", StringBuilderCache.release(sb3));
                                            C2002107m4.dl1((FragmentActivity) activity2, observer);
                                        }
                                    });
                                }
                            });
                        }
                    }
                }
            }, null);
        }
        C2002107m4.Yk1(fragmentActivity, fragmentActivity, this);
        Uj(C2002107m4.al1(fragmentActivity));
    }

    @Override // X.InterfaceC2137908Ja
    public final void Uj(Aweme aweme) {
        this.c = aweme;
        Object obj = null;
        if (aweme == null) {
            LIZ(null);
            CampaignLogger.INSTANCE.i("VideoLiveData", "current videoInfo:null");
            return;
        }
        InterfaceC1107040enz.c2.getClass();
        String strLIZ = C1107020enx.LIZ(aweme);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current videoInfo:");
        sb.append(strLIZ);
        sb.append(",aid:");
        sb.append(aweme.getAid());
        sb.append(",des:");
        sb.append(aweme.getDesc());
        campaignLogger.i("VideoLiveData", StringBuilderCache.release(sb));
        LIZ(new C1104270ejW(aweme.getGroupIdForMob(), strLIZ, aweme.getAid(), aweme.getAwemeType(), aweme.getSeriesId()));
        C1039703vE.LIZ.getClass();
        Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106840enf.class));
        if (obj2 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106840enf.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (obj2 instanceof InterfaceC1106840enf) {
            obj = obj2;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            interfaceC1103330ei0.LIZ(new C1104270ejW(aweme.getGroupIdForMob(), "", aweme.getAid(), aweme.getAwemeType(), null));
        }
    }
}
