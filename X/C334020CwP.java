package X;

import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import Y.AOSubscribeS30S1000000_7;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv4.voavhs.headgausee.HeadGaussItemView;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS133S1100000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334020CwP extends RecyclerView.Adapter<C334120CwZ> {
    public final Context a;
    public List<String> b;
    public final ConcurrentHashMap<String, Bitmap> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<String> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C334020CwP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = new ConcurrentHashMap<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final HeadGaussItemView headGaussItemView = new HeadGaussItemView(this.a);
        return new RecyclerView.ViewHolder(headGaussItemView) { // from class: X.0CwZ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(headGaussItemView);
                Intrinsics.checkNotNullParameter(headGaussItemView, "view");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        HeadGaussItemView headGaussItemView;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        if (view instanceof HeadGaussItemView) {
            headGaussItemView = (HeadGaussItemView) view;
        } else {
            headGaussItemView = null;
        }
        List<String> list = this.b;
        if (list == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null) {
            str = "";
        }
        Bitmap bitmap = this.c.get(str);
        if (bitmap != null) {
            if (headGaussItemView != null) {
                headGaussItemView.setImageBitmap(bitmap);
            }
        } else {
            if (headGaussItemView == null) {
                return;
            }
            ALambdaS133S1100000_7 aLambdaS133S1100000_7 = new ALambdaS133S1100000_7(this, str, 7);
            if (str.length() > 0) {
                Disposable disposableSubscribe = Observable.create(new AOSubscribeS30S1000000_7(str, 3)).subscribeOn(Schedulers.io()).observeOn(Schedulers.computation()).map(new AFunctionS441S0100000_7((Function1) new ALambdaS480S0200000_7(headGaussItemView, (HeadGaussItemView) aLambdaS133S1100000_7, (Function1<? super Bitmap, Unit>) 79), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(headGaussItemView, ReportExperiment.MASK_REPORT), 48));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C325090Ci0.LIZ(disposableSubscribe, headGaussItemView);
            } else {
                headGaussItemView.setImageBitmap(null);
                headGaussItemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F5F6F9"));
            }
        }
    }
}
