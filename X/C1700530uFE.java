package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Job;

/* renamed from: X.0uFE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700530uFE extends C2ItemViewHolder {
    public final View h;
    public final Fragment i;
    public final C1B52 j;
    public InterfaceC1700550uFG k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final PadMLVideoChannelOutFlowRepository f3659m;
    public Job n;
    public boolean o;
    public View p;
    public View q;
    public boolean r;

    public final void j2(boolean z) throws Throwable {
        ViewGroup viewGroup;
        View view = this.h;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            boolean z2 = false;
            if (this.p == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d25fd, viewGroup, false);
                this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            View view2 = this.p;
            if (view2 != null) {
                if (z) {
                    View view3 = this.q;
                    if (view3 != null) {
                        ViewExtensionsKt.LJIIIIZZ(view3);
                    }
                    ViewExtensionsKt.makeGone(view2);
                    return;
                }
                View view4 = this.q;
                if (view4 != null) {
                    ViewExtensionsKt.makeGone(view4);
                }
                ViewExtensionsKt.LJIIIIZZ(view2);
                if (this.h.getHeight() >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 230, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                    z2 = true;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._01__res_0x7f0aafeb);
                if (z2) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                } else {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                if (this.j.bl1() != MLVideoChannelType.PAD_LONG_VIDEO_FEED_DRAWER_PAGE) {
                    return;
                }
                View view5 = this.p;
                if (view5 != null) {
                    view5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B2000000"));
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.title);
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.desc);
                if (textView2 != null) {
                    textView2.setTextColor(-1);
                }
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uqu);
                if (textView3 == null) {
                    return;
                }
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1700530uFE(View itemView, IC2DisplayListener mDisplayListener, Fragment fragment, C0M4N c0m4n, C1B52 viewModel) {
        super(itemView, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.h = itemView;
        this.i = fragment;
        this.j = viewModel;
        QUIManager qUIManager = new QUIManager();
        DVideoContainerModule dVideoContainerModuleLIZ = C1684950tq6.LIZ(c0m4n, itemView);
        this.f3659m = new PadMLVideoChannelOutFlowRepository(viewModel.bl1());
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(dVideoContainerModuleLIZ, context, fragment);
    }
}
