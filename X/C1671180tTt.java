package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeObserverCrashFix;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

@SingleCreationIgnoreTag
/* renamed from: X.0tTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671180tTt extends ViewModel {
    public final LinkedList<String> a = new LinkedList<>();
    public final LinkedList<CleanModeCommand> b = new LinkedList<>();
    public final MutableLiveData<CleanModeCommand> c;
    public final C0M66<CleanModeCommand> d;
    public final MutableLiveData<C409790FvK> e;

    public C1671180tTt() {
        MutableLiveData<CleanModeCommand> mutableLiveData = new MutableLiveData<>(new CleanModeCommand(false, "default"));
        this.c = mutableLiveData;
        this.d = new C0M66<>(mutableLiveData);
        this.e = new MutableLiveData<>(new C409790FvK(1.0f, false));
    }

    public final void Zk1(Observer<CleanModeCommand> observer) {
        C0M65<CleanModeCommand> c0m65;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (((Boolean) CleanModeObserverCrashFix.LIZ.getValue()).booleanValue()) {
            C0M66<CleanModeCommand> c0m66 = this.d;
            c0m66.getClass();
            WeakReference<C0M65<CleanModeCommand>> weakReferenceRemove = c0m66.LIZIZ.remove(observer);
            if (weakReferenceRemove != null && (c0m65 = weakReferenceRemove.get()) != null) {
                c0m66.LIZ.removeObserver(c0m65);
                return;
            }
            return;
        }
        this.c.removeObserver(observer);
    }

    public final void Yk1(FragmentActivity activity, Observer<CleanModeCommand> observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (((Boolean) CleanModeObserverCrashFix.LIZ.getValue()).booleanValue()) {
            this.d.LIZ(activity, observer);
        } else {
            this.c.observe(activity, observer);
        }
    }

    public final void al1(CleanModeCommand command, String eventType, boolean z) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!Intrinsics.areEqual(command.LIZIZ, "familiar_pinch") && this.a.contains("familiar_pinch") && command.LIZLLL < 2147483637) {
            return;
        }
        if (command.LIZ) {
            if (this.a.contains(command.LIZIZ)) {
                return;
            }
            this.a.add(command.LIZIZ);
            this.b.add(command);
        } else {
            if (!this.a.contains(command.LIZIZ)) {
                return;
            }
            int iIndexOf = this.a.indexOf(command.LIZIZ);
            this.a.remove(command.LIZIZ);
            this.b.remove(iIndexOf);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CleanModeCommand realPost: ");
        sb.append(command);
        ALog.i("CleanModeImpl", StringBuilderCache.release(sb));
        this.c.setValue(command);
        if (!z) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", eventType);
        eventMapBuilder.appendParam("enter_method", command.LIZIZ);
        eventMapBuilder.appendParam("state", Boolean.valueOf(command.LIZ));
        eventMapBuilder.appendParam(MiPushMessage.KEY_CONTENT, command.LJII);
        eventMapBuilder.appendParam("auto_quit", Boolean.valueOf(command.LJFF));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("toggle_clean_mode", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeViewModel", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeViewModel", "mobPostCleanMode", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/cleanmode/CleanModeCommand;)V", "0");
    }
}
