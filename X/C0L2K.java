package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentCameraParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L2K, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L2K extends LogicComponent<C0L2L> implements C0L2L, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public C0L2J c;
    public final ShortVideoContext d;
    public final C0L2K e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        BizData bizData;
        CommentCameraParam commentCameraParam;
        String cmtTipsName;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData;
        super.onCreate();
        this.c = new C0L2J(this.b, this.d);
        Creation creation = this.d.U6;
        ComposerPassData composerPassData2 = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
            composerPassData2 = composerPassData.get(PassDataType.COMMENT_CAMERA);
        }
        if ((composerPassData2 instanceof CommentCameraParam) && (commentCameraParam = (CommentCameraParam) composerPassData2) != null && (cmtTipsName = commentCameraParam.getCmtTipsName()) != null && cmtTipsName.length() != 0) {
            AbstractC2274651Dts abstractC2274651Dts = this.a;
            C0L2J c0l2j = this.c;
            if (c0l2j != null) {
                abstractC2274651Dts.add(R.id.voj, c0l2j, "comment_camera_custom_component");
            }
        }
    }

    public C0L2K(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.d = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.e = this;
    }
}
