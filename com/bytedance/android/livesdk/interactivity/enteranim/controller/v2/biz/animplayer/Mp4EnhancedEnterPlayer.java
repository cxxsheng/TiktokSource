package com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer;

import X.AbstractC1597450rYy;
import X.C1603750rj8;
import X.C1604150rjm;
import X.C1604560rkR;
import X.C1604570rkS;
import X.C1605880rmZ;
import X.C1608060rq5;
import X.C1621630sBy;
import X.C1635900sYz;
import X.C1GEZ;
import X.InterfaceC1604510rkM;
import X.InterfaceC1604640rkZ;
import X.InterfaceC1605670rmE;
import X.InterfaceC1605910rmc;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.commonui.LIVE_ENTER_EFFECT_USE_LYNX;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.dress.config.TextAlignType;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.Mp4EnhancedEnterPlayer;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class Mp4EnhancedEnterPlayer extends AnimPlayer<BaseEnterUserMessage> {
    public static final /* synthetic */ int LJFF = 0;
    public final CompositeDisposable LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;

    @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
    public final AnimPlayer.PlayerType LIZIZ() {
        return AnimPlayer.PlayerType.Mp4EnhancedEnter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mp4EnhancedEnterPlayer(InteractivityPlatformContext interactivityContext, DataCenter dataCenter) {
        PublishSubject publishSubjectSo0;
        Disposable disposableSubscribe;
        super(interactivityContext, dataCenter);
        Intrinsics.checkNotNullParameter(interactivityContext, "interactivityContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZJ = compositeDisposable;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(325));
        RxUtilKt.LIZIZ(interactivityContext.Yk1().subscribe(new AActionS592S0100000_32(this, 31)), compositeDisposable);
        InterfaceC1604640rkZ interfaceC1604640rkZLJII = C1635900sYz.LJII();
        if (interfaceC1604640rkZLJII != null && (publishSubjectSo0 = interfaceC1604640rkZLJII.so0()) != null && (disposableSubscribe = publishSubjectSo0.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS906S0100000_22(this, 238), 330))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
    public final void LIZJ(final BaseEnterUserMessage msg, Context context, final C1604150rjm animParams, final ViewGroup parentView, final InterfaceC1604510rkM playerListener) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(animParams, "animParams");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(playerListener, "playerListener");
        if (this.LJ) {
            ALogger.w("Mp4EnhancedEnterPlayer", "skip enter effect caused by profile preview showing");
            View.OnClickListener onClickListener = animParams.LIZJ;
            if (onClickListener != null) {
                onClickListener.onClick(parentView);
                return;
            }
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ALogger.w("Mp4EnhancedEnterPlayer", "start to play");
        IMemberMessage.IEffectConfigBean iEffectConfigBean = msg.LJIIJ;
        if (iEffectConfigBean == null) {
            LJ(msg, booleanRef, this, playerListener, "Message.effectConfig is null", null, null);
            return;
        }
        final String dressId = iEffectConfigBean.getDressId();
        if (dressId == null) {
            LJ(msg, booleanRef, this, playerListener, "Message.effectConfig.dressId is null", null, null);
            return;
        }
        C1604570rkS c1604570rkS = (C1604570rkS) C1635900sYz.LIZ().getDressData(dressId, 2, "Mp4EnhancedEnterPlayer: playAnim");
        if (c1604570rkS == null) {
            LJ(msg, booleanRef, this, playerListener, "dressModel is null", dressId, null);
            return;
        }
        final long j = c1604570rkS.LJIIIZ;
        final InterfaceC1604640rkZ interfaceC1604640rkZLJII = C1635900sYz.LJII();
        if (interfaceC1604640rkZLJII == null) {
            LJ(msg, booleanRef, this, playerListener, "playerService is null", dressId, String.valueOf(j));
            return;
        }
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        final String strAY0 = ((IAssetsManager) value).AY0(j);
        if (strAY0 == null) {
            LJ(msg, booleanRef, this, playerListener, "resource not ready", dressId, String.valueOf(j));
            return;
        }
        Map<String, ? extends ITextPiece> map = null;
        C1604560rkR.LIZLLL(msg, "user_enter_play", false, null, UtilityKotlinExtentionsKt.LJIILL(TuplesKt.to("enter_type", 9), TuplesKt.to("dress_id", dressId), TuplesKt.to("resource_id", Long.valueOf(j))));
        if (LIVE_ENTER_EFFECT_USE_LYNX.INSTANCE.getValue().booleanValue()) {
            Map<String, ? extends ITextPiece> textValueOverrides = iEffectConfigBean.getTextValueOverrides();
            String str = msg.LIZJ;
            Intrinsics.checkNotNullExpressionValue(str, "getUserAvatarUrl(...)");
            interfaceC1604640rkZLJII.WN0(new C1608060rq5(dressId, textValueOverrides, str, C1621630sBy.LJJIJ(animParams.LIZ) + 11.0f, new Mp4EnhancedEnterPlayer$playAnim$1(animParams, parentView, msg), new Function0<Unit>() { // from class: com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.Mp4EnhancedEnterPlayer$playAnim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Mp4EnhancedEnterPlayer.LJI(dressId, j, strAY0, msg, booleanRef, this, playerListener);
                    return Unit.INSTANCE;
                }
            }, new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.Mp4EnhancedEnterPlayer$playAnim$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable it = th;
                    Intrinsics.checkNotNullParameter(it, "it");
                    BaseEnterUserMessage baseEnterUserMessage = msg;
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    Mp4EnhancedEnterPlayer mp4EnhancedEnterPlayer = this;
                    InterfaceC1604510rkM interfaceC1604510rkM = playerListener;
                    String message = it.getMessage();
                    if (message == null) {
                        message = "unknown error";
                    }
                    Mp4EnhancedEnterPlayer.LJ(baseEnterUserMessage, booleanRef2, mp4EnhancedEnterPlayer, interfaceC1604510rkM, message, dressId, String.valueOf(j));
                    return Unit.INSTANCE;
                }
            }));
            ((C1603750rj8) playerListener).LIZIZ();
            return;
        }
        IText iText = c1604570rkS.LJIIL;
        if (iText == null) {
            LJ(msg, booleanRef, this, playerListener, "template is null", dressId, String.valueOf(j));
            return;
        }
        InterfaceC1605670rmE interfaceC1605670rmEX21 = interfaceC1604640rkZLJII.x21();
        Map<String, ? extends ITextPiece> textValueOverrides2 = iEffectConfigBean.getTextValueOverrides();
        if (textValueOverrides2 != null) {
            map = MapsKt__MapsKt.toMap(textValueOverrides2);
        }
        TextAlignType textAlignType = c1604570rkS.LJIILL;
        String str2 = msg.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str2, "getUserAvatarUrl(...)");
        RxUtilKt.LIZIZ(interfaceC1605670rmEX21.LIZ(context, strAY0, iText, map, textAlignType, str2, c1604570rkS.LJIILJJIL, -1, true, null).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<AbstractC1597450rYy<List<? extends C1GEZ>>, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.Mp4EnhancedEnterPlayer$playAnim$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC1597450rYy<List<? extends C1GEZ>> abstractC1597450rYy) {
                String message;
                AbstractC1597450rYy<List<? extends C1GEZ>> abstractC1597450rYy2 = abstractC1597450rYy;
                List<? extends C1GEZ> listLIZIZ = abstractC1597450rYy2.LIZIZ();
                if (listLIZIZ == null) {
                    Mp4EnhancedEnterPlayer mp4EnhancedEnterPlayer = this.this$0;
                    String str3 = dressId;
                    long j2 = j;
                    BaseEnterUserMessage baseEnterUserMessage = msg;
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    InterfaceC1604510rkM interfaceC1604510rkM = playerListener;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MaskSrc list create failed: ");
                    Throwable thLIZ = abstractC1597450rYy2.LIZ();
                    if (thLIZ != null) {
                        message = thLIZ.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    Mp4EnhancedEnterPlayer.LJ(baseEnterUserMessage, booleanRef2, mp4EnhancedEnterPlayer, interfaceC1604510rkM, StringBuilderCache.release(sb), str3, String.valueOf(j2));
                } else {
                    InterfaceC1604640rkZ interfaceC1604640rkZ = interfaceC1604640rkZLJII;
                    long j3 = j;
                    ALambdaS255S0300000_32 aLambdaS255S0300000_32 = new ALambdaS255S0300000_32(animParams, parentView, msg, 30);
                    final C1604150rjm c1604150rjm = animParams;
                    final InterfaceC1604510rkM interfaceC1604510rkM2 = playerListener;
                    final String str4 = dressId;
                    final long j4 = j;
                    final String str5 = strAY0;
                    final BaseEnterUserMessage baseEnterUserMessage2 = msg;
                    final Ref.BooleanRef booleanRef3 = booleanRef;
                    final Mp4EnhancedEnterPlayer mp4EnhancedEnterPlayer2 = this.this$0;
                    interfaceC1604640rkZ.b11(j3, new C1605880rmZ(listLIZIZ, aLambdaS255S0300000_32, new InterfaceC1605910rmc() { // from class: X.0rka
                        @Override // X.InterfaceC1605910rmc
                        public final void onLoad() {
                        }

                        @Override // X.InterfaceC1605910rmc
                        public final void onStart() {
                            ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                        }

                        @Override // X.InterfaceC1605910rmc
                        public final void onStop() {
                            Mp4EnhancedEnterPlayer.LJI(str4, j4, str5, baseEnterUserMessage2, booleanRef3, mp4EnhancedEnterPlayer2, interfaceC1604510rkM2);
                        }

                        @Override // X.InterfaceC1605910rmc
                        public final void LIZ(Throwable th) {
                            String message2;
                            BaseEnterUserMessage baseEnterUserMessage3 = baseEnterUserMessage2;
                            Ref.BooleanRef booleanRef4 = booleanRef3;
                            Mp4EnhancedEnterPlayer mp4EnhancedEnterPlayer3 = mp4EnhancedEnterPlayer2;
                            InterfaceC1604510rkM interfaceC1604510rkM3 = interfaceC1604510rkM2;
                            if (th == null || (message2 = th.getMessage()) == null) {
                                message2 = "Mp4PlayCallbackonErrorEnd";
                            }
                            Mp4EnhancedEnterPlayer.LJ(baseEnterUserMessage3, booleanRef4, mp4EnhancedEnterPlayer3, interfaceC1604510rkM3, message2, str4, String.valueOf(j4));
                        }

                        @Override // X.InterfaceC1605910rmc
                        public final AbstractC1605940rmf LIZIZ(int i, int i2) {
                            return C1604560rkR.LIZIZ(i, i2, (C1621630sBy.LJIL() - c1604150rjm.LIZ) - ((int) C1621630sBy.LIZIZ(11.0f)));
                        }
                    }, 1));
                }
                return Unit.INSTANCE;
            }
        }, 330)), this.LIZJ);
    }

    public static final void LJ(BaseEnterUserMessage baseEnterUserMessage, Ref.BooleanRef booleanRef, Mp4EnhancedEnterPlayer mp4EnhancedEnterPlayer, InterfaceC1604510rkM interfaceC1604510rkM, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Failed] ");
        sb.append(str);
        ALogger.e("Mp4EnhancedEnterPlayer", StringBuilderCache.release(sb));
        if (!booleanRef.element) {
            booleanRef.element = true;
            mp4EnhancedEnterPlayer.getClass();
            ((C1603750rj8) interfaceC1604510rkM).LIZ();
        }
        C1604560rkR.LIZLLL(baseEnterUserMessage, "user_enter_play", true, str, UtilityKotlinExtentionsKt.LJIILL(TuplesKt.to("enter_type", 9), TuplesKt.to("dress_id", str2), TuplesKt.to("resource_id", str3)));
    }

    public static final void LJI(String str, long j, String str2, BaseEnterUserMessage baseEnterUserMessage, Ref.BooleanRef booleanRef, Mp4EnhancedEnterPlayer mp4EnhancedEnterPlayer, InterfaceC1604510rkM interfaceC1604510rkM) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Succeed] dressId=");
        sb.append(str);
        sb.append(" assetId=");
        sb.append(j);
        sb.append(" path=");
        sb.append(str2);
        ALogger.e("Mp4EnhancedEnterPlayer", StringBuilderCache.release(sb));
        if (!booleanRef.element) {
            booleanRef.element = true;
            mp4EnhancedEnterPlayer.getClass();
            ((C1603750rj8) interfaceC1604510rkM).LIZ();
        }
        C1604560rkR.LIZLLL(baseEnterUserMessage, "user_enter_finish", false, null, UtilityKotlinExtentionsKt.LJIILL(TuplesKt.to("enter_type", 9), TuplesKt.to("dress_id", str), TuplesKt.to("resource_id", Long.valueOf(j))));
    }
}
