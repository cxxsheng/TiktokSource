package X;

import Y.AObjectS289S0100000_29;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.brush.BaseBrushUIComponent;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Rwx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716560Rwx extends BaseBrushUIComponent {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final C680150QfK q;
    public final C680150QfK r;

    public final InterfaceC716520Rwt d1() {
        return (InterfaceC716520Rwt) this.q.getValue(this, s[0]);
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final InterfaceC744940T3x A0() {
        return C2268221DjV.LIZ().LJJIIJ().LJJJI((VideoPublishEditModel) this.r.getValue(this, s[1]), null);
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final NLEEditor D0() {
        C0S1H c0s1h = (C0S1H) d1().Ll().getValue();
        if (c0s1h instanceof C1114490f00) {
            return ((C1114490f00) c0s1h).LLJJIJI().LIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final INLEMediaSession F0() {
        C0S1H c0s1h = (C0S1H) d1().Ll().getValue();
        if (c0s1h instanceof C1114490f00) {
            return ((C1114490f00) c0s1h).LLJJIJI().LIZIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final void P0() {
        d1().Ax().observe(this, new AObjectS289S0100000_29(this, 6));
        super.P0();
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final EditReportModel getEditReportModel() {
        EditReportModel editReportModel = ((BaseShortVideoContext) this.r.getValue(this, s[1])).getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716560Rwx.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C716560Rwx.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final C1396240mKR T0() {
        int iIntValue;
        Integer num = (Integer) d1().Ax().getValue();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return new C1396240mKR(iIntValue, d1().G61(), d1().RF(), 0, 0, d1().NQ());
    }

    @Override // com.ss.android.ugc.aweme.brush.BaseBrushUIComponent
    public final void vx0(boolean z) {
        d1().tc(z, false, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C716560Rwx(ObjectContainer diContainer, EditRootScene parentScene) {
        super(diContainer, parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.q = C680170QfM.LIZ(this.a, InterfaceC716520Rwt.class);
        this.r = C680170QfM.LIZ(this.a, VideoPublishEditModel.class);
    }
}
