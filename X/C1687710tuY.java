package X;

import Y.ACListenerS14S0300000_13;
import Y.ATListenerS453S0200000_33;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0tuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687710tuY extends NormalVideoCardHolder {

    /* renamed from: t, reason: collision with root package name */
    public MLChannelStaticCardModel f3647t;
    public final int u;
    public Observer<BreakPointUpdate> v;

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder, com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() {
        super.i2();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.v;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.v = null;
    }

    public final void C2(AvailableWindowSize availableWindowSize) {
        float f;
        final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c5_);
        if (textView != null) {
            float width = availableWindowSize.getWidth();
            float fontScale = LargeFontModeService.LIZ().getFontMode().getFontScale();
            if (width >= BreakPointClass.LJIIJ.LIZ) {
                f = 17.0f;
            } else {
                f = 14.0f;
            }
            textView.setTextSize(1, fontScale * f);
            if (C2384211IEu.LIZIZ.LJIIIZ()) {
                TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0tuZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        textView.setLines(Math.min(Math.max(textView.getHeight() / this.u, 1), 3));
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder
    public final void z2(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.z2(aweme, textView);
        DuxWindowAdaptManager.INSTANCE.getClass();
        C2(DuxWindowAdaptManager.LJI(null));
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final void j2(View itemView, MLChannelStaticCardModel model) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(model, "model");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rgc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C10731041m c10731041m = new C10731041m(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10731041m, R.id.cm9), new ACListenerS14S0300000_13(this, model, itemView, 17));
        C21331418Td.LIZIZ("addDeletedMaskLayer");
        if ((itemView instanceof ViewGroup) && (viewGroup = (ViewGroup) itemView) != null) {
            viewGroup.addView(c10731041m, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder, com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final void r2(MLChannelStaticCardModel model, View itemView, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.r2(model, itemView, i);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Fragment fragment = this.i;
        if (!(fragment instanceof LifecycleOwner)) {
            fragment = null;
        }
        BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) fragment);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0tua
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                this.a.C2(windowSizeWithPageSize.getPageSize());
            }
        };
        duxWindowAdaptManager.getClass();
        this.v = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1687710tuY(View itemView, Fragment fragment, C0M4N c0m4n, IC2DisplayListener mDisplayListener) {
        super(itemView, fragment, c0m4n, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final void o2(MLChannelStaticCardModel model, View itemView, C2FeedPayloads c2FeedPayloads, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f3647t = model;
        if (c2FeedPayloads != null) {
            u2(model, itemView, c2FeedPayloads);
            return;
        }
        r2(model, itemView, i);
        s2(model, itemView);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS453S0200000_33(this, itemView, 3));
    }
}
