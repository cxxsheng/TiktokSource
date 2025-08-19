package com.bytedance.android.live.browser.jsbridge.newmethods;

import O.O;
import X.AbstractC1412120mk3;
import X.C0QIN;
import X.C1295704vQ;
import X.C12M5;
import X.C1427650n96;
import X.C1427670n98;
import X.C1427680n99;
import X.C1427690n9A;
import X.C1427700n9B;
import X.C1427730n9E;
import X.C1481120oXL;
import X.C1484260ocP;
import X.InterfaceC1427660n97;
import X.InterfaceC1449200nhr;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.utils.StringUtils;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.ui.EditIntroductionActivity;
import com.bytedance.android.livesdk.chatroom.ui.EditIntroductionFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class ShowPaidLiveTicketEditPageMethod extends AbstractC1412120mk3<C1427670n98, C1427680n99> implements InterfaceC1449200nhr {
    public C1481120oXL a;
    public C1427670n98 b;
    public CallContext c;
    public JSONObject d;

    public interface ShowPaidLiveTicketEditPageMethodApi {
        @GET
        Observable<C12M5<C1427650n96>> ticketImgGet(@Url String str, @Query("uri") String str2);
    }

    @Override // X.InterfaceC1449200nhr
    public final void onUploadFail() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.b = null;
        this.c = null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0n9C] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0n99, java.lang.Object] */
    @Override // X.InterfaceC1449200nhr
    public final void LJFF(String str) {
        ?? r1 = new IResultModel() { // from class: X.0n99

            @SerializedName("code")
            public Number LIZ;

            @SerializedName("data")
            public C1427710n9C LIZIZ;

            @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
            public final String empty() {
                return IResultModel.DefaultImpls.empty(this);
            }

            public final void LIZ(Number number) {
                this.LIZ = number;
            }

            public final void LIZIZ(C1427710n9C c1427710n9C) {
                this.LIZIZ = c1427710n9C;
            }
        };
        r1.LIZ(1);
        ?? r0 = new Object() { // from class: X.0n9C

            @SerializedName("editContent")
            public String LIZ;

            public final void LIZ(String str2) {
                this.LIZ = str2;
            }
        };
        r0.LIZ(str);
        r1.LIZIZ(r0);
        finishWithResult(r1);
    }

    public static boolean LJIIIIZZ(C1427670n98 c1427670n98) {
        String strLJ;
        String strLIZJ;
        String strLIZ;
        String strLIZLLL;
        String strLJFF;
        String strLIZIZ;
        C1427690n9A c1427690n9ALIZLLL;
        C1427690n9A c1427690n9ALIZLLL2;
        C1427700n9B c1427700n9BLJI;
        Integer numLIZ;
        C1427700n9B c1427700n9BLJI2;
        Integer numLIZIZ;
        C1427700n9B c1427700n9BLJI3;
        if (c1427670n98 == null || c1427670n98.LIZLLL() == null) {
            return false;
        }
        C1427690n9A c1427690n9ALIZLLL3 = c1427670n98.LIZLLL();
        String strLIZJ2 = null;
        if (c1427690n9ALIZLLL3 != null) {
            strLJ = c1427690n9ALIZLLL3.LJ();
        } else {
            strLJ = null;
        }
        if (StringUtils.isEmpty(strLJ)) {
            return false;
        }
        C1427690n9A c1427690n9ALIZLLL4 = c1427670n98.LIZLLL();
        if (c1427690n9ALIZLLL4 != null) {
            strLIZJ = c1427690n9ALIZLLL4.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (StringUtils.isEmpty(strLIZJ)) {
            return false;
        }
        C1427690n9A c1427690n9ALIZLLL5 = c1427670n98.LIZLLL();
        if (c1427690n9ALIZLLL5 != null) {
            strLIZ = c1427690n9ALIZLLL5.LIZ();
        } else {
            strLIZ = null;
        }
        if (StringUtils.isEmpty(strLIZ)) {
            return false;
        }
        C1427690n9A c1427690n9ALIZLLL6 = c1427670n98.LIZLLL();
        if (c1427690n9ALIZLLL6 != null) {
            strLIZLLL = c1427690n9ALIZLLL6.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (StringUtils.isEmpty(strLIZLLL)) {
            return false;
        }
        C1427690n9A c1427690n9ALIZLLL7 = c1427670n98.LIZLLL();
        if (c1427690n9ALIZLLL7 != null) {
            strLJFF = c1427690n9ALIZLLL7.LJFF();
        } else {
            strLJFF = null;
        }
        if (StringUtils.isEmpty(strLJFF)) {
            return false;
        }
        C1427690n9A c1427690n9ALIZLLL8 = c1427670n98.LIZLLL();
        if (c1427690n9ALIZLLL8 != null) {
            strLIZIZ = c1427690n9ALIZLLL8.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (!StringUtils.isEmpty(strLIZIZ) && (c1427690n9ALIZLLL = c1427670n98.LIZLLL()) != null && c1427690n9ALIZLLL.LJI() != null && (c1427690n9ALIZLLL2 = c1427670n98.LIZLLL()) != null && (c1427700n9BLJI = c1427690n9ALIZLLL2.LJI()) != null && (numLIZ = c1427700n9BLJI.LIZ()) != null) {
            numLIZ.intValue();
            C1427690n9A c1427690n9ALIZLLL9 = c1427670n98.LIZLLL();
            if (c1427690n9ALIZLLL9 != null && (c1427700n9BLJI2 = c1427690n9ALIZLLL9.LJI()) != null && (numLIZIZ = c1427700n9BLJI2.LIZIZ()) != null) {
                numLIZIZ.intValue();
                C1427690n9A c1427690n9ALIZLLL10 = c1427670n98.LIZLLL();
                if (c1427690n9ALIZLLL10 != null && (c1427700n9BLJI3 = c1427690n9ALIZLLL10.LJI()) != null) {
                    strLIZJ2 = c1427700n9BLJI3.LIZJ();
                }
                if (StringUtils.isEmpty(strLIZJ2)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1449200nhr
    public final void onUploadSuccess(String str) {
        String strRelease;
        String strLIZJ;
        C1427670n98 c1427670n98;
        C1427690n9A c1427690n9ALIZLLL;
        ShowPaidLiveTicketEditPageMethodApi showPaidLiveTicketEditPageMethodApi;
        Observable<C12M5<C1427650n96>> observableSubscribeOn;
        Observable<C12M5<C1427650n96>> observableObserveOn;
        C1427690n9A c1427690n9ALIZLLL2;
        String strLIZIZ;
        String str2 = "";
        if (LJIIIIZZ(this.b)) {
            if (str != null && (c1427670n98 = this.b) != null && (c1427690n9ALIZLLL = c1427670n98.LIZLLL()) != null && c1427690n9ALIZLLL.LIZIZ() != null && (showPaidLiveTicketEditPageMethodApi = (ShowPaidLiveTicketEditPageMethodApi) LiveClient.get().getService(ShowPaidLiveTicketEditPageMethodApi.class)) != null) {
                C1427670n98 c1427670n982 = this.b;
                if (c1427670n982 != null && (c1427690n9ALIZLLL2 = c1427670n982.LIZLLL()) != null && (strLIZIZ = c1427690n9ALIZLLL2.LIZIZ()) != null) {
                    str2 = strLIZIZ;
                }
                Observable<C12M5<C1427650n96>> observableTicketImgGet = showPaidLiveTicketEditPageMethodApi.ticketImgGet(str2, str);
                if (observableTicketImgGet != null && (observableSubscribeOn = observableTicketImgGet.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(170), 328), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(74), 328));
                    return;
                }
                return;
            }
            return;
        }
        C1427670n98 c1427670n983 = this.b;
        if (c1427670n983 != null && (strLIZJ = c1427670n983.LIZJ()) != null) {
            str2 = strLIZJ;
        }
        if (str2.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prefix is empty, ");
            sb.append(this.b);
            ALogger.i("PreloadReplayMethod", StringBuilderCache.release(sb));
            return;
        }
        if (StringsKt__StringsJVMKt.endsWith$default(str2, "/", false, 2, null)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(str);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str2);
            sb3.append('/');
            sb3.append(str);
            strRelease = StringBuilderCache.release(sb3);
        }
        Iterator it = ((ArrayList) C0QIN.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1427660n97) it.next()).onUploadSuccess(strRelease);
        }
    }

    @Override // X.InterfaceC1449200nhr
    public final void LIZJ(Fragment fragment) {
        String string;
        JSONObject jSONObject;
        JsonObject jsonObjectLJFF;
        CallContext callContext;
        C1481120oXL c1481120oXL;
        String strLIZJ;
        String strLIZ;
        String strLIZLLL;
        String strLJFF;
        String strLJ;
        int iIntValue;
        int iIntValue2;
        C1427690n9A c1427690n9ALIZLLL;
        C1427700n9B c1427700n9BLJI;
        Integer numLIZIZ;
        C1427690n9A c1427690n9ALIZLLL2;
        C1427700n9B c1427700n9BLJI2;
        Integer numLIZ;
        C1427690n9A c1427690n9ALIZLLL3;
        C1427700n9B c1427700n9BLJI3;
        String strLIZJ2;
        C1427690n9A c1427690n9ALIZLLL4;
        C1427690n9A c1427690n9ALIZLLL5;
        C1427690n9A c1427690n9ALIZLLL6;
        C1427690n9A c1427690n9ALIZLLL7;
        C1427690n9A c1427690n9ALIZLLL8;
        JsonObject jsonObjectLJFF2;
        String str = "";
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            C1427670n98 c1427670n98 = this.b;
            if (c1427670n98 == null || (jsonObjectLJFF2 = c1427670n98.LJFF()) == null || (jSONObject = FastJSONObject.LIZIZ(jsonObjectLJFF2)) == null) {
                jSONObject = new JSONObject("");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.sho53", "stup", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create json object crash, ");
            sb.append(e.getMessage());
            sb.append(", ");
            C1427670n98 c1427670n982 = this.b;
            if (c1427670n982 != null && (jsonObjectLJFF = c1427670n982.LJFF()) != null) {
                string = jsonObjectLJFF.toString();
            } else {
                string = null;
            }
            sb.append(string);
            ALogger.e("PreloadReplayMethod", StringBuilderCache.release(sb));
            jSONObject = new JSONObject();
        }
        this.d = jSONObject;
        this.a = new C1481120oXL(fragment);
        if (this.d != null && (callContext = this.c) != null) {
            if (LJIIIIZZ(this.b) && (c1481120oXL = this.a) != null) {
                C1427670n98 c1427670n983 = this.b;
                if (c1427670n983 == null || (c1427690n9ALIZLLL8 = c1427670n983.LIZLLL()) == null || (strLIZJ = c1427690n9ALIZLLL8.LIZJ()) == null) {
                    strLIZJ = "";
                }
                C1427670n98 c1427670n984 = this.b;
                if (c1427670n984 == null || (c1427690n9ALIZLLL7 = c1427670n984.LIZLLL()) == null || (strLIZ = c1427690n9ALIZLLL7.LIZ()) == null) {
                    strLIZ = "";
                }
                C1427670n98 c1427670n985 = this.b;
                if (c1427670n985 == null || (c1427690n9ALIZLLL6 = c1427670n985.LIZLLL()) == null || (strLIZLLL = c1427690n9ALIZLLL6.LIZLLL()) == null) {
                    strLIZLLL = "";
                }
                C1427670n98 c1427670n986 = this.b;
                if (c1427670n986 == null || (c1427690n9ALIZLLL5 = c1427670n986.LIZLLL()) == null || (strLJFF = c1427690n9ALIZLLL5.LJFF()) == null) {
                    strLJFF = "";
                }
                C1427670n98 c1427670n987 = this.b;
                if (c1427670n987 == null || (c1427690n9ALIZLLL4 = c1427670n987.LIZLLL()) == null || (strLJ = c1427690n9ALIZLLL4.LJ()) == null) {
                    strLJ = "";
                }
                C1427670n98 c1427670n988 = this.b;
                if (c1427670n988 != null && (c1427690n9ALIZLLL3 = c1427670n988.LIZLLL()) != null && (c1427700n9BLJI3 = c1427690n9ALIZLLL3.LJI()) != null && (strLIZJ2 = c1427700n9BLJI3.LIZJ()) != null) {
                    str = strLIZJ2;
                }
                C1427670n98 c1427670n989 = this.b;
                if (c1427670n989 != null && (c1427690n9ALIZLLL2 = c1427670n989.LIZLLL()) != null && (c1427700n9BLJI2 = c1427690n9ALIZLLL2.LJI()) != null && (numLIZ = c1427700n9BLJI2.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                C1427670n98 c1427670n9810 = this.b;
                if (c1427670n9810 != null && (c1427690n9ALIZLLL = c1427670n9810.LIZLLL()) != null && (c1427700n9BLJI = c1427690n9ALIZLLL.LJI()) != null && (numLIZIZ = c1427700n9BLJI.LIZIZ()) != null) {
                    iIntValue2 = numLIZIZ.intValue();
                } else {
                    iIntValue2 = 0;
                }
                c1481120oXL.G = new C1427730n9E(strLIZJ, iIntValue, iIntValue2, strLIZ, strLIZLLL, strLJFF, strLJ, str);
            }
            C1481120oXL c1481120oXL2 = this.a;
            if (c1481120oXL2 != null) {
                JSONObject jSONObject2 = this.d;
                Intrinsics.checkNotNull(jSONObject2);
                c1481120oXL2.F = this;
                try {
                    c1481120oXL2.invoke(jSONObject2, callContext);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.up.enc", "natup", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("EncryptedUploadMethod", "native upload failure " + e2.getMessage());
                }
            }
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int iIntValue;
        boolean zBooleanValue;
        FragmentManager supportFragmentManager;
        Boolean boolLIZ;
        String strLIZIZ;
        Boolean boolLIZ2;
        String strLIZIZ2;
        C1427670n98 params = (C1427670n98) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = params;
        this.c = context;
        Integer numLJ = params.LJ();
        boolean zBooleanValue2 = false;
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsb params.pageHeight: ");
        sb.append(params.LJ());
        ALogger.i("PreloadReplayMethod", StringBuilderCache.release(sb));
        String str = "";
        if (iIntValue == 0) {
            Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Bundle bundle = new Bundle();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(context2.hashCode());
            sb2.append(System.currentTimeMillis());
            String key = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(key, "key");
            C0QIN.LIZ.put(key, this);
            bundle.putString("upload_callback_key", key);
            C1427670n98 c1427670n98 = this.b;
            if (c1427670n98 != null && (strLIZIZ2 = c1427670n98.LIZIZ()) != null) {
                str = strLIZIZ2;
            }
            bundle.putString("edit_content", str);
            C1427670n98 c1427670n982 = this.b;
            if (c1427670n982 != null && (boolLIZ2 = c1427670n982.LIZ()) != null) {
                zBooleanValue2 = boolLIZ2.booleanValue();
            }
            bundle.putBoolean("add_image_directly", zBooleanValue2);
            Intent intent = new Intent(context2, (Class<?>) EditIntroductionActivity.class);
            intent.putExtras(bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
            return;
        }
        Context context3 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        Bundle bundle2 = new Bundle();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(context3.hashCode());
        sb3.append(System.currentTimeMillis());
        String key2 = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNullParameter(key2, "key");
        C0QIN.LIZ.put(key2, this);
        bundle2.putString("upload_callback_key", key2);
        C1427670n98 c1427670n983 = this.b;
        if (c1427670n983 != null && (strLIZIZ = c1427670n983.LIZIZ()) != null) {
            str = strLIZIZ;
        }
        bundle2.putString("edit_content", str);
        C1427670n98 c1427670n984 = this.b;
        if (c1427670n984 != null && (boolLIZ = c1427670n984.LIZ()) != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        bundle2.putBoolean("add_image_directly", zBooleanValue);
        bundle2.putInt("page_height", iIntValue);
        EditIntroductionFragment.Companion.getClass();
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context3);
        if (fragmentActivityLIZIZ == null || (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) == null) {
            ActivityUtil.LIZ.getClass();
            FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(ActivityUtil.LIZLLL());
            if (fragmentActivityLIZIZ2 != null) {
                supportFragmentManager = fragmentActivityLIZIZ2.getSupportFragmentManager();
            } else {
                supportFragmentManager = null;
            }
        }
        if (supportFragmentManager == null) {
            C1484260ocP.LIZIZ("EditIntroductionFragment", "fragmentManager is null", false);
            return;
        }
        EditIntroductionFragment editIntroductionFragment = new EditIntroductionFragment();
        bundle2.putBoolean("open_as_dialog_fragment", true);
        editIntroductionFragment.setArguments(bundle2);
        editIntroductionFragment.show(supportFragmentManager, "EditIntroductionFragment");
    }

    @Override // X.InterfaceC1449200nhr
    public final void LJI(int i, int i2, Intent intent) throws Throwable {
        try {
            C1481120oXL c1481120oXL = this.a;
            if (c1481120oXL != null) {
                c1481120oXL.onActivityResult(i, i2, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.sho53", "acres", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("PreloadReplayMethod", O.C("upload fail ", e.getMessage()));
        }
    }
}
