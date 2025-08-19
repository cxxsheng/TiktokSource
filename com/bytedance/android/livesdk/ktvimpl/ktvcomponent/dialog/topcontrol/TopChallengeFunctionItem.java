package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.topcontrol;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C05F3;
import X.C0C07;
import X.C0PR0;
import X.C0PR1;
import X.C0PSC;
import X.C0PVZ;
import X.C1621630sBy;
import X.C909610ZfY;
import X.InterfaceC1162204Zt;
import X.InterfaceC651410Pa4;
import Y.AConsumerS102S0100000_15;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS899S0100000_15;

/* loaded from: classes8.dex */
public final class TopChallengeFunctionItem implements InterfaceC651410Pa4 {
    public final boolean a;
    public ImageView b;
    public View c;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // X.InterfaceC651410Pa4
    public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY) {
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJFF(int i) {
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJIIIIZZ(long j) {
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJIIIZ(int i, int i2) {
    }

    public TopChallengeFunctionItem(boolean z) {
        this.a = z;
    }

    public final void LIZJ(boolean z) {
        int i;
        int i2;
        if (z) {
            i = R.drawable.__res_0x7f086dad;
        } else {
            i = R.drawable.__res_0x7f086da9;
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f119d8f));
        if (z) {
            i2 = R.string.__res_0x7f118f5b;
        } else {
            i2 = R.string.__res_0x7f118f5a;
        }
        sb.append(C1621630sBy.LJJIII(i2));
        LiveAccessibilityHelper.LIZ(this.b, StringBuilderCache.release(sb));
    }

    public final void LIZIZ(View view) {
        ImageView imageView;
        String str;
        C0PR0 c0pr0LIZ;
        InterfaceC1162204Zt<Object> interfaceC1162204ZtZk1;
        Observable<Object> observableOnValueChanged;
        Disposable disposableSubscribe;
        C0PSC c0pscLIZIZ;
        int i;
        C0PSC c0pscLIZIZ2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jo_);
        } else {
            imageView = null;
        }
        this.b = imageView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nyc);
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView2 = this.b;
        boolean z = false;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (this.a) {
            str = "shortcut";
        } else {
            str = "request_tab_ksong";
        }
        KtvLoggerHelper.LJJJLIIL(str);
        ImageView imageView3 = this.b;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 542)));
        }
        C0PR1 c0pr1 = C0PR0.d;
        if (c0pr1 != null && (c0pscLIZIZ2 = C0PR1.LIZIZ()) != null) {
            c0pscLIZIZ2.ZM0(this);
        }
        View view2 = this.c;
        if (view2 != null) {
            if (C0C07.LJJIII.LIZ().booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            view2.setVisibility(i);
        }
        if (c0pr1 != null && (c0pscLIZIZ = C0PR1.LIZIZ()) != null && c0pscLIZIZ.ZV0()) {
            z = true;
        }
        LIZJ(z);
        if (c0pr1 != null && (c0pr0LIZ = C0PR1.LIZ()) != null && (interfaceC1162204ZtZk1 = c0pr0LIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15(this, 238))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
    }

    @Override // X.InterfaceC651410Pa4
    public final void LJI(int i, boolean z) {
        LIZJ(z);
    }
}
