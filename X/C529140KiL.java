package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0KiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529140KiL extends AbstractC529170KiO {
    public C529140KiL() {
        C1505900pBJ.LIZ(C529140KiL.class, new C1505910pBK(InterfaceC529180KiP.class, InterfaceC529160KiN.class));
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
        boolean z;
        String shortID;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XBaseRuntime.INSTANCE.getClass();
        IHostUserDepend iHostUserDepend = XBaseRuntime.LJIIIIZZ;
        if (iHostUserDepend != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC529160KiN.class));
            InterfaceC529160KiN interfaceC529160KiN = (InterfaceC529160KiN) xBaseModelCreateXModel;
            boolean zHasLogin = iHostUserDepend.hasLogin();
            interfaceC529160KiN.setHasLoggedIn(Boolean.valueOf(zHasLogin));
            interfaceC529160KiN.setLogin(Boolean.valueOf(zHasLogin));
            if (zHasLogin) {
                InterfaceC529150KiM interfaceC529150KiM = (InterfaceC529150KiM) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC529150KiM.class));
                String userId = iHostUserDepend.getUserId();
                String str = "";
                if (userId == null) {
                    userId = "";
                }
                interfaceC529150KiM.setUserID(userId);
                String secUid = iHostUserDepend.getSecUid();
                if (secUid == null) {
                    secUid = "";
                }
                interfaceC529150KiM.setSecUserID(secUid);
                String uniqueID = iHostUserDepend.getUniqueID();
                if (uniqueID == null) {
                    uniqueID = "";
                }
                interfaceC529150KiM.setUniqueID(uniqueID);
                String nickname = iHostUserDepend.getNickname();
                if (nickname == null) {
                    nickname = "";
                }
                interfaceC529150KiM.setNickname(nickname);
                String avatarURL = iHostUserDepend.getAvatarURL();
                if (avatarURL == null) {
                    avatarURL = "";
                }
                interfaceC529150KiM.setAvatarURL(avatarURL);
                String boundPhone = iHostUserDepend.getBoundPhone();
                if (boundPhone == null) {
                    boundPhone = "";
                }
                if (boundPhone.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC529150KiM.setHasBoundPhone(Boolean.valueOf(z));
                interfaceC529150KiM.setBoundPhone(interfaceC529150KiM.getHasBoundPhone());
                String boundPhone2 = iHostUserDepend.getBoundPhone();
                if (boundPhone2 == null) {
                    boundPhone2 = "";
                }
                interfaceC529150KiM.setBindPhone(boundPhone2);
                if (Intrinsics.areEqual(interfaceC529160KiN.getHasLoggedIn(), Boolean.TRUE)) {
                    IHostUserDepend.UserModelExt userModelExt = iHostUserDepend.getUserModelExt();
                    if (userModelExt != null && (shortID = userModelExt.getShortID()) != null) {
                        str = shortID;
                    }
                    interfaceC529150KiM.setShortID(str);
                }
                interfaceC529160KiN.setUserInfo(interfaceC529150KiM);
            }
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "hostUserDepend is null", null, 4, null);
    }
}
