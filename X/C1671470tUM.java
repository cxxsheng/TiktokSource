package X;

import Y.AOSubscribeS28S0301000_33;
import android.graphics.Bitmap;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.seekbar.FeedPauseModeThumbPresenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tUM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671470tUM extends RecyclerView.ViewHolder {
    public final RoundImageView a;
    public DataSource<CloseableReference<CloseableImage>> b;
    public CloseableReference<CloseableImage> c;
    public AbstractC1630430sQA<Bitmap> d;
    public int e;
    public final /* synthetic */ FeedPauseModeThumbPresenter f;

    public final void h2(final int i, final C20081113aw c20081113aw) {
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS28S0301000_33(this, i, this.f, c20081113aw, 0)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.computation());
        AbstractC1630430sQA<Bitmap> abstractC1630430sQA = new AbstractC1630430sQA<Bitmap>() { // from class: X.0tUN
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object obj) {
                Bitmap t2 = (Bitmap) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (!t2.isRecycled()) {
                    this.b.a.setImageBitmap(t2);
                }
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1671470tUM c1671470tUM = this.b;
                int i2 = c1671470tUM.e;
                if (i2 < 1) {
                    c1671470tUM.e = i2 + 1;
                    c1671470tUM.h2(i, c20081113aw);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getBitmap ");
                    sb.append(e.getMessage());
                    ALog.i("SeekBarThumbPreview", StringBuilderCache.release(sb));
                }
            }
        };
        observableSubscribeOn.subscribeWith(abstractC1630430sQA);
        this.d = abstractC1630430sQA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1671470tUM(FeedPauseModeThumbPresenter feedPauseModeThumbPresenter, View itemView, int i) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = feedPauseModeThumbPresenter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.image_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RoundImageView roundImageView = (RoundImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = roundImageView;
        if (i == 0) {
            roundImageView.getLayoutParams().width = feedPauseModeThumbPresenter.LJIIL;
            roundImageView.setBackgroundDrawable(null);
        }
    }
}
