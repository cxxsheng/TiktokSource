package com.bytedance.android.live.broadcast.live.newstream;

import X.C0PZK;
import X.C1637570sbg;
import X.C631200OiZ;
import X.C631820OjZ;
import X.C637800OtD;
import X.C637880OtL;
import X.C638960Ov5;
import X.C945080aal;
import X.InterfaceC637750Ot8;
import X.InterfaceC637770OtA;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.broadcast.live.newstream.LiveStream4Holder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.config.LIVECORE_VE_TEXTURE_HD;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveStream4Holder implements C0PZK, InterfaceC637770OtA {
    public InterfaceC639450Ovs LIZ;
    public final C637880OtL LIZIZ = new C637880OtL();
    public Disposable LIZJ;
    public C631820OjZ LIZLLL;
    public C631200OiZ LJ;
    public final InterfaceC637750Ot8 LJFF;

    public LiveStream4Holder() {
        InterfaceC637750Ot8 interfaceC637750Ot8Invoke;
        Function1<? super InterfaceC637770OtA, ? extends InterfaceC637750Ot8> function1 = C637800OtD.LIZ;
        if (function1 != null && (interfaceC637750Ot8Invoke = function1.invoke(this)) != null) {
            this.LJFF = interfaceC637750Ot8Invoke;
        } else {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    @Override // X.C0PZK
    public final void startCapture() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(-1358646918);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.startVideoCapture();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    @Override // X.C0PZK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void stopCapture() {
        /*
            r11 = this;
            X.0Ovs r7 = r11.LIZ
            r2 = 1785993690(0x6a7419da, float:7.3774995E25)
            java.lang.String r1 = "()V"
            r0 = 0
            if (r7 == 0) goto L3d
            r4 = 9200003(0x8c6183, float:1.289195E-38)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7)
            if (r3 != 0) goto L75
            java.lang.Object[] r8 = new java.lang.Object[r0]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7, r8)
            if (r3 != 0) goto L75
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            r10.<init>(r0, r1)
            r10.setHashTokenValue(r2)
            r10.psm = r0
            r4 = 9200003(0x8c6183, float:1.289195E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "stop"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r3 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r3 = r3.isIntercept()
            if (r3 == 0) goto L75
        L3d:
            X.0Ovs r7 = r11.LIZ
            if (r7 == 0) goto L74
            r4 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7)
            if (r3 != 0) goto L79
            java.lang.Object[] r8 = new java.lang.Object[r0]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7, r8)
            if (r3 != 0) goto L79
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            r10.<init>(r0, r1)
            r10.setHashTokenValue(r2)
            r10.psm = r0
            r4 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "stopVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L79
        L74:
            return
        L75:
            r7.stop()
            goto L3d
        L79:
            r7.stopVideoCapture()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.live.newstream.LiveStream4Holder.stopCapture():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    @Override // X.C0PZK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void destroy() {
        /*
            r11 = this;
            X.0OjZ r0 = r11.LIZLLL
            r2 = 0
            if (r0 == 0) goto La
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r0.d
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r0, r2)
        La:
            X.0OiZ r0 = r11.LJ
            if (r0 == 0) goto L13
            java.util.ArrayList<X.0OiN> r0 = r0.a
            r0.clear()
        L13:
            X.0OtL r1 = r11.LIZIZ
            X.0Ovs r0 = r1.g
            if (r0 == 0) goto L1c
            r0.LIZLLL(r2, r2, r2)
        L1c:
            X.0OuB r0 = r1.b
            if (r0 == 0) goto L23
            r0.release()
        L23:
            X.0Ot9 r0 = r1.a
            if (r0 == 0) goto L2a
            r0.LLIILII()
        L2a:
            java.util.ArrayList<X.0QJe> r0 = r1.i
            r0.clear()
            X.0Ot8 r0 = r11.LJFF
            r0.onDestroy()
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig> r0 = X.C917970Zt2.LJIIIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig r0 = (com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig) r0
            boolean r0 = r0.isAudioDecoderEnabled()
            if (r0 == 0) goto L4f
            X.0Ovs r0 = r11.LIZ
            if (r0 == 0) goto L4f
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r0.getLiveCore()
            if (r0 == 0) goto L4f
            r0.setAudioDecodedDataListener(r2)
        L4f:
            X.0Ovs r7 = r11.LIZ
            if (r7 == 0) goto L8c
            r3 = 9200003(0x8c6183, float:1.289195E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto La4
            r1 = 0
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto La4
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r10.<init>(r1, r0)
            r0 = -219412240(0xfffffffff2ec08f0, float:-9.350306E30)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 9200003(0x8c6183, float:1.289195E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "stop"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto La4
        L8c:
            X.0Ovs r0 = r11.LIZ
            if (r0 == 0) goto L93
            r0.release()
        L93:
            X.0OqF r0 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.Boolean>() { // from class: X.0OqF
                static {
                    /*
                        X.0OqF r0 = new X.0OqF
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0OqF) X.0OqF.LIZ X.0OqF
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C635960OqF.<clinit>():void");
                }

                {
                    /*
                        r6 = this;
                        java.lang.String r1 = "live_fix_new_stream_not_set_null"
                        java.lang.String r2 = "音画链路复用Livestream不设为空"
                        java.lang.Boolean r3 = java.lang.Boolean.TRUE
                        r5 = 0
                        r0 = r6
                        r4 = r3
                        r0.<init>(r1, r2, r3, r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C635960OqF.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto La3
            r11.LIZ = r2
        La3:
            return
        La4:
            r7.stop()
            goto L8c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.live.newstream.LiveStream4Holder.destroy():void");
    }

    @Override // X.C0PZK
    public final void pause(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.pause(reason);
        }
    }

    @Override // X.InterfaceC637770OtA
    public final C631200OiZ LIZ(InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        if (this.LJ == null) {
            this.LJ = new C631200OiZ();
        }
        return this.LJ;
    }

    @Override // X.InterfaceC637770OtA
    public final C631820OjZ LIZJ(InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        if (this.LIZLLL == null) {
            this.LIZLLL = new C631820OjZ(LIZ(liveStream));
        }
        return this.LIZLLL;
    }

    @Override // X.C0PZK
    public final void resume(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
                Object[] objArr = {reason};
                if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(154748845);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.resume(reason);
        }
    }

    @Override // X.C0PZK
    public final void LIZIZ(final C638960Ov5 c638960Ov5, final boolean z, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0OtB
            /* JADX WARN: Type inference failed for: r0v15, types: [X.0OjE] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<InterfaceC639450Ovs> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livestream init start async = ");
                sb.append(z);
                ALogger.i("LiveStream4Holder", StringBuilderCache.release(sb));
                LiveStream4Holder liveStream4Holder = this;
                final InterfaceC639450Ovs interfaceC639450OvsLIZ = liveStream4Holder.LJFF.LIZ(c638960Ov5, LiveMode.VIDEO);
                if (interfaceC639450OvsLIZ == null) {
                    emitter.onError(new Exception("init liveStream error."));
                } else {
                    final C637880OtL c637880OtL = this.LIZIZ;
                    c637880OtL.getClass();
                    c637880OtL.g = interfaceC639450OvsLIZ;
                    Boolean value = C637790OtC.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    interfaceC639450OvsLIZ.enableEffect(value.booleanValue());
                    Intrinsics.checkNotNull(c637880OtL, "null cannot be cast to non-null type com.ss.avframework.livestreamv2.filter.IFilterManager.EffectMsgListener");
                    interfaceC639450OvsLIZ.LIZLLL(c637880OtL, c637880OtL, (IFilterManager.EffectMsgListener) C02OF.LIZ(c637880OtL));
                    c637880OtL.b = interfaceC639450OvsLIZ.LJIJI();
                    c637880OtL.c = new C630360OhD(interfaceC639450OvsLIZ.LJIJJ());
                    c637880OtL.d = new InterfaceC631630OjG() { // from class: X.0OjE
                        @Override // X.InterfaceC631630OjG
                        public final C630360OhD getHandler() {
                            C630360OhD c630360OhD;
                            InterfaceC639450Ovs interfaceC639450Ovs = interfaceC639450OvsLIZ;
                            if (interfaceC639450Ovs != null && interfaceC639450Ovs.getLiveCore() != null && interfaceC639450OvsLIZ.getLiveCore().getRenderFilter() != null) {
                                C630360OhD c630360OhD2 = c637880OtL.c;
                                if (c630360OhD2 != null) {
                                    c630360OhD2.LIZIZ = interfaceC639450OvsLIZ.getLiveCore().getRenderFilter();
                                }
                                if (interfaceC639450OvsLIZ.LJIJJ() && (c630360OhD = c637880OtL.c) != null) {
                                    c630360OhD.LIZJ = interfaceC639450OvsLIZ.LJIJ();
                                }
                            }
                            return c637880OtL.c;
                        }
                    };
                    Boolean value2 = LIVECORE_VE_TEXTURE_HD.INSTANCE.getValue();
                    Intrinsics.checkNotNull(value2);
                    interfaceC639450OvsLIZ.P(value2.booleanValue());
                    emitter.onNext(interfaceC639450OvsLIZ);
                }
                emitter.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OqL
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.booleanValue() && z) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableCreate = observableCreate.compose(new C945080aal());
            Intrinsics.checkNotNull(observableCreate);
        }
        this.LIZJ = observableCreate.subscribe(new AConsumerS102S0100000_15((Function1) new Function1<InterfaceC639450Ovs, Unit>() { // from class: com.bytedance.android.live.broadcast.live.newstream.LiveStream4Holder$createWithSdkParams$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC639450Ovs interfaceC639450Ovs) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.this$0.LIZ = interfaceC639450Ovs;
                callback.invoke(Boolean.TRUE);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livestream create finished cost = ");
                sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                ALogger.i("LiveStream4Holder", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 7), new AConsumerS102S0100000_15((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.broadcast.live.newstream.LiveStream4Holder$createWithSdkParams$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                callback.invoke(Boolean.FALSE);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livestream init error = ");
                sb.append(th);
                ALogger.e("LiveStream4Holder", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 7));
    }
}
