package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0JD4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JD4 extends C0JD3 {
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"share", "record", "screenShot"});

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JD4(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.0JD3
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C0JD5 c0jd5 = new C0JD5(apiInvokeInfo);
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                boolean zEquals = TextUtils.equals(getApiName(), "showShareMenu");
                TitleBarService titleBarService = (TitleBarService) this.LIZ.getService(TitleBarService.class);
                JSONArray jSONArray = c0jd5.LIZ;
                if (jSONArray != null && jSONArray.length() != 0) {
                    int length = jSONArray.length();
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArray.optString(i);
                        if (!C0JD4.LIZIZ.contains(strOptString)) {
                            callbackData(ApiCallbackData.Builder.createFail(getApiName(), "Unsupport menu", 20000, 99, "D").build());
                            return;
                        }
                        if (strOptString != null) {
                            int iHashCode = strOptString.hashCode();
                            if (iHashCode != -934908847) {
                                if (iHashCode != -417400442) {
                                    if (iHashCode == 109400031 && strOptString.equals("share")) {
                                        z = true;
                                    }
                                } else if (strOptString.equals("screenShot")) {
                                    z3 = true;
                                }
                            } else if (strOptString.equals("record")) {
                                z2 = true;
                            }
                        }
                    }
                    if (z) {
                        titleBarService.setShareMenuVisibility("normal_share_item", zEquals);
                    }
                    if (z2) {
                        titleBarService.setShareMenuVisibility("record_share_item", zEquals);
                    }
                    if (z3) {
                        titleBarService.setShareMenuVisibility("screen_shot_item", zEquals);
                    }
                } else {
                    titleBarService.setShareMenuVisibility("normal_share_item", zEquals);
                    titleBarService.setShareMenuVisibility("record_share_item", zEquals);
                    titleBarService.setShareMenuVisibility("screen_shot_item", zEquals);
                }
                callbackOk();
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.LIZ = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
