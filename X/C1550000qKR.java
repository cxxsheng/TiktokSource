package X;

import Y.ACallableS2S1201000_31;
import Y.ACallableS418S0100000_31;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.bridge.ad.ParamsBundleConvert;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qKR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550000qKR extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1550000qKR(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openAdLandPageLinks";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        boolean z;
        ISchemaModel kitModel;
        C1548500qI1 c1548500qI1;
        int iAreEqual;
        String strLIZIZ;
        C1548480qHz c1548480qHz;
        BooleanParam booleanParamLJIJI;
        SchemaModelUnion schemaModelUnion;
        ISchemaModel kitModel2;
        C1548500qI1 c1548500qI12;
        int iAreEqual2;
        String strLIZIZ2;
        C1548480qHz c1548480qHz2;
        BooleanParam booleanParamLJIJI2;
        SchemaModelUnion schemaModelUnion2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        ParamsBundleConvert paramsBundleConvert = new ParamsBundleConvert(getKitContainerApi());
        ParamsBundleConvert.ContainerType containerType = paramsBundleConvert.LIZIZ;
        if (containerType != ParamsBundleConvert.ContainerType.BULLET_LYNX && containerType != ParamsBundleConvert.ContainerType.BULLET_WEB) {
            if (containerType == ParamsBundleConvert.ContainerType.RIFLE_WEB || containerType == ParamsBundleConvert.ContainerType.RIFLE_LYNX) {
                Task.callInBackground(new ACallableS418S0100000_31(paramsBundleConvert.LIZLLL, 23));
                ContextProviderFactory contextProviderFactory = getContextProviderFactory();
                IBulletContainer kitContainerApi = getKitContainerApi();
                C1548480qHz c1548480qHz3 = paramsBundleConvert.LIZLLL;
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                if (c1548480qHz3 == null) {
                    if (kitContainerApi != null && (schemaModelUnion2 = kitContainerApi.getSchemaModelUnion()) != null) {
                        kitModel2 = schemaModelUnion2.getKitModel();
                    } else {
                        kitModel2 = null;
                    }
                    if (kitModel2 instanceof C1548500qI1) {
                        c1548500qI12 = (C1548500qI1) kitModel2;
                    } else {
                        c1548500qI12 = null;
                    }
                    if (kitContainerApi != null && (c1548480qHz2 = (C1548480qHz) kitContainerApi.extraSchemaModelOfType(C1548480qHz.class)) != null && (booleanParamLJIJI2 = c1548480qHz2.LJIJI()) != null) {
                        iAreEqual2 = Intrinsics.areEqual(booleanParamLJIJI2.getValue(), Boolean.TRUE);
                    } else {
                        iAreEqual2 = 0;
                    }
                    if (c1548500qI12 != null) {
                        strLIZIZ2 = c1548500qI12.LIZIZ();
                    } else {
                        strLIZIZ2 = null;
                    }
                    Task.callInBackground(new ACallableS2S1201000_31(contextProviderFactory, kitContainerApi, iAreEqual2, strLIZIZ2, 3));
                } else if (c1548480qHz3.LIZLLL() <= 0) {
                    if (kitContainerApi != null && (schemaModelUnion = kitContainerApi.getSchemaModelUnion()) != null) {
                        kitModel = schemaModelUnion.getKitModel();
                    } else {
                        kitModel = null;
                    }
                    if (kitModel instanceof C1548500qI1) {
                        c1548500qI1 = (C1548500qI1) kitModel;
                    } else {
                        c1548500qI1 = null;
                    }
                    if (kitContainerApi != null && (c1548480qHz = (C1548480qHz) kitContainerApi.extraSchemaModelOfType(C1548480qHz.class)) != null && (booleanParamLJIJI = c1548480qHz.LJIJI()) != null) {
                        iAreEqual = Intrinsics.areEqual(booleanParamLJIJI.getValue(), Boolean.TRUE);
                    } else {
                        iAreEqual = 0;
                    }
                    if (c1548500qI1 != null) {
                        strLIZIZ = c1548500qI1.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    Task.callInBackground(new ACallableS2S1201000_31(contextProviderFactory, kitContainerApi, iAreEqual, strLIZIZ, 2));
                }
                if (C1034100cuL.LIZ == null) {
                    Task.callInBackground(new ACallableS418S0100000_31(c1548480qHz3, 24));
                }
            }
        } else {
            Task.callInBackground(new ACallableS418S0100000_31(paramsBundleConvert.LIZJ, 16));
            C1548530qI4.LIZ(getContextProviderFactory(), getKitContainerApi(), paramsBundleConvert.LIZJ);
        }
        String strOptString = params.optString("url");
        if (strOptString != null && strOptString.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            iReturn.onFailed(-1, "empty url");
            return;
        }
        String strOptString2 = params.optString("ad_extra_data");
        try {
            IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLJIILIIL = AdRouterTaskFactoryServiceImpl.LJIILIIL();
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(strOptString2);
            if (iAdRouterTaskFactoryServiceLJIILIIL.LJIIIZ(LIZIZ(strOptString, strOptString2, paramsBundleConvert), applicationContext).execute()) {
                iReturn.onSuccess(null);
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.ad.ope104", "h", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        iReturn.onFailed(-1, "can not handle url");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024a A[PHI: r0
      0x024a: PHI (r0v261 java.lang.String) = (r0v255 java.lang.String), (r0v256 java.lang.String), (r0v262 java.lang.String) binds: [B:118:0x0247, B:119:0x0249, B:110:0x022f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1554520qRj LIZIZ(java.lang.String r11, java.lang.String r12, com.ss.android.ugc.aweme.bullet.bridge.ad.ParamsBundleConvert r13) {
        /*
            Method dump skipped, instructions count: 1638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1550000qKR.LIZIZ(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.bullet.bridge.ad.ParamsBundleConvert):X.0qRj");
    }
}
