package com.bytedance.android.live.messagewindow.framework.manager;

import X.AbstractC1636100sZJ;
import X.C1636070sZG;
import X.C1636090sZI;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.messagewindow.manager.IFloatingBannerManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BiPredicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FloatingBannerManager implements IFloatingBannerManager {
    public final DataCenter LIZ;
    public final HashMap<View, C1636090sZI> LIZIZ;
    public final FrameLayout LIZJ;

    @Override // com.bytedance.android.live.room.api.messagewindow.manager.IFloatingBannerManager
    public final ViewGroup LIZ() {
        return this.LIZJ;
    }

    public class PublicScreenPlaceholder extends AbstractC1636100sZJ {
        public final View LIZ;
        public final Disposable LIZIZ;
        public final /* synthetic */ FloatingBannerManager LIZJ;

        @Override // X.AbstractC1636100sZJ
        public final void LIZ() {
            this.LIZIZ.dispose();
        }

        public PublicScreenPlaceholder(FloatingBannerManager floatingBannerManager, View target) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.LIZJ = floatingBannerManager;
            this.LIZ = target;
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.connect(target.getId(), 1, 0, 1);
            constraintSet.connect(target.getId(), 2, 0, 2);
            constraintSet.connect(target.getId(), 4, 0, 4);
            ViewParent parent = target.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            constraintSet.applyTo((ConstraintLayout) parent);
            Observable<Unit> onGlobalLayoutObservable = RxUtilKt.getOnGlobalLayoutObservable(target, false);
            if (ViewCompat.isLaidOut(target)) {
                onGlobalLayoutObservable = onGlobalLayoutObservable.startWith((Observable<Unit>) Unit.INSTANCE);
            } else {
                target.getLeft();
            }
            Observable<Unit> observableDoOnNext = onGlobalLayoutObservable.doOnNext(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(floatingBannerManager, this, 12), 32));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            Observable observableAsObservable = RxUtilKt.asObservable(floatingBannerManager.LIZ, "cmd_data_interact_public_screen_height_change", true);
            final AFLambdaS443S0000000_30 aFLambdaS443S0000000_30 = AFLambdaS443S0000000_30.get$arr$(17);
            Observable observableDoOnNext2 = observableAsObservable.distinctUntilChanged(new BiPredicate(aFLambdaS443S0000000_30) { // from class: X.0sZM
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS443S0000000_30, "function");
                    this.LIZ = aFLambdaS443S0000000_30;
                }

                @Override // io.reactivex.functions.BiPredicate
                public final /* synthetic */ boolean test(Object obj, Object obj2) {
                    return ((Boolean) this.LIZ.invoke(obj, obj2)).booleanValue();
                }
            }).doOnNext(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(floatingBannerManager, this, 11), 32));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext2, "doOnNext(...)");
            final AFLambdaS445S0000000_32 aFLambdaS445S0000000_32 = AFLambdaS445S0000000_32.get$arr$(7);
            Disposable disposableSubscribe = Observable.combineLatest(observableDoOnNext, observableDoOnNext2, new BiFunction(aFLambdaS445S0000000_32) { // from class: X.0sZN
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS445S0000000_32, "function");
                    this.LIZ = aFLambdaS445S0000000_32;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            }).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 43), 32));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LIZIZ = disposableSubscribe;
        }

        public boolean LIZIZ(ConstraintLayout.LayoutParams lp, ViewGroup fullscreen, ViewGroup layerLayout, Rect publicScreenRectInLayer) {
            Intrinsics.checkNotNullParameter(lp, "lp");
            Intrinsics.checkNotNullParameter(fullscreen, "fullscreen");
            Intrinsics.checkNotNullParameter(layerLayout, "layerLayout");
            Intrinsics.checkNotNullParameter(publicScreenRectInLayer, "publicScreenRectInLayer");
            int height = layerLayout.getHeight() - publicScreenRectInLayer.bottom;
            int iHeight = publicScreenRectInLayer.height();
            if (((ViewGroup.MarginLayoutParams) lp).bottomMargin == height && ((ViewGroup.MarginLayoutParams) lp).height == iHeight) {
                return false;
            }
            ((ViewGroup.MarginLayoutParams) lp).bottomMargin = height;
            ((ViewGroup.MarginLayoutParams) lp).height = iHeight;
            return true;
        }
    }

    public static void LIZIZ(String str) {
        ALogger.i("FloatingBannerManager", str);
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.manager.IFloatingBannerManager
    public final void v5(View layerView) {
        Intrinsics.checkNotNullParameter(layerView, "layerView");
        if (!this.LIZIZ.containsKey(layerView)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadLayer ");
            sb.append(layerView);
            LIZIZ(StringBuilderCache.release(sb));
            this.LIZJ.addView(layerView, -1, -1);
            this.LIZIZ.put(layerView, new C1636090sZI(layerView));
        }
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.manager.IFloatingBannerManager
    public final void gj(View layerView) {
        Intrinsics.checkNotNullParameter(layerView, "layerView");
        C1636090sZI c1636090sZI = this.LIZIZ.get(layerView);
        if (c1636090sZI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unloadLayer ");
            sb.append(layerView);
            LIZIZ(StringBuilderCache.release(sb));
            Iterator it = ((ArrayList) c1636090sZI.LIZIZ).iterator();
            while (it.hasNext()) {
                ((AbstractC1636100sZJ) it.next()).LIZ();
            }
            ((ArrayList) c1636090sZI.LIZIZ).clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZJ, layerView);
        }
    }

    public FloatingBannerManager(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new FrameLayout(context);
    }

    @Override // com.bytedance.android.live.room.api.messagewindow.manager.IFloatingBannerManager
    public final void hj(View layerView, final View placeholderView, IFloatingBannerManager.Element reference) {
        PublicScreenPlaceholder publicScreenPlaceholder;
        Intrinsics.checkNotNullParameter(layerView, "layerView");
        Intrinsics.checkNotNullParameter(placeholderView, "placeholderView");
        Intrinsics.checkNotNullParameter(reference, "reference");
        C1636090sZI c1636090sZI = this.LIZIZ.get(layerView);
        if (c1636090sZI != null) {
            int i = C1636070sZG.LIZ[reference.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    publicScreenPlaceholder = new PublicScreenPlaceholder(this, placeholderView) { // from class: X.0sZL
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(this, placeholderView);
                            Intrinsics.checkNotNullParameter(placeholderView, "target");
                        }

                        @Override // com.bytedance.android.live.messagewindow.framework.manager.FloatingBannerManager.PublicScreenPlaceholder
                        public final boolean LIZIZ(ConstraintLayout.LayoutParams lp, ViewGroup fullscreen, ViewGroup layerLayout, Rect publicScreenRectInLayer) {
                            Intrinsics.checkNotNullParameter(lp, "lp");
                            Intrinsics.checkNotNullParameter(fullscreen, "fullscreen");
                            Intrinsics.checkNotNullParameter(layerLayout, "layerLayout");
                            Intrinsics.checkNotNullParameter(publicScreenRectInLayer, "publicScreenRectInLayer");
                            int height = layerLayout.getHeight() - publicScreenRectInLayer.top;
                            int iLIZ = (int) C06SV.LIZ(this.LIZ.getContext(), 22.0f);
                            if (((ViewGroup.MarginLayoutParams) lp).bottomMargin == height && ((ViewGroup.MarginLayoutParams) lp).height == iLIZ) {
                                return false;
                            }
                            ((ViewGroup.MarginLayoutParams) lp).bottomMargin = height;
                            ((ViewGroup.MarginLayoutParams) lp).height = iLIZ;
                            return true;
                        }
                    };
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                publicScreenPlaceholder = new PublicScreenPlaceholder(this, placeholderView);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPlaceholder ");
            sb.append(layerView);
            sb.append(' ');
            sb.append(publicScreenPlaceholder);
            LIZIZ(StringBuilderCache.release(sb));
            ((ArrayList) c1636090sZI.LIZIZ).add(publicScreenPlaceholder);
            return;
        }
        throw new IllegalStateException("layer is not loaded");
    }
}
