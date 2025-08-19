package X;

import Y.AConsumerS115S0100000_28;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.LiveCircleItem;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332970kgO extends RecyclerView.Adapter<C1332980kgP> {
    public final BehaviorSubject<LiveCircleItem> a;
    public final CompositeDisposable b;
    public final Function2<LiveCircleItem, C1332980kgP, Unit> c;
    public List<? extends LiveCircleItem> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends LiveCircleItem> list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C1332980kgP holder = (C1332980kgP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        Disposable disposable = holder.h;
        if (disposable != null) {
            holder.b.remove(disposable);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0647, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1332980kgP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        final C1332980kgP holder = (C1332980kgP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Disposable disposable = holder.h;
        if (disposable != null) {
            holder.b.remove(disposable);
        }
        List<? extends LiveCircleItem> list = this.d;
        if (list != null) {
            final LiveCircleItem liveCircleItem = list.get(i);
            final Function2<LiveCircleItem, C1332980kgP, Unit> onCircleSelect = this.c;
            Intrinsics.checkNotNullParameter(liveCircleItem, "liveCircleItem");
            Intrinsics.checkNotNullParameter(onCircleSelect, "onCircleSelect");
            LiveImageModel liveImageModel = liveCircleItem.circleCover;
            if (liveImageModel != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(liveImageModel.getUri(), liveImageModel.getUrlList()));
                lightenImageRequestBuilderLoad.callerId(String.valueOf(liveCircleItem.circleId));
                lightenImageRequestBuilderLoad.into(holder.c);
                lightenImageRequestBuilderLoad.display();
            }
            C0IED.LIZJ(holder.d, liveCircleItem.circleName);
            C0IED.LIZJ(holder.e, liveCircleItem.circleDesc);
            if (holder.a.hasValue() && Intrinsics.areEqual(holder.a.getValue(), liveCircleItem)) {
                z = true;
            } else {
                z = false;
            }
            holder.h2(z);
            holder.h = holder.a.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(holder, liveCircleItem, 13), 20));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.f, new DebounceOnClickListener() { // from class: X.0kgQ
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    if (!holder.a.hasValue() || !Intrinsics.areEqual(holder.a.getValue(), liveCircleItem)) {
                        onCircleSelect.invoke(liveCircleItem, holder);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1332970kgO(BehaviorSubject<LiveCircleItem> currentCircleSubject, CompositeDisposable compositeDisposable, Function2<? super LiveCircleItem, ? super C1332980kgP, Unit> onCircleSelect) {
        Intrinsics.checkNotNullParameter(currentCircleSubject, "currentCircleSubject");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(onCircleSelect, "onCircleSelect");
        this.a = currentCircleSubject;
        this.b = compositeDisposable;
        this.c = onCircleSelect;
    }
}
