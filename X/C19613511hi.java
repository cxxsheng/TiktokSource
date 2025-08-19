package X;

import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.11hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19613511hi {
    public static String LJIILIIL() {
        String str = CloudGameInternalDataProvider.f7542X;
        if (str != null && str.length() != 0) {
            return CloudGameInternalDataProvider.f7542X;
        }
        return CloudGameInternalDataProvider.W;
    }

    public static String LIZ(Integer num) {
        C19604711gI c19604711gI;
        if (num == null || num.intValue() != 2) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            C0IQF c0iqfLJII = GamecpTracker.LJII(null, C19712811xj.class);
            if ((c0iqfLJII instanceof C19604711gI) && (c19604711gI = (C19604711gI) c0iqfLJII) != null) {
                return c19604711gI.LIZIZ();
            }
        }
        return null;
    }

    public static String LJ(Integer num) {
        C19604711gI c19604711gI;
        if (num == null || num.intValue() != 2) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            C0IQF c0iqfLJII = GamecpTracker.LJII(null, C19712811xj.class);
            if ((c0iqfLJII instanceof C19604711gI) && (c19604711gI = (C19604711gI) c0iqfLJII) != null) {
                return c19604711gI.LIZJ();
            }
        }
        return null;
    }

    public static String LJI(Integer num) {
        if (num == null || num.intValue() != 2) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
            if (!(c1627510sLSLJFF instanceof C19602311fu)) {
                c1627510sLSLJFF = null;
            }
            C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
            if (c19602311fu != null) {
                return c19602311fu.p;
            }
        }
        return null;
    }

    public static Object LJIIIIZZ(String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> adLogExtra = HostProxy.getHostService().getLogService().getAdLogExtra();
        if (adLogExtra == null || (obj = adLogExtra.get(key)) == null) {
            return null;
        }
        return obj;
    }

    public static Integer LIZJ(Integer num) {
        String str;
        if (num == null || num.intValue() != 2) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
            if (!(c1627510sLSLJFF instanceof C19602311fu)) {
                c1627510sLSLJFF = null;
            }
            C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
            if (c19602311fu != null && (str = c19602311fu.f3984t) != null) {
                return Integer.valueOf(Integer.parseInt(str));
            }
        }
        return null;
    }

    public static Integer LJFF(Integer num) {
        String str;
        if (num == null || num.intValue() != 2) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
            if (!(c1627510sLSLJFF instanceof C19602311fu)) {
                c1627510sLSLJFF = null;
            }
            C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
            if (c19602311fu != null && (str = c19602311fu.w) != null) {
                return Integer.valueOf(Integer.parseInt(str));
            }
        }
        return null;
    }

    public static Integer LJIIIZ(Integer num) {
        String str;
        if (num == null || num.intValue() != 2) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
            if (!(c1627510sLSLJFF instanceof C19602311fu)) {
                c1627510sLSLJFF = null;
            }
            C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
            if (c19602311fu != null && (str = c19602311fu.v) != null) {
                return Integer.valueOf(Integer.parseInt(str));
            }
        }
        return null;
    }

    public static String LJIIJJI(int i) {
        int iLIZLLL = C197371123y.LIZLLL(i);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
        if (!(c1627510sLSLJFF instanceof C19602311fu)) {
            c1627510sLSLJFF = null;
        }
        C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
        if (iLIZLLL == 3) {
            if (c19602311fu == null) {
                return null;
            }
            return c19602311fu.j;
        }
        if (C197371123y.LIZ(iLIZLLL)) {
            Map<String, String> mapLJLI = HostProxy.getHostService().getLogService().LJLI("Room");
            if (mapLJLI == null) {
                return null;
            }
            return mapLJLI.get("request_id");
        }
        return "";
    }

    public static Integer LJIIL(Integer num) {
        String str;
        if (num == null || num.intValue() != 2) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
            if (!(c1627510sLSLJFF instanceof C19602311fu)) {
                c1627510sLSLJFF = null;
            }
            C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
            if (c19602311fu != null && (str = c19602311fu.u) != null) {
                return Integer.valueOf(Integer.parseInt(str));
            }
        }
        return null;
    }

    public static String LIZIZ(Integer num) {
        String str;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
        if (!(c1627510sLSLJFF instanceof C19602311fu)) {
            c1627510sLSLJFF = null;
        }
        C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
        if (num == null || num.intValue() == 2 || num == null) {
            return null;
        }
        if (num.intValue() == 1) {
            if (c19602311fu == null) {
                return null;
            }
            return c19602311fu.y;
        }
        if (num.intValue() != 0) {
            return null;
        }
        if (c19602311fu != null && (str = c19602311fu.y) != null && str.length() > 0 && !Intrinsics.areEqual(str, "{}")) {
            return str;
        }
        return (String) LJIIIIZZ("logExtra");
    }

    public static String LJIIJ(int i) {
        String promoteInstanceId;
        String promoteInstanceId2;
        String str;
        int iLIZLLL = C197371123y.LIZLLL(i);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        C1627510sLS c1627510sLS = null;
        Map mapLJIIJ = GamecpTracker.LJIIJ(null, null);
        if (iLIZLLL == 3) {
            HashMap map = (HashMap) mapLJIIJ;
            CharSequence charSequence = (CharSequence) map.get("promote_instance_id");
            if (charSequence != null && charSequence.length() != 0) {
                String str2 = (String) map.get("promote_instance_id");
                if (str2 != null) {
                    return str2;
                }
            } else {
                C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
                if (c1627510sLSLJFF instanceof C19617511iM) {
                    c1627510sLS = c1627510sLSLJFF;
                }
                C19617511iM c19617511iM = (C19617511iM) c1627510sLS;
                if (c19617511iM != null && (str = c19617511iM.r) != null) {
                    return str;
                }
            }
        } else if (C197371123y.LIZ(iLIZLLL)) {
            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            if (roomLIZJ != null && (promoteInstanceId = roomLIZJ.getPromoteInstanceId()) != null && promoteInstanceId.length() != 0) {
                if (roomLIZJ != null && (promoteInstanceId2 = roomLIZJ.getPromoteInstanceId()) != null) {
                    return promoteInstanceId2;
                }
            } else {
                String str3 = (String) ((HashMap) mapLJIIJ).get("promote_instance_id");
                if (str3 != null) {
                    return str3;
                }
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(int r9) {
        /*
            java.lang.String r6 = ""
            int r3 = X.C197371123y.LIZLLL(r9)
            java.lang.Class<X.11fu> r0 = X.C19602311fu.class
            X.0sLS r1 = X.C183P.LJFF(r0)
            boolean r0 = r1 instanceof X.C19602311fu
            r7 = 0
            if (r0 != 0) goto L12
            r1 = r7
        L12:
            X.11fu r1 = (X.C19602311fu) r1
            r0 = 3
            java.lang.String r2 = "{}"
            if (r3 != r0) goto L2a
            if (r1 == 0) goto L4d
            java.lang.String r5 = r1.y
        L1d:
            java.lang.String r0 = "getAdLogExtra adLogExtra = "
            java.lang.String r0 = O.O.C(r0, r5)
            r9 = 4
            java.lang.String r8 = "CloudGameInternalDataProvider"
            X.C1EWE.LIZIZ(r9, r8, r0)
            goto L51
        L2a:
            boolean r0 = X.C197371123y.LIZ(r3)
            if (r0 == 0) goto L4f
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLogService r0 = r0.getLogService()
            java.util.Map r1 = r0.getAdLogExtra()
            if (r1 == 0) goto L4b
            java.lang.String r0 = "logExtra"
            java.lang.Object r5 = r1.get(r0)
        L44:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L4d
            java.lang.String r5 = (java.lang.String) r5
            goto L1d
        L4b:
            r5 = r7
            goto L44
        L4d:
            r5 = r7
            goto L1d
        L4f:
            r5 = r2
            goto L1d
        L51:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L63
            if (r5 == 0) goto L56
            r2 = r5
        L56:
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L63
            java.lang.String r0 = "clickid"
            java.lang.String r1 = r1.optString(r0, r6)     // Catch: java.lang.Throwable -> L63
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L63
            goto L76
        L63:
            r4 = move-exception
            java.lang.String r3 = "c.b.g.cl.pro4.clo49"
            java.lang.String r2 = "gclid"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L76:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L7d
            r7 = r1
        L7d:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L82
            r6 = r7
        L82:
            java.lang.String r0 = "getClickId clickId = "
            java.lang.String r0 = O.O.C(r0, r5)
            X.C1EWE.LIZIZ(r9, r8, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19613511hi.LIZLLL(int):java.lang.String");
    }

    public static String LJII(Integer num) {
        String str;
        Integer intOrNull;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
        String str2 = null;
        if (!(c1627510sLSLJFF instanceof C19602311fu)) {
            c1627510sLSLJFF = null;
        }
        C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
        if (num == null || num.intValue() == 2 || num == null) {
            return null;
        }
        if (num.intValue() == 1) {
            if (c19602311fu == null) {
                return null;
            }
            return c19602311fu.x;
        }
        if (num.intValue() != 0) {
            return null;
        }
        if ((c19602311fu != null && (str = c19602311fu.x) != null && str.length() > 0) || ((str = (String) LJIIIIZZ("isOtherChannel")) != null && UtilsKt.LIZIZ(str))) {
            str2 = str;
        } else {
            Map<String, String> mapLJLI = HostProxy.getHostService().getLogService().LJLI("PageSourceLog");
            if (mapLJLI != null && (str2 = mapLJLI.get("is_other_channel")) != null) {
            }
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(C11U6.LIZJ(num.intValue()));
            if (intOrNull == null && intOrNull.intValue() == 0) {
                return "natural";
            }
        }
        if (str2.length() != 0) {
            return str2;
        }
        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(C11U6.LIZJ(num.intValue()));
        return intOrNull == null ? str2 : str2;
    }
}
