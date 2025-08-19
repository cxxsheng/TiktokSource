package com.bytedance.android.live.profit.format.voicechat.viewmodel;

import X.AbstractC21243617y3;
import X.C0P9R;
import X.C0QEB;
import X.C1486800ogV;
import X.C1580330r7M;
import X.C1632160sSx;
import X.C1635670sYc;
import X.C1643180skj;
import X.C17HY;
import X.C17O0;
import X.C21068417Pz;
import X.C21233017wL;
import X.C21242217xp;
import X.C21242617xt;
import X.C21242817xv;
import X.C21243417y1;
import X.C21243517y2;
import X.C834400WhX;
import X.InterfaceC21243317y0;
import Y.AActionS601S0100000_42;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.format.voicechat.model.CloseReason;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatCloseData;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartButton;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo;
import com.bytedance.android.live.profit.format.voicechat.model.VoiceChatPrivilegeSource;
import com.bytedance.android.live.profit.format.voicechat.model.VoiceChatState;
import com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;

/* loaded from: classes39.dex */
public final class VoiceChatViewModel extends ViewModel {
    public final C0QEB a = new C0QEB();
    public final C21242217xp b = new C21242217xp();
    public final CompositeDisposable c = new CompositeDisposable();
    public String d = "";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(368));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(367));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(20));
    public final MutableLiveData<IVoiceChatBootConfig> h;
    public final MutableLiveData i;
    public final MutableLiveData<IVoiceChatStartButton> j;
    public final MutableLiveData k;
    public final MutableLiveData<AbstractC21243617y3> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData f6048m;
    public final MutableLiveData<VoiceChatState> n;
    public final MutableLiveData o;
    public final MutableLiveData<Boolean> p;
    public final MutableLiveData q;
    public final MutableLiveData<C834400WhX> r;
    public final MutableLiveData s;

    public final IAssetsManager Zk1() {
        return (IAssetsManager) this.g.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.LIZIZ();
        this.c.dispose();
    }

    public VoiceChatViewModel() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<IVoiceChatBootConfig> mutableLiveData2 = new MutableLiveData<>();
        this.h = mutableLiveData2;
        this.i = mutableLiveData2;
        MutableLiveData<IVoiceChatStartButton> mutableLiveData3 = new MutableLiveData<>();
        this.j = mutableLiveData3;
        this.k = mutableLiveData3;
        MutableLiveData<AbstractC21243617y3> mutableLiveData4 = new MutableLiveData<>();
        this.l = mutableLiveData4;
        this.f6048m = mutableLiveData4;
        MutableLiveData<VoiceChatState> mutableLiveData5 = new MutableLiveData<>();
        this.n = mutableLiveData5;
        this.o = mutableLiveData5;
        Boolean bool = Boolean.FALSE;
        if (bool == null) {
            mutableLiveData = new MutableLiveData<>();
        } else {
            mutableLiveData = new MutableLiveData<>(bool);
        }
        this.p = mutableLiveData;
        this.q = mutableLiveData;
        MutableLiveData<C834400WhX> mutableLiveData6 = new MutableLiveData<>();
        this.r = mutableLiveData6;
        this.s = mutableLiveData6;
    }

    public final void al1(IAssetsModel iAssetsModel) {
        if (Zk1().AY0(iAssetsModel.getId()) != null) {
            C0P9R.LIZ(this, "asset is ready!");
        } else {
            Zk1().Hc0(iAssetsModel, new C1580330r7M() { // from class: X.17xu
                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void onFailed(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download asset failed: ");
                    sb.append(t2);
                    C0P9R.LIZIZ(this, StringBuilderCache.release(sb), null, null);
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void LIZLLL(long j, String path) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    C0P9R.LIZ(this, "download success");
                }
            }, 2);
        }
    }

    public final void bl1(final Context context) {
        long type;
        Intrinsics.checkNotNullParameter(context, "context");
        IVoiceChatStartButton iVoiceChatStartButton = (IVoiceChatStartButton) this.k.getValue();
        if (iVoiceChatStartButton != null) {
            type = iVoiceChatStartButton.getPrivilegeSource();
        } else {
            type = VoiceChatPrivilegeSource.GIFT.getType();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0QEB c0qeb = this.a;
        String authorId = this.d;
        c0qeb.getClass();
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("author_id", authorId);
        c1635670sYc.LIZ("privilege_source", Long.valueOf(type).toString());
        C21068417Pz.LIZ(c1643180skj, c0qeb.LIZ);
        Single singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/profit/ai/voice_chat/start/", TypesJVMKt.getJavaType(Reflection.typeOf(IVoiceChatStartInfo.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(28), 22)).singleOrError();
        VoiceChatTraceStep step = VoiceChatTraceStep.CHAT_START_REQ;
        Intrinsics.checkNotNullParameter(step, "step");
        Single singleCompose = singleSingleOrError.compose(new C1632160sSx(step));
        Intrinsics.checkNotNullExpressionValue(singleCompose, "compose(...)");
        DisposableKt.bind(RxUtilKt.LJFF(singleCompose).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<IVoiceChatStartInfo, Unit>() { // from class: com.bytedance.android.live.profit.format.voicechat.viewmodel.VoiceChatViewModel$startChat$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v24, types: [X.17xo] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IVoiceChatStartInfo iVoiceChatStartInfo) throws JSONException {
                IVoiceChatStartInfo iVoiceChatStartInfo2 = iVoiceChatStartInfo;
                Intrinsics.checkNotNull(iVoiceChatStartInfo2);
                Intrinsics.checkNotNullParameter(iVoiceChatStartInfo2, "<this>");
                if (iVoiceChatStartInfo2.getRtcRoomId().length() > 0 && iVoiceChatStartInfo2.getRtcToken().length() > 0 && iVoiceChatStartInfo2.getRtcAppId().length() > 0 && iVoiceChatStartInfo2.getSessionId() != 0 && iVoiceChatStartInfo2.getCountDown() != 0) {
                    C0P9R.LIZLLL(this.this$0, "start chat success!", null);
                    MapsKt__MapsKt.putAll(C21233017wL.LIZIZ, new Pair[]{TuplesKt.to("room_id", iVoiceChatStartInfo2.getRtcRoomId()), TuplesKt.to("session_id", String.valueOf(iVoiceChatStartInfo2.getSessionId()))});
                    C21242817xv c21242817xv = new C21242817xv(context, (String) this.this$0.e.getValue(), this.this$0.d, iVoiceChatStartInfo2, jCurrentTimeMillis);
                    this.this$0.l.setValue(new C21243517y2(c21242817xv));
                    final VoiceChatViewModel voiceChatViewModel = this.this$0;
                    voiceChatViewModel.b.LIZ(c21242817xv, new InterfaceC21243317y0() { // from class: X.17xo
                        @Override // X.InterfaceC21243317y0
                        public final void LIZIZ(C834400WhX topicMessage) {
                            Intrinsics.checkNotNullParameter(topicMessage, "topicMessage");
                            voiceChatViewModel.r.setValue(topicMessage);
                        }

                        @Override // X.InterfaceC21243317y0
                        public final void LIZJ(String detail) {
                            Intrinsics.checkNotNullParameter(detail, "detail");
                            voiceChatViewModel.Yk1(false, CloseReason.OTHER, detail);
                        }

                        @Override // X.InterfaceC21243317y0
                        public final void LIZ(VoiceChatState state) {
                            Intrinsics.checkNotNullParameter(state, "state");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("on talk state change: ");
                            sb.append(state);
                            C0P9R.LIZ(this, StringBuilderCache.release(sb));
                            voiceChatViewModel.n.setValue(state);
                        }
                    });
                } else {
                    this.this$0.Yk1(false, CloseReason.OTHER, "paramInvalid");
                }
                return Unit.INSTANCE;
            }
        }, 114), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 148), 114)), this.c);
    }

    public final void init(String authorId) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        this.d = authorId;
        C0QEB c0qeb = this.a;
        c0qeb.getClass();
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        new C1635670sYc(c1643180skj.LIZIZ).LIZ("author_id", authorId);
        C21068417Pz.LIZ(c1643180skj, c0qeb.LIZ);
        Single singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/profit/ai/voice_chat/boot_config/", TypesJVMKt.getJavaType(Reflection.typeOf(IVoiceChatBootConfig.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(27), 22)).singleOrError();
        VoiceChatTraceStep step = VoiceChatTraceStep.BOOT_CONFIG;
        Intrinsics.checkNotNullParameter(step, "step");
        Single singleCompose = singleSingleOrError.compose(new C1632160sSx(step));
        Intrinsics.checkNotNullExpressionValue(singleCompose, "compose(...)");
        DisposableKt.bind(RxUtilKt.LJFF(singleCompose).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 146), 114), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 114)), this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Yk1(final boolean z, final CloseReason closeReason, final String details) {
        long countDown;
        final long j;
        C21242817xv c21242817xv;
        IVoiceChatStartInfo iVoiceChatStartInfo;
        final String str;
        long jCurrentTimeMillis;
        C21242817xv c21242817xv2;
        Intrinsics.checkNotNullParameter(closeReason, "closeReason");
        Intrinsics.checkNotNullParameter(details, "details");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close chat, currentState: ");
        sb.append(this.l.getValue());
        sb.append(", isClosePage: ");
        sb.append(z);
        sb.append(", closeReason: ");
        sb.append(closeReason);
        sb.append(", detail: ");
        sb.append(details);
        C21243517y2 c21243517y2 = null;
        C0P9R.LIZLLL(this, StringBuilderCache.release(sb), null);
        T value = this.f6048m.getValue();
        if (value instanceof C21243517y2) {
            c21243517y2 = (C21243517y2) value;
        }
        if (closeReason != CloseReason.COUNT_DOWN) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (c21243517y2 != null && (c21242817xv2 = c21243517y2.LIZ) != null) {
                jCurrentTimeMillis = c21242817xv2.LJFF;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            j = jCurrentTimeMillis2 - jCurrentTimeMillis;
        } else {
            if (c21243517y2 != null && (c21242817xv = c21243517y2.LIZ) != null && (iVoiceChatStartInfo = c21242817xv.LIZLLL) != null) {
                countDown = iVoiceChatStartInfo.getCountDown();
            } else {
                countDown = 0;
            }
            j = countDown * 1000;
        }
        int i = C21242617xt.LIZ[closeReason.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = details;
            } else {
                str = "timeUp";
            }
        } else {
            str = "userClose";
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.live.profit.format.voicechat.viewmodel.VoiceChatViewModel$closeChat$onClose$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                C17O0.LIZ("format_call_close", MapsKt__MapsKt.plus(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, str)), C21233017wL.LIZIZ));
                C21233017wL.LIZIZ(VoiceChatTraceStep.CHAT_CLOSE_REQ, UtilityKotlinExtentionsKt.LJIILL(TuplesKt.to("duration", String.valueOf(j)), TuplesKt.to(MiPushCommandMessage.KEY_REASON, closeReason.toString()), TuplesKt.to("detail", details), TuplesKt.to("is_close_page", Boolean.valueOf(z))), UtilityKotlinExtentionsKt.json(), 0);
                this.b.LIZIZ();
                this.l.setValue(new C21243417y1(z, closeReason, j));
                return Unit.INSTANCE;
            }
        };
        if (c21243517y2 == null) {
            function0.invoke();
            return;
        }
        C0QEB c0qeb = this.a;
        long sessionId = c21243517y2.LIZ.LIZLLL.getSessionId();
        int type = closeReason.getType();
        c0qeb.getClass();
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("session_id", Long.valueOf(sessionId).toString());
        c1635670sYc.LIZ("req_from", "app");
        c1635670sYc.LIZ(MiPushCommandMessage.KEY_REASON, Integer.valueOf(type).toString());
        c1635670sYc.LIZ("details", details);
        C21068417Pz.LIZ(c1643180skj, c0qeb.LIZ);
        Single singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/profit/ai/voice_chat/close/", TypesJVMKt.getJavaType(Reflection.typeOf(IVoiceChatCloseData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(26), 22)).singleOrError();
        VoiceChatTraceStep step = VoiceChatTraceStep.CHAT_CLOSE_REQ;
        Intrinsics.checkNotNullParameter(step, "step");
        Single singleCompose = singleSingleOrError.compose(new C1632160sSx(step));
        Intrinsics.checkNotNullExpressionValue(singleCompose, "compose(...)");
        DisposableKt.bind(RxUtilKt.LJFF(singleCompose).doFinally(new AActionS601S0100000_42(function0, 1)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 144), 114), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 145), 114)), this.c);
    }
}
