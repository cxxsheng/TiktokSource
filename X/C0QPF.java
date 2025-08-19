package X;

import android.text.TextUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.punished.CreativePunishedPromptComponent;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.CameraPrompt;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QPF, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QPF extends CreativePunishedPromptComponent {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer b;
    public final C0QPF c;
    public final C680160QfL d;
    public boolean e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.d.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0QPF.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.punished.CreativePunishedPromptComponent
    public final void s0(String str) {
        super.s0(str);
        ToolsLogUtil.i(C530450KkS.LIZIZ, "CreativeRecordPunishedPromptComponent", "realShowPrompt");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QPF(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = diContainer;
        this.c = this;
        this.d = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
    }

    @Override // X.InterfaceC683370QkW
    public final void z31(String source) {
        String enterFrom;
        EditReportModel editReportModel;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        CameraPrompt cameraPrompt;
        Intrinsics.checkNotNullParameter(source, "source");
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (cameraPrompt = feature.getCameraPrompt()) != null && Intrinsics.areEqual(cameraPrompt.getDisableRecordPunishedPrompt(), Boolean.TRUE)) {
            return;
        }
        ShortVideoContext shortVideoContext2 = getShortVideoContext();
        if (shortVideoContext2 != null && C701330RWe.LJJJJI(shortVideoContext2)) {
            return;
        }
        ShortVideoContext shortVideoContext3 = getShortVideoContext();
        if (shortVideoContext3 != null && (editReportModel = shortVideoContext3.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (TextUtils.equals(enterFrom, "video_edit_page")) {
            return;
        }
        ShortVideoContext shortVideoContext4 = getShortVideoContext();
        if (shortVideoContext4 != null && shortVideoContext4.y1) {
            return;
        }
        ShortVideoContext shortVideoContext5 = getShortVideoContext();
        if ((shortVideoContext5 != null && shortVideoContext5.b.k) || this.e) {
            return;
        }
        this.e = true;
        ToolsLogUtil.i(C530450KkS.LIZIZ, "CreativeRecordPunishedPromptComponent", "tryShowPrompt");
        t0(source);
    }
}
