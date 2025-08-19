package X;

import Y.ACListenerS0S0901000_2;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.settings.PlaylistVideoPublishingSettingsStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05LN, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05LN implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TextView a;
    public final /* synthetic */ SpannableString b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ ImageView d;
    public final /* synthetic */ View e;
    public final /* synthetic */ Function1<Boolean, Unit> f;
    public final /* synthetic */ ViewGroup g;
    public final /* synthetic */ SpannableString h;
    public final /* synthetic */ Function3<Integer, Integer, Boolean, Unit> i;
    public final /* synthetic */ int j;

    public C05LN(int i, SpannableString spannableString, SpannableString spannableString2, View view, ViewGroup viewGroup, ImageView imageView, TextView textView, DmtTextView dmtTextView, Function1 function1, Function3 function3) {
        this.a = textView;
        this.b = spannableString;
        this.c = dmtTextView;
        this.d = imageView;
        this.e = view;
        this.f = function1;
        this.g = viewGroup;
        this.h = spannableString2;
        this.i = function3;
        this.j = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int height = this.a.getHeight();
        C05LQ c05lq = C05LQ.LIZ;
        TextView textView = this.a;
        SpannableString spannableString = this.b;
        c05lq.getClass();
        Integer num = C05LQ.LIZ(textView, spannableString).LIZIZ;
        Intrinsics.checkNotNull(num);
        if (height == num.intValue()) {
            this.a.setText(this.b);
            this.c.setVisibility(8);
            this.d.setVisibility(8);
            return;
        }
        this.d.setSelected(true);
        TextView textView2 = this.c;
        ImageView imageView = this.d;
        View view = this.e;
        Function1<Boolean, Unit> function1 = this.f;
        ViewGroup viewGroup = this.g;
        TextView textView3 = this.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS0S0901000_2(this.j, this.h, this.b, view, viewGroup, imageView, textView3, textView2, function1, this.i, 0));
        ImageView imageView2 = this.d;
        View view2 = this.e;
        Function1<Boolean, Unit> function12 = this.f;
        ViewGroup viewGroup2 = this.g;
        TextView textView4 = this.a;
        SpannableString spannableString2 = this.h;
        SpannableString spannableString3 = this.b;
        Function3<Integer, Integer, Boolean, Unit> function3 = this.i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS0S0901000_2(this.j, spannableString2, spannableString3, view2, viewGroup2, imageView2, textView4, this.c, function12, function3, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.view.View] */
    public static final void LIZ(int i, SpannableString spannableString, SpannableString spannableString2, View view, ViewGroup viewGroup, ImageView imageView, TextView textView, TextView textView2, Function1 function1, Function3 function3) {
        Integer numValueOf;
        int i2;
        Object second;
        boolean zIsSelected = imageView.isSelected();
        Integer numValueOf2 = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getHeight());
        } else {
            numValueOf = null;
        }
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zIsSelected));
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (!zIsSelected) {
            textView.setText(spannableString.toString());
            PlaylistVideoPublishingSettingsStruct playlistVideoPublishingSettingsStruct = C2199431Avq.LIZ;
            imageView.setRotation(0.0f);
            marginLayoutParams.topMargin = (int) imageView.getResources().getDimension(R.dimen.__res_0x7f07075a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
        } else {
            textView.setText(spannableString2.toString());
            PlaylistVideoPublishingSettingsStruct playlistVideoPublishingSettingsStruct2 = C2199431Avq.LIZ;
            imageView.setRotation(180.0f);
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(imageView.getContext(), 0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
        }
        if (function3 != null) {
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                numValueOf2 = Integer.valueOf(view.getMeasuredHeight());
            }
            Pair pair = TuplesKt.to(numValueOf, numValueOf2);
            Object first = pair.getFirst();
            if (first != null && (second = pair.getSecond()) != null) {
                function3.invoke(Integer.valueOf(((Number) first).intValue()), Integer.valueOf(((Number) second).intValue()), Boolean.valueOf(zIsSelected));
            }
        }
        Context context = textView.getContext();
        if (zIsSelected) {
            i2 = R.string.__res_0x7f11314c;
        } else {
            i2 = R.string.__res_0x7f112c77;
        }
        textView2.setText(context.getString(i2));
        imageView.setSelected(!zIsSelected);
        imageView.setContentDescription(textView2.getText());
        if (!zIsSelected) {
            while ((viewGroup instanceof View) && (viewGroup.getParent() instanceof View)) {
                Object parent = viewGroup.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                viewGroup = (View) parent;
                if (viewGroup instanceof ScrollableLayout) {
                    break;
                }
            }
            if (viewGroup instanceof ScrollableLayout) {
                ((ScrollableLayout) viewGroup).scrollTo(0, 0);
            }
        }
    }
}
