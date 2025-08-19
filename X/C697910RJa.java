package X;

import X.C0R8G;
import X.C0R9E;
import X.C418540GMn;
import X.C697930RJc;
import X.C698080RJr;
import X.InterfaceC688630Qt0;
import android.text.TextUtils;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.photo.jump.ShootPhotoJumperKt;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.ToolTakePhotoPausePreview;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.TakePhotoService;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS592S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0RJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697910RJa extends AbstractC753930Tb2 {
    public final C0RJS a;
    public final Function0<InterfaceC688630Qt0> b;

    public final boolean LIZLLL() {
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0Invoke = this.b.invoke();
        if (interfaceC688630Qt0Invoke != null) {
            currentEffect = interfaceC688630Qt0Invoke.getCurrentEffect();
        } else {
            currentEffect = null;
        }
        if ((currentEffect == null || !C418540GMn.LJJIJIL(currentEffect)) && !C699860RQn.LJIILIIL(currentEffect, "is_answer_question") && !C0RQX.LJIIIZ(currentEffect) && !C0RQX.LJIIJJI(currentEffect) && !C0RQX.LJIIJ(currentEffect) && !C0RQX.LJJIJLIJ(currentEffect) && !C0RQX.LJJIII(currentEffect) && ((currentEffect == null || TextUtils.isEmpty(currentEffect.getLabels()) || !C699860RQn.LJIIZILJ(currentEffect.getLabels(), "3334")) && !C0RQX.LJIJI(currentEffect) && !C0RQX.LJIJJLI(currentEffect) && !C699860RQn.LJIIJJI(currentEffect))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C697910RJa(C0RJS takePhotoService, Function0<? extends InterfaceC688630Qt0> stickerApi) {
        Intrinsics.checkNotNullParameter(takePhotoService, "takePhotoService");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        this.a = takePhotoService;
        this.b = stickerApi;
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, final C0R93 nodeCallback) {
        final int i;
        ICameraController cameraController;
        ICameraController cameraController2;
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
                    final ShortVideoContext shortVideoContext = (ShortVideoContext) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C697930RJc) {
                            if (next2 != null) {
                                final C697930RJc c697930RJc = (C697930RJc) next2;
                                Iterator<T> it3 = args.LIZ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    if (next3 instanceof C0R9E) {
                                        if (next3 != null) {
                                            final C0R9E c0r9e = (C0R9E) next3;
                                            if (!c697930RJc.LJIIIIZZ) {
                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(c0r9e, false);
                                                if (ToolTakePhotoPausePreview.LIZ() && !LIZLLL() && (cameraController2 = this.a.getCameraController()) != null) {
                                                    cameraController2.LLLI(true);
                                                    return;
                                                }
                                                return;
                                            }
                                            final int i2 = ExtractFrameConfig.LIZ[0];
                                            int i3 = c697930RJc.LIZJ;
                                            if (i2 < i3) {
                                                i = (int) (i2 * ((c697930RJc.LIZLLL * 1.0d) / i3));
                                            } else {
                                                i = c697930RJc.LIZLLL;
                                                i2 = i3;
                                            }
                                            if (((Boolean) RecordCameraFlowRefactor.LIZLLL.getValue()).booleanValue()) {
                                                TakePhotoService.TakePhotoConfig takePhotoConfigLIZ = ShootPhotoJumperKt.LIZ(c697930RJc);
                                                TakePhotoService.TakePhotoConfig.TakePhotoStrategy takePhotoStrategy = TakePhotoService.TakePhotoConfig.TakePhotoStrategy.ORIGIN_FRAME;
                                                Intrinsics.checkNotNullParameter(takePhotoStrategy, "<set-?>");
                                                takePhotoConfigLIZ.LJIIIIZZ = takePhotoStrategy;
                                                takePhotoConfigLIZ.LIZJ = i2;
                                                takePhotoConfigLIZ.LIZLLL = i;
                                                takePhotoConfigLIZ.LJIILL = false;
                                                takePhotoConfigLIZ.LJFF = false;
                                                takePhotoConfigLIZ.LJIJ = new ALambdaS592S0200000_16(c0r9e, nodeCallback, 3);
                                                this.a.LIZIZ(takePhotoConfigLIZ);
                                            } else {
                                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                                IMediaController mediaController = this.a.getMediaController();
                                                if (mediaController != null) {
                                                    mediaController.LJJIJLIJ(c697930RJc.LJII, i2, i, false, c697930RJc.LIZIZ, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.photo.jump.tasks.TakeOriginFrameTask$shootScreen$1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(1);
                                                        }

                                                        /* JADX WARN: Type inference failed for: r2v1, types: [T, X.0R8G] */
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                                            boolean z;
                                                            int iIntValue;
                                                            String effectId;
                                                            int i4;
                                                            int i5;
                                                            Effect currentEffect;
                                                            Effect currentEffect2;
                                                            Integer num2 = num;
                                                            if (num2 != null && num2.intValue() == 0) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            Boolean boolValueOf = Boolean.valueOf(z);
                                                            if (num2 != null) {
                                                                iIntValue = num2.intValue();
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                            Integer numValueOf = Integer.valueOf(iIntValue);
                                                            InterfaceC688630Qt0 interfaceC688630Qt0Invoke = this.this$0.b.invoke();
                                                            String strLJIIJ = null;
                                                            if (interfaceC688630Qt0Invoke != null && (currentEffect2 = interfaceC688630Qt0Invoke.getCurrentEffect()) != null) {
                                                                effectId = currentEffect2.getEffectId();
                                                            } else {
                                                                effectId = null;
                                                            }
                                                            InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = this.this$0.b.invoke();
                                                            if (interfaceC688630Qt0Invoke2 != null && (currentEffect = interfaceC688630Qt0Invoke2.getCurrentEffect()) != null) {
                                                                strLJIIJ = C418540GMn.LJIIJ(currentEffect);
                                                            }
                                                            C698080RJr.LIZIZ(LiveAudienceAvatarConfig.DEFAULT, boolValueOf, numValueOf, effectId, strLJIIJ, true, false, false, "infini_single_normal_origin");
                                                            if (shortVideoContext.LJJJI()) {
                                                                i4 = i;
                                                            } else {
                                                                i4 = i2;
                                                            }
                                                            if (shortVideoContext.LJJJI()) {
                                                                i5 = i2;
                                                            } else {
                                                                i5 = i;
                                                            }
                                                            Ref.ObjectRef<C0R8G> objectRef2 = objectRef;
                                                            C697930RJc c697930RJc2 = c697930RJc;
                                                            objectRef2.element = new C0R8G(i4, i5, c697930RJc2.LJII, null, null, 0, c697930RJc2.LJIIIIZZ, null, null, null, 944);
                                                            C0R9E c0r9e2 = c0r9e;
                                                            c0r9e2.LIZIZ = objectRef.element;
                                                            nodeCallback.LIZIZ(c0r9e2, false);
                                                            return Unit.INSTANCE;
                                                        }
                                                    }, false, shortVideoContext.N6);
                                                }
                                            }
                                            if (ToolTakePhotoPausePreview.LIZ() && !LIZLLL() && (cameraController = this.a.getCameraController()) != null) {
                                                cameraController.LLLI(true);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.tasks.PhotoTakeTaskWithTwoFrames.TakePhotoResult");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.ShootPhotoParams");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
    }
}
