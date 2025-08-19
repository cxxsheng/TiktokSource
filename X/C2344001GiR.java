package X;

import android.content.Context;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ixigua.videomanage.entity.CreateVideoItem;
import com.ixigua.videomanage.network.IVideoManageApi;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344001GiR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final FragmentActivity fragmentActivity, boolean z, CreateVideoItem createVideoItem, final boolean z2, final C0WN1 c0wn1) {
        long j = createVideoItem.mGroupId;
        if (z) {
            ((IVideoManageApi) C1345780l13.LIZIZ().LIZIZ(IVideoManageApi.class, "https://aweme.snssdk.com")).setTop(j).enqueue(new Callback<String>() { // from class: X.0WMz
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) throws Resources.NotFoundException {
                    InterfaceC838690WoS interfaceC838690WoSLIZ = C1345780l13.LIZ();
                    Context context = fragmentActivity;
                    String string = context.getResources().getString(R.string.__res_0x7f11020f);
                    Intrinsics.checkExpressionValueIsNotNull(string, "context.getResources().g…ing(R.string.action_fail)");
                    interfaceC838690WoSLIZ.showToast(context, string);
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> ssResponse) throws Resources.NotFoundException {
                    String strBody = ssResponse.body();
                    if (!StringUtils.isEmpty(strBody)) {
                        try {
                            if (new JSONObject(strBody).optInt("status") == 0) {
                                InterfaceC838690WoS interfaceC838690WoSLIZ = C1345780l13.LIZ();
                                Context context = fragmentActivity;
                                String string = context.getResources().getString(R.string.__res_0x7f11022a);
                                Intrinsics.checkExpressionValueIsNotNull(string, "context.getResources().g…ng.action_settop_success)");
                                interfaceC838690WoSLIZ.showToast(context, string);
                                c0wn1.LIZ();
                                return;
                            }
                        } catch (JSONException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    InterfaceC838690WoS interfaceC838690WoSLIZ2 = C1345780l13.LIZ();
                    Context context2 = fragmentActivity;
                    String string2 = context2.getResources().getString(R.string.__res_0x7f11020f);
                    Intrinsics.checkExpressionValueIsNotNull(string2, "context.getResources().g…ing(R.string.action_fail)");
                    interfaceC838690WoSLIZ2.showToast(context2, string2);
                }
            });
        } else {
            ((IVideoManageApi) C1345780l13.LIZIZ().LIZIZ(IVideoManageApi.class, "https://aweme.snssdk.com")).unsetTop(j).enqueue(new Callback<String>() { // from class: X.0WN0
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) throws Resources.NotFoundException {
                    InterfaceC838690WoS interfaceC838690WoSLIZ = C1345780l13.LIZ();
                    Context context = fragmentActivity;
                    String string = context.getResources().getString(R.string.__res_0x7f11020f);
                    Intrinsics.checkExpressionValueIsNotNull(string, "context.getResources().g…ing(R.string.action_fail)");
                    interfaceC838690WoSLIZ.showToast(context, string);
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> ssResponse) throws Resources.NotFoundException {
                    String strBody = ssResponse.body();
                    if (!StringUtils.isEmpty(strBody)) {
                        try {
                            if (new JSONObject(strBody).optInt("status") == 0) {
                                if (!z2) {
                                    InterfaceC838690WoS interfaceC838690WoSLIZ = C1345780l13.LIZ();
                                    Context context = fragmentActivity;
                                    String string = context.getResources().getString(R.string.__res_0x7f110230);
                                    Intrinsics.checkExpressionValueIsNotNull(string, "context.getResources().g….action_unsettop_success)");
                                    interfaceC838690WoSLIZ.showToast(context, string);
                                }
                                c0wn1.LIZ();
                                return;
                            }
                        } catch (JSONException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    InterfaceC838690WoS interfaceC838690WoSLIZ2 = C1345780l13.LIZ();
                    Context context2 = fragmentActivity;
                    String string2 = context2.getResources().getString(R.string.__res_0x7f11020f);
                    Intrinsics.checkExpressionValueIsNotNull(string2, "context.getResources().g…ing(R.string.action_fail)");
                    interfaceC838690WoSLIZ2.showToast(context2, string2);
                }
            });
        }
    }
}
