package Y;

import X.AbstractC1697060u9d;
import X.C1028470clG;
import X.C1694070u4o;
import X.C1694880u67;
import X.C1694940u6D;
import X.C1694970u6G;
import X.C1698350uBi;
import X.C1698990uCk;
import X.C1699130uCy;
import X.C16EO;
import X.C1972707hK;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.payment.mix.PaymentContentType;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesDetailFragment;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ChargeStrategyStruct;
import com.ss.ugc.aweme.EntButtonInfo;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.SeriesUIConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class AObjectS65S0110000_33 implements Observer {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public AObjectS65S0110000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    public static final void onChanged$1(AObjectS65S0110000_33 aObjectS65S0110000_33, Object obj) {
        String str;
        boolean zLJJIJ;
        boolean z;
        DuxTextView duxTextView;
        String uid;
        String uid2;
        User user;
        Boolean boolValueOf;
        SeriesStructV2 seriesStructV2 = (SeriesStructV2) obj;
        ((SeriesDetailFragment) aObjectS65S0110000_33.l0).zV().getClass();
        EntButtonInfo entButtonInfo = null;
        if (((SeriesDetailFragment) aObjectS65S0110000_33.l0).L && seriesStructV2 != null && seriesStructV2.seriesId != null) {
            if (seriesStructV2 != null) {
                boolValueOf = Boolean.valueOf(C1694940u6D.LJ(seriesStructV2));
            } else {
                boolValueOf = null;
            }
            String str2 = ((SeriesDetailFragment) aObjectS65S0110000_33.l0).z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("series_");
            sb.append(((SeriesDetailFragment) aObjectS65S0110000_33.l0).y);
            C1694070u4o.LIZJ(true, boolValueOf, null, null, null, str2, StringBuilderCache.release(sb));
            ((SeriesDetailFragment) aObjectS65S0110000_33.l0).L = false;
        }
        SeriesDetailFragment seriesDetailFragment = (SeriesDetailFragment) aObjectS65S0110000_33.l0;
        seriesDetailFragment.N = seriesStructV2;
        AbstractC1697060u9d<H> abstractC1697060u9d = seriesDetailFragment.o;
        if (abstractC1697060u9d != 0) {
            abstractC1697060u9d.LIZ(seriesStructV2);
        }
        SeriesDetailFragment seriesDetailFragment2 = (SeriesDetailFragment) aObjectS65S0110000_33.l0;
        String str3 = "";
        if (seriesStructV2 == null || (str = seriesStructV2.seriesName) == null) {
            str = "";
        }
        seriesDetailFragment2.getClass();
        DmtTextView dmtTextView = seriesDetailFragment2.l;
        if (dmtTextView != null) {
            dmtTextView.setText(str);
        }
        SeriesDetailFragment seriesDetailFragment3 = (SeriesDetailFragment) aObjectS65S0110000_33.l0;
        C1698350uBi c1698350uBi = seriesDetailFragment3.M;
        if (c1698350uBi != null) {
            c1698350uBi.LIZ(seriesDetailFragment3.N);
        }
        if (!aObjectS65S0110000_33.z1) {
            aObjectS65S0110000_33.z1 = true;
            SeriesDetailFragment seriesDetailFragment4 = (SeriesDetailFragment) aObjectS65S0110000_33.l0;
            String str4 = seriesDetailFragment4.y;
            String str5 = seriesDetailFragment4.z;
            String str6 = seriesDetailFragment4.H;
            String str7 = seriesDetailFragment4.I;
            String str8 = seriesDetailFragment4.f11638J;
            String str9 = seriesDetailFragment4.E;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str5);
            eventMapBuilderNewBuilder.appendParam("playlet_id", str4);
            eventMapBuilderNewBuilder.appendParam("page_type", "complete");
            eventMapBuilderNewBuilder.appendParam("impr_type", C16EO.LJIIJ(null));
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(null)));
            if (seriesStructV2 != null && (user = seriesStructV2.author) != null) {
                uid2 = user.getUid();
            } else {
                uid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid2);
            eventMapBuilderNewBuilder.appendParam("tag_id", str7);
            eventMapBuilderNewBuilder.appendParam("enter_source", str9);
            eventMapBuilderNewBuilder.appendParam("enter_method", str6);
            C1028470clG.LIZ(eventMapBuilderNewBuilder, null, "enter_playlet_detail", str5, true);
            eventMapBuilderNewBuilder.appendParam("group_id", (String) null);
            if (seriesStructV2 != null && C1694880u67.LIZIZ(seriesStructV2)) {
                eventMapBuilderNewBuilder.appendParam("mix_id", str4);
                eventMapBuilderNewBuilder.appendParam("mix_category", "playlet");
                eventMapBuilderNewBuilder.appendParam("mix_name", seriesStructV2.seriesName);
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            if (!TextUtils.isEmpty(str8)) {
                ProfileMobEvent.LIZJ(ProfileMobEvent.Name.enter_playlet_detail, mapBuilder, new JSONObject(str8));
            } else {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_playlet_detail", mapBuilder, "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "enterPlayletDetail", "(Lcom/ss/ugc/aweme/SeriesStructV2;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
        }
        if (seriesStructV2 == null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return;
        }
        SeriesDetailFragment seriesDetailFragment5 = (SeriesDetailFragment) aObjectS65S0110000_33.l0;
        if (seriesDetailFragment5.S != null) {
            FragmentActivity pocketActivity = seriesDetailFragment5.getPocketActivity();
            DuxTextView duxTextView2 = ((SeriesDetailFragment) aObjectS65S0110000_33.l0).S;
            Intrinsics.checkNotNull(duxTextView2);
            String seriesId = seriesStructV2.seriesId;
            Intrinsics.checkNotNullExpressionValue(seriesId, "seriesId");
            String uid3 = seriesStructV2.author.getUid();
            if (uid3 != null) {
                str3 = uid3;
            }
            zLJJIJ = C1699130uCy.LJJIJ(pocketActivity, duxTextView2, "playlet", seriesId, str3, Intrinsics.areEqual(C1694940u6D.LJI(seriesStructV2), Boolean.TRUE));
        } else {
            zLJJIJ = false;
        }
        DuxTextView duxTextView3 = ((SeriesDetailFragment) aObjectS65S0110000_33.l0).R;
        if (duxTextView3 != null) {
            ViewExtensionsKt.makeGone(duxTextView3);
        }
        if (!zLJJIJ) {
            IMixPaymentTagService iMixPaymentTagServiceLIZIZ = C1698990uCk.LIZIZ();
            DuxTextView duxTextView4 = ((SeriesDetailFragment) aObjectS65S0110000_33.l0).R;
            MixChargeStruct mixChargeStruct = seriesStructV2.chargeInfo;
            ChargeStrategyStruct chargeStrategyStruct = seriesStructV2.chargeStrategy;
            PaymentContentType paymentContentType = PaymentContentType.SERIES;
            String seriesId2 = seriesStructV2.seriesId;
            Intrinsics.checkNotNullExpressionValue(seriesId2, "seriesId");
            User user2 = seriesStructV2.author;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            SeriesDetailFragment seriesDetailFragment6 = (SeriesDetailFragment) aObjectS65S0110000_33.l0;
            String str10 = seriesDetailFragment6.z;
            String str11 = seriesDetailFragment6.E;
            String type = TicketEntrance.COLLECTION_DETAILS_PAGE.getType();
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_first", Boolean.FALSE));
            SeriesDetailFragment seriesDetailFragment7 = (SeriesDetailFragment) aObjectS65S0110000_33.l0;
            String str12 = seriesDetailFragment7.G;
            SeriesUIConfig seriesUIConfig = seriesStructV2.seriesUiConfig;
            if (seriesUIConfig != null) {
                entButtonInfo = seriesUIConfig.detailPageBuyButton;
            }
            z = true;
            iMixPaymentTagServiceLIZIZ.LJI(new C1694970u6G(duxTextView4, mixChargeStruct, chargeStrategyStruct, paymentContentType, seriesId2, uid, str10, str11, type, mapHashMapOf, new ALambdaS864S0100000_33(seriesDetailFragment7, 946), null, false, str12, null, null, null, entButtonInfo, seriesStructV2, null, null, null, 3790848), true);
        } else {
            z = true;
        }
        DuxTextView duxTextView5 = ((SeriesDetailFragment) aObjectS65S0110000_33.l0).S;
        if ((duxTextView5 != null && ViewExtensionsKt.isVisibile(duxTextView5) == z) || ((duxTextView = ((SeriesDetailFragment) aObjectS65S0110000_33.l0).R) != null && ViewExtensionsKt.isVisibile(duxTextView) == z)) {
            View view = ((SeriesDetailFragment) aObjectS65S0110000_33.l0).T;
            if (view == null) {
                return;
            }
            ViewExtensionsKt.LJIIIIZZ(view);
            return;
        }
        View view2 = ((SeriesDetailFragment) aObjectS65S0110000_33.l0).T;
        if (view2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(view2);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02f4 A[PHI: r5
      0x02f4: PHI (r5v20 java.lang.String) = (r5v16 java.lang.String), (r5v21 java.lang.String) binds: [B:199:0x0395, B:162:0x02f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$2(Y.AObjectS65S0110000_33 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 983
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS65S0110000_33.onChanged$2(Y.AObjectS65S0110000_33, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0316  */
    /* JADX WARN: Type inference failed for: r2v147 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.ss.android.ugc.aweme.awemeservice.api.IAwemeService] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$0(Y.AObjectS65S0110000_33 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 1140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS65S0110000_33.onChanged$0(Y.AObjectS65S0110000_33, java.lang.Object):void");
    }
}
