package X;

import X.C0R8G;
import X.C0R93;
import X.C0R9E;
import X.C0RXM;
import X.C1G59;
import X.C418540GMn;
import X.C697930RJc;
import X.C697950RJe;
import X.C698000RJj;
import X.C698080RJr;
import X.InterfaceC1759540vmP;
import X.InterfaceC688630Qt0;
import X.InterfaceC692890Qzs;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.DispatchPath;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.photo.jump.ShootPhotoJumperKt;
import com.ss.android.ugc.aweme.property.FixCleanUselessRecordDraft;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.ToolShootPhotoFixPreviewStop;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.TakePhotoService;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.check.JumpProgressRuntimeException;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VERecorder;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0RJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697950RJe extends AbstractC753930Tb2 {
    public final Function0<InterfaceC692890Qzs> a;
    public final Function0<InterfaceC688630Qt0> b;
    public final C0RJS c;
    public int d;
    public final Lazy e;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof ShortVideoContext) {
                if (next != null) {
                    ShortVideoContext shortVideoContext = (ShortVideoContext) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C697930RJc) {
                            if (next2 != null) {
                                C697930RJc c697930RJc = (C697930RJc) next2;
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                InterfaceC1759540vmP interfaceC1759540vmP = new InterfaceC1759540vmP() { // from class: X.0RJn
                                    @Override // X.InterfaceC1759540vmP
                                    public final void LIZ(HashMap<String, String> infoMap) {
                                        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
                                        InterfaceC692890Qzs interfaceC692890QzsInvoke = this.LIZ.a.invoke();
                                        if (interfaceC692890QzsInvoke != null) {
                                            interfaceC692890QzsInvoke.xR0(infoMap);
                                        }
                                    }
                                };
                                final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                                C0R93 c0r93 = new C0R93() { // from class: X.0RJh
                                    @Override // X.C0R93
                                    public final void LIZ(Object info, DispatchPath dispatchPath) {
                                        Intrinsics.checkNotNullParameter(info, "info");
                                        Intrinsics.checkNotNullParameter(dispatchPath, "dispatchPath");
                                        startNodeCallback.LIZ(info, dispatchPath);
                                    }

                                    @Override // X.C0R93
                                    public final void LIZJ(int i, Throwable t2) {
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                        startNodeCallback.LIZJ(i, t2);
                                    }

                                    @Override // X.C0R93
                                    public final void LIZIZ(Object obj, boolean z) {
                                        IMediaController mediaController;
                                        if (((Boolean) ToolShootPhotoFixPreviewStop.LIZ.getValue()).booleanValue() && (mediaController = this.c.getMediaController()) != null) {
                                            mediaController.LJJJLZIJ(null);
                                        }
                                        startNodeCallback.LIZIZ(obj, z);
                                    }
                                };
                                if (!((C698000RJj) this.e.getValue()).LIZ()) {
                                    LIZLLL(c697930RJc, interfaceC1759540vmP, shortVideoContext, c0r93, jCurrentTimeMillis);
                                    return;
                                } else {
                                    LJ(c697930RJc, interfaceC1759540vmP, shortVideoContext, c0r93, jCurrentTimeMillis);
                                    return;
                                }
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.ShootPhotoParams");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
    }

    public C697950RJe(C0RJS takePhotoService, Function0 recordControlApi, Function0 stickerApi) {
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        Intrinsics.checkNotNullParameter(takePhotoService, "takePhotoService");
        this.a = recordControlApi;
        this.b = stickerApi;
        this.c = takePhotoService;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(263));
    }

    public final void LIZLLL(final C697930RJc c697930RJc, final InterfaceC1759540vmP interfaceC1759540vmP, final ShortVideoContext shortVideoContext, final C0R93 c0r93, final long j) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IMediaController mediaController = this.c.getMediaController();
        if (mediaController != null) {
            mediaController.LJIIZILJ(c697930RJc.LJI, c697930RJc.LIZJ, c697930RJc.LIZLLL, c697930RJc.LIZIZ, interfaceC1759540vmP, c697930RJc.LJ, new VERecorder.IVEFrameShotScreenCallback() { // from class: X.0RJg
                /* JADX WARN: Type inference failed for: r5v3, types: [T, X.0R8G] */
                @Override // com.ss.android.vesdk.VERecorder.IVEFrameShotScreenCallback
                public final void onShotScreen(VEFrame vEFrame, int i) {
                    boolean z;
                    boolean z2;
                    VEFrame.FrameBase frame;
                    int i2;
                    int i3;
                    String effectId;
                    Effect currentEffect;
                    Effect currentEffect2;
                    int iIntValue;
                    VEFrame.FrameBase frame2;
                    String str;
                    String effectId2;
                    Effect currentEffect3;
                    Effect currentEffect4;
                    InterfaceC692890Qzs interfaceC692890QzsInvoke;
                    VEFrame.TextureDescFrame textureDescFrame;
                    final Integer numValueOf = Integer.valueOf(i);
                    C0RXM c0rxm = C0RXM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IVEFrameShotScreenCallback bitmap ret shotScreenForPhoto  callback invoked，veFrame:");
                    sb.append(vEFrame);
                    sb.append(", ret:");
                    sb.append(numValueOf);
                    C1G59.LJIILJJIL(c0rxm, "PhotoShoot", StringBuilderCache.release(sb));
                    boolean z3 = true;
                    if (vEFrame == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String strLJIIJ = null;
                    if (vEFrame != null && vEFrame.getFrame() != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (vEFrame != null) {
                        frame = vEFrame.getFrame();
                    } else {
                        frame = null;
                    }
                    boolean z4 = !(frame instanceof VEFrame.TextureDescFrame);
                    Object value = VEConfigCenter.getInstance().getValue("ve_shared_egl_context_for_camera_texture_to_editor").getValue();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("veAB check: value:");
                    sb2.append(value);
                    C1G59.LJIILJJIL(c0rxm, "PhotoShoot", StringBuilderCache.release(sb2));
                    if (shortVideoContext.LJJJI()) {
                        i2 = c697930RJc.LIZLLL;
                    } else {
                        i2 = c697930RJc.LIZJ;
                    }
                    if (shortVideoContext.LJJJI()) {
                        i3 = c697930RJc.LIZJ;
                    } else {
                        i3 = c697930RJc.LIZLLL;
                    }
                    if (!z && !z2 && !z4) {
                        Ref.ObjectRef<C0R8G> objectRef2 = objectRef;
                        C697930RJc c697930RJc2 = c697930RJc;
                        String str2 = c697930RJc2.LJI;
                        String str3 = c697930RJc2.LJFF;
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (vEFrame != null) {
                            frame2 = vEFrame.getFrame();
                        } else {
                            frame2 = null;
                        }
                        if ((frame2 instanceof VEFrame.TextureDescFrame) && (textureDescFrame = (VEFrame.TextureDescFrame) frame2) != null) {
                            str = textureDescFrame.a;
                        } else {
                            str = null;
                        }
                        objectRef2.element = new C0R8G(i2, i3, str2, null, str3, iIntValue, false, "gl_cache", str, null, 512);
                        C0R8G c0r8g = objectRef.element;
                        if (c0r8g != null) {
                            c0r8g.LJIIJ = j;
                            c0r8g.LJIIJJI = System.currentTimeMillis();
                        }
                        C0R8G c0r8g2 = objectRef.element;
                        if (c0r8g2 != null) {
                            c0r8g2.LJII = "gl_cache";
                        }
                        C1G59.LJIILJJIL(c0rxm, "PhotoShoot", "IVEFrameShotScreenCallback success frame is TextureDescFrame");
                        if (((Boolean) FixCleanUselessRecordDraft.LIZ.getValue()).booleanValue() && (interfaceC692890QzsInvoke = this.a.invoke()) != null) {
                            interfaceC692890QzsInvoke.yE0();
                        }
                        c0r93.LIZIZ(new C0R9E(objectRef.element, null), false);
                        if (numValueOf == null || numValueOf.intValue() != 0) {
                            z3 = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z3);
                        InterfaceC688630Qt0 interfaceC688630Qt0Invoke = this.b.invoke();
                        if (interfaceC688630Qt0Invoke != null && (currentEffect4 = interfaceC688630Qt0Invoke.getCurrentEffect()) != null) {
                            effectId2 = currentEffect4.getEffectId();
                        } else {
                            effectId2 = null;
                        }
                        InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = this.b.invoke();
                        if (interfaceC688630Qt0Invoke2 != null && (currentEffect3 = interfaceC688630Qt0Invoke2.getCurrentEffect()) != null) {
                            strLJIIJ = C418540GMn.LJIIJ(currentEffect3);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ret error: ");
                        sb3.append(numValueOf);
                        C698080RJr.LIZJ("gl_cache", boolValueOf, numValueOf, true, true, false, effectId2, strLJIIJ, "infini_single_gl_cache_effect", StringBuilderCache.release(sb3));
                        if (numValueOf != null && numValueOf.intValue() == 0) {
                            IPM.LIZ.LIZLLL("tool_perf_start_record", "ve_callback", null, AFLambdaS371S0000000_16.get$arr$(132));
                            return;
                        }
                        IPM ipm = IPM.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("client_ve_callback_error: ");
                        sb4.append(numValueOf);
                        ipm.LIZJ(1L, null, "tool_perf_start_record", StringBuilderCache.release(sb4), null);
                        return;
                    }
                    C1G59.LJIILJJIL(c0rxm, "PhotoShoot", "glcache is null, do normal shotScreen");
                    Boolean bool = Boolean.FALSE;
                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke3 = this.b.invoke();
                    if (interfaceC688630Qt0Invoke3 != null && (currentEffect2 = interfaceC688630Qt0Invoke3.getCurrentEffect()) != null) {
                        effectId = currentEffect2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke4 = this.b.invoke();
                    if (interfaceC688630Qt0Invoke4 != null && (currentEffect = interfaceC688630Qt0Invoke4.getCurrentEffect()) != null) {
                        strLJIIJ = C418540GMn.LJIIJ(currentEffect);
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("originFrameIsNull:");
                    sb5.append(z);
                    sb5.append(",textureDescFrameIsNull:");
                    sb5.append(z2);
                    sb5.append(",typeError:");
                    sb5.append(z4);
                    sb5.append(",veAB check: value:");
                    sb5.append(value);
                    C698080RJr.LIZJ("gl_cache", bool, numValueOf, true, true, false, effectId, strLJIIJ, "infini_single_gl_cache_effect", StringBuilderCache.release(sb5));
                    IPM.LIZ.LIZ(0L, "tool_perf_start_record", AFLambdaS371S0000000_16.get$arr$(133));
                    IMediaController mediaController2 = this.c.getMediaController();
                    if (mediaController2 == null) {
                        return;
                    }
                    final C697930RJc c697930RJc3 = c697930RJc;
                    String str4 = c697930RJc3.LJI;
                    int i4 = c697930RJc3.LIZJ;
                    int i5 = c697930RJc3.LIZLLL;
                    Bitmap.CompressFormat compressFormat = c697930RJc3.LIZIZ;
                    final C697950RJe c697950RJe = this;
                    final Ref.ObjectRef<C0R8G> objectRef3 = objectRef;
                    final long j2 = j;
                    final C0R93 c0r932 = c0r93;
                    final InterfaceC1759540vmP interfaceC1759540vmP2 = interfaceC1759540vmP;
                    final ShortVideoContext shortVideoContext2 = shortVideoContext;
                    final int i6 = i2;
                    final int i7 = i3;
                    mediaController2.LJJ(str4, i4, i5, compressFormat, null, new Function2<Bitmap, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.photo.jump.tasks.TakePhotoByGLCacheTask$shootScreen$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.photo.jump.tasks.TakePhotoByGLCacheTask$shootScreen$1$3$1", f = "TakePhotoByGLCacheTask.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.photo.jump.tasks.TakePhotoByGLCacheTask$shootScreen$1$3$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public final /* synthetic */ ShortVideoContext $context;
                            public final /* synthetic */ InterfaceC1759540vmP $infoCallback;
                            public final /* synthetic */ C0R93 $nodeCallback;
                            public final /* synthetic */ C697930RJc $shootParams;
                            public final /* synthetic */ long $startTime;
                            public int label;
                            public final /* synthetic */ C697950RJe this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(C697950RJe c697950RJe, C697930RJc c697930RJc, InterfaceC1759540vmP interfaceC1759540vmP, ShortVideoContext shortVideoContext, C0R93 c0r93, long j, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.this$0 = c697950RJe;
                                this.$shootParams = c697930RJc;
                                this.$infoCallback = interfaceC1759540vmP;
                                this.$context = shortVideoContext;
                                this.$nodeCallback = c0r93;
                                this.$startTime = j;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.this$0, this.$shootParams, this.$infoCallback, this.$context, this.$nodeCallback, this.$startTime, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i != 0) {
                                    if (i == 1) {
                                        ResultKt.throwOnFailure(obj);
                                    } else {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                } else {
                                    ResultKt.throwOnFailure(obj);
                                    long jLIZLLL = ((C698000RJj) this.this$0.e.getValue()).LIZLLL();
                                    this.label = 1;
                                    if (DelayKt.delay(jLIZLLL, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                this.this$0.LJ(this.$shootParams, this.$infoCallback, this.$context, this.$nodeCallback, this.$startTime);
                                return Unit.INSTANCE;
                            }
                        }

                        /* JADX WARN: Type inference failed for: r3v0, types: [T, X.0R8G] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num) {
                            boolean z5;
                            String effectId3;
                            String strLJIIJ2;
                            int iIntValue2;
                            InterfaceC692890Qzs interfaceC692890QzsInvoke2;
                            Effect currentEffect5;
                            Effect currentEffect6;
                            Bitmap bitmap2 = bitmap;
                            Integer num2 = num;
                            if (bitmap2 != null && num2 != null && num2.intValue() == 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            Boolean boolValueOf2 = Boolean.valueOf(z5);
                            InterfaceC688630Qt0 interfaceC688630Qt0Invoke5 = c697950RJe.b.invoke();
                            if (interfaceC688630Qt0Invoke5 != null && (currentEffect6 = interfaceC688630Qt0Invoke5.getCurrentEffect()) != null) {
                                effectId3 = currentEffect6.getEffectId();
                            } else {
                                effectId3 = null;
                            }
                            InterfaceC688630Qt0 interfaceC688630Qt0Invoke6 = c697950RJe.b.invoke();
                            if (interfaceC688630Qt0Invoke6 != null && (currentEffect5 = interfaceC688630Qt0Invoke6.getCurrentEffect()) != null) {
                                strLJIIJ2 = C418540GMn.LJIIJ(currentEffect5);
                            } else {
                                strLJIIJ2 = null;
                            }
                            C698080RJr.LIZIZ(LiveAudienceAvatarConfig.DEFAULT, boolValueOf2, num2, effectId3, strLJIIJ2, true, true, true, "infini_single_normal_effect");
                            if (bitmap2 != null) {
                                Ref.ObjectRef<C0R8G> objectRef4 = objectRef3;
                                int i8 = i6;
                                int i9 = i7;
                                C697930RJc c697930RJc4 = c697930RJc3;
                                String str5 = c697930RJc4.LJI;
                                String str6 = c697930RJc4.LJFF;
                                Integer num3 = numValueOf;
                                if (num3 != null) {
                                    iIntValue2 = num3.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                objectRef4.element = new C0R8G(i8, i9, str5, bitmap2, str6, iIntValue2, false, "gl_cache_error", null, null, CameraPositionConfigMaxFrameSize.DEFAULT);
                                C0R8G c0r8g3 = objectRef3.element;
                                Intrinsics.checkNotNull(c0r8g3);
                                c0r8g3.LJIIJ = j2;
                                C0R8G c0r8g4 = objectRef3.element;
                                Intrinsics.checkNotNull(c0r8g4);
                                c0r8g4.LJIIJJI = System.currentTimeMillis();
                                C1G59.LJIILJJIL(C0RXM.LIZIZ, "PhotoShoot", "bitmap ret shotScreenForPhoto by origin bitmap callback");
                                IPM.LIZ.LIZLLL("tool_perf_start_record", "ve_callback", null, AFLambdaS371S0000000_16.get$arr$(134));
                                if (((Boolean) FixCleanUselessRecordDraft.LIZ.getValue()).booleanValue() && (interfaceC692890QzsInvoke2 = c697950RJe.a.invoke()) != null) {
                                    interfaceC692890QzsInvoke2.yE0();
                                }
                                c0r932.LIZIZ(new C0R9E(objectRef3.element, null), false);
                            } else {
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(c697950RJe, c697930RJc3, interfaceC1759540vmP2, shortVideoContext2, c0r932, j2, null), 3, null);
                            }
                            return Unit.INSTANCE;
                        }
                    }, interfaceC1759540vmP, c697930RJc.LJ, shortVideoContext.N6);
                }
            }, shortVideoContext.N6);
        }
    }

    public final void LJ(final C697930RJc c697930RJc, final InterfaceC1759540vmP interfaceC1759540vmP, final ShortVideoContext shortVideoContext, final C0R93 c0r93, final long j) {
        String effectId;
        Effect currentEffect;
        Effect currentEffect2;
        if (this.d < ((C698000RJj) this.e.getValue()).LIZJ()) {
            this.d++;
            C0RXM c0rxm = C0RXM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shotScreenForPhoto retryCount:");
            sb.append(this.d);
            C1G59.LJIILJJIL(c0rxm, "TakePhotoByGLCacheTask", StringBuilderCache.release(sb));
            if (((Boolean) RecordCameraFlowRefactor.LIZLLL.getValue()).booleanValue()) {
                TakePhotoService.TakePhotoConfig takePhotoConfigLIZ = ShootPhotoJumperKt.LIZ(c697930RJc);
                TakePhotoService.TakePhotoConfig.TakePhotoStrategy takePhotoStrategy = TakePhotoService.TakePhotoConfig.TakePhotoStrategy.GL_CACHE;
                Intrinsics.checkNotNullParameter(takePhotoStrategy, "<set-?>");
                takePhotoConfigLIZ.LJIIIIZZ = takePhotoStrategy;
                takePhotoConfigLIZ.LJIIZILJ = interfaceC1759540vmP;
                takePhotoConfigLIZ.LIZ = j;
                InterfaceC688630Qt0 interfaceC688630Qt0Invoke = this.b.invoke();
                String strLJIIJ = null;
                if (interfaceC688630Qt0Invoke != null && (currentEffect2 = interfaceC688630Qt0Invoke.getCurrentEffect()) != null) {
                    effectId = currentEffect2.getEffectId();
                } else {
                    effectId = null;
                }
                takePhotoConfigLIZ.LJIILIIL = effectId;
                InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = this.b.invoke();
                if (interfaceC688630Qt0Invoke2 != null && (currentEffect = interfaceC688630Qt0Invoke2.getCurrentEffect()) != null) {
                    strLJIIJ = C418540GMn.LJIIJ(currentEffect);
                }
                takePhotoConfigLIZ.LJIILJJIL = strLJIIJ;
                takePhotoConfigLIZ.LJIJ = new Function2<C0R8G, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.photo.jump.tasks.TakePhotoByGLCacheTask$shootScreenByService$photoConfig$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.photo.jump.tasks.TakePhotoByGLCacheTask$shootScreenByService$photoConfig$1$1$3", f = "TakePhotoByGLCacheTask.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.photo.jump.tasks.TakePhotoByGLCacheTask$shootScreenByService$photoConfig$1$1$3, reason: invalid class name */
                    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public final /* synthetic */ ShortVideoContext $context;
                        public final /* synthetic */ InterfaceC1759540vmP $infoCallback;
                        public final /* synthetic */ C0R93 $nodeCallback;
                        public final /* synthetic */ C697930RJc $shootParams;
                        public final /* synthetic */ long $startTime;
                        public int label;
                        public final /* synthetic */ C697950RJe this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass3(C697950RJe c697950RJe, C697930RJc c697930RJc, InterfaceC1759540vmP interfaceC1759540vmP, ShortVideoContext shortVideoContext, C0R93 c0r93, long j, Continuation<? super AnonymousClass3> continuation) {
                            super(2, continuation);
                            this.this$0 = c697950RJe;
                            this.$shootParams = c697930RJc;
                            this.$infoCallback = interfaceC1759540vmP;
                            this.$context = shortVideoContext;
                            this.$nodeCallback = c0r93;
                            this.$startTime = j;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass3(this.this$0, this.$shootParams, this.$infoCallback, this.$context, this.$nodeCallback, this.$startTime, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i != 0) {
                                if (i == 1) {
                                    ResultKt.throwOnFailure(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj);
                                long jLIZLLL = ((C698000RJj) this.this$0.e.getValue()).LIZLLL();
                                this.label = 1;
                                if (DelayKt.delay(jLIZLLL, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            this.this$0.LJ(this.$shootParams, this.$infoCallback, this.$context, this.$nodeCallback, this.$startTime);
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(C0R8G c0r8g, Boolean bool) {
                        String str;
                        InterfaceC692890Qzs interfaceC692890QzsInvoke;
                        C0R8G c0r8g2 = c0r8g;
                        boolean zBooleanValue = bool.booleanValue();
                        Integer numValueOf = null;
                        if (c0r8g2 != null) {
                            str = c0r8g2.LJII;
                        } else {
                            str = null;
                        }
                        boolean zAreEqual = Intrinsics.areEqual(str, "gl_cache");
                        if (zBooleanValue) {
                            if (((Boolean) FixCleanUselessRecordDraft.LIZ.getValue()).booleanValue() && (interfaceC692890QzsInvoke = this.this$0.a.invoke()) != null) {
                                interfaceC692890QzsInvoke.yE0();
                            }
                            c0r93.LIZIZ(new C0R9E(c0r8g2, null), false);
                            if (c0r8g2 != null && c0r8g2.LJFF == 0) {
                                IPM.LIZ.LIZLLL("tool_perf_start_record", "ve_callback", null, new ALambdaS26S0010000_16(zAreEqual, 17));
                            } else {
                                IPM ipm = IPM.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("client_ve_callback_error: ");
                                if (c0r8g2 != null) {
                                    numValueOf = Integer.valueOf(c0r8g2.LJFF);
                                }
                                sb2.append(numValueOf);
                                ipm.LIZJ(1L, null, "tool_perf_start_record", StringBuilderCache.release(sb2), null);
                            }
                        } else if (zAreEqual) {
                            IPM.LIZ.LIZ(0L, "tool_perf_start_record", AFLambdaS371S0000000_16.get$arr$(135));
                        } else {
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass3(this.this$0, c697930RJc, interfaceC1759540vmP, shortVideoContext, c0r93, j, null), 3, null);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.c.LIZIZ(takePhotoConfigLIZ);
                return;
            }
            LIZLLL(c697930RJc, interfaceC1759540vmP, shortVideoContext, c0r93, j);
            return;
        }
        c0r93.LIZJ(-50001, new JumpProgressRuntimeException.EffectFrameFetchError("shotScreenForTakePhoto error again when glcache is null "));
        IPM.LIZ.LIZJ(1L, null, "tool_perf_start_record", "client_ve_callback_error", null);
    }
}
