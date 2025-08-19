package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0enp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106940enp implements ByteXGenericLifecycleObserver {
    public static boolean b;
    public static C1106930eno d;
    public static final C1106940enp a = new C1106940enp();
    public static final ArrayList<InterfaceC1106920enn> c = new ArrayList<>();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        c.clear();
        b = false;
    }

    public final synchronized void LIZ() {
        if (!b) {
            return;
        }
        while (true) {
            ArrayList<InterfaceC1106920enn> arrayList = c;
            if (!arrayList.isEmpty()) {
                arrayList.remove(0).onReady();
            } else {
                return;
            }
        }
    }

    public final synchronized void LIZIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        fragmentActivity.getLifecycle().addObserver(this);
        if (b) {
            return;
        }
        b = true;
        LIZ();
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C1ILO.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(C1ILO.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof C1ILO)) {
            obj = null;
        }
        C1ILO c1ilo = (C1ILO) obj;
        if (c1ilo != null) {
            c1ilo.d("BusinessInitializer", "init");
        }
    }
}
