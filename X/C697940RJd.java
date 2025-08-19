package X;

import X.C0R8G;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.photo.jump.ShootPhotoJumperKt;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.ToolShootPhotoFixPreviewStop;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.TakePhotoService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S0503000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0RJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697940RJd extends AbstractC753930Tb2 {
    public final C0RJS a;
    public final Function0<InterfaceC692890Qzs> b;
    public final Function0<InterfaceC688630Qt0> c;
    public final AtomicInteger d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, final C0R93 nodeCallback) {
        int i;
        int i2;
        int i3;
        String strLJIIJ;
        Effect currentEffect;
        Effect currentEffect2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            String effectId = null;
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
                                final int i4 = 1;
                                if (((Boolean) RecordCameraFlowRefactor.LIZLLL.getValue()).booleanValue()) {
                                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                                    if (c697930RJc.LJIIIIZZ) {
                                        i4 = 2;
                                    }
                                    TakePhotoService.TakePhotoConfig takePhotoConfigLIZ = ShootPhotoJumperKt.LIZ(c697930RJc);
                                    TakePhotoService.TakePhotoConfig.TakePhotoStrategy takePhotoStrategy = TakePhotoService.TakePhotoConfig.TakePhotoStrategy.TWO_FRAMES;
                                    Intrinsics.checkNotNullParameter(takePhotoStrategy, "<set-?>");
                                    takePhotoConfigLIZ.LJIIIIZZ = takePhotoStrategy;
                                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke = this.c.invoke();
                                    if (interfaceC688630Qt0Invoke != null && (currentEffect2 = interfaceC688630Qt0Invoke.getCurrentEffect()) != null) {
                                        strLJIIJ = C418540GMn.LJIIJ(currentEffect2);
                                    } else {
                                        strLJIIJ = null;
                                    }
                                    takePhotoConfigLIZ.LJIILJJIL = strLJIIJ;
                                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = this.c.invoke();
                                    if (interfaceC688630Qt0Invoke2 != null && (currentEffect = interfaceC688630Qt0Invoke2.getCurrentEffect()) != null) {
                                        effectId = currentEffect.getEffectId();
                                    }
                                    takePhotoConfigLIZ.LJIILIIL = effectId;
                                    takePhotoConfigLIZ.LJII = shortVideoContext.LJLLLL();
                                    takePhotoConfigLIZ.LJIJ = new Function2<C0R8G, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.photo.jump.tasks.PhotoTakeTaskWithTwoFrames$shootScreenByService$photoConfig$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX WARN: Type inference failed for: r6v1, types: [T, X.0R8G] */
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(C0R8G c0r8g, Boolean bool) {
                                            String str;
                                            C0R8G c0r8g2 = c0r8g;
                                            bool.booleanValue();
                                            if (c0r8g2 != 0) {
                                                str = c0r8g2.LJIIIZ;
                                            } else {
                                                str = null;
                                            }
                                            if (Intrinsics.areEqual(str, "infini_two_frame_effect")) {
                                                objectRef.element = c0r8g2;
                                            } else {
                                                objectRef2.element = c0r8g2;
                                            }
                                            this.LIZLLL(i4, nodeCallback, objectRef.element, objectRef2.element);
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    this.a.LIZIZ(takePhotoConfigLIZ);
                                    return;
                                }
                                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                                Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                                if (c697930RJc.LJIIIIZZ) {
                                    i = 2;
                                } else {
                                    i = 1;
                                }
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
                                IMediaController mediaController = this.a.getMediaController();
                                if (mediaController == null) {
                                    return;
                                }
                                mediaController.LJJJLIIL(c697930RJc.LIZJ, c697930RJc.LIZLLL, c697930RJc.LIZIZ, c697930RJc.LJIIIIZZ, c697930RJc.LJ, new ALambdaS0S0503000_16(objectRef4, c697930RJc, i2, i3, this, i, nodeCallback, objectRef3, 0), new ALambdaS0S0503000_16(objectRef3, c697930RJc, i2, i3, this, i, nodeCallback, objectRef4, 1), new InterfaceC1759540vmP() { // from class: X.0RJm
                                    @Override // X.InterfaceC1759540vmP
                                    public final void LIZ(HashMap<String, String> infoMap) {
                                        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
                                        InterfaceC692890Qzs interfaceC692890QzsInvoke = this.LIZ.b.invoke();
                                        if (interfaceC692890QzsInvoke != null) {
                                            interfaceC692890QzsInvoke.xR0(infoMap);
                                        }
                                    }
                                }, c697930RJc.LJIIIZ, false, c697930RJc.LJIIJ, c697930RJc.LJIIJJI, shortVideoContext.N6, shortVideoContext.LJLLLL());
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.ShootPhotoParams");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C697940RJd(C0RJS takePhotoService, Function0<? extends InterfaceC692890Qzs> recordControlApi, Function0<? extends InterfaceC688630Qt0> stickerApi) {
        Intrinsics.checkNotNullParameter(takePhotoService, "takePhotoService");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        this.a = takePhotoService;
        this.b = recordControlApi;
        this.c = stickerApi;
        this.d = new AtomicInteger(0);
    }

    public final void LIZLLL(int i, C0R93 c0r93, C0R8G c0r8g, C0R8G c0r8g2) {
        boolean z;
        IMediaController mediaController;
        boolean z2 = true;
        this.d.addAndGet(1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PhotoTakeTask] checkTimes: ");
        sb.append(this.d.get());
        sb.append(", needCheckCount: ");
        sb.append(i);
        sb.append(", effectResult: ");
        if (c0r8g != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", originResult: ");
        if (c0r8g2 == null) {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", threadName: ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C0R9I.LIZIZ(StringBuilderCache.release(sb));
        if (this.d.get() >= i) {
            if (((Boolean) ToolShootPhotoFixPreviewStop.LIZ.getValue()).booleanValue() && (mediaController = this.a.getMediaController()) != null) {
                mediaController.LJJJLZIJ(null);
            }
            c0r93.LIZIZ(new C0R9E(c0r8g, c0r8g2), false);
        }
    }
}
