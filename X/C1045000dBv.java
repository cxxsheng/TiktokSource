package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045000dBv {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public final C1043750d9u LIZJ;
    public final boolean LIZLLL;
    public final C1044990dBu LJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0dBu, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    public C1045000dBv(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.LIZJ = c1043750d9uLIZIZ;
        ?? r1 = new JsEventSubscriber() { // from class: X.0dBu
            /* JADX WARN: Removed duplicated region for block: B:45:0x00be  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x00fc  */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r14) {
                /*
                    Method dump skipped, instructions count: 257
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1044990dBu.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
            }
        };
        this.LJ = r1;
        if (!this.LIZLLL) {
            EventCenter.registerJsEventSubscriber("onSubmitReportSuccess", r1);
            this.LIZLLL = true;
        }
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0dBw
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                EventCenter.unregisterJsEventSubscriber("onSubmitReportSuccess", this.a.LJ);
                this.a.LIZ.getLifecycle().removeObserver(this);
            }
        });
    }
}
