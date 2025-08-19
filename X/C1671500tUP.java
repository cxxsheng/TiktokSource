package X;

import Y.AOSubscribeS28S0301000_33;
import android.graphics.Bitmap;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.seekbar.SeekBarThumbPreviewPresenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tUP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671500tUP extends RecyclerView.ViewHolder {
    public final DuxImageView a;
    public final View b;
    public final DuxTextView c;
    public DataSource<CloseableReference<CloseableImage>> d;
    public CloseableReference<CloseableImage> e;
    public AbstractC1630430sQA<Bitmap> f;
    public int g;
    public final /* synthetic */ SeekBarThumbPreviewPresenter h;

    public final void h2(final int i, final C20081113aw c20081113aw) {
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS28S0301000_33(this, i, this.h, c20081113aw, 1)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.computation());
        AbstractC1630430sQA<Bitmap> abstractC1630430sQA = new AbstractC1630430sQA<Bitmap>() { // from class: X.0tUO
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object obj) {
                Bitmap t2 = (Bitmap) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                this.b.a.setImageBitmap(t2);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1671500tUP c1671500tUP = this.b;
                int i2 = c1671500tUP.g;
                if (i2 < 1) {
                    c1671500tUP.g = i2 + 1;
                    c1671500tUP.h2(i, c20081113aw);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getBitmap ");
                    sb.append(e.getMessage());
                    ALog.i("SeekBarThumbPreview", StringBuilderCache.release(sb));
                }
            }
        };
        observableSubscribeOn.subscribeWith(abstractC1630430sQA);
        this.f = abstractC1630430sQA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1671500tUP(SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter, View itemView, int i) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = seekBarThumbPreviewPresenter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.image_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = duxImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ddo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.deb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = duxTextView;
        if (i != 0) {
            if (i != 1) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                return;
            }
            duxImageView.getLayoutParams().width = SeekBarThumbPreviewPresenter.LJJIIJZLJL;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            duxTextView.setVisibility(0);
            return;
        }
        duxImageView.getLayoutParams().width = seekBarThumbPreviewPresenter.LJ / 2;
        duxImageView.setBackgroundDrawable(null);
    }
}
