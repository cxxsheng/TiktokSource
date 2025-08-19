package Y;

import X.C0SXI;
import X.C721470SBq;
import X.C728670SbO;
import X.C744140T0v;
import X.InterfaceC679930Qey;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.compile.TextStickerCompileResult;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerCoverExtraData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.PreviewImageInfo;
import com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr;
import io.reactivex.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AContinuationS184S0300000_17 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS184S0300000_17 aContinuationS184S0300000_17, Task task) {
        C0SXI c0sxi = (C0SXI) aContinuationS184S0300000_17.l0;
        ArrayList arrayList = (ArrayList) aContinuationS184S0300000_17.l1;
        InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aContinuationS184S0300000_17.l2;
        c0sxi.getClass();
        Task.whenAll(arrayList).continueWith(new AContinuationS303S0200000_17(c0sxi, interfaceC679930Qey, 1), Task.UI_THREAD_EXECUTOR);
        return null;
    }

    public static final Object then$0(AContinuationS184S0300000_17 aContinuationS184S0300000_17, Task task) {
        PreviewImageInfo previewInfo = ((ImageEditBean) aContinuationS184S0300000_17.l0).getPreviewInfo();
        previewInfo.setTempBmpSaving(false);
        previewInfo.setTempBmp(null);
        ((C721470SBq) aContinuationS184S0300000_17.l1).z0();
        Observer observer = (Observer) aContinuationS184S0300000_17.l2;
        if (observer == null) {
            return null;
        }
        observer.onNext(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS184S0300000_17 aContinuationS184S0300000_17, Task task) {
        boolean z;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) result).iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            C744140T0v c744140T0v = (C744140T0v) aContinuationS184S0300000_17.l0;
            EffectTextMgr effectTextMgr = (EffectTextMgr) aContinuationS184S0300000_17.l1;
            EffectTextModel effectTextModel = (EffectTextModel) aContinuationS184S0300000_17.l2;
            try {
                TextStickerCompileResult textStickerCompileResult = (TextStickerCompileResult) arrayList.get(0);
                TextStickerData textStickerData = textStickerCompileResult.textStickerData;
                if (c744140T0v.LIZJ > c744140T0v.LIZIZ) {
                    z = true;
                }
                textStickerData.setCoverExtraData(new TextStickerCoverExtraData(z));
                StickerItemModel stickerItemModel = new StickerItemModel(effectTextMgr.LJIIJ.H, textStickerCompileResult.stickerPath, C728670SbO.LIZ().toJson(textStickerCompileResult.textStickerData), textStickerCompileResult.index, false, 0, 0, 2);
                stickerItemModel.isImageStickerLayer = true;
                effectTextModel.setTextSticker(stickerItemModel);
                effectTextModel.setHasCoverText(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.cov.tex.ef.EffectTextMgr$compileInner$1", "the2", "java/lang/Exception", ProfileManager.VERSION);
                C728670SbO.LIZIZ().LIZ(e);
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS184S0300000_17(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
