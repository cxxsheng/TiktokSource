package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostFrameworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0oru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1493870oru extends AbstractC1493900orx {
    public final String d = "invalid Parameter";

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostFrameworkDepend iHostFrameworkDepend;
        XBaseRuntime xBaseRuntime;
        InterfaceC1493910ory params = (InterfaceC1493910ory) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            if (params.getActionList().isEmpty()) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                return;
            }
            String actionType = params.getActionType();
            List<InterfaceC1493880orv> actionList = params.getActionList();
            if (actionList != null && !actionList.isEmpty()) {
                Iterator<T> it = actionList.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC1493880orv) it.next()).getMethodName().length() == 0) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, this.d, null, 4, null);
                        return;
                    }
                }
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if ((contextProviderFactory != null && (xBaseRuntime = (XBaseRuntime) contextProviderFactory.provideInstance(XBaseRuntime.class)) != null && (iHostFrameworkDepend = xBaseRuntime.LIZ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostFrameworkDepend = instance.LIZ) != null)) {
                    XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(actionList, 10));
                    Iterator<T> it2 = actionList.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((InterfaceC1493880orv) it2.next()).getMethodName());
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(actionList, 10));
                    Iterator<T> it3 = actionList.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(new JSONObject(((InterfaceC1493880orv) it3.next()).getParams()));
                    }
                    iHostFrameworkDepend.addObserverEvent(contextProviderFactory2, actionType, arrayList, arrayList2);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1493890orw.class)), null, 2, null);
                return;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, this.d, null, 4, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.fra1.idl3.XBatchEventsEventMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        }
    }
}
