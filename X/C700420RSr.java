package X;

import android.app.Activity;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0RSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700420RSr {
    public static List<ComposerInfo> LIZ;

    public static final void LIZIZ(C703670RcA c703670RcA, Effect effect, int i) {
        IEffectController iEffectController;
        ArrayList arrayList = new ArrayList();
        String path = effect.getUnzipPath();
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append(";switchButton;");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        arrayList.add(new ComposerInfo(strRelease, effect.getSdkExtra(), null, C700440RSt.LIZLLL(effect), 4));
        C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ComposerInfo nodePath=");
        sb2.append(strRelease);
        ToolsLogUtil.i(c423330Gc4, StringBuilderCache.release(sb2));
        C703690RcC c703690RcC = c703670RcA.n4;
        if (c703690RcC != null && (iEffectController = c703690RcC.LIZIZ) != null) {
            iEffectController.setNodesByType(arrayList, 60000);
        }
        c703670RcA.v2.getDuetController().LIZLLL(C700440RSt.LIZIZ(effect));
        LIZ = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    public static final void LIZ(Activity activity, final C703670RcA cameraApiComponent, final Function1<? super Boolean, Unit> call) {
        boolean z;
        T t2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(call, "call");
        if (cameraApiComponent.Q.LJII()) {
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = C700480RSx.LIZIZ ? 1 : 0;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r0 = cameraApiComponent.Q.s.o;
            objectRef.element = r0;
            if (r0.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (C700480RSx.LIZIZ) {
                    t2 = "vertical";
                } else {
                    t2 = "horizontal";
                }
                objectRef.element = t2;
            } else {
                intRef.element = cameraApiComponent.Q.s.p;
            }
            if (Intrinsics.areEqual(objectRef.element, "horizontal")) {
                C700490RSy c700490RSy = C700480RSx.LJ;
                if (c700490RSy.LIZJ() != null || C1390150mAc.LIZJ(c700490RSy)) {
                    LIZIZ(cameraApiComponent, C1390150mAc.LIZIZ(c700490RSy), intRef.element);
                    ToolsLogUtil.d(C423330Gc4.LIZIZ, "[duetLayout]: load default duet layout from local");
                    call.invoke(Boolean.TRUE);
                    return;
                }
            }
            if (Intrinsics.areEqual(objectRef.element, "vertical")) {
                C700500RSz c700500RSz = C700480RSx.LIZLLL;
                if (c700500RSz.LIZ != null || C1390150mAc.LIZJ(c700500RSz)) {
                    LIZIZ(cameraApiComponent, C1390150mAc.LIZIZ(c700500RSz), intRef.element);
                    ToolsLogUtil.d(C423330Gc4.LIZIZ, "[duetLayout]: load vertical duet layout from local");
                    call.invoke(Boolean.TRUE);
                    return;
                }
            }
            final C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(activity, true, null);
            EffectManager effectManager = c0gu1LIZIZ.getEffectManager();
            if (effectManager != null) {
                effectManager.fetchEffectListFromCache("duet-layout", new IFetchEffectChannelListener() { // from class: X.0RSs
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                    public final void onFail(ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        call.invoke(Boolean.FALSE);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                        EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                        if (effectChannelResponse2 != null && !Lists.isEmpty(effectChannelResponse2.getAllCategoryEffects())) {
                            C700480RSx.LIZ(effectChannelResponse2.getAllCategoryEffects(), new ALambdaS900S0100000_16(c0gu1LIZIZ, 446), new ALambdaS900S0100000_16(c0gu1LIZIZ, 447));
                            for (Effect effect : effectChannelResponse2.getAllCategoryEffects()) {
                                if (Intrinsics.areEqual(objectRef.element, C700440RSt.LIZLLL(effect)) && c0gu1LIZIZ.LJIJJ(effect)) {
                                    if (C0RQX.LJJIJIL(effect, "camera_front") && Intrinsics.areEqual(cameraApiComponent.j.LIZLLL(), Boolean.TRUE) && cameraApiComponent.getCameraFacing() != 1) {
                                        cameraApiComponent.Db1(C685620Qo9.LIZ(), C1496380ovx.LIZ("bpea-camera_tools_duet_green_screen_sticker_switch"), null);
                                    }
                                    C700420RSr.LIZIZ(cameraApiComponent, effect, intRef.element);
                                    call.invoke(Boolean.TRUE);
                                    return;
                                }
                            }
                        }
                        call.invoke(Boolean.FALSE);
                    }
                });
                return;
            }
            return;
        }
        call.invoke(Boolean.FALSE);
    }
}
