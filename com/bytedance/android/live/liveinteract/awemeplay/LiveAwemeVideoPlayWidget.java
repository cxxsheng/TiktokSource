package com.bytedance.android.live.liveinteract.awemeplay;

import X.C0C7H;
import X.C0POY;
import X.C1633706Lc;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import X.InterfaceC1698806eF;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.avframework.engine.AudioDeviceModule;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;

/* loaded from: classes8.dex */
public final class LiveAwemeVideoPlayWidget extends MiddlewareRoomWidget implements Observer<KVData> {
    public final FragmentManager a;
    public final InterfaceC639450Ovs b;
    public int d;
    public int e;
    public AudioDeviceModule.AudioRenderSink f;
    public boolean g;
    public final CompositeDisposable c = new CompositeDisposable();
    public final C0POY h = new InterfaceC1698806eF() { // from class: X.0POY
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            DialogFragment dialogFragment;
            Integer num = (Integer) obj;
            if (num != null) {
                if (num.intValue() == 0 || num.intValue() == 2) {
                    FragmentManager fragmentManager = this.a.a;
                    Fragment fragmentFindFragmentByTag = null;
                    if (fragmentManager != null) {
                        fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("LiveAwemeVideoPlayWidget");
                    }
                    if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                        dialogFragment.dismissAllowingStateLoss();
                    }
                }
            }
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        if (!this.g) {
            C0C7H.LJIIJ().LJIIIZ(this.h);
        }
        this.c.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean zBooleanValue;
        Observable<Long> observableOnValueChanged;
        Disposable disposableSubscribe;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        Boolean boolIsAnchor = C309360Bxj.LJIIJJI(this).isAnchor();
        if (boolIsAnchor != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.g = zBooleanValue;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_dismiss_dialog_end", this);
            dataCenter.observe("cmd_on_live_end_fragment_show", this);
        }
        if (!this.g) {
            C0C7H.LJIIJ().LJI(this.h);
        }
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAb = C309360Bxj.LJIIJJI(this).ab();
        if (interfaceC1162204ZtAb != null && (observableOnValueChanged = interfaceC1162204ZtAb.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 115), 65))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        DialogFragment dialogFragment;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -774172322) {
                if (iHashCode != -170252752 || !key.equals("cmd_on_live_end_fragment_show")) {
                    return;
                }
            } else if (!key.equals("cmd_dismiss_dialog_end")) {
                return;
            }
            FragmentManager fragmentManager = this.a;
            Fragment fragmentFindFragmentByTag = null;
            if (fragmentManager != null) {
                fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("LiveAwemeVideoPlayWidget");
            }
            if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0POY] */
    public LiveAwemeVideoPlayWidget(FragmentManager fragmentManager, InterfaceC639450Ovs interfaceC639450Ovs) {
        this.a = fragmentManager;
        this.b = interfaceC639450Ovs;
    }
}
