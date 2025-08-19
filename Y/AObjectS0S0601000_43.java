package Y;

import X.AbstractC21034217Cv;
import X.C17D6;
import X.C21027417Af;
import X.C21027517Ag;
import X.C21028017Al;
import X.C21028317Ao;
import X.C637402Tx;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS0S0601000_43 implements Function1 {
    public final int $t;
    public int i6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S0601000_43 aObjectS0S0601000_43, Object obj) throws JSONException {
        long jIntValue;
        String str;
        C21028317Ao c21028317Ao = (C21028317Ao) aObjectS0S0601000_43.l0;
        int i = aObjectS0S0601000_43.i6;
        IBreakthroughConfig iBreakthroughConfig = (IBreakthroughConfig) aObjectS0S0601000_43.l1;
        IBreakthroughInfo iBreakthroughInfo = (IBreakthroughInfo) aObjectS0S0601000_43.l2;
        List list = (List) aObjectS0S0601000_43.l3;
        IBattleTitleConfig iBattleTitleConfig = (IBattleTitleConfig) aObjectS0S0601000_43.l4;
        Integer num = (Integer) aObjectS0S0601000_43.l5;
        C21027417Af it = (C21027417Af) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC21034217Cv abstractC21034217Cv = c21028317Ao.LJ;
        if (abstractC21034217Cv != null && !Intrinsics.areEqual(abstractC21034217Cv, it.LIZIZ)) {
            AbstractC21034217Cv abstractC21034217Cv2 = it.LIZIZ;
            it.LIZIZ = abstractC21034217Cv;
            if (abstractC21034217Cv2 != null) {
                str = abstractC21034217Cv2.LIZ;
            } else {
                str = null;
            }
            Intrinsics.areEqual(str, abstractC21034217Cv.LIZ);
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("info", C637402Tx.LIZIZ(iBreakthroughInfo));
                        jSONObject.put("score", C637402Tx.LIZIZ(list));
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        if (!Intrinsics.areEqual(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, it.LJ)) {
                            it.LJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            it.LIZ(new AObjectS27S1000000_43(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 10));
                        }
                    }
                } else {
                    if (num != null) {
                        jIntValue = num.intValue();
                    } else {
                        jIntValue = 0;
                    }
                    Long lValueOf = Long.valueOf(jIntValue);
                    if (lValueOf != null) {
                        if (!Intrinsics.areEqual(lValueOf, it.LJFF)) {
                            it.LJFF = lValueOf;
                            it.LIZ(new AObjectS306S0100000_15(lValueOf, 0));
                        }
                    } else {
                        it.getClass();
                    }
                }
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("info", C637402Tx.LIZIZ(iBreakthroughInfo));
                jSONObject2.put("score", C637402Tx.LIZIZ(list));
                jSONObject2.put(MiPushMessage.KEY_TITLE, C637402Tx.LIZIZ(iBattleTitleConfig));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                if (!Intrinsics.areEqual(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, it.LIZLLL)) {
                    it.LIZLLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                    it.LIZ(new AObjectS22S1000000_11(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, 4));
                }
            }
        } else {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("config", C637402Tx.LIZIZ(iBreakthroughConfig));
            jSONObject3.put("info", C637402Tx.LIZIZ(iBreakthroughInfo));
            jSONObject3.put("score", C637402Tx.LIZIZ(list));
            jSONObject3.put(MiPushMessage.KEY_TITLE, C637402Tx.LIZIZ(iBattleTitleConfig));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
            if (!Intrinsics.areEqual(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, it.LIZJ)) {
                it.LIZJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
                it.LIZ(new AObjectS19S1000000_4(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, 0));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S0601000_43 aObjectS0S0601000_43, Object obj) throws JSONException {
        long jIntValue;
        String str;
        C21028017Al c21028017Al = (C21028017Al) aObjectS0S0601000_43.l0;
        int i = aObjectS0S0601000_43.i6;
        IBreakthroughConfig iBreakthroughConfig = (IBreakthroughConfig) aObjectS0S0601000_43.l1;
        IBreakthroughInfo iBreakthroughInfo = (IBreakthroughInfo) aObjectS0S0601000_43.l2;
        List list = (List) aObjectS0S0601000_43.l3;
        IBattleTitleConfig iBattleTitleConfig = (IBattleTitleConfig) aObjectS0S0601000_43.l4;
        Integer num = (Integer) aObjectS0S0601000_43.l5;
        C21027517Ag it = (C21027517Ag) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C17D6 c17d6 = c21028017Al.LIZLLL;
        if (c17d6 != null && !Intrinsics.areEqual(c17d6, it.LIZIZ)) {
            C17D6 c17d62 = it.LIZIZ;
            it.LIZIZ = c17d6;
            if (c17d62 != null) {
                str = c17d62.LIZ;
            } else {
                str = null;
            }
            Intrinsics.areEqual(str, c17d6.LIZ);
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("info", C637402Tx.LIZIZ(iBreakthroughInfo));
                        jSONObject.put("score", C637402Tx.LIZIZ(list));
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        if (!Intrinsics.areEqual(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, it.LIZLLL)) {
                            it.LIZLLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            it.LIZ(new AObjectS27S1000000_43(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 14));
                        }
                    }
                } else {
                    if (num != null) {
                        jIntValue = num.intValue();
                    } else {
                        jIntValue = 0;
                    }
                    Long lValueOf = Long.valueOf(jIntValue);
                    if (lValueOf != null) {
                        if (!Intrinsics.areEqual(lValueOf, it.LJ)) {
                            it.LJ = lValueOf;
                            it.LIZ(new AObjectS306S0100000_15(lValueOf, 1));
                        }
                    } else {
                        it.getClass();
                    }
                }
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("info", C637402Tx.LIZIZ(iBreakthroughInfo));
                jSONObject2.put("score", C637402Tx.LIZIZ(list));
                jSONObject2.put(MiPushMessage.KEY_TITLE, C637402Tx.LIZIZ(iBattleTitleConfig));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                if (!Intrinsics.areEqual(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, it.LIZJ)) {
                    it.LIZJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                    it.LIZ(new AObjectS22S1000000_11(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, 5));
                }
            }
        } else {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("config", C637402Tx.LIZIZ(iBreakthroughConfig));
            jSONObject3.put("info", C637402Tx.LIZIZ(iBreakthroughInfo));
            jSONObject3.put("score", C637402Tx.LIZIZ(list));
            jSONObject3.put(MiPushMessage.KEY_TITLE, C637402Tx.LIZIZ(iBattleTitleConfig));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
            it.getClass();
            it.LIZ(new AObjectS19S1000000_4(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, 1));
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S0601000_43(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i6 = i;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
        this.l5 = obj6;
    }
}
