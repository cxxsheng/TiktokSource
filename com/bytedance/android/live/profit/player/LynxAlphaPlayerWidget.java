package com.bytedance.android.live.profit.player;

import X.C0QCC;
import X.C1608060rq5;
import X.C1621630sBy;
import X.C1635900sYz;
import X.InterfaceC1604640rkZ;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class LynxAlphaPlayerWidget extends LiveRecyclableWidget {
    public HybridCard a;
    public C1608060rq5 b;
    public final List<C1608060rq5> c = new ArrayList();
    public final CompositeDisposable d = new CompositeDisposable();
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f2d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.e.clear();
        Jg("widget unload", false);
    }

    public final boolean Ig() {
        HybridCard hybridCard = this.a;
        if (hybridCard == null || this.b != null || ((ArrayList) this.c).size() <= 0) {
            return false;
        }
        C1608060rq5 c1608060rq5 = (C1608060rq5) ((ArrayList) this.c).remove(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playing dress ");
        sb.append(c1608060rq5);
        ALogger.w("LynxAlphaPlayerWidget", StringBuilderCache.release(sb));
        this.d.clear();
        this.b = c1608060rq5;
        hybridCard.sendJsEvent("DressPlay", th(c1608060rq5));
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ALogger.d("LynxAlphaPlayerWidget", "onInit");
    }

    public final void Kg(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx container load failed: ");
        sb.append(str);
        Jg(StringBuilderCache.release(sb), true);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        PlayerService playerService;
        InterfaceC1604640rkZ interfaceC1604640rkZLJII = C1635900sYz.LJII();
        if ((interfaceC1604640rkZLJII instanceof PlayerService) && (playerService = (PlayerService) interfaceC1604640rkZLJII) != null) {
            RxUtilKt.LIZIZ(playerService.i.observeOn(AndroidSchedulers.mainThread()).doOnDispose(new AActionS592S0100000_32(playerService, 1)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 61), 48)), this.e);
        }
    }

    public final JSONObject th(C1608060rq5 c1608060rq5) throws JSONException {
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("_playId", c1608060rq5.LJII);
        pairArr[1] = TuplesKt.to("centerY", Float.valueOf(C1621630sBy.LJJIJ(this.contentView.getHeight()) - c1608060rq5.LIZLLL));
        pairArr[2] = TuplesKt.to("dressId", c1608060rq5.LIZ);
        JSONObject jSONObjectJson = UtilityKotlinExtentionsKt.json();
        Map<String, ITextPiece> map = c1608060rq5.LIZIZ;
        if (map != null) {
            for (Map.Entry<String, ITextPiece> entry : map.entrySet()) {
                jSONObjectJson.put(entry.getKey(), FastJSONObject.anyToJSONObject(GsonHelper.get(), entry.getValue()));
            }
        }
        pairArr[3] = TuplesKt.to("pieceValues", jSONObjectJson);
        pairArr[4] = TuplesKt.to("avatarThumb", c1608060rq5.LIZJ);
        return UtilityKotlinExtentionsKt.LJIILL(pairArr);
    }

    public final void Jg(String str, boolean z) {
        HybridCard hybridCard = this.a;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.a = null;
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        this.b = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanup with failure: ");
            sb.append(str);
            ALogger.e("LynxAlphaPlayerWidget", StringBuilderCache.release(sb));
            Iterator<C1608060rq5> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().LJI.invoke(new Throwable(str));
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cleanup: reason=");
            sb2.append(str);
            ALogger.w("LynxAlphaPlayerWidget", StringBuilderCache.release(sb2));
            Iterator<C1608060rq5> it2 = this.c.iterator();
            while (it2.hasNext()) {
                it2.next().LJFF.invoke();
            }
        }
        this.d.clear();
        ((ArrayList) this.c).clear();
    }

    public final void Lg(String str, boolean z) {
        Function1<Throwable, Unit> function1;
        Function0<Unit> function0;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play finish successfully, playingData=");
            sb.append(this.b);
            ALogger.w("LynxAlphaPlayerWidget", StringBuilderCache.release(sb));
            C1608060rq5 c1608060rq5 = this.b;
            if (c1608060rq5 != null && (function0 = c1608060rq5.LJFF) != null) {
                function0.invoke();
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("play failed, playingData=");
            sb2.append(this.b);
            sb2.append(", msg=");
            sb2.append(str);
            ALogger.e("LynxAlphaPlayerWidget", StringBuilderCache.release(sb2));
            C1608060rq5 c1608060rq52 = this.b;
            if (c1608060rq52 != null && (function1 = c1608060rq52.LJI) != null) {
                function1.invoke(new Throwable(str));
            }
        }
        this.b = null;
        if (!Ig()) {
            if (C0QCC.LIZ() > 0) {
                RxUtilKt.LIZIZ(Observable.timer(C0QCC.LIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 62), 48)), this.d);
            } else {
                if (C0QCC.LIZ() != 0) {
                    return;
                }
                Jg("cleanup timer", false);
            }
        }
    }
}
