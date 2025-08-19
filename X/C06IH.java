package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastScreenConnectWidgetForByteCast;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06IH, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06IH extends LiveTetris implements Observer {
    public ViewGroup o;
    public CompositeDisposable p = new CompositeDisposable();
    public boolean q;
    public DataCenter r;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        this.p.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        DataCenter dataCenter;
        this.p = new CompositeDisposable();
        C06IF c06if = (C06IF) LJJIJIIJI();
        if (c06if != null) {
            dataCenter = c06if.LIZLLL;
        } else {
            dataCenter = null;
        }
        this.r = dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("action_show_device", this);
        }
        LJJJIL();
    }

    public final void LJJJIL() {
        if (this.q) {
            return;
        }
        ViewGroup viewGroup = this.o;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castScreenVideoConnectContainer");
            viewGroup = null;
        }
        LJJIL(viewGroup, ReplayCastScreenConnectWidgetForByteCast.class, false, false, null);
        this.q = true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d40fc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.c7m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.o = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        return viewLIZJ;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 171414863 && key.equals("action_show_device") && !this.q) {
            LJJJIL();
            AnonymousClass0701.LIZIZ().LJIJJ(this.r, kVData);
        }
    }
}
