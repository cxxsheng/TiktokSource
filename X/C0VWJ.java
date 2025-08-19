package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.LoginGuidingStrategyData;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.loginguide.utils.LoginGuideKevaModelManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VWJ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWJ {
    public static final Map<String, C0VWT> LIZ = new LinkedHashMap();

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0VW6] */
    public static C0VWT LIZ(final C0VWO param) {
        C0VWT c0vwt;
        C0VWR<C0VWK> c0vwr;
        boolean z;
        Intrinsics.checkNotNullParameter(param, "param");
        String str = param.LIZ;
        String str2 = param.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, C0VWT> map = LIZ;
        if (!map.containsKey(strRelease)) {
            final String str3 = param.LIZ;
            final String str4 = param.LIZIZ;
            final ?? r5 = new C0VWU<C0VW8>(str3, str4) { // from class: X.0VW6
                public final String LIZ;
                public final String LIZIZ;

                @Override // X.C0VWU
                public final JSONObject getExtraInfo() {
                    return C0VW5.LIZ(this.LIZ, this.LIZIZ);
                }

                @Override // X.C0VWW
                public final Object getData() {
                    boolean z2;
                    C0VW8 c0vw8;
                    Boolean boolLIZLLL;
                    C0VW7 c0vw7LIZ;
                    C0VW7 c0vw7LIZ2;
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    JSONObject jSONObjectOptJSONObject3;
                    String loginMethod = this.LIZ;
                    String scene = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(loginMethod, "loginMethod");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Integer numLIZJ = null;
                    if (C0VW5.LIZ == null) {
                        C0VW5.LIZ = LoginGuidingStrategyData.LIZIZ().getString("key_original_data_cache", null);
                        AccountLog.LIZJ("StrategyManager", "originalData is " + C0VW5.LIZ);
                    }
                    String str5 = C0VW5.LIZ;
                    if (str5 != null && str5.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        return null;
                    }
                    String str6 = loginMethod + '_' + scene;
                    StringBuilder sb2 = new StringBuilder("key is ");
                    sb2.append(str6);
                    sb2.append(",map containsKey is ");
                    HashMap<String, C0VW8> map2 = C0VW5.LIZIZ;
                    sb2.append(map2.containsKey(str6));
                    AccountLog.LIZJ("StrategyManager", sb2.toString());
                    if (map2.containsKey(str6)) {
                        return map2.get(str6);
                    }
                    try {
                        String str7 = C0VW5.LIZ;
                        if (str7 == null) {
                            str7 = "";
                        }
                        JSONObject jSONObjectOptJSONObject4 = new JSONObject(str7).optJSONObject("login_methods");
                        if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject(loginMethod)) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("scenes")) != null) {
                            jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(scene);
                        } else {
                            jSONObjectOptJSONObject = null;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.log28.ut.str30", "gd", "java/lang/Throwable", ProfileManager.VERSION);
                        AccountLog.LIZLLL("StrategyManager", th);
                    }
                    if (jSONObjectOptJSONObject != null) {
                        c0vw8 = (C0VW8) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), C0VW8.class);
                    } else {
                        c0vw8 = null;
                    }
                    JSONObject jSONObjectLIZ = C0VW5.LIZ(loginMethod, scene);
                    boolean zOptBoolean = jSONObjectLIZ.optBoolean("is_logout_reset_frequency", false);
                    int iOptInt = jSONObjectLIZ.optInt("frequency_update_cycle", UserPublishActiveness.INVALID_VALUE);
                    if (c0vw8 != null && c0vw8.LIZLLL()) {
                        C0VW7 c0vw7LIZ3 = c0vw8.LIZ();
                        if (c0vw7LIZ3 != null) {
                            boolLIZLLL = c0vw7LIZ3.LIZLLL();
                        } else {
                            boolLIZLLL = null;
                        }
                        if (boolLIZLLL == null && (c0vw7LIZ2 = c0vw8.LIZ()) != null) {
                            c0vw7LIZ2.LJIIIIZZ(Boolean.valueOf(zOptBoolean));
                        }
                        C0VW7 c0vw7LIZ4 = c0vw8.LIZ();
                        if (c0vw7LIZ4 != null) {
                            numLIZJ = c0vw7LIZ4.LIZJ();
                        }
                        if (numLIZJ == null && (c0vw7LIZ = c0vw8.LIZ()) != null) {
                            c0vw7LIZ.LJII(Integer.valueOf(iOptInt));
                        }
                        C0VW5.LIZIZ.put(str6, c0vw8);
                    }
                    return c0vw8;
                }

                {
                    Intrinsics.checkNotNullParameter(str3, "loginMethod");
                    Intrinsics.checkNotNullParameter(str4, "scene");
                    this.LIZ = str3;
                    this.LIZIZ = str4;
                }
            };
            if (Intrinsics.areEqual(str3, "common_login") && Intrinsics.areEqual(str4, "force_login_guide")) {
                c0vwr = new C0VWR<C0VWK>(param, r5) { // from class: X.0VWF
                    public final C0VWO LIZ;
                    public final C0VWU<C0VW8> LIZIZ;
                    public C0VWE LIZJ;

                    @Override // X.C0VWR
                    public final void LIZLLL() {
                        LJ();
                        AccountLog.LIZJ("AccountLoginGuidePlatformization", "ForceLoginGuideRecorderProvider, failCondition?.resetPeriod");
                        C0VWE c0vwe = this.LIZJ;
                        if (c0vwe != null) {
                            c0vwe.LJIIJ(0);
                            c0vwe.LJIILIIL(c0vwe.LJI() + 1);
                        }
                    }

                    @Override // X.C0VWR
                    public final void onShow() {
                        LJ();
                        AccountLog.LIZJ("AccountLoginGuidePlatformization", "ForceLoginGuideRecorderProvider, failCondition?.onShow");
                        C0VWE c0vwe = this.LIZJ;
                        if (c0vwe != null) {
                            c0vwe.LJIILL(this.LIZ.LJ);
                        }
                    }

                    public final void LJ() {
                        if (this.LIZJ != null) {
                            return;
                        }
                        JSONObject extraInfo = this.LIZIZ.getExtraInfo();
                        String strOptString = extraInfo.optString("user_pop_type", "");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("AccountLoginGuidePlatformization,tryInitKevaModel extra is ");
                        sb2.append(extraInfo);
                        AccountLog.LIZIZ(StringBuilderCache.release(sb2));
                        if (strOptString != null && strOptString.length() != 0) {
                            Map<String, Function1<C0VWE, Unit>> map2 = LoginGuideKevaModelManager.LIZ;
                            C0VWO c0vwo = this.LIZ;
                            this.LIZJ = LoginGuideKevaModelManager.LIZ(c0vwo.LIZ, c0vwo.LIZIZ);
                        }
                    }

                    @Override // X.C0VWW
                    public final Object getData() {
                        Integer numValueOf;
                        Long lValueOf;
                        Integer numValueOf2;
                        Integer numValueOf3;
                        Integer numValueOf4;
                        Long lValueOf2;
                        Integer numValueOf5;
                        Long lValueOf3;
                        LJ();
                        C0VWE c0vwe = this.LIZJ;
                        List listLJII = null;
                        if (c0vwe != null) {
                            numValueOf = Integer.valueOf(c0vwe.LIZLLL());
                        } else {
                            numValueOf = null;
                        }
                        C0VWE c0vwe2 = this.LIZJ;
                        if (c0vwe2 != null) {
                            lValueOf = Long.valueOf(c0vwe2.LJFF());
                        } else {
                            lValueOf = null;
                        }
                        C0VWE c0vwe3 = this.LIZJ;
                        if (c0vwe3 != null) {
                            numValueOf2 = Integer.valueOf(c0vwe3.LJI());
                        } else {
                            numValueOf2 = null;
                        }
                        C0VWE c0vwe4 = this.LIZJ;
                        if (c0vwe4 != null) {
                            numValueOf3 = Integer.valueOf(c0vwe4.LIZJ());
                        } else {
                            numValueOf3 = null;
                        }
                        C0VWE c0vwe5 = this.LIZJ;
                        if (c0vwe5 != null) {
                            numValueOf4 = Integer.valueOf(c0vwe5.LIZ());
                        } else {
                            numValueOf4 = null;
                        }
                        C0VWE c0vwe6 = this.LIZJ;
                        if (c0vwe6 != null) {
                            lValueOf2 = Long.valueOf(c0vwe6.LJ().getLong(c0vwe6.LJII, 0L));
                        } else {
                            lValueOf2 = null;
                        }
                        C0VWE c0vwe7 = this.LIZJ;
                        if (c0vwe7 != null) {
                            numValueOf5 = Integer.valueOf(c0vwe7.LIZIZ());
                        } else {
                            numValueOf5 = null;
                        }
                        C0VWE c0vwe8 = this.LIZJ;
                        if (c0vwe8 != null) {
                            lValueOf3 = Long.valueOf(c0vwe8.LJ().getLong(c0vwe8.LJIIIIZZ, 0L));
                        } else {
                            lValueOf3 = null;
                        }
                        C0VWE c0vwe9 = this.LIZJ;
                        if (c0vwe9 != null) {
                            listLJII = C0VWE.LJII(c0vwe9);
                        }
                        return new C0VWK(numValueOf, lValueOf, numValueOf2, numValueOf3, numValueOf4, lValueOf2, numValueOf5, lValueOf3, listLJII);
                    }

                    @Override // X.C0VWR
                    public final void LIZIZ(String type) {
                        C0VWE c0vwe;
                        C0VWE c0vwe2;
                        C0VWE c0vwe3;
                        Intrinsics.checkNotNullParameter(type, "type");
                        LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ForceLoginGuideRecorderProvider, resetCondition,param is ");
                        sb2.append(this.LIZ);
                        sb2.append(",type is ");
                        sb2.append(type);
                        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb2));
                        int iHashCode = type.hashCode();
                        if (iHashCode != -1474684731) {
                            if (iHashCode != -901353158) {
                                if (iHashCode == -356060693 && type.equals("count_condition") && (c0vwe3 = this.LIZJ) != null) {
                                    c0vwe3.LJIIJ(0);
                                    return;
                                }
                                return;
                            }
                            if (!type.equals("fail_condition") || (c0vwe2 = this.LIZJ) == null) {
                                return;
                            }
                            c0vwe2.LJ().storeLong(c0vwe2.LJII, 0L);
                            c0vwe2.LJ().storeInt(c0vwe2.LJIIIZ, 0);
                            return;
                        }
                        if (!type.equals("no_operation_condition") || (c0vwe = this.LIZJ) == null) {
                            return;
                        }
                        c0vwe.LJIIJJI(0L);
                        c0vwe.LJIIIIZZ(0);
                    }

                    @Override // X.C0VWR
                    public final void LIZ(String type) {
                        int iLIZIZ;
                        int iLIZIZ2;
                        C0VWE c0vwe;
                        C0VWE c0vwe2;
                        C0VW7 c0vw7LIZ;
                        C0VWA c0vwaLJ;
                        int iLIZ;
                        int iLIZIZ3;
                        C0VWE c0vwe3;
                        C0VWE c0vwe4;
                        C0VW9 c0vw9LIZIZ;
                        C0VWE c0vwe5;
                        Intrinsics.checkNotNullParameter(type, "type");
                        LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ForceLoginGuideRecorderProvider, updateConditionTime,type is ");
                        sb2.append(type);
                        sb2.append(",param is ");
                        sb2.append(this.LIZ);
                        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb2));
                        int iHashCode = type.hashCode();
                        if (iHashCode != -1474684731) {
                            if (iHashCode != -901353158) {
                                if (iHashCode == -356060693 && type.equals("count_condition") && (c0vwe5 = this.LIZJ) != null) {
                                    c0vwe5.LJIIL(System.currentTimeMillis());
                                    return;
                                }
                                return;
                            }
                            if (!type.equals("fail_condition")) {
                                return;
                            }
                            C0VWE c0vwe6 = this.LIZJ;
                            if (c0vwe6 != null) {
                                iLIZ = c0vwe6.LIZ();
                            } else {
                                iLIZ = 0;
                            }
                            C0VW8 data = this.LIZIZ.getData();
                            if (data != null && (c0vw9LIZIZ = data.LIZIZ()) != null) {
                                iLIZIZ3 = c0vw9LIZIZ.LIZIZ();
                            } else {
                                iLIZIZ3 = 0;
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("ForceLoginGuideRecorderProvider, updateConditionTime,type is ");
                            sb3.append(type);
                            sb3.append(", currentCount is ");
                            sb3.append(iLIZ);
                            sb3.append(",maxCount is ");
                            sb3.append(iLIZIZ3);
                            AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb3));
                            if (iLIZIZ3 <= 0 || iLIZ < iLIZIZ3 || (c0vwe3 = this.LIZJ) == null || c0vwe3.LJ().getLong(c0vwe3.LJII, 0L) != 0 || (c0vwe4 = this.LIZJ) == null) {
                                return;
                            }
                            c0vwe4.LJ().storeLong(c0vwe4.LJII, System.currentTimeMillis());
                            return;
                        }
                        if (!type.equals("no_operation_condition")) {
                            return;
                        }
                        C0VWE c0vwe7 = this.LIZJ;
                        if (c0vwe7 != null) {
                            iLIZIZ = c0vwe7.LIZIZ();
                        } else {
                            iLIZIZ = 0;
                        }
                        C0VW8 data2 = this.LIZIZ.getData();
                        if (data2 != null && (c0vw7LIZ = data2.LIZ()) != null && (c0vwaLJ = c0vw7LIZ.LJ()) != null) {
                            iLIZIZ2 = c0vwaLJ.LIZIZ();
                        } else {
                            iLIZIZ2 = 0;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ForceLoginGuideRecorderProvider, updateConditionTime,type is ");
                        sb4.append(type);
                        sb4.append(", currentCount is ");
                        sb4.append(iLIZIZ);
                        sb4.append(",maxCount is ");
                        sb4.append(iLIZIZ2);
                        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb4));
                        if (iLIZIZ2 <= 0 || iLIZIZ < iLIZIZ2 || (c0vwe = this.LIZJ) == null || c0vwe.LJ().getLong(c0vwe.LJIIIIZZ, 0L) != 0 || (c0vwe2 = this.LIZJ) == null) {
                            return;
                        }
                        c0vwe2.LJIIJJI(System.currentTimeMillis());
                    }

                    @Override // X.C0VWR
                    public final void LIZJ(String type) {
                        int iLIZIZ;
                        C0VWE c0vwe;
                        C0VW7 c0vw7LIZ;
                        C0VWA c0vwaLJ;
                        int iLIZ;
                        C0VWE c0vwe2;
                        C0VW9 c0vw9LIZIZ;
                        C0VWE c0vwe3;
                        Intrinsics.checkNotNullParameter(type, "type");
                        LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ForceLoginGuideRecorderProvider, triggerCondition,type is ");
                        sb2.append(type);
                        sb2.append(",param is ");
                        sb2.append(this.LIZ);
                        sb2.append(',');
                        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb2));
                        int iHashCode = type.hashCode();
                        int iLIZIZ2 = 0;
                        if (iHashCode != -1474684731) {
                            if (iHashCode != -901353158) {
                                if (iHashCode == -356060693 && type.equals("count_condition") && (c0vwe3 = this.LIZJ) != null) {
                                    c0vwe3.LJIIJ(c0vwe3.LIZLLL() + 1);
                                    return;
                                }
                                return;
                            }
                            if (!type.equals("fail_condition")) {
                                return;
                            }
                            C0VWE c0vwe4 = this.LIZJ;
                            if (c0vwe4 != null) {
                                iLIZ = c0vwe4.LIZ();
                            } else {
                                iLIZ = 0;
                            }
                            C0VW8 data = this.LIZIZ.getData();
                            if (data != null && (c0vw9LIZIZ = data.LIZIZ()) != null) {
                                iLIZIZ2 = c0vw9LIZIZ.LIZIZ();
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("ForceLoginGuideRecorderProvider, triggerCondition,type is ");
                            sb3.append(type);
                            sb3.append(",currentCount is ");
                            sb3.append(iLIZ);
                            sb3.append(",maxCount is ");
                            sb3.append(iLIZIZ2);
                            AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb3));
                            if (iLIZIZ2 <= 0 || iLIZ >= iLIZIZ2 || (c0vwe2 = this.LIZJ) == null) {
                                return;
                            }
                            c0vwe2.LJ().storeInt(c0vwe2.LJIIIZ, c0vwe2.LIZ() + 1);
                            return;
                        }
                        if (!type.equals("no_operation_condition")) {
                            return;
                        }
                        C0VWE c0vwe5 = this.LIZJ;
                        if (c0vwe5 != null) {
                            iLIZIZ = c0vwe5.LIZIZ();
                        } else {
                            iLIZIZ = 0;
                        }
                        C0VW8 data2 = this.LIZIZ.getData();
                        if (data2 != null && (c0vw7LIZ = data2.LIZ()) != null && (c0vwaLJ = c0vw7LIZ.LJ()) != null) {
                            iLIZIZ2 = c0vwaLJ.LIZIZ();
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ForceLoginGuideRecorderProvider, triggerCondition,type is ");
                        sb4.append(type);
                        sb4.append(",currentCount is ");
                        sb4.append(iLIZIZ);
                        sb4.append(",maxCount is ");
                        sb4.append(iLIZIZ2);
                        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb4));
                        if (iLIZIZ2 <= 0 || iLIZIZ >= iLIZIZ2 || (c0vwe = this.LIZJ) == null) {
                            return;
                        }
                        c0vwe.LJIIIIZZ(c0vwe.LIZIZ() + 1);
                    }

                    {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Intrinsics.checkNotNullParameter(r5, "strategy");
                        this.LIZ = param;
                        this.LIZIZ = r5;
                    }
                };
            } else {
                c0vwr = new C0VWR<C0VWK>(param) { // from class: X.0VWH
                    public final C0VWO LIZ;
                    public final C0VWE LIZIZ;

                    @Override // X.C0VWR
                    public final void LIZLLL() {
                        C0VWE c0vwe = this.LIZIZ;
                        c0vwe.LJIIJ(0);
                        c0vwe.LJIILIIL(c0vwe.LJI() + 1);
                    }

                    @Override // X.C0VWR
                    public final void onShow() {
                        this.LIZIZ.LJIILL(this.LIZ.LJ);
                    }

                    @Override // X.C0VWW
                    public final Object getData() {
                        Integer numValueOf = Integer.valueOf(this.LIZIZ.LIZLLL());
                        Long lValueOf = Long.valueOf(this.LIZIZ.LJFF());
                        Integer numValueOf2 = Integer.valueOf(this.LIZIZ.LJI());
                        Integer numValueOf3 = Integer.valueOf(this.LIZIZ.LIZJ());
                        Integer numValueOf4 = Integer.valueOf(this.LIZIZ.LIZ());
                        C0VWE c0vwe = this.LIZIZ;
                        Long lValueOf2 = Long.valueOf(c0vwe.LJ().getLong(c0vwe.LJII, 0L));
                        Integer numValueOf5 = Integer.valueOf(this.LIZIZ.LIZIZ());
                        C0VWE c0vwe2 = this.LIZIZ;
                        return new C0VWK(numValueOf, lValueOf, numValueOf2, numValueOf3, numValueOf4, lValueOf2, numValueOf5, Long.valueOf(c0vwe2.LJ().getLong(c0vwe2.LJIIIIZZ, 0L)), C0VWE.LJII(this.LIZIZ));
                    }

                    {
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.LIZ = param;
                        Map<String, Function1<C0VWE, Unit>> map2 = LoginGuideKevaModelManager.LIZ;
                        this.LIZIZ = LoginGuideKevaModelManager.LIZ(param.LIZ, param.LIZIZ);
                    }

                    @Override // X.C0VWR
                    public final void LIZ(String type) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DefaultRecorderProvider, updateConditionTime, param is ");
                        sb2.append(this.LIZ);
                        sb2.append(",type is ");
                        sb2.append(type);
                        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb2));
                        int iHashCode = type.hashCode();
                        if (iHashCode != -1474684731) {
                            if (iHashCode != -901353158) {
                                if (iHashCode == -356060693 && type.equals("count_condition")) {
                                    C0VWE c0vwe = this.LIZIZ;
                                    c0vwe.getClass();
                                    c0vwe.LJIIL(System.currentTimeMillis());
                                    return;
                                }
                                return;
                            }
                            if (!type.equals("fail_condition")) {
                                return;
                            }
                            C0VWE c0vwe2 = this.LIZIZ;
                            c0vwe2.getClass();
                            c0vwe2.LJ().storeLong(c0vwe2.LJII, System.currentTimeMillis());
                            return;
                        }
                        if (!type.equals("no_operation_condition")) {
                            return;
                        }
                        C0VWE c0vwe3 = this.LIZIZ;
                        c0vwe3.getClass();
                        c0vwe3.LJIIJJI(System.currentTimeMillis());
                    }

                    @Override // X.C0VWR
                    public final void LIZIZ(String type) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DefaultRecorderProvider, resetCondition, param is ");
                        sb2.append(this.LIZ);
                        sb2.append(",type is ");
                        sb2.append(type);
                        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb2));
                        int iHashCode = type.hashCode();
                        if (iHashCode != -1474684731) {
                            if (iHashCode != -901353158) {
                                if (iHashCode == -356060693 && type.equals("count_condition")) {
                                    this.LIZIZ.LJIIJ(0);
                                    return;
                                }
                                return;
                            }
                            if (!type.equals("fail_condition")) {
                                return;
                            }
                            C0VWE c0vwe = this.LIZIZ;
                            c0vwe.LJ().storeLong(c0vwe.LJII, 0L);
                            c0vwe.LJ().storeInt(c0vwe.LJIIIZ, 0);
                            return;
                        }
                        if (!type.equals("no_operation_condition")) {
                            return;
                        }
                        C0VWE c0vwe2 = this.LIZIZ;
                        c0vwe2.LJIIJJI(0L);
                        c0vwe2.LJIIIIZZ(0);
                    }

                    @Override // X.C0VWR
                    public final void LIZJ(String type) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DefaultRecorderProvider, triggerCondition, param is ");
                        sb2.append(this.LIZ);
                        sb2.append(",type is ");
                        sb2.append(type);
                        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb2));
                        int iHashCode = type.hashCode();
                        if (iHashCode != -1474684731) {
                            if (iHashCode != -901353158) {
                                if (iHashCode == -356060693 && type.equals("count_condition")) {
                                    C0VWE c0vwe = this.LIZIZ;
                                    c0vwe.LJIIJ(c0vwe.LIZLLL() + 1);
                                    return;
                                }
                                return;
                            }
                            if (!type.equals("fail_condition")) {
                                return;
                            }
                            C0VWE c0vwe2 = this.LIZIZ;
                            c0vwe2.LJ().storeInt(c0vwe2.LJIIIZ, c0vwe2.LIZ() + 1);
                            return;
                        }
                        if (!type.equals("no_operation_condition")) {
                            return;
                        }
                        C0VWE c0vwe3 = this.LIZIZ;
                        c0vwe3.LJIIIIZZ(c0vwe3.LIZIZ() + 1);
                    }
                };
            }
            if (Intrinsics.areEqual(param.LIZ, "common_login") && Intrinsics.areEqual(param.LIZIZ, "like")) {
                z = true;
            } else {
                z = false;
            }
            map.put(strRelease, new C0VWG(param, z, r5, c0vwr));
        } else if (param.LJFF && (c0vwt = (C0VWT) ((LinkedHashMap) map).get(strRelease)) != null) {
            c0vwt.LIZLLL(param);
        }
        return (C0VWT) ((LinkedHashMap) map).get(strRelease);
    }
}
