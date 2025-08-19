package X;

import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeRequest;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S1110000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AW9, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AW9 extends ViewModel {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4580m = 0;
    public Aweme c;
    public int i;
    public final NextLiveData<AbstractC2184831AVy> a = new NextLiveData<>();
    public final NextLiveData<Long> b = new NextLiveData<>();
    public String d = "";
    public String e = "";
    public String f = "comment_button";
    public String g = "";
    public String h = "";
    public String j = "";
    public String k = "0";
    public final List<Disposable> l = new ArrayList();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Iterator<Disposable> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
    }

    public final void Yk1(String aid, String itemToken, String itemRecordToken, boolean z) {
        boolean z2;
        String str;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(itemToken, "itemToken");
        Intrinsics.checkNotNullParameter(itemRecordToken, "itemRecordToken");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGoldLikeList isAwemeNull:");
        int i = 0;
        if (this.c == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", aid:");
        sb.append(aid);
        sb.append(" pageNum:");
        sb.append(this.i);
        C779860Ubl.LIZJ("GoldLikeViewModel", StringBuilderCache.release(sb));
        GoldLikeRequest goldLikeRequest = C1AWS.LIZ;
        if (z) {
            str = this.k;
            i = this.i;
        } else {
            str = "0";
        }
        Disposable disposableSubscribe = C1AWS.LIZ(aid, itemToken, str, i, this.h, itemRecordToken).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS24S1110000_46(this, z, aid, 2), 139), new AConsumerS115S0100000_28((Function1) new ALambdaS24S1110000_46(this, z, aid, 3), 139));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((ArrayList) this.l).add(disposableSubscribe);
    }
}
