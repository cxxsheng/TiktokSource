package X;

import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0KEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C518460KEv {
    public final /* synthetic */ CompletionBlock<InterfaceC518410KEq> LIZ;
    public final /* synthetic */ C518450KEu LIZIZ;
    public final /* synthetic */ JSEventDelegate LIZJ;
    public final /* synthetic */ InterfaceC518440KEt LIZLLL;

    public final void LIZIZ() {
        CompletionBlock<InterfaceC518410KEq> completionBlock = this.LIZ;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC518410KEq.class));
        ((InterfaceC518410KEq) xBaseModelCreateXModel).setCode(1);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        C518450KEu c518450KEu = this.LIZIZ;
        JSEventDelegate jSEventDelegate = this.LIZJ;
        String socketTaskID = this.LIZLLL.getSocketTaskID();
        c518450KEu.getClass();
        HashMap map = new HashMap();
        map.put("status", "closed");
        if (socketTaskID != null) {
            map.put("socketTaskID", socketTaskID);
        }
        if (jSEventDelegate != null) {
            jSEventDelegate.sendJSEvent("x.socketStatusChanged", map);
        }
    }

    public final void LIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        CompletionBlock.DefaultImpls.onFailure$default(this.LIZ, 0, reason, null, 4, null);
    }

    public C518460KEv(CompletionBlock<InterfaceC518410KEq> completionBlock, C518450KEu c518450KEu, JSEventDelegate jSEventDelegate, InterfaceC518440KEt interfaceC518440KEt) {
        this.LIZ = completionBlock;
        this.LIZIZ = c518450KEu;
        this.LIZJ = jSEventDelegate;
        this.LIZLLL = interfaceC518440KEt;
    }
}
