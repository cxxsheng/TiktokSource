package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.book.book.detail.LearningBookDetailDataExtension;
import com.bytedance.ies.ugc.aweme.book.book.utils.VideoBookDetailFeedParam;
import com.bytedance.ies.ugc.aweme.book.model.BookStruct;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10Ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19256810Ff implements QIPresenter {
    public final IDetailFeedContext<VideoBookDetailFeedParam> a;
    public boolean b;
    public View c;
    public String d;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        this.b = false;
        View view = this.c;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
    }

    public C19256810Ff(IDetailFeedContext<VideoBookDetailFeedParam> detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailFeedContext;
        this.d = "";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, final View view, QUIManager qUIManager) {
        Aweme aweme;
        long j;
        DetailAwemeQModel detailAwemeQModel;
        Intrinsics.checkNotNullParameter(view, "view");
        String title = null;
        if ((qModel instanceof DetailAwemeQModel) && (detailAwemeQModel = (DetailAwemeQModel) qModel) != null) {
            aweme = detailAwemeQModel.getAweme();
        } else {
            aweme = null;
        }
        LearningBookDetailDataExtension.Companion.getClass();
        final Triple<BookStruct, String, String> triple = LearningBookDetailDataExtension.awemeToBookMap.get(aweme);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oky);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (triple == null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ok1);
        final TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ok4);
        final TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ok5);
        String str = this.d;
        BookStruct first = triple.getFirst();
        if (first != null) {
            title = first.getTitle();
        }
        if ((!Intrinsics.areEqual(str, title)) && StringUtilsKt.isNonNullOrEmpty(this.d)) {
            C03ZF.LIZ(view, true, 0L, false, null, null, 26);
        }
        Runnable runnable = new Runnable() { // from class: X.10Fg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String title2;
                String title3;
                TextView textView4 = textView;
                BookStruct first2 = triple.getFirst();
                Float doubanScore = null;
                if (first2 != null) {
                    title2 = first2.getTitle();
                } else {
                    title2 = null;
                }
                textView4.setText(title2);
                C19256810Ff c19256810Ff = this;
                BookStruct first3 = triple.getFirst();
                if (first3 != null) {
                    title3 = first3.getTitle();
                } else {
                    title3 = null;
                }
                c19256810Ff.d = title3;
                TextView textView5 = textView2;
                BookStruct first4 = triple.getFirst();
                if (first4 != null) {
                    doubanScore = first4.getDoubanScore();
                }
                textView5.setText(String.valueOf(doubanScore));
                textView3.setText(view.getContext().getText(R.string.__res_0x7f11503d));
                View view2 = this.c;
                if (view2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
                C03ZF.LIZ(view, false, 0L, false, null, null, 26);
            }
        };
        String str2 = this.d;
        if (str2 != null && str2.length() != 0) {
            j = 600;
        } else {
            j = 0;
        }
        TimonTransmit.android_view_View_postDelayed(view, runnable, j);
        this.b = true;
    }
}
