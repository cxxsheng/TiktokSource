package X;

import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import kotlin.Deprecated;

@Deprecated(message = "Use XCoreBridgeMethod to implement bridge interface, need migrate")
/* renamed from: X.0KyG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC539010KyG implements XBridgeMethod {
    public XContextProviderFactory a;

    @Override // com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        XBridgeMethod.DefaultImpls.release(this);
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final Class<? extends XBaseParamModel> provideParamModel() {
        return XBridgeMethod.DefaultImpls.provideParamModel(this);
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final Class<? extends XBaseResultModel> provideResultModel() {
        return XBridgeMethod.DefaultImpls.provideResultModel(this);
    }

    public final Context LIZ() {
        ContextProviderFactory contextProviderFactory;
        Object objProvideInstance;
        XContextProviderFactory xContextProviderFactory = this.a;
        Object objProvideInstance2 = null;
        if (xContextProviderFactory != null && (contextProviderFactory = (ContextProviderFactory) xContextProviderFactory.provideInstance(ContextProviderFactory.class)) != null && (objProvideInstance = contextProviderFactory.provideInstance(Context.class)) != null) {
            objProvideInstance2 = objProvideInstance;
        } else {
            XContextProviderFactory xContextProviderFactory2 = this.a;
            if (xContextProviderFactory2 != null) {
                objProvideInstance2 = xContextProviderFactory2.provideInstance(Context.class);
            }
        }
        return (Context) objProvideInstance2;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
        this.a = xContextProviderFactory;
    }
}
