package X;

import Y.ACallableS2S1201000_31;
import Y.ACallableS418S0100000_31;
import bolts.Task;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qI4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548530qI4 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(ContextProviderFactory contextProviderFactory, IBulletContainer iBulletContainer, AdExtraParamsBundle adExtraParamsBundle) {
        ISchemaModel kitModel;
        C1548520qI3 c1548520qI3;
        SchemaModelUnion schemaModelUnion;
        ISchemaModel kitModel2;
        C1548520qI3 c1548520qI32;
        SchemaModelUnion schemaModelUnion2;
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        String str = "";
        int i = 0;
        int iAreEqual = 0;
        i = 0;
        int i2 = 0;
        int iAreEqual2 = 0;
        i = 0;
        String str2 = null;
        StringParam stringParam = null;
        str = null;
        String str3 = null;
        StringParam stringParam2 = null;
        str2 = null;
        if (adExtraParamsBundle == null) {
            if (iBulletContainer != null && (schemaModelUnion2 = iBulletContainer.getSchemaModelUnion()) != null) {
                kitModel2 = schemaModelUnion2.getKitModel();
            } else {
                kitModel2 = null;
            }
            if ((kitModel2 instanceof C1548520qI3) && (c1548520qI32 = (C1548520qI3) kitModel2) != null) {
                BooleanParam booleanParam = c1548520qI32.LJJIJL;
                if (booleanParam != null) {
                    iAreEqual = Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE);
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("isLynxLandingPage");
                }
                StringParam stringParam3 = c1548520qI32.LJJIJLIJ;
                if (stringParam3 != null) {
                    stringParam = stringParam3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("channelName");
                }
                String value = stringParam.getValue();
                if (value != null) {
                    str = value;
                }
                str3 = str;
                i2 = iAreEqual;
            }
            Task.callInBackground(new ACallableS2S1201000_31(contextProviderFactory, iBulletContainer, i2, str3, 1));
        } else if (adExtraParamsBundle.LIZ() <= 0) {
            if (iBulletContainer != null && (schemaModelUnion = iBulletContainer.getSchemaModelUnion()) != null) {
                kitModel = schemaModelUnion.getKitModel();
            } else {
                kitModel = null;
            }
            if ((kitModel instanceof C1548520qI3) && (c1548520qI3 = (C1548520qI3) kitModel) != null) {
                BooleanParam booleanParam2 = c1548520qI3.LJJIJL;
                if (booleanParam2 != null) {
                    iAreEqual2 = Intrinsics.areEqual(booleanParam2.getValue(), Boolean.TRUE);
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("isLynxLandingPage");
                }
                StringParam stringParam4 = c1548520qI3.LJJIJLIJ;
                if (stringParam4 != null) {
                    stringParam2 = stringParam4;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("channelName");
                }
                String value2 = stringParam2.getValue();
                if (value2 != null) {
                    str = value2;
                }
                str2 = str;
                i = iAreEqual2;
            }
            Task.callInBackground(new ACallableS2S1201000_31(contextProviderFactory, iBulletContainer, i, str2, 0));
        }
        if (C1034100cuL.LIZ == null) {
            Task.callInBackground(new ACallableS418S0100000_31(adExtraParamsBundle, 18));
        }
    }
}
