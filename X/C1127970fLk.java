package X;

import Y.AObjectS129S0300000_25;
import Y.AObjectS163S0100000_25;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0fLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127970fLk extends AbstractC1127720fLL<Boolean> {
    public final String c = "PinchMode";
    public final String d = "pinchTrigger";

    @Override // X.InterfaceC1127730fLM
    public final String getKey() {
        return this.c;
    }

    @Override // X.AbstractC1127720fLL
    public final void LIZJ() {
        Activity currentActivity;
        FragmentActivity fragmentActivity;
        C1102220egD.LIZJ(this.d, "register pinch");
        EventBusWrapper.register(this);
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getService not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
        }
        Object obj2 = null;
        if (!(obj instanceof InterfaceC1127930fLg)) {
            obj = null;
        }
        InterfaceC1127930fLg interfaceC1127930fLg = (InterfaceC1127930fLg) obj;
        if (interfaceC1127930fLg != null) {
            currentActivity = interfaceC1127930fLg.getCurrentActivity();
        } else {
            currentActivity = null;
        }
        if ((currentActivity instanceof FragmentActivity) && currentActivity != null) {
            C1102220egD.LIZJ(this.d, "init DislikeAwemeEvent:false");
            LIZ(Boolean.FALSE);
        }
        CleanModeExecutor cleanModeExecutor = CleanModeExecutor.INSTANCE;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) mainActivity;
        } else {
            fragmentActivity = null;
        }
        cleanModeExecutor.observeNonHolderClean(fragmentActivity, new AObjectS163S0100000_25(this, 41));
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class));
        if (obj3 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getService not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
        }
        if (obj3 instanceof InterfaceC1127930fLg) {
            obj2 = obj3;
        }
        final InterfaceC1127930fLg interfaceC1127930fLg2 = (InterfaceC1127930fLg) obj2;
        if (interfaceC1127930fLg2 != null) {
            interfaceC1127930fLg2.LIZ(new InterfaceC1102200egB() { // from class: X.0fLl
                @Override // X.InterfaceC1102200egB
                public final void LIZIZ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1102200egB
                public final void LIZLLL(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1102200egB
                public final void LJ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1102200egB
                public final void LIZ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (activity instanceof FragmentActivity) {
                        String str = this.LIZ.d;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("register observe: ");
                        sb3.append(activity.getClass().getSimpleName());
                        C1102220egD.LIZJ(str, StringBuilderCache.release(sb3));
                        CleanModeExecutor.INSTANCE.observeNonHolderClean((FragmentActivity) activity, new AObjectS129S0300000_25(interfaceC1127930fLg2, activity, this.LIZ, 1));
                    }
                }

                @Override // X.InterfaceC1102200egB
                public final void LIZJ(Activity activity) {
                    Boolean boolValueOf;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (activity instanceof FragmentActivity) {
                        CleanModeCommand lastCommand = CleanModeExecutor.INSTANCE.getLastCommand((FragmentActivity) activity);
                        String str = this.LIZ.d;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onResumed:");
                        if (lastCommand != null) {
                            boolValueOf = Boolean.valueOf(lastCommand.LIZ);
                        } else {
                            boolValueOf = null;
                        }
                        sb3.append(boolValueOf);
                        sb3.append((char) 65292);
                        sb3.append(activity.getClass().getSimpleName());
                        C1102220egD.LIZJ(str, StringBuilderCache.release(sb3));
                        if (lastCommand != null) {
                            this.LIZ.LJFF(lastCommand);
                        } else {
                            this.LIZ.LIZ(Boolean.FALSE);
                        }
                    }
                }
            });
        }
    }

    public final void LJFF(CleanModeCommand cleanModeCommand) {
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set statue:");
        sb.append(cleanModeCommand);
        C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
        Object objValueOf = null;
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            if (cleanModeCommand != null) {
                objValueOf = cleanModeCommand.LIZIZ;
            }
            if (Intrinsics.areEqual(objValueOf, "familiar_pinch")) {
                LIZ(Boolean.valueOf(cleanModeCommand.LIZ));
                return;
            }
            return;
        }
        if (cleanModeCommand != null) {
            objValueOf = Boolean.valueOf(cleanModeCommand.LIZ);
        }
        LIZ(objValueOf);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeAwemeEvent(C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LJFF == 7) {
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DislikeAwemeEvent: ");
            sb.append(event.LIZ);
            C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
            LIZ(Boolean.valueOf(event.LIZ));
        }
    }
}
