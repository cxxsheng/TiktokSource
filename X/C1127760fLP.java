package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.pendant.atom.impl.BasePageService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0fLP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127760fLP extends AbstractC1127720fLL<Boolean> {
    public boolean e;
    public C1127460fKv f;
    public final String c = "SkylightEvent";
    public final String d = "skylightTrigger";
    public final C1127460fKv g = new C1127460fKv("homepage", "follow", (String) null, 12);
    public final C1127460fKv h = new C1127460fKv("homepage", "live", (String) null, 12);

    @Override // X.InterfaceC1127730fLM
    public final String getKey() {
        return this.c;
    }

    public final void LJFF() {
        C1127460fKv c1127460fKv = this.f;
        if (c1127460fKv != null) {
            if (C1127470fKw.LIZIZ(c1127460fKv, this.g)) {
                LIZ(Boolean.valueOf(this.e));
                return;
            }
            if (C1127470fKw.LIZIZ(c1127460fKv, this.h)) {
                LIZ(Boolean.FALSE);
                return;
            }
            Object value = this.a.getValue();
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(value, bool)) {
                return;
            }
            LIZ(bool);
        }
    }

    @Override // X.AbstractC1127720fLL
    public final void LIZJ() {
        Context currentActivity;
        boolean z;
        BasePageService basePageService;
        EventBusWrapper.register(this);
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getService not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
        }
        FragmentActivity fragmentActivity = null;
        if (!(obj instanceof InterfaceC1128070fLu)) {
            obj = null;
        }
        InterfaceC1128070fLu interfaceC1128070fLu = (InterfaceC1128070fLu) obj;
        if ((interfaceC1128070fLu instanceof BasePageService) && (basePageService = (BasePageService) interfaceC1128070fLu) != null) {
            basePageService.d.add(new InterfaceC1128020fLp() { // from class: X.0fLQ
                @Override // X.InterfaceC1128020fLp
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1128020fLp
                public final void onActivityResume(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1128020fLp
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1128020fLp
                public final void LIZ(C1127460fKv c1127460fKv, C1127460fKv c1127460fKv2) {
                    Intrinsics.checkNotNullParameter(c1127460fKv, "new");
                    C1127760fLP c1127760fLP = this.a;
                    c1127760fLP.f = c1127460fKv;
                    c1127760fLP.LJFF();
                }
            });
        }
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class));
        if (obj2 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getService not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
        }
        if (!(obj2 instanceof InterfaceC1127930fLg)) {
            obj2 = null;
        }
        InterfaceC1127930fLg interfaceC1127930fLg = (InterfaceC1127930fLg) obj2;
        if (interfaceC1127930fLg != null) {
            currentActivity = interfaceC1127930fLg.getCurrentActivity();
        } else {
            currentActivity = null;
        }
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        }
        C23542094f.b.getClass();
        C23547094k value = C23543094g.LIZ(fragmentActivity).a.getValue();
        if (value != null) {
            z = value.LIZ;
        } else {
            z = false;
        }
        this.e = z;
        String str = this.d;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("init FollowSkyShowEvent: ");
        sb3.append(this.e);
        C1102220egD.LIZ(str, StringBuilderCache.release(sb3));
        LJFF();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowSkyShowEvent(C0UOT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFollowSkyShowEvent: ");
        sb.append(event.LIZ);
        C1102220egD.LIZ(str, StringBuilderCache.release(sb));
        this.e = event.LIZ;
        LJFF();
    }
}
