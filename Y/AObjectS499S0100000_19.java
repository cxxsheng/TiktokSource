package Y;

import X.C0A26;
import X.C1240920iHv;
import X.C1278390jGM;
import X.C1347880l4R;
import X.C20234513zg;
import X.C788270UpK;
import X.C788280UpL;
import X.C791450UuS;
import X.C813030VoA;
import X.C813160VoN;
import X.C813200VoR;
import X.InterfaceC816100Vt7;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.sdk.bdticketguard.TicketGuardApiKt;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedRootModule;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.flux.builder.FluxComponentBuilder;
import com.ss.android.ugc.aweme.flux.core.data.FluxComponentIntent;
import com.ss.android.ugc.aweme.main.contact.RequestContactsPermissionAfterBindPhone;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AObjectS499S0100000_19 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$14(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        return (Drawable) aObjectS499S0100000_19.l0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            default:
                return null;
        }
    }

    public static final Object invoke$11(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        InterfaceC816100Vt7 interfaceC816100Vt7 = ((FeedRootModule) aObjectS499S0100000_19.l0).n;
        if (interfaceC816100Vt7 == null) {
            return null;
        }
        return interfaceC816100Vt7.getVideoView();
    }

    public static final Object invoke$12(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        InterfaceC816100Vt7 interfaceC816100Vt7 = ((FeedRootModule) aObjectS499S0100000_19.l0).n;
        if (interfaceC816100Vt7 == null) {
            return null;
        }
        return interfaceC816100Vt7.getVideoView();
    }

    public static final Object invoke$13(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        InterfaceC816100Vt7 interfaceC816100Vt7 = ((FeedRootModule) aObjectS499S0100000_19.l0).n;
        if (interfaceC816100Vt7 == null) {
            return null;
        }
        return interfaceC816100Vt7.getVideoView();
    }

    public static final Object invoke$15(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        return ContextCompat.getDrawable(((DiggAnimationView) aObjectS499S0100000_19.l0).getContext(), R.drawable.__res_0x7f084218);
    }

    public static final Object invoke$17(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        ((RequestContactsPermissionAfterBindPhone) aObjectS499S0100000_19.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        ((IAccountService.ILoginOrLogoutListener) aObjectS499S0100000_19.l0).onAccountResult(5, true, 0, null);
        return null;
    }

    public static final Object invoke$2(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        ((AuthorizeActivity) aObjectS499S0100000_19.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        ((VideoViewHolder) aObjectS499S0100000_19.l0).Z.LIZJ();
        return null;
    }

    public static final Object invoke$0(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        Gson gsonLIZ = TicketGuardApiKt.LIZ();
        final C813200VoR c813200VoR = (C813200VoR) aObjectS499S0100000_19.l0;
        String json = GsonProtectorUtils.toJson(gsonLIZ, new C813030VoA(c813200VoR) { // from class: X.0VoC

            @SerializedName("local_error")
            public final String LJIILIIL;

            @SerializedName("remote_error")
            public final String LJIILJJIL;

            @SerializedName("ticket_name")
            public final String LJIILL;

            @SerializedName("ticket")
            public final String LJIILLIIL;

            @SerializedName("request_client_data")
            public final String LJIIZILJ;

            @SerializedName("request_client_data_req_content")
            public final String LJIJ;

            @SerializedName("request_client_data_req_sign")
            public final String LJIJI;

            @SerializedName("request_client_data_req_sign_ree")
            public final String LJIJJ;

            @SerializedName("request_client_data_timestamp")
            public final String LJIJJLI;

            @SerializedName("request_client_data_ts_sign")
            public final String LJIL;

            @SerializedName("request_client_data_ts_sign_ree")
            public final String LJJ;

            {
                C813110VoI c813110VoI;
                String strLIZ;
                String strLIZ2;
                String strLIZ3;
                String strLIZ4;
                String str;
                String str2;
                String strLIZ5;
                String str3;
                super(c813200VoR);
                this.LJIILJJIL = c813200VoR.LIZJ;
                P p = c813200VoR.LIZ;
                C813180VoP c813180VoP = null;
                if (p != 0) {
                    c813110VoI = (C813110VoI) p.LIZ;
                } else {
                    c813110VoI = null;
                }
                String str4 = "";
                this.LJIILIIL = (c813110VoI == null || (str3 = c813110VoI.LIZLLL) == null) ? "" : str3;
                this.LJIILLIIL = (c813110VoI == null || (c813180VoP = (C813180VoP) c813110VoI.LIZ) == null || (str2 = c813180VoP.LIZLLL) == null || (strLIZ5 = C813260VoX.LIZ(str2)) == null) ? "" : strLIZ5;
                this.LJIILL = (c813180VoP == null || (str = c813180VoP.LJ) == null) ? "" : str;
                this.LJIIZILJ = C813260VoX.LIZ(c813110VoI.LJI);
                C813100VoH c813100VoH = c813110VoI.LJFF;
                this.LJIJ = c813100VoH.LIZIZ;
                String strLIZ6 = c813100VoH.LIZ();
                this.LJIJI = (strLIZ6 == null || (strLIZ4 = C813260VoX.LIZ(strLIZ6)) == null) ? "" : strLIZ4;
                String strLIZIZ = c813100VoH.LIZIZ();
                this.LJIJJ = (strLIZIZ == null || (strLIZ3 = C813260VoX.LIZ(strLIZIZ)) == null) ? "" : strLIZ3;
                String strValueOf = String.valueOf(Long.valueOf(c813100VoH.LIZJ()).longValue());
                this.LJIJJLI = strValueOf == null ? "" : strValueOf;
                String strLIZLLL = c813100VoH.LIZLLL();
                this.LJIL = (strLIZLLL == null || (strLIZ2 = C813260VoX.LIZ(strLIZLLL)) == null) ? "" : strLIZ2;
                String strLJ = c813100VoH.LJ();
                if (strLJ != null && (strLIZ = C813260VoX.LIZ(strLJ)) != null) {
                    str4 = strLIZ;
                }
                this.LJJ = str4;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(UseTicketSna…consumerResponseContent))");
        return json;
    }

    public static final Object invoke$1(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        Gson gsonLIZ = TicketGuardApiKt.LIZ();
        final C813160VoN c813160VoN = (C813160VoN) aObjectS499S0100000_19.l0;
        return GsonProtectorUtils.toJson(gsonLIZ, new C813030VoA(c813160VoN) { // from class: X.0VoB

            @SerializedName("server_data")
            public final String LJIILIIL;

            @SerializedName("response_ticket_data")
            public final String LJIILJJIL;

            {
                String strLIZ;
                super(c813160VoN);
                this.LJIILIIL = C813260VoX.LIZ(c813160VoN.LIZJ);
                StringBuilder sb = new StringBuilder();
                List<C0VZV> list = c813160VoN.LJ;
                if (list != null) {
                    for (C0VZV c0vzv : list) {
                        C813120VoJ c813120VoJ = (C813120VoJ) GsonProtectorUtils.fromJson(TicketGuardApiKt.LIZ(), c0vzv.LIZLLL(), C813120VoJ.class);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(';');
                        sb2.append(C813260VoX.LIZ(c0vzv.LIZJ()));
                        sb2.append(':');
                        String strLIZIZ = c813120VoJ.LIZIZ();
                        String strLIZ2 = null;
                        if (strLIZIZ != null) {
                            strLIZ = C813260VoX.LIZ(strLIZIZ);
                        } else {
                            strLIZ = null;
                        }
                        sb2.append(strLIZ);
                        sb2.append(':');
                        String strLIZJ = c813120VoJ.LIZJ();
                        if (strLIZJ != null) {
                            strLIZ2 = C813260VoX.LIZ(strLIZJ);
                        }
                        sb2.append(strLIZ2);
                        sb.append(StringBuilderCache.release(sb2));
                    }
                }
                String string = sb.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
                this.LJIILJJIL = string;
            }
        });
    }

    public static final Object invoke$4(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        ((VideoViewHolder) aObjectS499S0100000_19.l0).Z.LIZ().Zk1(FluxComponentIntent.ViewHolderSelect.INSTANCE);
        return null;
    }

    public static final Object invoke$8(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        C20234513zg c20234513zg = (C20234513zg) ((Fragment) aObjectS499S0100000_19.l0);
        c20234513zg.getClass();
        c20234513zg.TV(false, RefreshTrigger.AFTER_VCD_AUTHORIZE);
        return null;
    }

    public static final Object invoke$9(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        LayoutParamExtensionsKt.LJIILIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1347880l4R) aObjectS499S0100000_19.l0).a.uiManager.rootView(), R.id._4le_res_0x7f0ac675), DuxUnitExtensionKt.dp2px(90));
        return null;
    }

    public static final Object invoke$10(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        C1347880l4R c1347880l4R = (C1347880l4R) aObjectS499S0100000_19.l0;
        IndicatorExternalsKt.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1347880l4R.a.uiManager.rootView(), R.id._4le_res_0x7f0ac675), -2);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1347880l4R.c, R.id.ru3)).setMaxWidth(UserPublishActiveness.INVALID_VALUE);
        return null;
    }

    public static final Object invoke$7(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS499S0100000_19.l0;
        videoViewHolder.getClass();
        C1278390jGM.LIZJ("VideoViewHolder", "unbindUIManager unbind FeedRootModule");
        videoViewHolder.f9781X.LJI(videoViewHolder.u2.LIZJ(videoViewHolder.H2));
        FluxComponentBuilder fluxComponentBuilder = videoViewHolder.Z;
        if (fluxComponentBuilder != null) {
            fluxComponentBuilder.LIZ().Zk1(new FluxComponentIntent.ViewHolderUnBind(fluxComponentBuilder.LIZJ));
            return null;
        }
        return null;
    }

    public static final Object invoke$16(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        Aweme aweme = (Aweme) aObjectS499S0100000_19.l0;
        String strLIZIZ = RequestIdService.LJ().LIZIZ(0, aweme);
        C788280UpL c788280UpL = C788280UpL.LIZ;
        String aid = aweme.getAid();
        c788280UpL.getClass();
        if (!TextUtils.isEmpty(aid) && !TextUtils.isEmpty(strLIZIZ) && aid != null && strLIZIZ != null) {
            C788270UpK c788270UpK = C788280UpL.LIZIZ;
            c788270UpK.getClass();
            c788270UpK.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append(',');
            sb.append(System.currentTimeMillis());
            String strRelease = StringBuilderCache.release(sb);
            c788270UpK.LJ.put(aid, strRelease);
            c788270UpK.LIZ.storeString(aid, strRelease);
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS499S0100000_19.l0;
        videoViewHolder.getClass();
        C1278390jGM.LIZJ("VideoViewHolder", "bind FeedRootModule");
        videoViewHolder.f9781X.LIZ(videoViewHolder.u2.LIZJ(videoViewHolder.H2), videoViewHolder.H2);
        if (videoViewHolder.Z != null) {
            String str = videoViewHolder.eventType;
            int i = videoViewHolder.N;
            AObjectS499S0100000_19 aObjectS499S0100000_192 = new AObjectS499S0100000_19(videoViewHolder, 6);
            if (TopViewFeedModuleDelayOpt.LIZ(i, str)) {
                NunkiKt.LIZ(new ALambdaS850S0100000_19(aObjectS499S0100000_192, (Function0<? extends ArrayList<C0A26>>) 424));
                return null;
            }
            aObjectS499S0100000_192.invoke();
            return null;
        }
        return null;
    }

    public static final Object invoke$6(AObjectS499S0100000_19 aObjectS499S0100000_19) {
        String aid;
        Aweme aweme;
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS499S0100000_19.l0;
        FluxComponentBuilder fluxComponentBuilder = videoViewHolder.Z;
        VideoItemParams videoItemParams = videoViewHolder.H2;
        C791450UuS c791450UuS = new C791450UuS(videoItemParams);
        fluxComponentBuilder.getClass();
        fluxComponentBuilder.LIZJ = c791450UuS;
        if (!fluxComponentBuilder.LIZIZ) {
            fluxComponentBuilder.LIZIZ = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid = ");
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", FluxComponentBuilder.bindData");
        C1240920iHv.LIZ(fluxComponentBuilder.LIZLLL(StringBuilderCache.release(sb)));
        fluxComponentBuilder.LIZ().Zk1(new FluxComponentIntent.ViewHolderBind(fluxComponentBuilder.LIZJ));
        return null;
    }

    public AObjectS499S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
