package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultItemType;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04FJ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04FJ extends C04FK {
    public static final int c = C357840Dtj.LIZIZ(4);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04FJ(Context context) {
        super(null, new C041N(context), WindowSearchResultItemType.RECOMMEND_NOTICE);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C04FK
    public final void h2(C04FM vo) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        Intrinsics.checkNotNullParameter(vo, "vo");
        View view = this.b;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.window.shop.search.recyclerview.holder.WindowRecommendedNoticeHolder.WindowNoticeView");
        C041N c041n = (C041N) view;
        C04FL c04fl = (C04FL) vo;
        boolean z = c04fl.LIZIZ;
        int i2 = 8;
        AnonymousClass0407 anonymousClass0407 = null;
        if (c04fl.LIZJ) {
            C04FI c04fi = c041n.a;
            if (c04fi != null) {
                TextView textView = c04fi.getTextView();
                if (z) {
                    i = R.string.__res_0x7f1118aa;
                } else {
                    i = R.string.__res_0x7f1118a9;
                }
                textView.setText(i);
                SimpleDraweeView imageView = c04fi.getImageView();
                if (z) {
                    i2 = 0;
                }
                imageView.setVisibility(i2);
            }
            C04FI c04fi2 = c041n.a;
            if (c04fi2 != null) {
                c04fi2.setVisibility(0);
            }
        } else {
            C04FI c04fi3 = c041n.a;
            if (c04fi3 != null) {
                c04fi3.setVisibility(8);
            }
            AnonymousClass0407 anonymousClass04072 = c041n.b;
            if (anonymousClass04072 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("productTopBanner");
                anonymousClass04072 = null;
            }
            ViewGroup.LayoutParams layoutParams = anonymousClass04072.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = C357840Dtj.LIZIZ(16);
            }
        }
        AnonymousClass0407 anonymousClass04073 = c041n.b;
        if (anonymousClass04073 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productTopBanner");
        } else {
            anonymousClass0407 = anonymousClass04073;
        }
        anonymousClass0407.getTextView().setText(R.string.__res_0x7f1129a1);
    }
}
