package X;

import Y.ACListenerS211S0000000_51;
import Y.ACListenerS266S0200000_51;
import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ixigua.videomanage.entity.CreateVideoItem;
import com.ixigua.videomanage.network.IVideoManageApi;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2352751GwY extends C2352761GwZ {
    public final /* synthetic */ C2352821Gwf LIZ;

    public C2352751GwY(C2352821Gwf c2352821Gwf) {
        this.LIZ = c2352821Gwf;
    }

    @Override // X.C2352761GwZ, X.InterfaceC2353271GxO
    public final void LIZ(CreateVideoItem createVideoItem) {
        if (createVideoItem == null) {
            return;
        }
        this.LIZ.xV(createVideoItem, "action_delete");
    }

    @Override // X.C2352761GwZ, X.InterfaceC2353271GxO
    public final void LIZJ(CreateVideoItem createVideoItem) {
        C2352821Gwf c2352821Gwf = this.LIZ;
        C2344001GiR.LIZ(c2352821Gwf.k, false, createVideoItem, c2352821Gwf.f4938t, new C0WN1() { // from class: X.1GwV
            @Override // X.C0WN1
            public final void LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LIZ.getUserId());
                sb.append("");
                C492601pB.onEvent("cancel_stick_on_top", "user_id", StringBuilderCache.release(sb), "incentive_user", String.valueOf(this.LIZ.LIZ.I));
                this.LIZ.LIZ.zV();
            }
        });
    }

    @Override // X.C2352761GwZ, X.InterfaceC2353271GxO
    public final void LIZLLL(CreateVideoItem createVideoItem) {
        if (createVideoItem == null) {
            return;
        }
        this.LIZ.xV(createVideoItem, "action_revoke");
    }

    @Override // X.C2352761GwZ, X.InterfaceC2353271GxO
    public final void LJI(CreateVideoItem createVideoItem) {
        if (createVideoItem == null) {
            return;
        }
        this.LIZ.xV(createVideoItem, "action_publish");
    }

    @Override // X.C2352761GwZ, X.InterfaceC2353271GxO
    public final void LJII(CreateVideoItem createVideoItem) {
        if (createVideoItem == null) {
            return;
        }
        this.LIZ.xV(createVideoItem, "action_recover");
    }

    @Override // X.C2352761GwZ, X.InterfaceC2353271GxO
    public final void LIZIZ(CreateVideoItem createVideoItem) {
        if (createVideoItem == null) {
            return;
        }
        C2352821Gwf c2352821Gwf = this.LIZ;
        c2352821Gwf.A = true;
        c2352821Gwf.B = createVideoItem;
        if (createVideoItem.mGroupId > 0) {
            C1345780l13.LIZ().LIZIZ(createVideoItem.mGroupId, c2352821Gwf.getActivity());
        }
    }

    @Override // X.C2352761GwZ, X.InterfaceC2353271GxO
    public final void LJFF(CreateVideoItem createVideoItem) {
        if (createVideoItem != null && createVideoItem.misExclusiveVideo && createVideoItem.mCanCancelVideoExclusive) {
            final FragmentActivity fragmentActivity = this.LIZ.k;
            final C2352771Gwa c2352771Gwa = new C2352771Gwa(this, createVideoItem);
            IVideoManageApi iVideoManageApi = (IVideoManageApi) C1345780l13.LIZIZ().LIZIZ(IVideoManageApi.class, "https://aweme.snssdk.com");
            HashMap<String, Object> map = new HashMap<>();
            map.put("gid", Long.valueOf(createVideoItem.mGroupId));
            map.put("opt", 2);
            iVideoManageApi.cancelExclusive(map).enqueue(new Callback<String>() { // from class: X.0WMx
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
                            if (Intrinsics.areEqual("success", new JSONObject(strBody).optString("message"))) {
                                ((C2352771Gwa) c2352771Gwa).LIZ();
                                return;
                            }
                            InterfaceC838690WoS interfaceC838690WoSLIZ = C1345780l13.LIZ();
                            Context context = fragmentActivity;
                            String string = context.getResources().getString(R.string.__res_0x7f11020f);
                            Intrinsics.checkExpressionValueIsNotNull(string, "context.getResources().g…ing(R.string.action_fail)");
                            interfaceC838690WoSLIZ.showToast(context, string);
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

    @Override // X.C2352761GwZ, X.InterfaceC2353271GxO
    public final void LJ(CreateVideoItem createVideoItem, boolean z) {
        if (z) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.LIZ.k);
            builder.setMessage(this.LIZ.k.getResources().getString(R.string.__res_0x7f111fd1));
            builder.setPositiveButton(this.LIZ.k.getResources().getString(R.string.__res_0x7f110216), new ACListenerS266S0200000_51(this, createVideoItem, 0));
            builder.setNegativeButton(this.LIZ.k.getResources().getString(R.string.__res_0x7f110cca), new ACListenerS211S0000000_51(0));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder);
            return;
        }
        C2352821Gwf c2352821Gwf = this.LIZ;
        C2344001GiR.LIZ(c2352821Gwf.k, true, createVideoItem, c2352821Gwf.f4938t, new C0WN1() { // from class: X.1GwW
            @Override // X.C0WN1
            public final void LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LIZ.getUserId());
                sb.append("");
                C492601pB.onEvent("stick_on_top", "user_id", StringBuilderCache.release(sb), "has_top_video", "no", "incentive_user", String.valueOf(this.LIZ.LIZ.I));
                this.LIZ.LIZ.zV();
            }
        });
    }
}
