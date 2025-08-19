package com.bytedance.android.format.live.feedcard.cloudplay;

import X.C12DI;
import X.C1E00;
import X.C1E02;
import X.C1E03;
import X.C1E04;
import X.C1E06;
import X.C1E0A;
import X.C1E0Z;
import X.C2278361Dzr;
import X.C503980Jir;
import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.android.format.live.FormatLiveFragment;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.ConstValue$LinkStatus;
import com.bytedance.android.formatimpl.xplay.FormatLiveXplayEngine;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@DebugMetadata(c = "com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard$initLink$1", f = "FormatLiveCloudFeedCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes46.dex */
public final class FormatLiveCloudFeedCard$initLink$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FormatLiveRoom $info;
    public int label;
    public final /* synthetic */ FormatLiveCloudFeedCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveCloudFeedCard$initLink$1(FormatLiveCloudFeedCard formatLiveCloudFeedCard, FormatLiveRoom formatLiveRoom, Continuation<? super FormatLiveCloudFeedCard$initLink$1> continuation) {
        super(2, continuation);
        this.this$0 = formatLiveCloudFeedCard;
        this.$info = formatLiveRoom;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormatLiveCloudFeedCard$initLink$1(this.this$0, this.$info, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.12DI, com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard$getXplayListener$1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard$getXplayListener$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        C1E0A c1e0aLJIIIZ;
        C1E04 c1e04;
        int i;
        ConstValue$LinkStatus constValue$LinkStatus;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final FormatLiveCloudFeedCard formatLiveCloudFeedCard = this.this$0;
            boolean z = true;
            FormatLiveXplayEngine formatLiveXplayEngineLIZ = null;
            ConstValue$LinkStatus constValue$LinkStatus2 = null;
            if (formatLiveCloudFeedCard.V0) {
                C1E04 c1e042 = formatLiveCloudFeedCard.N;
                if (c1e042 != null && (constValue$LinkStatus = c1e042.LIZJ) != null) {
                    i = C1E06.LIZ[constValue$LinkStatus.ordinal()];
                } else {
                    i = -1;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                formatLiveCloudFeedCard.LJIJI("xplayError", true, true);
                            } else {
                                formatLiveCloudFeedCard.LJIJI("xplayError", true, true);
                            }
                        } else {
                            C1E04 c1e043 = formatLiveCloudFeedCard.N;
                            if (c1e043 != null) {
                                constValue$LinkStatus2 = c1e043.LIZJ;
                            }
                            if (constValue$LinkStatus2 == ConstValue$LinkStatus.LINK_STATUS_NORMAL && !FormatLiveFragment.e && !formatLiveCloudFeedCard.Z) {
                                formatLiveCloudFeedCard.Z = true;
                                if (formatLiveCloudFeedCard.I) {
                                    C1E02 c1e02 = formatLiveCloudFeedCard.f5361X;
                                    if (c1e02 != null) {
                                        c1e02.resume();
                                    }
                                } else {
                                    C1E02 c1e022 = formatLiveCloudFeedCard.f5361X;
                                    if (c1e022 != null) {
                                        c1e022.pause();
                                    }
                                }
                                MapModeKtxKt.runOnUiThread(formatLiveCloudFeedCard, 0L, new ALambdaS880S0100000_49(formatLiveCloudFeedCard, 31));
                                formatLiveCloudFeedCard.LJIILL();
                                C1E04 c1e044 = formatLiveCloudFeedCard.N;
                                if (c1e044 != null) {
                                    c1e044.LJII = System.currentTimeMillis();
                                }
                                if (formatLiveCloudFeedCard.g1) {
                                    formatLiveCloudFeedCard.LJJII(AFLambdaS347S0000000_49.get$arr$(25));
                                }
                            }
                            ?? r2 = new C12DI() { // from class: com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard$getXplayListener$1
                                @Override // X.C12DI
                                public void onPlayEvent(int i2, JSONObject jSONObject) {
                                }

                                @Override // X.C12DI
                                public final void LIZ() {
                                    formatLiveCloudFeedCard.LJIJI("xplayError", true, true);
                                }

                                @Override // X.C12DI
                                public final void LIZIZ() {
                                    C1E04 c1e045 = formatLiveCloudFeedCard.N;
                                    if (c1e045 != null) {
                                        c1e045.LIZ(ConstValue$LinkStatus.LINK_STATUS_INITIALIZING);
                                    }
                                }

                                @Override // X.C12DI
                                public final void LIZJ() {
                                    formatLiveCloudFeedCard.LJIJI("xplayError", true, true);
                                }

                                @Override // X.C12DI
                                public final void LIZLLL() {
                                    C1E04 c1e045 = formatLiveCloudFeedCard.N;
                                    if (c1e045 != null) {
                                        c1e045.LIZ(ConstValue$LinkStatus.LINK_STATUS_ERROR);
                                    }
                                }

                                @Override // X.C12DI
                                public final void onError() {
                                    formatLiveCloudFeedCard.LJIJI("xplayError", true, true);
                                }

                                @Override // X.C12DI
                                public final void onInitSuccess() {
                                    C1E02 c1e023;
                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard2 = formatLiveCloudFeedCard;
                                    if (!formatLiveCloudFeedCard2.V0) {
                                        C1E04 c1e045 = formatLiveCloudFeedCard2.N;
                                        if (c1e045 != null && (c1e023 = c1e045.LIZIZ) != null) {
                                            c1e023.play();
                                        }
                                        formatLiveCloudFeedCard.p1 = true;
                                    }
                                }

                                @Override // X.C12DI
                                public final void onPlaySuccess() {
                                    C1E02 c1e023;
                                    C1E02 c1e024;
                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard2 = formatLiveCloudFeedCard;
                                    if (!formatLiveCloudFeedCard2.I && (c1e024 = formatLiveCloudFeedCard2.f5361X) != null) {
                                        c1e024.pause();
                                    }
                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard3 = formatLiveCloudFeedCard;
                                    if (formatLiveCloudFeedCard3.p1) {
                                        formatLiveCloudFeedCard3.p1 = false;
                                        C1E04 c1e045 = formatLiveCloudFeedCard3.N;
                                        if (c1e045 != null && (c1e023 = c1e045.LIZIZ) != null) {
                                            c1e023.pause();
                                        }
                                    }
                                }

                                @Override // X.C12DI
                                public final void onReceiveCustomMsg(String str) {
                                    if (formatLiveCloudFeedCard.V0) {
                                        return;
                                    }
                                    C1E00 c1e00 = (C1E00) GsonProtectorUtils.fromJson(new Gson(), String.valueOf(str), C1E00.class);
                                    int iLIZIZ = c1e00.LIZIZ();
                                    if (iLIZIZ == FormatLiveXplayMsgType.CloudGameMsgType_GameReady.getType()) {
                                        C1E02 c1e023 = formatLiveCloudFeedCard.f5361X;
                                        if (c1e023 != null) {
                                            c1e023.play();
                                        }
                                        FormatLiveCloudFeedCard formatLiveCloudFeedCard2 = formatLiveCloudFeedCard;
                                        formatLiveCloudFeedCard2.getClass();
                                        MapModeKtxKt.runOnUiThread(formatLiveCloudFeedCard2, 0L, new ALambdaS880S0100000_49(formatLiveCloudFeedCard2, 31));
                                        final FormatLiveCloudFeedCard formatLiveCloudFeedCard3 = formatLiveCloudFeedCard;
                                        FrameLayout frameLayout = formatLiveCloudFeedCard3.D;
                                        if (frameLayout != null) {
                                            TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard$getXplayListener$1$onReceiveCustomMsg$1
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard4 = formatLiveCloudFeedCard3;
                                                    C1E02 c1e024 = formatLiveCloudFeedCard4.f5361X;
                                                    if (c1e024 == null) {
                                                        return;
                                                    }
                                                    if (formatLiveCloudFeedCard4.I) {
                                                        c1e024.play();
                                                        C1E02 c1e025 = formatLiveCloudFeedCard3.f5361X;
                                                        if (c1e025 != null) {
                                                            c1e025.unMute();
                                                        }
                                                    } else {
                                                        c1e024.pause();
                                                    }
                                                    C1E04 c1e045 = formatLiveCloudFeedCard3.N;
                                                    if (c1e045 != null) {
                                                        c1e045.LIZ(ConstValue$LinkStatus.LINK_STATUS_NORMAL);
                                                    }
                                                    C1E04 c1e046 = formatLiveCloudFeedCard3.N;
                                                    if (c1e046 != null) {
                                                        c1e046.LJII = System.currentTimeMillis();
                                                    }
                                                    formatLiveCloudFeedCard3.LJIILL();
                                                    formatLiveCloudFeedCard3.LJJIIJ();
                                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard5 = formatLiveCloudFeedCard3;
                                                    if (formatLiveCloudFeedCard5.g1) {
                                                        formatLiveCloudFeedCard5.LJJII(AFLambdaS347S0000000_49.get$arr$(23));
                                                    }
                                                }
                                            }, 2000L);
                                            return;
                                        }
                                        return;
                                    }
                                    if (iLIZIZ == FormatLiveXplayMsgType.CloudGameMsgType_PlayerJoin.getType()) {
                                        C1E04 c1e045 = formatLiveCloudFeedCard.N;
                                        if (c1e045 == null || !c1e045.LJIJ) {
                                            return;
                                        }
                                        C1E03.LIZ.getClass();
                                        C1E03.LIZJ(c1e045);
                                        return;
                                    }
                                    if (iLIZIZ != FormatLiveXplayMsgType.CloudGameMsgType_UEEngineError.getType()) {
                                        return;
                                    }
                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard4 = formatLiveCloudFeedCard;
                                    try {
                                        Integer numLIZ = ((C503980Jir) new Gson().fromJson(c1e00.LIZ(), C503980Jir.class)).LIZ();
                                        int code = EngineErrorCode.NoError.getCode();
                                        if (numLIZ == null || numLIZ.intValue() != code) {
                                            int code2 = EngineErrorCode.LoginError.getCode();
                                            if (numLIZ != null && numLIZ.intValue() == code2) {
                                                formatLiveCloudFeedCard4.LJIJI("xplayError", true, true);
                                            } else {
                                                int code3 = EngineErrorCode.BGMDownFailed.getCode();
                                                if (numLIZ == null || numLIZ.intValue() == code3) {
                                                }
                                            }
                                        }
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.for.l.fee73.cloudplay.FormatLiveCloudFeedCard$getXplayListener$1", "orec1cusms", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                            };
                            formatLiveCloudFeedCard.f5362Y = r2;
                            C1E02 c1e023 = formatLiveCloudFeedCard.f5361X;
                            if (c1e023 != 0) {
                                c1e023.LIZ(r2);
                            }
                            C1E04 c1e045 = formatLiveCloudFeedCard.N;
                            if (c1e045 != null && c1e045.LJ) {
                                formatLiveCloudFeedCard.LJJIII();
                            } else {
                                formatLiveCloudFeedCard.LJIJJ();
                            }
                        }
                    } else {
                        formatLiveCloudFeedCard.LJIJI("initializing", false, true);
                    }
                } else {
                    formatLiveCloudFeedCard.LJIJI("xplayError", true, true);
                }
            } else {
                FormatLiveRoom formatLiveRoom = this.$info;
                if (formatLiveRoom != null) {
                    C1E0Z c1e0z = (C1E0Z) formatLiveCloudFeedCard.b1.getValue();
                    if (c1e0z != null && c1e0z.isExistCloudGameInstance()) {
                        formatLiveCloudFeedCard.LJIJI("multiInstance", true, true);
                    } else {
                        String str = formatLiveCloudFeedCard.K;
                        C1E0A c1e0a = new C1E0A();
                        c1e0a.LJFF.LJ = true;
                        C2278361Dzr.LIZ(str, c1e0a);
                        C1E0Z c1e0z2 = (C1E0Z) formatLiveCloudFeedCard.b1.getValue();
                        if (c1e0z2 != null) {
                            formatLiveXplayEngineLIZ = c1e0z2.LIZ();
                        }
                        C1E0A c1e0aLJIIIZ2 = C2278361Dzr.LJIIIZ(formatLiveCloudFeedCard.K);
                        if (c1e0aLJIIIZ2 != null) {
                            c1e0aLJIIIZ2.LIZJ = formatLiveRoom;
                            C1E04 c1e046 = c1e0aLJIIIZ2.LJFF;
                            c1e046.LIZIZ = formatLiveXplayEngineLIZ;
                            c1e046.LJ = true;
                        }
                        formatLiveCloudFeedCard.LJIJJLI();
                        if (formatLiveXplayEngineLIZ != null && (c1e0aLJIIIZ = C2278361Dzr.LJIIIZ(formatLiveCloudFeedCard.K)) != null && (c1e04 = c1e0aLJIIIZ.LJFF) != null) {
                            FormatLiveRoom.CharacterInfo characterInfo = formatLiveRoom.getCharacterInfo();
                            if (characterInfo == null || !characterInfo.getEnableHotLoad()) {
                                z = false;
                            }
                            c1e04.LJIJ = z;
                            ?? r22 = new C12DI() { // from class: com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard$getXplayListener$1
                                @Override // X.C12DI
                                public void onPlayEvent(int i2, JSONObject jSONObject) {
                                }

                                @Override // X.C12DI
                                public final void LIZ() {
                                    formatLiveCloudFeedCard.LJIJI("xplayError", true, true);
                                }

                                @Override // X.C12DI
                                public final void LIZIZ() {
                                    C1E04 c1e0452 = formatLiveCloudFeedCard.N;
                                    if (c1e0452 != null) {
                                        c1e0452.LIZ(ConstValue$LinkStatus.LINK_STATUS_INITIALIZING);
                                    }
                                }

                                @Override // X.C12DI
                                public final void LIZJ() {
                                    formatLiveCloudFeedCard.LJIJI("xplayError", true, true);
                                }

                                @Override // X.C12DI
                                public final void LIZLLL() {
                                    C1E04 c1e0452 = formatLiveCloudFeedCard.N;
                                    if (c1e0452 != null) {
                                        c1e0452.LIZ(ConstValue$LinkStatus.LINK_STATUS_ERROR);
                                    }
                                }

                                @Override // X.C12DI
                                public final void onError() {
                                    formatLiveCloudFeedCard.LJIJI("xplayError", true, true);
                                }

                                @Override // X.C12DI
                                public final void onInitSuccess() {
                                    C1E02 c1e0232;
                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard2 = formatLiveCloudFeedCard;
                                    if (!formatLiveCloudFeedCard2.V0) {
                                        C1E04 c1e0452 = formatLiveCloudFeedCard2.N;
                                        if (c1e0452 != null && (c1e0232 = c1e0452.LIZIZ) != null) {
                                            c1e0232.play();
                                        }
                                        formatLiveCloudFeedCard.p1 = true;
                                    }
                                }

                                @Override // X.C12DI
                                public final void onPlaySuccess() {
                                    C1E02 c1e0232;
                                    C1E02 c1e024;
                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard2 = formatLiveCloudFeedCard;
                                    if (!formatLiveCloudFeedCard2.I && (c1e024 = formatLiveCloudFeedCard2.f5361X) != null) {
                                        c1e024.pause();
                                    }
                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard3 = formatLiveCloudFeedCard;
                                    if (formatLiveCloudFeedCard3.p1) {
                                        formatLiveCloudFeedCard3.p1 = false;
                                        C1E04 c1e0452 = formatLiveCloudFeedCard3.N;
                                        if (c1e0452 != null && (c1e0232 = c1e0452.LIZIZ) != null) {
                                            c1e0232.pause();
                                        }
                                    }
                                }

                                @Override // X.C12DI
                                public final void onReceiveCustomMsg(String str2) {
                                    if (formatLiveCloudFeedCard.V0) {
                                        return;
                                    }
                                    C1E00 c1e00 = (C1E00) GsonProtectorUtils.fromJson(new Gson(), String.valueOf(str2), C1E00.class);
                                    int iLIZIZ = c1e00.LIZIZ();
                                    if (iLIZIZ == FormatLiveXplayMsgType.CloudGameMsgType_GameReady.getType()) {
                                        C1E02 c1e0232 = formatLiveCloudFeedCard.f5361X;
                                        if (c1e0232 != null) {
                                            c1e0232.play();
                                        }
                                        FormatLiveCloudFeedCard formatLiveCloudFeedCard2 = formatLiveCloudFeedCard;
                                        formatLiveCloudFeedCard2.getClass();
                                        MapModeKtxKt.runOnUiThread(formatLiveCloudFeedCard2, 0L, new ALambdaS880S0100000_49(formatLiveCloudFeedCard2, 31));
                                        final FormatLiveCloudFeedCard formatLiveCloudFeedCard3 = formatLiveCloudFeedCard;
                                        FrameLayout frameLayout = formatLiveCloudFeedCard3.D;
                                        if (frameLayout != null) {
                                            TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard$getXplayListener$1$onReceiveCustomMsg$1
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard4 = formatLiveCloudFeedCard3;
                                                    C1E02 c1e024 = formatLiveCloudFeedCard4.f5361X;
                                                    if (c1e024 == null) {
                                                        return;
                                                    }
                                                    if (formatLiveCloudFeedCard4.I) {
                                                        c1e024.play();
                                                        C1E02 c1e025 = formatLiveCloudFeedCard3.f5361X;
                                                        if (c1e025 != null) {
                                                            c1e025.unMute();
                                                        }
                                                    } else {
                                                        c1e024.pause();
                                                    }
                                                    C1E04 c1e0452 = formatLiveCloudFeedCard3.N;
                                                    if (c1e0452 != null) {
                                                        c1e0452.LIZ(ConstValue$LinkStatus.LINK_STATUS_NORMAL);
                                                    }
                                                    C1E04 c1e0462 = formatLiveCloudFeedCard3.N;
                                                    if (c1e0462 != null) {
                                                        c1e0462.LJII = System.currentTimeMillis();
                                                    }
                                                    formatLiveCloudFeedCard3.LJIILL();
                                                    formatLiveCloudFeedCard3.LJJIIJ();
                                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard5 = formatLiveCloudFeedCard3;
                                                    if (formatLiveCloudFeedCard5.g1) {
                                                        formatLiveCloudFeedCard5.LJJII(AFLambdaS347S0000000_49.get$arr$(23));
                                                    }
                                                }
                                            }, 2000L);
                                            return;
                                        }
                                        return;
                                    }
                                    if (iLIZIZ == FormatLiveXplayMsgType.CloudGameMsgType_PlayerJoin.getType()) {
                                        C1E04 c1e0452 = formatLiveCloudFeedCard.N;
                                        if (c1e0452 == null || !c1e0452.LJIJ) {
                                            return;
                                        }
                                        C1E03.LIZ.getClass();
                                        C1E03.LIZJ(c1e0452);
                                        return;
                                    }
                                    if (iLIZIZ != FormatLiveXplayMsgType.CloudGameMsgType_UEEngineError.getType()) {
                                        return;
                                    }
                                    FormatLiveCloudFeedCard formatLiveCloudFeedCard4 = formatLiveCloudFeedCard;
                                    try {
                                        Integer numLIZ = ((C503980Jir) new Gson().fromJson(c1e00.LIZ(), C503980Jir.class)).LIZ();
                                        int code = EngineErrorCode.NoError.getCode();
                                        if (numLIZ == null || numLIZ.intValue() != code) {
                                            int code2 = EngineErrorCode.LoginError.getCode();
                                            if (numLIZ != null && numLIZ.intValue() == code2) {
                                                formatLiveCloudFeedCard4.LJIJI("xplayError", true, true);
                                            } else {
                                                int code3 = EngineErrorCode.BGMDownFailed.getCode();
                                                if (numLIZ == null || numLIZ.intValue() == code3) {
                                                }
                                            }
                                        }
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.for.l.fee73.cloudplay.FormatLiveCloudFeedCard$getXplayListener$1", "orec1cusms", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                            };
                            formatLiveCloudFeedCard.f5362Y = r22;
                            Context context = formatLiveCloudFeedCard.c;
                            if (context != null) {
                                C1E03.LIZ.getClass();
                                C1E03.LIZLLL(context, formatLiveXplayEngineLIZ, formatLiveRoom, c1e04, r22);
                            }
                        }
                        formatLiveCloudFeedCard.LJJIII();
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
