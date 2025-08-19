package X;

import Y.AObjectS154S0100000_16;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QTW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QTW implements IFlowControlUIEditor, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final FragmentActivity b;
    public C1403205Ul c;
    public int d;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
    public final String getUITag() {
        return "IMEmojiEditFlowControlUIEditor";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0QTW.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0QTW.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
    public final FlowControlUIEditor getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1403205Ul c1403205Ul = new C1403205Ul(context);
        this.c = c1403205Ul;
        String string = context.getString(R.string.__res_0x7f113ea9, Integer.valueOf(this.d));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1403205Ul.setNextBtnText(string);
        C1403205Ul c1403205Ul2 = this.c;
        if (c1403205Ul2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextView");
            return null;
        }
        return c1403205Ul2;
    }

    public C0QTW(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, CreationData.class);
        C680150QfK c680150QfKLIZ2 = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        FragmentActivity fragmentActivity = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.b = fragmentActivity;
        KProperty<?>[] kPropertyArr = e;
        this.d = ((CreationData) c680150QfKLIZ.getValue(this, kPropertyArr[0])).getEditorData().getPackData().size();
        ((InfiniWindowsPreviewApi) c680150QfKLIZ2.getValue(this, kPropertyArr[1])).uX().observe(C0R66.LJIIIIZZ(diContainer, fragmentActivity), new AObjectS154S0100000_16(this, 26));
    }
}
