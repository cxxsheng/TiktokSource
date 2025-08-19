package com.bytedance.android.live.broadcast.viewmodel;

import X.C1637570sbg;
import X.C368340EPl;
import X.C941030aUE;
import X.C945080aal;
import X.C967580bB3;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.broadcast.api.BroadcastStarGraphApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class StarGraphViewModel extends ViewModel {
    public static final /* synthetic */ int k = 0;
    public final BroadcastStarGraphApi a;
    public final boolean b;
    public final Lazy c;
    public final MutableLiveData<C967580bB3> d;
    public final MutableLiveData<Throwable> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData<String> i;
    public final MutableLiveData<String> j;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((CompositeDisposable) this.c.getValue()).clear();
    }

    public final Observable<C967580bB3> Yk1(String str) {
        Observable<C941030aUE<C967580bB3>> anchorStarStatusRequest = this.a.getAnchorStarStatusRequest(str, LiveRoomMode.Screenshot.getValue());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<C967580bB3> map = anchorStarStatusRequest.compose(new C945080aal()).map(new AFunctionS456S0100000_23(AFLambdaS402S0000000_43.get$arr$(16), 0));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final void Zk1(String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        RxUtilKt.LIZIZ(Yk1(anchorId).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 3), 1), new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 4), 1)), (CompositeDisposable) this.c.getValue());
    }

    public StarGraphViewModel(BroadcastStarGraphApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.a = api;
        this.b = true;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(7));
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
    }

    public static void bl1(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema: ");
        sb.append(str);
        ALogger.i("StarGraphViewModel", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(new UrlBuilder(str).build());
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(context, uri);
                return;
            }
            return;
        }
        ALogger.e("StarGraphViewModel", "url is empty");
    }

    public final void al1(final Context ctx, final String anchorId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        final boolean z = true;
        RxUtilKt.LIZIZ(Yk1(anchorId).subscribe(new AConsumerS110S0100000_23((Function1) new Function1<C967580bB3, Unit>() { // from class: com.bytedance.android.live.broadcast.viewmodel.StarGraphViewModel$openUrl$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C967580bB3 c967580bB3) {
                int iLIZLLL;
                String strLIZLLL;
                C967580bB3 c967580bB32 = c967580bB3;
                if (this.this$0.b && c967580bB32.LIZIZ() != null) {
                    C368340EPl c368340EPlLIZIZ = c967580bB32.LIZIZ();
                    if (c368340EPlLIZIZ != null && (strLIZLLL = c368340EPlLIZIZ.LIZLLL()) != null) {
                        StarGraphViewModel starGraphViewModel = this.this$0;
                        Context context = ctx;
                        starGraphViewModel.getClass();
                        StarGraphViewModel.bl1(context, strLIZLLL);
                    }
                } else {
                    StarGraphViewModel starGraphViewModel2 = this.this$0;
                    Context context2 = ctx;
                    String strLIZJ = c967580bB32.LIZ().LIZJ();
                    starGraphViewModel2.getClass();
                    StarGraphViewModel.bl1(context2, strLIZJ);
                    if (z) {
                        StarGraphViewModel starGraphViewModel3 = this.this$0;
                        String anchorId2 = anchorId;
                        List<String> tasks = c967580bB32.LJ();
                        starGraphViewModel3.getClass();
                        Intrinsics.checkNotNullParameter(anchorId2, "anchorId");
                        Intrinsics.checkNotNullParameter(tasks, "tasks");
                        BroadcastStarGraphApi broadcastStarGraphApi = starGraphViewModel3.a;
                        C967580bB3 value = starGraphViewModel3.d.getValue();
                        if (value != null) {
                            iLIZLLL = value.LIZLLL();
                        } else {
                            iLIZLLL = 0;
                        }
                        Observable<C941030aUE<Object>> anchorStarOpenRequest = broadcastStarGraphApi.setAnchorStarOpenRequest(anchorId2, 2, iLIZLLL, tasks, LiveRoomMode.Screenshot.getValue());
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        ((CompositeDisposable) starGraphViewModel3.c.getValue()).add(anchorStarOpenRequest.compose(new C945080aal()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS388S0000000_30.get$arr$(81), 1), new AConsumerS110S0100000_23((Function1) AFLambdaS369S0000000_15.get$arr$(30), 1)));
                    }
                }
                return Unit.INSTANCE;
            }
        }, 1), new AConsumerS110S0100000_23((Function1) AFLambdaS369S0000000_15.get$arr$(29), 1)), (CompositeDisposable) this.c.getValue());
    }
}
