package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatALogHelper;
import com.bytedance.ug.sdk.luckydog.service.IDoActionCallback;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gC0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160370gC0 implements InterfaceC1161770gEG {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ String LJFF;
    public final /* synthetic */ C1151110fx4 LJI;

    @Override // X.InterfaceC1161770gEG
    public final void LIZ(int i, int i2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_msg", "start exciting video ad error");
            jSONObject.put("detail_error_msg", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ad.LuckyDogShowActivityAdXBridge$handle$1", "ofai", "org/json/JSONException", ProfileManager.VERSION);
            LuckyCatALogHelper luckyCatALogHelper = LuckyCatALogHelper.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LuckyDogShowActivityAdXBridge, e: ");
            sb.append(e.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            luckyCatALogHelper.getClass();
            LuckyCatALogHelper.LIZ(4, "LuckyDogShowActivityAdXBridge", strRelease);
        }
        C1156380g5Z.LJIIIIZZ(i2, i, this.LIZLLL, this.LJ, this.LJFF, str);
        jSONObject.put("error_code", i);
        this.LJI.LIZ(1, jSONObject, "failed");
    }

    @Override // X.InterfaceC1161770gEG
    public final void LIZIZ(final int i, String str, final Function1 function1) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("enable_feedback", true);
        if (i > 1) {
            jSONObjectPut.put("first_ad_task_token", this.LIZ);
            jSONObjectPut.put("again_idx", i - 1);
        }
        if (!TextUtils.isEmpty(str)) {
            LuckyCatALogHelper.LJI.getClass();
            LuckyCatALogHelper.LIZ(4, "LuckyDogShowActivityAdXBridge", "LuckyDogShowActivityAdXBridge, do_action started");
            ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("group", this.LIZIZ);
            jSONObject.put("task_id", this.LIZJ);
            if (iLuckyDogService != null) {
                iLuckyDogService.LJJJLL(str, String.valueOf(System.currentTimeMillis()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut), jSONObject, new IDoActionCallback() { // from class: X.0gC1
                    @Override // com.bytedance.ug.sdk.luckydog.service.IDoActionCallback
                    public final void onSuccess(JSONObject jSONObject2) throws JSONException {
                        LuckyCatALogHelper.LJI.getClass();
                        LuckyCatALogHelper.LIZ(4, "LuckyDogShowActivityAdXBridge", "LuckyDogShowActivityAdXBridge, do_action success");
                        C1160370gC0 c1160370gC0 = this.LIZ;
                        C1156380g5Z.LJIIIIZZ(i, 1, c1160370gC0.LIZLLL, c1160370gC0.LJ, c1160370gC0.LJFF, "success");
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("error_code", 1);
                            jSONObject3.put("status_code", 1);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ad.LuckyDogShowActivityAdXBridge$handle$1$onSuccess$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                            LuckyCatALogHelper luckyCatALogHelper = LuckyCatALogHelper.LJI;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("LuckyDogShowActivityAdXBridge, e: ");
                            sb.append(e.getMessage());
                            String strRelease = StringBuilderCache.release(sb);
                            luckyCatALogHelper.getClass();
                            LuckyCatALogHelper.LIZ(4, "LuckyDogShowActivityAdXBridge", strRelease);
                        }
                        this.LIZ.LJI.LIZ(1, jSONObject3, "success");
                        Function1 function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.TRUE);
                        }
                        C1160390gC2.LIZLLL++;
                        if (C1160390gC2.LIZ.get()) {
                            C1160390gC2.LIZ();
                        }
                    }

                    @Override // com.bytedance.ug.sdk.luckydog.service.IDoActionCallback
                    public final void onFailed(int i2, String str2) throws JSONException {
                        LuckyCatALogHelper.LJI.getClass();
                        LuckyCatALogHelper.LIZ(4, "LuckyDogShowActivityAdXBridge", "LuckyDogShowActivityAdXBridge, do_action failed");
                        C1160370gC0 c1160370gC0 = this.LIZ;
                        String str3 = c1160370gC0.LIZLLL;
                        String str4 = c1160370gC0.LJ;
                        String str5 = c1160370gC0.LJFF;
                        int i3 = i;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("do_action请求失败，下发奖励失败，statusCode: ");
                        sb.append(i2);
                        C1156380g5Z.LJIIIIZZ(i3, 6, str3, str4, str5, StringBuilderCache.release(sb));
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("error_code", 1);
                            jSONObject2.put("status_code", 0);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ad.LuckyDogShowActivityAdXBridge$handle$1$onSuccess$1", "ofai", "org/json/JSONException", ProfileManager.VERSION);
                            LuckyCatALogHelper luckyCatALogHelper = LuckyCatALogHelper.LJI;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("LuckyDogShowActivityAdXBridge, e: ");
                            sb2.append(e.getMessage());
                            String strRelease = StringBuilderCache.release(sb2);
                            luckyCatALogHelper.getClass();
                            LuckyCatALogHelper.LIZ(4, "LuckyDogShowActivityAdXBridge", strRelease);
                        }
                        this.LIZ.LJI.LIZ(1, jSONObject2, "failed");
                        Function1 function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.FALSE);
                        }
                        C1160390gC2.LIZLLL++;
                        if (C1160390gC2.LIZ.get()) {
                            C1160390gC2.LIZ();
                        }
                    }
                });
            }
        }
    }

    public C1160370gC0(String str, String str2, String str3, String str4, String str5, String str6, C1151110fx4 c1151110fx4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = c1151110fx4;
    }
}
