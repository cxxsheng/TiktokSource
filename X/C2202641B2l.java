package X;

import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.service.IIMFormatOutService;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.net.URLDecoder;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.1B2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202641B2l {
    public static final C2202641B2l LIZ = new C2202641B2l();

    public final void LIZ(final C2202681B2p builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        IFormatSDKService formatSDKService = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
        if (formatSDKService != null && formatSDKService.checkFormatImEnterSwitch()) {
            if (builder.LIZIZ <= 0) {
                if (builder.LIZJ <= 0) {
                    DuxToast.showText(builder.LIZ, "进房参数错误");
                    return;
                } else if (builder.LIZJ > 0) {
                    IFormatSDKService formatSDKService2 = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
                    if (formatSDKService2 != null) {
                        formatSDKService2.translateFormatEnterParams(0L, builder.LIZJ, new InterfaceC2269211Dl6() { // from class: X.1B2o
                            @Override // X.InterfaceC2269211Dl6
                            public final void onResult(long j) {
                                if (j <= 0) {
                                    DuxToast.showText(builder.LIZ, "进房参数错误");
                                    return;
                                }
                                C2202681B2p c2202681B2p = builder;
                                c2202681B2p.LIZIZ = j;
                                IFormatSDKService formatSDKService3 = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
                                if (formatSDKService3 != null) {
                                    formatSDKService3.checkUserLogin(c2202681B2p.LIZ, new C2202631B2k(c2202681B2p));
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            IFormatSDKService formatSDKService3 = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
            if (formatSDKService3 != null) {
                formatSDKService3.checkUserLogin(builder.LIZ, new C2202631B2k(builder));
                return;
            }
            return;
        }
        DuxToast.showText(builder.LIZ, "暂时无法访问，请稍后再试");
    }

    public static void LIZJ(C2202681B2p c2202681B2p, String str) {
        String string;
        String string2;
        if (str.length() == 0) {
            return;
        }
        try {
            Bundle bundleLIZ = c2202681B2p.LIZ();
            Bundle bundle = bundleLIZ.getBundle("format_extra_param");
            Bundle bundle2 = bundleLIZ.getBundle("format_mob_param");
            String str2 = "";
            if (bundle2 == null || (string = bundle2.getString("enter_from")) == null) {
                string = "";
            }
            if (bundle == null || (string2 = bundle.getString("sayhi_data")) == null) {
                string2 = "";
            }
            String strOptString = new JSONObject(URLDecoder.decode(string2, "UTF-8")).optString("query", "");
            if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                if (Intrinsics.areEqual(string, "format_detail")) {
                    str2 = "author_detail_info_skill_card";
                }
                IIMFormatOutService iMFormatOutService = IMProxy.get().getMiscService().getIMFormatOutService();
                if (iMFormatOutService != null) {
                    Intrinsics.checkNotNull(strOptString);
                    iMFormatOutService.LIZ(strOptString, str, str2, string);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.ent12.ent20", "senski3q", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZIZ(final C2202751B2w builder, final InterfaceC2202731B2u callBack) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        IFormatSDKService formatSDKService = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
        if (LiveOuterService.LLLLLLIL().LIZIZ() && formatSDKService != null && formatSDKService.checkFormatLiveEnterSwitch()) {
            if (AccountProxyService.userService().isLogin()) {
                C2202741B2v.LIZ(builder);
                callBack.LIZ("", true);
                return;
            } else {
                formatSDKService.checkUserLogin(builder.LIZ, new C1E0S<C1J3K>() { // from class: X.1B2r
                    @Override // X.C1E0S
                    public final void onFailure(String exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        callBack.LIZ("un_login", false);
                    }

                    @Override // X.C1E0S
                    public final void onResult(C1J3K c1j3k) {
                        C2202741B2v.LIZ(builder);
                        callBack.LIZ("", true);
                    }
                });
                return;
            }
        }
        DuxToast.showText(builder.LIZ, "暂时无法访问，请稍后再试");
        callBack.LIZ("switch_disable", false);
    }

    public static void LIZLLL(Context context, JSONObject jSONObject, long j) {
        IFormatSDKService formatSDKService;
        float fFloatValue;
        ILive live;
        String strOptString = jSONObject.optString("format_enter_from");
        String strOptString2 = jSONObject.optString("format_enter_method");
        boolean zAreEqual = Intrinsics.areEqual(jSONObject.optString("need_float_mode", ""), ProfileManager.VERSION);
        String strOptString3 = jSONObject.optString("float_page_height_bias", "");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strOptString3);
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFormatSingle.getIntValue());
        c0lkr.LIZIZ = String.valueOf(j);
        c0lkr.LJI = "format";
        c0lkr.LJII = strOptString2;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
            formatSDKService = live.getFormatSDKService();
        } else {
            formatSDKService = null;
        }
        if (formatSDKService != null && formatSDKService.enterImChatOptSwitch()) {
            Intrinsics.checkNotNull(strOptString);
            Intrinsics.checkNotNull(strOptString2);
            if (Intrinsics.areEqual(strOptString, "message") && Intrinsics.areEqual(strOptString2, "chat_cell")) {
                businessExtra.setEnterFromEnum(3);
            }
        }
        if (zAreEqual) {
            businessExtra.setNeedHalfScreen(true);
            if (floatOrNull != null) {
                fFloatValue = floatOrNull.floatValue();
            } else {
                fFloatValue = 0.7f;
            }
            businessExtra.setHalfScreenHeightRate(fFloatValue);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        businessExtra.setExtraJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
    }
}
