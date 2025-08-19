package com.bytedance.android.live.profit.lottery;

import X.AbstractC21070617Qv;
import X.C07VH;
import X.C0PBC;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1621630sBy;
import X.C1627830sLy;
import X.C1634600sWt;
import X.C1634620sWv;
import X.C17OW;
import X.C17R1;
import X.C17RP;
import X.C17RX;
import X.C17S1;
import X.C20936016pX;
import X.C21070117Qq;
import X.C21070517Qu;
import X.C21070717Qw;
import X.C21071117Ra;
import X.C21071417Rd;
import X.C21071917Ri;
import X.C21072017Rj;
import X.C21072417Rn;
import X.C21072517Ro;
import X.C21072717Rq;
import X.InterfaceC1616790s4A;
import X.InterfaceC1628150sMU;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC21071517Re;
import Y.AConsumerS130S0100000_43;
import android.animation.ObjectAnimator;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.StateBuffer;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.util.ProfitUtilsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.sti.RevStiElementType;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS16S0401000_32;
import kotlin.jvm.internal.ALambdaS6S0501000_43;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public final class LotteryIconModel extends C17S1<AbstractC21070617Qv> implements C07VH {
    public final LotteryScope f;
    public final C21070117Qq g;
    public final LotteryViewModel h;
    public final InterfaceC1628150sMU i;
    public final InterfaceC1642330sjM j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f6050m;
    public C17RP n;
    public boolean o;
    public boolean p;
    public final BehaviorSubject<C21072017Rj> q;
    public final BehaviorSubject<Boolean> r;
    public final StateBuffer<AbstractC21070617Qv> s;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17S1, com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void LIZIZ() {
        C17RP c17rp = this.n;
        if (c17rp != null) {
            c17rp.LIZLLL();
        }
        this.o = true;
    }

    @Override // X.C07VH
    public final void onStart() {
        this.i.OF0(LotteryIconModel.class, new ALambdaS874S0100000_43(this, 37));
    }

    @Override // X.C17S1, com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void onDestroy() {
        this.n = null;
        this.j.getDataCenter().lambda$put$1("data_lottery_interest_count", 0L);
        LinkedHashMap<String, String> linkedHashMap = LotteryTraceMonitor.LIZ;
        if (linkedHashMap != null) {
            Intrinsics.checkNotNull(linkedHashMap);
            if (linkedHashMap.size() > 0) {
                linkedHashMap.clear();
            }
        }
    }

    @Override // X.C17S1
    public final void LJJII() {
        Disposable disposableSubscribe = this.s.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 163), 119));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIJI(disposableSubscribe);
        C0PBC.LIZJ(this.h.e).subscribe(this.s);
        LotteryViewModel lotteryViewModel = this.h;
        Disposable disposableSubscribe2 = C0PBC.LIZJ(lotteryViewModel.g).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 165), 119));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        LJIJI(disposableSubscribe2);
        Disposable disposableSubscribe3 = C0PBC.LIZJ(lotteryViewModel.i).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 166), 119));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        LJIJI(disposableSubscribe3);
        Disposable disposableSubscribe4 = this.r.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 167), 119));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
        LJIJI(disposableSubscribe4);
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void onClick() {
        LotteryState state;
        AbstractC21070617Qv currentState = getCurrentState();
        if (currentState instanceof C21070517Qu) {
            boolean zIsAnchor = this.j.isAnchor();
            C21072517Ro curStateInfo = ((C21070517Qu) currentState).LIZ;
            ParticipateStatus participateStatus = this.g.fr0().getValue();
            Lottery value = this.g.VH0().getValue();
            if (value != null) {
                state = value.getState();
            } else {
                state = null;
            }
            Intrinsics.checkNotNullParameter(curStateInfo, "curStateInfo");
            Intrinsics.checkNotNullParameter(participateStatus, "participateStatus");
            InterfaceC1642330sjM interfaceC1642330sjM = this.j;
            C17R1.LJJJJZ.getClass();
            C21072417Rn.LIZLLL(zIsAnchor, curStateInfo, participateStatus, state, interfaceC1642330sjM, 0);
            int i = this.f6050m;
            if (i == 0) {
                C1634600sWt.LIZ(this.f, C1634620sWv.LIZ);
            } else {
                C1634600sWt.LIZJ(this.f, C1634620sWv.LIZ, String.valueOf(i), LJIIZILJ(this.f6050m), this.k, this.l);
            }
        }
        int i2 = this.f6050m;
        if ((i2 == LotteryTempStatusStrategy.STRATEGY_ENTER.getStrategyNum() || i2 == LotteryTempStatusStrategy.STRATEGY_INTEREST.getStrategyNum() || i2 == LotteryTempStatusStrategy.STRATEGY_BEHAVIOR.getStrategyNum()) && C21071917Ri.LIZ()) {
            showNormalState();
            InterfaceC1616790s4A<Integer> interfaceC1616790s4AAl1 = this.g.al1();
            C17R1.LJJJJZ.getClass();
            interfaceC1616790s4AAl1.LIZ(0);
            return;
        }
        InterfaceC1616790s4A<Integer> interfaceC1616790s4AAl12 = this.g.al1();
        C17R1.LJJJJZ.getClass();
        interfaceC1616790s4AAl12.LIZ(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, android.view.View, com.bytedance.android.live.core.widget.HSImageView] */
    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC21071517Re LJIIIIZZ(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.lottery.LotteryIconModel.LJIIIIZZ(java.lang.Object):X.17Re");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
    
        if (r0.LIZJ != null) goto L31;
     */
    @Override // X.C17S1, com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(int r12) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.lottery.LotteryIconModel.LJIJ(int):void");
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final C1627830sLy LJIJJ(Object obj, Object obj2) {
        int i;
        int i2;
        String str;
        AbstractC21070617Qv state = (AbstractC21070617Qv) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof C21070517Qu) {
            C21070517Qu c21070517Qu = (C21070517Qu) state;
            C21072517Ro c21072517Ro = c21070517Qu.LIZ;
            if (c21072517Ro != null) {
                i = c21072517Ro.LIZLLL;
            } else {
                i = 0;
            }
            if (C17RX.LIZIZ(String.valueOf(i))) {
                C21071117Ra c21071117Ra = C17RX.LIZ;
                if (c21071117Ra != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(88.0f), C1621630sBy.LIZJ(110.0f));
                    HSImageView hSImageView = new HSImageView(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
                    GenericDraweeHierarchy hierarchy = hSImageView.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
                    }
                    C21071417Rd c21071417Rd = c21071117Ra.LIZIZ;
                    if (c21071417Rd != null && (str = c21071417Rd.LIZIZ) != null) {
                        LiveImageUtils.loadImage(hSImageView, str);
                    }
                    return new C1627830sLy(hSImageView, 0L, 6);
                }
                return null;
            }
            if (C21072717Rq.LIZ(c21070517Qu.LIZ)) {
                i2 = R.drawable.__res_0x7f086e54;
            } else {
                i2 = R.drawable.__res_0x7f086ed7;
            }
            return new C1627830sLy(LJIILIIL(88.0f, 96.0f, i2), 0L, 6);
        }
        return null;
    }

    public final void LJJIIJZLJL(TextView textView, TextView textView2, long j) {
        String currency;
        C21070517Qu c21070517Qu;
        C21072517Ro c21072517Ro;
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a57e));
        Object[] objArr = new Object[2];
        objArr[0] = String.valueOf(j);
        LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
        if (liveCoinConfigUtils.isNew()) {
            currency = liveCoinConfigUtils.getCurrency();
        } else {
            currency = "抖";
        }
        objArr[1] = currency;
        textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a57f, objArr));
        if (C21071917Ri.LIZIZ()) {
            AbstractC21070617Qv currentState = getCurrentState();
            if ((currentState instanceof C21070517Qu) && (c21070517Qu = (C21070517Qu) currentState) != null && (c21072517Ro = c21070517Qu.LIZ) != null) {
                c21072517Ro.LJ = j;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) textView.getText());
        sb.append((Object) textView2.getText());
        this.k = StringBuilderCache.release(sb);
    }

    public final void LJJIIJ(C17RP c17rp, C21072517Ro c21072517Ro, int i) {
        c17rp.setTempShortTermView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4299, (ViewGroup) null));
        View tempShortTermView = c17rp.getTempShortTermView();
        if ((tempShortTermView instanceof ViewGroup) && tempShortTermView != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tempShortTermView, R.id._2u5_res_0x7f0abb5e);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tempShortTermView, R.id.tv_desc);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tempShortTermView, R.id._2s6_res_0x7f0abb0e);
            Disposable disposableSubscribe = this.q.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS6S0501000_43(c21072517Ro, textView, this, i, textView2, textView3, 0), 119));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LJIJI(disposableSubscribe);
            if (this.p && i == LotteryTempStatusStrategy.STRATEGY_HOST.getStrategyNum()) {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a579));
                String anchorId = this.j.k6().getAnchorId();
                Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
                Disposable disposableLJIIJ = RxUtilKt.LJIIJ(ProfitUtilsKt.LIZIZ(anchorId), "LotteryIconModel", new ALambdaS16S0401000_32(textView3, booleanRef, this, textView2, i, 0));
                Intrinsics.checkNotNullExpressionValue(disposableLJIIJ, "subscribeOnErrorTrace(...)");
                LJIIJJI(disposableLJIIJ);
                return;
            }
            Intrinsics.checkNotNull(textView2);
            Intrinsics.checkNotNull(textView3);
            LJJIIJZLJL(textView2, textView3, c21072517Ro.LJ);
            C1634600sWt.LIZLLL(this.f, C1634620sWv.LIZ, String.valueOf(i), LJIIZILJ(i), this.k, this.l);
        }
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void LJJIFFI(Object obj, Object obj2, InterfaceC21071517Re interfaceC21071517Re) {
        AbstractC21070617Qv curState = (AbstractC21070617Qv) obj2;
        Intrinsics.checkNotNullParameter(curState, "curState");
        if (curState instanceof C21070517Qu) {
            this.r.onNext(Boolean.valueOf(this.j.isAnchor()));
            if (!C21071917Ri.LIZJ() && ((C21070517Qu) curState).LIZJ) {
                showNormalState();
                this.f6050m = 0;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("显示倒计时 time = ");
                C21070517Qu c21070517Qu = (C21070517Qu) curState;
                sb.append(c21070517Qu.LIZ.LIZJ - System.currentTimeMillis());
                sb.append("   current = ");
                sb.append(System.currentTimeMillis());
                ALogger.i("HOT_LOTTERY", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("本地开奖时间 time = ");
                sb2.append(c21070517Qu.LIZ.LIZJ);
                sb2.append("   current = ");
                sb2.append(System.currentTimeMillis());
                ALogger.i("HOT_LOTTERY", StringBuilderCache.release(sb2));
                LJIIJ(c21070517Qu.LIZ.LIZJ - System.currentTimeMillis(), null, null, null);
            }
            Disposable disposableSubscribe = LIZLLL().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 164), 119));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LJIJI(disposableSubscribe);
            C21070517Qu c21070517Qu2 = (C21070517Qu) curState;
            if (c21070517Qu2.LIZIZ && (interfaceC21071517Re instanceof C17OW)) {
                View contentView = ((C17OW) interfaceC21071517Re).getContentView();
                if (contentView instanceof HSImageView) {
                    DraweeView draweeView = (DraweeView) contentView;
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    String str = (String) C21071917Ri.LIZJ.getValue(null, C21071917Ri.LIZ[1]);
                    if (str == null) {
                        str = "";
                    }
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(ProfitUtilsKt.LIZ(new ALambdaS874S0100000_43(interfaceC21071517Re, 36), new ALambdaS858S0100000_27(this, 4), true, 4));
                    draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    draweeView.getHierarchy();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(interfaceC21071517Re, "templateAlpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setStartDelay(5000L);
                objectAnimatorOfFloat.setDuration(400L);
                objectAnimatorOfFloat.start();
                LJIIJJI(RxUtilKt.LIZ(objectAnimatorOfFloat, false));
            }
            if (!(obj instanceof C21070517Qu)) {
                boolean zIsAnchor = this.j.isAnchor();
                C21072517Ro curStateInfo = c21070517Qu2.LIZ;
                ParticipateStatus participateStatus = this.g.fr0().getValue();
                Intrinsics.checkNotNullParameter(curStateInfo, "curStateInfo");
                Intrinsics.checkNotNullParameter(participateStatus, "participateStatus");
                C1148580fsz c1148580fsz = new C1148580fsz();
                C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
                InterfaceC1642330sjM interfaceC1642330sjM = this.j;
                C17R1.LJJJJZ.getClass();
                c1148680ft9.LIZIZ(C21072417Rn.LIZ(zIsAnchor, curStateInfo, participateStatus, null, interfaceC1642330sjM, 0));
                C21072417Rn.LJ(new C1148680ft9(c1148580fsz.LIZ), curStateInfo.LJIIIIZZ);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("lottery_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    C1634600sWt.LIZIZ(this.f, C1634620sWv.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            return;
        }
        if (!(curState instanceof C21070717Qw)) {
            return;
        }
        showNormalState();
        this.f6050m = 0;
        this.n = null;
        if (C21071917Ri.LIZ() && !this.j.isAnchor()) {
            this.j.getDataCenter().lambda$put$1("data_lottery_interest_count", 0L);
        }
        Observable<Long> observableLIZJ = RxUtilKt.LIZJ(5000L, 1000L);
        final LotteryIconModel$applyState$4 lotteryIconModel$applyState$4 = (LotteryIconModel$applyState$4) new Function1<Long, Boolean>() { // from class: com.bytedance.android.live.profit.lottery.LotteryIconModel$applyState$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                boolean z;
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.longValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        Disposable disposableSubscribe2 = observableLIZJ.filter(new Predicate(lotteryIconModel$applyState$4) { // from class: X.17RY
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(lotteryIconModel$applyState$4, "function");
                this.a = lotteryIconModel$applyState$4;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj3) {
                return ((Boolean) this.a.invoke(obj3)).booleanValue();
            }
        }).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.live.profit.lottery.LotteryIconModel$applyState$5
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:68:0x0257 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x02aa  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x02b0  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x02bb  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x02cd  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x02e4  */
            /* JADX WARN: Removed duplicated region for block: B:86:0x02f4  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x02ff  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0301  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x0303  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Long r21) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 773
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.lottery.LotteryIconModel$applyState$5.invoke(java.lang.Object):java.lang.Object");
            }
        }, 119));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        LJIIJJI(disposableSubscribe2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LotteryIconModel(LotteryScope lotteryScope, C21070117Qq lotteryContext, LotteryViewModel lotteryViewModel, InterfaceC1628150sMU stiService, InterfaceC1642330sjM roomDataService) {
        super(C21070717Qw.LIZ, RevStiElementType.Lottery.getTypeId());
        Intrinsics.checkNotNullParameter(lotteryScope, "lotteryScope");
        Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
        Intrinsics.checkNotNullParameter(lotteryViewModel, "lotteryViewModel");
        Intrinsics.checkNotNullParameter(stiService, "stiService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.f = lotteryScope;
        this.g = lotteryContext;
        this.h = lotteryViewModel;
        this.i = stiService;
        this.j = roomDataService;
        this.k = "";
        this.l = "";
        this.o = true;
        BehaviorSubject<C21072017Rj> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.q = behaviorSubjectCreate;
        BehaviorSubject<Boolean> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.r = behaviorSubjectCreate2;
        this.s = StateBuffer.Companion.LIZ(AFLambdaS458S0000000_43.get$arr$(25));
    }
}
