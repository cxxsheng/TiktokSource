package com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview;

import X.AbstractC1444290nZw;
import X.C1444350na2;
import X.C1444630naU;
import X.C280670AsY;
import X.InterfaceC1444460naD;
import X.InterfaceC1445080nbD;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewBlockInfoWidget extends AbsPreviewWidget implements InterfaceC1444460naD {
    public final String p = "PreviewBlockInfoWidget";
    public final List<String> q = new ArrayList();
    public final Lazy r = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(152));
    public Disposable s;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // X.InterfaceC1444460naD
    public final void T50() {
        Ah(zh(Jg().gl1().getValue()));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C280670AsY c280670AsYLIZIZ;
        super.onCreate();
        Disposable disposableSubscribe = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("exit_task").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 225), 128));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        Disposable disposableSubscribe2 = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("live_guide_block_completed").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 226), 128));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null) {
            c280670AsYLIZIZ.LIZ(InterfaceC1444460naD.class, this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        RoomCreateInfo value = Jg().kl1().getValue();
        if (value != null && value.f5570J == 0) {
            return;
        }
        Disposable disposableSubscribe = Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 227), 128), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(36), 128));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
    }

    public final void Ah(RoomCreateInfo.BlockDetail blockDetail) {
        RoomCreateInfo value = Jg().kl1().getValue();
        if (value != null && value.f5570J == 0) {
            SafetyGuard.ensureNotReachHere("old handleBlock info logic is deleted");
        } else {
            Bh(blockDetail, false);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void uh(AbstractC1444290nZw titleType) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(titleType, "titleType");
        if ((titleType instanceof C1444350na2) && (viewGroup = this.containerView) != null) {
            viewGroup.setVisibility(4);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        InterfaceC1445080nbD interfaceC1445080nbD;
        View viewFindViewById;
        View viewFindViewById2;
        Ah(zh(liveMode));
        InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
        if (interfaceC1445080nbD2 != null && (viewFindViewById2 = interfaceC1445080nbD2.findViewById(R.id.zyb)) != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewFindViewById2);
        }
        if (liveMode == LiveMode.VIDEO) {
            RoomCreateInfo.BlockDetail blockDetailZh = zh(liveMode);
            if ((blockDetailZh == null || blockDetailZh.b == 0) && (interfaceC1445080nbD = this.f) != null && (viewFindViewById = interfaceC1445080nbD.findViewById(R.id.zyb)) != null) {
                UtilityKotlinExtentionsKt.LJIL(viewFindViewById);
            }
        }
    }

    public final RoomCreateInfo.BlockDetail zh(LiveMode liveMode) {
        RoomCreateInfo value = Jg().kl1().getValue();
        boolean z = false;
        if (value != null && value.f5570J == 0) {
            z = true;
        }
        if (!z) {
            RoomCreateInfo value2 = Jg().kl1().getValue();
            if (value2 == null) {
                return null;
            }
            return C1444630naU.LIZ(value2, liveMode);
        }
        SafetyGuard.ensureNotReachHere("old block info logic is deleted");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0388  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Bh(com.bytedance.android.live.broadcast.api.model.RoomCreateInfo.BlockDetail r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 1271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview.PreviewBlockInfoWidget.Bh(com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$BlockDetail, boolean):void");
    }

    public final void Ch(TextView textView, long j, String str) {
        String strSubstring;
        int i;
        if (textView == null) {
            return;
        }
        long jCurrentTimeMillis = (j * 1000) - System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            textView.setVisibility(8);
            return;
        }
        String chineseDurationString = TimeUtils.formatChineseDurationString(jCurrentTimeMillis);
        Context context = this.context;
        if (context == null || (strSubstring = context.getString(R.string.__res_0x7f11916a, chineseDurationString, str)) == null) {
            strSubstring = chineseDurationString;
        }
        if (str.length() == 0) {
            Intrinsics.checkNotNull(strSubstring);
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        SpannableString spannableString = new SpannableString(strSubstring);
        RoomCreateInfo value = Jg().kl1().getValue();
        if (value != null && value.f5570J == 0) {
            i = R.style.__res_0x7f120313;
        } else {
            i = R.style.__res_0x7f120314;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(this.context, i), 0, chineseDurationString.length(), 17);
        textView.setText(spannableString);
        textView.setVisibility(0);
    }
}
