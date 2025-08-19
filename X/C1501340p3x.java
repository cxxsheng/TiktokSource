package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.ActionSheetBuilder;
import com.bytedance.ies.xbridge.base.runtime.depend.ActionSheetBuilderAction;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.ShowActionSheetListener;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0p3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501340p3x extends AbstractC1501360p3z {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostStyleUIDepend iHostStyleUIDepend;
        InterfaceC1501350p3y params = (InterfaceC1501350p3y) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context != null && (context instanceof FragmentActivity)) {
            String title = params.getTitle();
            String subtitle = params.getSubtitle();
            ArrayList arrayList = new ArrayList();
            for (InterfaceC1501330p3w interfaceC1501330p3w : params.getActions()) {
                arrayList.add(new ActionSheetBuilderAction(interfaceC1501330p3w.getTitle(), interfaceC1501330p3w.getSubtitle(), interfaceC1501330p3w.getType()));
            }
            ShowActionSheetListener showActionSheetListener = new ShowActionSheetListener() { // from class: X.0p40
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.ShowActionSheetListener
                public final void onDismiss() {
                    CompletionBlock<InterfaceC1501380p41> completionBlock = callback;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1501380p41.class));
                    ((InterfaceC1501380p41) xBaseModelCreateXModel).setAction("dismiss");
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.ShowActionSheetListener
                public final void onSelect(int i) {
                    CompletionBlock<InterfaceC1501380p41> completionBlock = callback;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1501380p41.class));
                    InterfaceC1501380p41 interfaceC1501380p41 = (InterfaceC1501380p41) xBaseModelCreateXModel;
                    interfaceC1501380p41.setAction("select");
                    InterfaceC1501390p42 interfaceC1501390p42 = (InterfaceC1501390p42) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1501390p42.class));
                    interfaceC1501390p42.setIndex(Integer.valueOf(i));
                    interfaceC1501380p41.setDetail(interfaceC1501390p42);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                }
            };
            XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
            Boolean boolShowActionSheet = null;
            if ((xBaseRuntime != null && (iHostStyleUIDepend = xBaseRuntime.LJFF) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostStyleUIDepend = instance.LJFF) != null)) {
                boolShowActionSheet = iHostStyleUIDepend.showActionSheet(new ActionSheetBuilder(context, title, subtitle, arrayList), showActionSheetListener);
            }
            if (!Intrinsics.areEqual(boolShowActionSheet, Boolean.TRUE)) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Failed to show actionSheet in host", null, 4, null);
                return;
            }
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
    }
}
