package X;

import Y.AOSubscribeS193S0300000_9;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UrlModel;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FPE, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FPE extends C1FPS {
    public final SmartImageView B;
    public final SmartImageView C;

    public void LJIILJJIL(LightenImageRequestBuilder builer) {
        Intrinsics.checkNotNullParameter(builer, "builer");
    }

    @Override // X.C1FPM
    public void LJ(C1FPG resConfigure, InterfaceC2310391FOw interfaceC2310391FOw) {
        Intrinsics.checkNotNullParameter(resConfigure, "resConfigure");
        UrlModel urlModel = resConfigure.LJII;
        UrlModel urlModel2 = resConfigure.LJIIIIZZ;
        if (urlModel != null && urlModel2 != null) {
            Observable<String> observableLJIILL = LJIILL(this.B, urlModel);
            Observable<String> observableLJIILL2 = LJIILL(this.C, urlModel2);
            if (observableLJIILL != null && observableLJIILL2 != null) {
                Observable.zip(observableLJIILL, observableLJIILL2, new BiFunction() { // from class: X.06t6
                    @Override // io.reactivex.functions.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        String t1 = (String) obj;
                        String t2 = (String) obj2;
                        Intrinsics.checkNotNullParameter(t1, "t1");
                        Intrinsics.checkNotNullParameter(t2, "t2");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(t1);
                        sb.append(t2);
                        return StringBuilderCache.release(sb);
                    }
                }).subscribe(new Observer<String>() { // from class: X.1FOx
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        Function0<Unit> function0 = this.a.g.LJ;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        CampaignLogger.INSTANCE.e("newpendant", "PNG或者WEBP格式资源加载失败了");
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(String t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        this.a.p = true;
                        Function0<Unit> function0 = this.a.g.LIZLLL;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                });
                this.B.getDrawable().setVisible(true, false);
                this.C.getDrawable().setVisible(true, false);
            }
        }
    }

    public final Observable<String> LJIILL(SmartImageView smartImageView, UrlModel urlModel) {
        com.ss.android.ugc.aweme.base.model.UrlModel urlModel2 = new com.ss.android.ugc.aweme.base.model.UrlModel();
        try {
            urlModel2.setUri(urlModel.getUri());
            urlModel2.setUrlList(urlModel.getUrlList());
            Observable<String> observableRetry = Observable.create(new AOSubscribeS193S0300000_9(urlModel2, this, smartImageView, 0)).retry(3L);
            Intrinsics.checkNotNullExpressionValue(observableRetry, "retry(...)");
            return observableRetry;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.v.low6", "loimvres2ob", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FPE(Context context, View content, SmartImageView bigImageView, SmartImageView smallImageView, View closeBtn, View capsule, C1FPX configure) {
        super(context, content, bigImageView, smallImageView, closeBtn, capsule, configure);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(bigImageView, "bigImageView");
        Intrinsics.checkNotNullParameter(smallImageView, "smallImageView");
        Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
        Intrinsics.checkNotNullParameter(capsule, "capsule");
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.B = bigImageView;
        this.C = smallImageView;
    }
}
