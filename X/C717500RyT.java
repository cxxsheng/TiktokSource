package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.common.utility.Lists;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.publish.SkipExtractCoverTaskSwitch;
import com.ss.android.ugc.aweme.publish.SkipExtractCoverUseVeDeviceMemSwitch;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.gamora.editor.NextStepType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0RyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717500RyT extends LogicComponent<InterfaceC717520RyV> implements InterfaceC717520RyV, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final VideoPublishEditModel s0() {
        return (VideoPublishEditModel) this.b.getValue(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C717500RyT.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C717500RyT.class, "brushApiComponent", "getBrushApiComponent()Lcom/ss/android/ugc/aweme/brush/BrushApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public static boolean t0() {
        long jLongValue = ((Number) SkipExtractCoverUseVeDeviceMemSwitch.LIZ.getValue()).longValue();
        if (jLongValue > 0) {
            long j = 1024;
            if (jLongValue > ((int) ((C0SAL.LIZ(C765500Tth.LIZIZ()) / j) / j))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public C717500RyT(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC717540RyX.class);
    }

    @Override // X.InterfaceC717520RyV
    public final C717510RyU b01(NextStepType nextStepType) {
        CommentVideoModel commentVideoModel;
        CanvasVideoData canvasVideoData;
        InterfaceC717540RyX interfaceC717540RyX;
        List<CanvasFilterParam> transformInfo;
        Intrinsics.checkNotNullParameter(nextStepType, "nextStepType");
        if (!SkipExtractCoverTaskSwitch.LIZ().isOpen()) {
            return C717510RyU.LIZJ;
        }
        boolean z = false;
        if (C712950Rr8.LIZ[nextStepType.ordinal()] != 1 || s0().isImageEditMode() || s0().isSendToMultiUser || (((commentVideoModel = s0().commentVideoModel) != null && commentVideoModel.getType() == 5) || VideoPublishEditModelExt.LJJIZ(s0()))) {
            return C717510RyU.LIZJ;
        }
        if ((VideoPublishEditModelExtKt.LJLIL(s0()) && SkipExtractCoverTaskSwitch.LIZ().getSingleImageSwitch()) || (s0().isMultiVideoEditNoPhoto() && SkipExtractCoverTaskSwitch.LIZ().getMultiVideoSwitch())) {
            if (s0().hasStickers() || s0().hasAddEditPageEffect() || s0().autoEnhanceOn || s0().mTimeEffect != null || Lists.notEmpty(s0().mEffectList) || s0().getFilterModel().getFilter() != 0 || (((canvasVideoData = s0().canvasVideoData) != null && (transformInfo = canvasVideoData.getTransformInfo()) != null && (!transformInfo.isEmpty())) || (((interfaceC717540RyX = (InterfaceC717540RyX) this.c.getValue(this, d[1])) != null && interfaceC717540RyX.Pb()) || s0().getAdvanceEditorModel().isAdvancedEditDraft() || s0().getSlideImageTemplateModel().getUseImageTemplate() || s0().getSlideGenericTemplateModel().getUseGenericTemplate()))) {
                if (SkipExtractCoverTaskSwitch.LIZ().getSupportVe() && t0()) {
                    z = true;
                }
                return new C717510RyU(z, true);
            }
            return new C717510RyU(true, false);
        }
        if (((SkipExtractCoverTaskSwitch.LIZ().getMvSwitch() && (VideoPublishEditModelExt.LJJJ(s0()) || s0().isSmartMovieType())) || SkipExtractCoverTaskSwitch.LIZ().getOtherTypeSwitch()) && SkipExtractCoverTaskSwitch.LIZ().getSupportVe() && t0()) {
            return new C717510RyU(true, true);
        }
        return C717510RyU.LIZJ;
    }
}
