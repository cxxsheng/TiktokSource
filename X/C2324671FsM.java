package X;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomTrackEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.expend.ExpendSpan;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324671FsM extends AbstractC2294651El2<C2325751Fu6, C2324721FsR> {
    public final ShoppingGuideViewModel LIZ;
    public final Set<String> LIZIZ = new LinkedHashSet();

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 101;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 101;
    }

    public C2324671FsM(ShoppingGuideViewModel shoppingGuideViewModel) {
        this.LIZ = shoppingGuideViewModel;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1FsR] */
    @Override // X.AbstractC2294651El2
    public final C2324721FsR LIZJ(ViewGroup parent) throws Throwable {
        Activity activity;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final View viewLIZIZ = C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d078b, context2, parent);
        return new AbstractC2324261Frh<C2325751Fu6>(this, viewLIZIZ) { // from class: X.1FsR
            public final TextView d;
            public final FrameLayout e;
            public boolean f;
            public boolean g;
            public final /* synthetic */ C2324671FsM h;

            @Override // X.AbstractC2324271Fri
            public final View i2() {
                return this.e;
            }

            @Override // X.AbstractC2324261Frh, X.AbstractC2294591Ekw
            public final void onDetached() {
                super.onDetached();
                if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                    ALog.i("llm_shopping_guide", "ReceiveMsgViewBinder#onDetached");
                }
                this.g = false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2324261Frh, X.AbstractC2294591Ekw
            public final void LLJILJIL() {
                super.LLJILJIL();
                if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                    ALog.i("llm_shopping_guide", "ReceiveMsgViewBinder#onAttached");
                }
                C2325751Fu6 c2325751Fu6 = (C2325751Fu6) this.b;
                if (c2325751Fu6 == null) {
                    return;
                }
                TextView textView = this.d;
                if (textView != null) {
                    C2322421Foj.LIZLLL(textView, this.h.LIZ, c2325751Fu6.LJI);
                }
                this.g = true;
                l2(c2325751Fu6.LJI);
            }

            public final void k2(boolean z) {
                if (this.f == z) {
                    return;
                }
                if (z) {
                    ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams2 = this.e.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams2);
                    }
                }
                this.f = z;
            }

            @Override // X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
            public final void onBind(Object obj) {
                boolean z;
                C2325751Fu6 data = (C2325751Fu6) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                super.onBind(data);
                if (data.LIZIZ && data.LIZJ) {
                    z = false;
                } else {
                    z = true;
                }
                k2(z);
                TextView textView = this.d;
                if (textView != null) {
                    C2322421Foj.LIZLLL(textView, this.h.LIZ, data.LJI);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void l2(SpannableStringBuilder spannableStringBuilder) {
                C2325751Fu6 c2325751Fu6;
                C2324921Fsl c2324921Fsl;
                C2324911Fsk c2324911Fsk;
                if (!this.g || (c2325751Fu6 = (C2325751Fu6) this.b) == null || (c2324921Fsl = c2325751Fu6.LJFF) == null || (c2324911Fsk = c2324921Fsl.LIZ) == null || spannableStringBuilder == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c2324911Fsk.LIZIZ);
                sb.append("_text_show_");
                sb.append(c2325751Fu6.LJIIIIZZ);
                String strRelease = StringBuilderCache.release(sb);
                if (!this.h.LIZIZ.contains(strRelease)) {
                    EcomTrackEvent ecomTrackEvent = new EcomTrackEvent("receive_llm_text_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("card_id", c2325751Fu6.LJIIIIZZ)), c2324911Fsk);
                    ShoppingGuideViewModel shoppingGuideViewModel = this.h.LIZ;
                    this.itemView.getContext();
                    ecomTrackEvent.LIZJ(shoppingGuideViewModel, null, null);
                    this.h.LIZIZ.add(strRelease);
                }
                Object[] objArr = (ExpendSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ExpendSpan.class);
                if (objArr != null) {
                    C2324671FsM c2324671FsM = this.h;
                    for (Object obj : objArr) {
                        int spanStart = spannableStringBuilder.getSpanStart(obj);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(c2324911Fsk.LIZIZ);
                        sb2.append("_expend_");
                        sb2.append(spanStart);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        if (!c2324671FsM.LIZIZ.contains(strRelease2)) {
                            c2324671FsM.LIZIZ.add(strRelease2);
                            j2(null, "button", "watch_all", c2325751Fu6);
                        }
                    }
                }
                C2326641FvX[] c2326641FvXArr = (C2326641FvX[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C2326641FvX.class);
                if (c2326641FvXArr != null) {
                    C2324671FsM c2324671FsM2 = this.h;
                    for (C2326641FvX c2326641FvX : c2326641FvXArr) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(c2326641FvX);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(c2324911Fsk.LIZIZ);
                        sb3.append("_search_");
                        sb3.append(spanStart2);
                        String strRelease3 = StringBuilderCache.release(sb3);
                        if (!c2324671FsM2.LIZIZ.contains(strRelease3)) {
                            c2324671FsM2.LIZIZ.add(strRelease3);
                            j2(C1027800ckB.LIZ(c2324911Fsk.LJ, c2324911Fsk.LIZLLL, c2324911Fsk.LJI, c2324911Fsk.LIZ, c2324911Fsk.LIZIZ), "blue_word", c2326641FvX.b, c2325751Fu6);
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewLIZIZ, this.LIZ);
                Intrinsics.checkNotNullParameter(viewLIZIZ, "itemView");
                this.h = this;
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._23n_res_0x7f0abcb7);
                this.d = textView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.gm_);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.e = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (textView != null) {
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
                this.f = true;
            }

            @Override // X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
            public final void h2(Object obj, List payloads) {
                boolean z;
                C2325751Fu6 data = (C2325751Fu6) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                super.h2(data, payloads);
                if (data.LIZIZ && data.LIZJ) {
                    z = false;
                } else {
                    z = true;
                }
                k2(z);
                TextView textView = this.d;
                if (textView != null) {
                    C2322421Foj.LIZLLL(textView, this.h.LIZ, data.LJI);
                }
                l2(data.LJI);
            }

            public final void j2(String str, String str2, String str3, C2325751Fu6 c2325751Fu6) {
                C2324911Fsk c2324911Fsk;
                EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
                C2324671FsM c2324671FsM = this.h;
                ecomModuleViewEvent.LJIIJJI = str;
                C2324921Fsl c2324921Fsl = c2325751Fu6.LJFF;
                if (c2324921Fsl != null) {
                    c2324911Fsk = c2324921Fsl.LIZ;
                } else {
                    c2324911Fsk = null;
                }
                ecomModuleViewEvent.LJIILIIL = c2324911Fsk;
                ecomModuleViewEvent.LJFF = str3;
                ecomModuleViewEvent.LJ = str2;
                ShoppingGuideViewModel shoppingGuideViewModel = c2324671FsM.LIZ;
                this.itemView.getContext();
                ecomModuleViewEvent.LIZJ(shoppingGuideViewModel, null, null);
            }
        };
    }
}
