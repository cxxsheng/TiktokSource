package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.twostep.bean.TwoStepAuthWayType;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800770VMq {
    public static AbstractC800750VMo LIZ(final TwoStepAuthWayType authWay, final JSONObject rawData, final String verifyTicket) {
        Intrinsics.checkNotNullParameter(authWay, "authWay");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        switch (C800810VMu.LIZ[authWay.ordinal()]) {
            case 1:
            case 2:
                return new C0V7K(authWay, rawData);
            case 3:
                return new AbstractC800750VMo(rawData, verifyTicket) { // from class: X.0VMr
                    public final JSONObject LIZLLL;
                    public final String LJ;

                    @Override // X.AbstractC800750VMo
                    public final int LJ() {
                        return 4;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZIZ() {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(AbstractC800750VMo.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_ticket", this.LJ))));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZJ(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        String string = context.getString(R.string.__res_0x7f11b44a);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZLLL(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (this.LIZLLL.has("mobile")) {
                            String string = JSONObjectProtectorUtils.getString(this.LIZLLL, "mobile");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }
                        return "";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(TwoStepAuthWayType.DOWN_SMS_VERIFY, rawData);
                        Intrinsics.checkNotNullParameter(rawData, "rawData");
                        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
                        this.LIZLLL = rawData;
                        this.LJ = verifyTicket;
                    }
                };
            case 4:
                return new AbstractC800750VMo(rawData, verifyTicket) { // from class: X.0VMp
                    public final JSONObject LIZLLL;
                    public final String LJ;

                    @Override // X.AbstractC800750VMo
                    public final int LJ() {
                        return 5;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZIZ() {
                        String string;
                        Pair[] pairArr = new Pair[3];
                        String string2 = "";
                        if (!this.LIZIZ.has("sms_content")) {
                            string = "";
                        } else {
                            string = JSONObjectProtectorUtils.getString(this.LIZIZ, "sms_content");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        pairArr[0] = TuplesKt.to("sms_content", string);
                        if (this.LIZIZ.has("channel_mobile")) {
                            string2 = JSONObjectProtectorUtils.getString(this.LIZIZ, "channel_mobile");
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        }
                        pairArr[1] = TuplesKt.to("channel_mobile", string2);
                        pairArr[2] = TuplesKt.to("verify_ticket", this.LJ);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(AbstractC800750VMo.LIZ(MapsKt__MapsKt.mapOf(pairArr)));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZJ(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        String string = context.getString(R.string.__res_0x7f11b45a);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZLLL(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (this.LIZLLL.has("mobile")) {
                            String string = JSONObjectProtectorUtils.getString(this.LIZLLL, "mobile");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }
                        return "";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(TwoStepAuthWayType.UP_SMS_VERIFY, rawData);
                        Intrinsics.checkNotNullParameter(rawData, "rawData");
                        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
                        this.LIZLLL = rawData;
                        this.LJ = verifyTicket;
                    }
                };
            case 5:
                return new AbstractC800750VMo(rawData, verifyTicket) { // from class: X.0VMt
                    public final String LIZLLL;

                    @Override // X.AbstractC800750VMo
                    public final int LJ() {
                        return 2;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZIZ() {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(AbstractC800750VMo.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_ticket", this.LIZLLL))));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZJ(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        String string = context.getString(R.string.__res_0x7f11b451);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZLLL(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        String string = context.getString(R.string.__res_0x7f11b452);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(TwoStepAuthWayType.PASSWORD_VERIFY, rawData);
                        Intrinsics.checkNotNullParameter(rawData, "rawData");
                        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
                        this.LIZLLL = verifyTicket;
                    }
                };
            case 6:
                return new AbstractC800750VMo(rawData) { // from class: X.0VMs
                    public final JSONObject LIZLLL;

                    @Override // X.AbstractC800750VMo
                    public final int LJ() {
                        return 7;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZIZ() {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(AbstractC800750VMo.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("not_login_ticket", this.LIZLLL.optString("not_login_ticket")))));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(TwoStepAuthWayType.QUESTION_ANSWER_VERIFY, rawData);
                        Intrinsics.checkNotNullParameter(rawData, "rawData");
                        this.LIZLLL = rawData;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZJ(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        String string = context.getString(R.string.__res_0x7f11b454);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZLLL(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        String string = context.getString(R.string.__res_0x7f11b455);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }
                };
            default:
                return new AbstractC800750VMo(authWay, rawData) { // from class: X.0VMw
                    @Override // X.AbstractC800750VMo
                    public final int LJ() {
                        return 3;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZIZ() {
                        TwoStepAuthWayType twoStepAuthWayType = this.LIZ;
                        int[] iArr = C800820VMv.LIZ;
                        twoStepAuthWayType.ordinal();
                        return "";
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZJ(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        int i = C800820VMv.LIZ[this.LIZ.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        return "";
                                    }
                                    String string = context.getString(R.string.__res_0x7f11b456, "微博");
                                    Intrinsics.checkNotNull(string);
                                    return string;
                                }
                                String string2 = context.getString(R.string.__res_0x7f11b456, "头条");
                                Intrinsics.checkNotNull(string2);
                                return string2;
                            }
                            String string3 = context.getString(R.string.__res_0x7f11b456, "QQ");
                            Intrinsics.checkNotNull(string3);
                            return string3;
                        }
                        String string4 = context.getString(R.string.__res_0x7f11b456, "微信");
                        Intrinsics.checkNotNull(string4);
                        return string4;
                    }

                    @Override // X.AbstractC800750VMo
                    public final String LIZLLL(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        int i = C800820VMv.LIZ[this.LIZ.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        return "";
                                    }
                                    String string = context.getString(R.string.__res_0x7f11b457, "微博");
                                    Intrinsics.checkNotNull(string);
                                    return string;
                                }
                                String string2 = context.getString(R.string.__res_0x7f11b457, "头条");
                                Intrinsics.checkNotNull(string2);
                                return string2;
                            }
                            String string3 = context.getString(R.string.__res_0x7f11b457, "QQ");
                            Intrinsics.checkNotNull(string3);
                            return string3;
                        }
                        String string4 = context.getString(R.string.__res_0x7f11b457, "微信");
                        Intrinsics.checkNotNull(string4);
                        return string4;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(authWay, rawData);
                        Intrinsics.checkNotNullParameter(authWay, "authWay");
                        Intrinsics.checkNotNullParameter(rawData, "rawData");
                    }
                };
        }
    }
}
