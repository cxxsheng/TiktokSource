package X;

import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.interaction.mention.experiment.MentionFeedOtherOpt;
import com.ss.android.ugc.aweme.interaction.mention.feed.util.MentionFeedKevaManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072970dv2 extends DetailFeedQPresenter<FeedParam> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1072970dv2(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    public final int T(String str) {
        String str2;
        int i;
        int iMeasureText = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        MentionFeedKevaManager mentionFeedKevaManager = new MentionFeedKevaManager();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (mentionFeedKevaManager.LIZ().contains(str2) && (i = mentionFeedKevaManager.LIZ().getInt(str2, 0)) > 0) {
            return i;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(UIUtils.dip2Px(getDetailFeedContext().getActivity(), 14.0f));
            iMeasureText = (int) textPaint.measureText(str);
        }
        if (str == null) {
            str = "";
        }
        if (mentionFeedKevaManager.LIZ().count() >= 20) {
            mentionFeedKevaManager.LIZ().clear();
        }
        mentionFeedKevaManager.LIZ().storeInt(str, iMeasureText);
        return iMeasureText;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        super.onFirstBind(qModel);
        getQuery().find(R.id.qqg).clickListener(new ACListenerS43S0100000_6(this, 516));
        getQuery().find(R.id.qqh).clickListener(new ACListenerS43S0100000_6(this, 517));
        ImageView imageView = (ImageView) getQuery().find(R.id.qqg).view();
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        U(R.drawable.__res_0x7f082ade, context, imageView);
        ImageView imageView2 = (ImageView) getQuery().find(R.id.qqh).view();
        Context context2 = imageView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        U(R.drawable.__res_0x7f082ccd, context2, imageView2);
        Query queryFind = getQuery().find(R.id.qqh);
        if (queryFind != null) {
            queryFind.visibility(8);
        }
        ((C1072910duw) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(getDetailFeedContext(), 648)).getValue()).a.observe(getDetailFeedContext().getActivity(), new C0BAZ(new ALambdaS908S0100000_24(this, 539)));
        ((C1072910duw) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(getDetailFeedContext(), 649)).getValue()).b.observe(getDetailFeedContext().getActivity(), new C0BAZ(new ALambdaS908S0100000_24(this, 540)));
        ((C1072910duw) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(getDetailFeedContext(), 650)).getValue()).h.observe(getDetailFeedContext().getActivity(), new C0BAZ(new ALambdaS908S0100000_24(this, 541)));
    }

    public static void U(int i, Context context, ImageView imageView) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            if (drawableMutate != null) {
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f062564));
                imageView.setImageDrawable(drawableMutate);
            }
        }
    }

    public final void V(C1072920dux c1072920dux, boolean z, Integer num) {
        String string;
        int i = 8;
        if (z && !((Boolean) MentionFeedOtherOpt.LIZ.getValue()).booleanValue()) {
            TextView textView = (TextView) getQuery().find(R.id.qq__res_0x7f0a6f0e).view();
            if (num != null && ((num.intValue() == 1 && c1072920dux != null && c1072920dux.LJII()) || (num.intValue() == 0 && c1072920dux != null && c1072920dux.LJII()))) {
                string = textView.getResources().getString(R.string.__res_0x7f11bc09);
            } else {
                string = textView.getResources().getString(R.string.__res_0x7f11bc08);
            }
            textView.setText(string);
            if (c1072920dux == null || !c1072920dux.LJII()) {
                i = 0;
            }
            textView.setVisibility(i);
            return;
        }
        getQuery().find(R.id.qq__res_0x7f0a6f0e).view().setVisibility(8);
    }

    public final String W(TextView textView, String str, int i) {
        String strSubstring = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String string = getDetailFeedContext().getActivity().getString(i, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int iT = T(string);
        Object parent = textView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        int width = ((View) parent).getWidth();
        if (width >= iT) {
            return string;
        }
        if (str != null) {
            strSubstring = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        FragmentActivity activity = getDetailFeedContext().getActivity();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strSubstring);
        sb.append("...");
        String string2 = activity.getString(i, StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        while (strSubstring.length() >= 3 && width < T(getDetailFeedContext().getActivity().getString(i, string2))) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            FragmentActivity activity2 = getDetailFeedContext().getActivity();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strSubstring);
            sb2.append("...");
            string2 = activity2.getString(i, StringBuilderCache.release(sb2));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        }
        return string2;
    }
}
