package com.bytedance.android.gamecp.business.gamedetail.component.orderbutton;

import X.AbstractC19782412Lj;
import X.C0IQF;
import X.C0X5B;
import X.C12BW;
import X.C12CK;
import X.C1478570oTE;
import X.C1631580sS1;
import X.C19545011Sb;
import X.C19604111gC;
import X.C19604711gI;
import X.C19608111gq;
import X.C19612511hY;
import X.C19612611hZ;
import X.C19612811hb;
import X.C19613011hd;
import X.C19613911hm;
import X.C19617811iP;
import X.C19640611m5;
import X.C19712811xj;
import X.C19713611xr;
import X.C19721311z6;
import X.C19759412Cn;
import X.C1EWE;
import X.C646030PFm;
import X.C826900WPd;
import X.InterfaceC19548411Tj;
import X.InterfaceC19612711ha;
import X.InterfaceC19641011m9;
import X.InterfaceC19642211mL;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import Y.AFunctionS471S0100000_39;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.business.gamedetail.base.AudienceGamePromoteDetailApi;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect;
import com.bytedance.android.gamecp.business.gamedetail.view.OrderCancelTipsDialog;
import com.bytedance.android.gamecp.business.monitorlink.GamePromoteMonitorLinkHandler;
import com.bytedance.android.gamecp.business.orderdownload.GameOrderDownloadManager;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S3202000_39;
import kotlin.jvm.internal.ALambdaS5S2201000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AudienceOrderEffect extends WidgetEffect implements C12BW {
    public static final Companion i = new Companion();
    public final /* synthetic */ C0X5B d;
    public final String e;
    public final Context f;
    public final int g;
    public final int h;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        this.d.LIZ();
    }

    public static final class Companion {
        public static int LJIIJ(String str) throws NumberFormatException {
            int i = 0;
            if (str != null) {
                try {
                    if (!StringsKt__StringsKt.isBlank(str)) {
                        i = Integer.parseInt(str);
                        return i;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.ord7.aud42", "saftint3", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return i;
        }

        public static long LJIIJJI(String str) {
            if (str != null) {
                try {
                    if (!StringsKt__StringsKt.isBlank(str)) {
                        return Long.parseLong(str);
                    }
                    return 0L;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.ord7.aud42", "saftlon", "java/lang/Exception", ProfileManager.VERSION);
                    return 0L;
                }
            }
            return 0L;
        }

        public static void LIZLLL(Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("请求失败，");
            sb.append(C19713611xr.LIZ(th));
            C1EWE.LIZIZ(3, "GameOrder-AudienceOrder", StringBuilderCache.release(sb));
            if (th instanceof CustomApiServerException) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("logId: ");
                sb2.append(((CustomApiServerException) th).getXTtLogId());
                C1EWE.LIZIZ(3, "GameOrder-AudienceOrder", StringBuilderCache.release(sb2));
            }
        }

        public static String LJIIL(String str, String str2, JSONObject jSONObject) {
            String strOptString = jSONObject.optString(str);
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                return strOptString;
            }
            return str2;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[PHI: r11
          0x0020: PHI (r11v2 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:7:0x0016, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x004e A[PHI: r2
          0x004e: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:25:0x004c, B:23:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0056 A[PHI: r2
          0x0056: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:25:0x004c, B:27:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00b0 A[PHI: r6 r8 r17
          0x00b0: PHI (r6v1 long) = (r6v3 long), (r6v4 long) binds: [B:19:0x003e, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE]
          0x00b0: PHI (r8v1 long) = (r8v3 long), (r8v5 long) binds: [B:19:0x003e, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE]
          0x00b0: PHI (r17v0 java.lang.String) = (r17v2 java.lang.String), (r17v3 java.lang.String) binds: [B:19:0x003e, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0018 A[PHI: r11
          0x0018: PHI (r11v3 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:7:0x0016, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(android.content.Context r20, org.json.JSONObject r21, X.InterfaceC19548511Tk r22) {
            /*
                java.lang.String r0 = "context"
                r3 = r20
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                java.lang.String r10 = ""
                r5 = r21
                if (r5 == 0) goto L15
                java.lang.String r0 = "game_id"
                java.lang.String r11 = r5.optString(r0)
                if (r11 != 0) goto L18
            L15:
                r11 = r10
                if (r5 == 0) goto L20
            L18:
                java.lang.String r0 = "game_name"
                java.lang.String r13 = r5.optString(r0)
                if (r13 != 0) goto L21
            L20:
                r13 = r10
            L21:
                r8 = 0
                if (r5 == 0) goto Lc3
                java.lang.String r0 = "scene"
                long r6 = r5.optLong(r0)
                int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                java.lang.String r4 = "content_id"
                if (r0 != 0) goto Lb7
                r5.optLong(r4)
            L34:
                java.lang.String r0 = "promoter_id"
                java.lang.String r17 = r5.optString(r0)
                if (r17 != 0) goto Lb0
            L3c:
                r17 = r10
                if (r5 != 0) goto Lb0
                r4 = 1
            L41:
                if (r5 == 0) goto L4b
                java.lang.String r0 = "reserve_version_num"
                java.lang.String r2 = r5.optString(r0)
                if (r2 != 0) goto L4e
            L4b:
                r2 = r10
                if (r5 == 0) goto L56
            L4e:
                java.lang.String r0 = "game_package_name"
                java.lang.String r20 = r5.optString(r0)
                if (r20 != 0) goto L58
            L56:
                r20 = r10
            L58:
                X.11Sb r10 = new X.11Sb
                org.json.JSONObject r14 = new org.json.JSONObject
                r14.<init>()
                java.lang.String r15 = java.lang.String.valueOf(r6)
                java.lang.String r16 = java.lang.String.valueOf(r8)
                r21 = 128(0x80, float:1.794E-43)
                r12 = r11
                r18 = r4
                r19 = r2
                r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
                X.12CK r1 = X.C12CK.LIZ()
                java.lang.Class<com.bytedance.android.gamecp.business.gamedetail.base.AudienceGamePromoteDetailApi> r0 = com.bytedance.android.gamecp.business.gamedetail.base.AudienceGamePromoteDetailApi.class
                java.lang.Object r1 = r1.LIZIZ(r0)
                com.bytedance.android.gamecp.business.gamedetail.base.AudienceGamePromoteDetailApi r1 = (com.bytedance.android.gamecp.business.gamedetail.base.AudienceGamePromoteDetailApi) r1
                java.lang.String r0 = r10.LIZIZ
                io.reactivex.Observable r1 = r1.setAutoDownload(r0, r4, r2)
                Y.AConsumerS191S0000000_39 r0 = X.C19613911hm.LIZ
                X.0sS1 r0 = new X.0sS1
                r0.<init>()
                io.reactivex.Observable r4 = r1.compose(r0)
                kotlin.jvm.internal.ALambdaS262S0300000_39 r1 = new kotlin.jvm.internal.ALambdaS262S0300000_39
                r0 = 8
                r5 = r22
                r1.<init>(r3, r10, r5, r0)
                Y.AConsumerS126S0100000_39 r3 = new Y.AConsumerS126S0100000_39
                r0 = 50
                r3.<init>(r1, r0)
                kotlin.jvm.internal.ALambdaS923S0100000_39 r2 = new kotlin.jvm.internal.ALambdaS923S0100000_39
                r0 = 199(0xc7, float:2.79E-43)
                r2.<init>(r5, r0)
                Y.AConsumerS126S0100000_39 r1 = new Y.AConsumerS126S0100000_39
                r0 = 50
                r1.<init>(r2, r0)
                r4.subscribe(r3, r1)
                return
            Lb0:
                java.lang.String r0 = "reserve_type"
                int r4 = r5.optInt(r0)
                goto L41
            Lb7:
                r1 = 1
                int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r0 != 0) goto L34
                long r8 = r5.optLong(r4)
                goto L34
            Lc3:
                r6 = 0
                goto L3c
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect.Companion.LIZ(android.content.Context, org.json.JSONObject, X.11Tk):void");
        }

        public static Observable LIZIZ(int i, String str, String str2) throws JSONException, NumberFormatException {
            C19608111gq c19608111gq;
            C19604711gI c19604711gI;
            String str3;
            String strLIZLLL;
            String strLIZIZ;
            String strLIZJ;
            String strLIZJ2;
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            String strLIZIZ2 = null;
            C0IQF c0iqfLJII = GamecpTracker.LJII(null, C19721311z6.class);
            if (c0iqfLJII instanceof C19608111gq) {
                c19608111gq = (C19608111gq) c0iqfLJII;
            } else {
                c19608111gq = null;
            }
            C0IQF c0iqfLJII2 = GamecpTracker.LJII(null, C19712811xj.class);
            if (c0iqfLJII2 instanceof C19604711gI) {
                c19604711gI = (C19604711gI) c0iqfLJII2;
            } else {
                c19604711gI = null;
            }
            String str4 = "";
            if (c19608111gq != null) {
                Map<String, String> map = c19608111gq.LIZ;
                if (map == null || (str3 = map.get("traffic_source")) == null) {
                    str3 = "";
                }
            } else {
                str3 = null;
            }
            if (c19604711gI != null) {
                strLIZLLL = c19604711gI.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            int iLJIIJ = LJIIJ(strLIZLLL);
            if (c19604711gI != null) {
                strLIZIZ = c19604711gI.LIZIZ();
                strLIZJ = c19604711gI.LIZJ();
            } else {
                strLIZIZ = null;
                strLIZJ = null;
            }
            if (c19608111gq != null) {
                strLIZIZ2 = c19608111gq.LIZIZ();
            }
            String appLogCurrentSessionId = HostProxy.getHostService().getHostAppService().getAppLogCurrentSessionId();
            JSONObject jSONObject = new JSONObject();
            if (c19608111gq != null && (strLIZJ2 = c19608111gq.LIZJ()) != null) {
                str4 = strLIZJ2;
            }
            jSONObject.put("is_other_channel", str4);
            Observable<AbstractC19782412Lj> observableCancelOrderGame = ((AudienceGamePromoteDetailApi) C12CK.LIZ().LIZIZ(AudienceGamePromoteDetailApi.class)).cancelOrderGame(str, str3, Integer.valueOf(iLJIIJ), strLIZIZ, strLIZJ, strLIZIZ2, appLogCurrentSessionId, i, str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
            Observable<R> observableCompose = observableCancelOrderGame.compose(new C1631580sS1());
            Intrinsics.checkNotNullExpressionValue(observableCompose, "compose(...)");
            return observableCompose;
        }

        public static void LJFF(int i, Context context, int i2, String str) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            if (str != null) {
                jSONObject.putOpt("game_id", str);
            }
            jSONObject.putOpt("reserve_type", Integer.valueOf(i));
            jSONObject.putOpt("promote_scene", Integer.valueOf(i2));
            if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
                Intrinsics.checkNotNullParameter(context, "context");
                ((InterfaceC19548411Tj) GameOrderDownloadManager.LIZ.getValue()).cancelOrder(context, jSONObject);
            } else {
                HostProxy.getHostService().getHostDownloadService().cancelOrder(context, jSONObject);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x020d  */
        /* JADX WARN: Removed duplicated region for block: B:108:0x0214  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00e3  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x011d  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x01e3  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LJ(java.lang.String r21, java.lang.String r22, boolean r23, org.json.JSONObject r24) {
            /*
                Method dump skipped, instructions count: 540
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect.Companion.LJ(java.lang.String, java.lang.String, boolean, org.json.JSONObject):void");
        }

        public static void LJIILIIL(Context context, C19545011Sb c19545011Sb, String str, String str2, int i) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("reserve_response", str2);
            linkedHashMap.put("game_name", c19545011Sb.LIZJ);
            linkedHashMap.put("reserve_alert_type", String.valueOf(i));
            C19640611m5.LIZJ(context, str, linkedHashMap);
        }

        public static Observable LJIIIZ(String str, JSONObject jSONObject, Long l, int i, String str2) throws JSONException {
            String strOptString;
            Long lValueOf;
            C19608111gq c19608111gq;
            C19604711gI c19604711gI;
            String strLJIIL;
            String strLIZLLL;
            String strLJIIL2;
            String strLJIIL3;
            String strOptString2;
            String strOptString3;
            long jOptLong;
            long jLongValue;
            String strLIZJ;
            Long lValueOf2 = l;
            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            if (roomLIZJ == null || (strOptString = roomLIZJ.getOwnerUserId()) == null) {
                strOptString = "0";
            }
            Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
            String strLJIIL4 = null;
            if (roomLIZJ2 != null) {
                lValueOf = roomLIZJ2.getRoomId();
            } else {
                lValueOf = null;
            }
            String nickName = HostProxy.getHostService().getUserService().user().getCurrentUser().getNickName();
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            C0IQF c0iqfLJII = GamecpTracker.LJII(null, C19721311z6.class);
            if (c0iqfLJII instanceof C19608111gq) {
                c19608111gq = (C19608111gq) c0iqfLJII;
            } else {
                c19608111gq = null;
            }
            C0IQF c0iqfLJII2 = GamecpTracker.LJII(null, C19712811xj.class);
            if (c0iqfLJII2 instanceof C19604711gI) {
                c19604711gI = (C19604711gI) c0iqfLJII2;
            } else {
                c19604711gI = null;
            }
            String str3 = "";
            if (c19608111gq != null) {
                Map<String, String> map = c19608111gq.LIZ;
                if (map == null || (strLJIIL = map.get("traffic_source")) == null) {
                    strLJIIL = "";
                }
            } else {
                strLJIIL = null;
            }
            if (c19604711gI != null) {
                strLIZLLL = c19604711gI.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            int iValueOf = Integer.valueOf(LJIIJ(strLIZLLL));
            if (c19604711gI != null) {
                strLJIIL2 = c19604711gI.LIZIZ();
                strLJIIL3 = c19604711gI.LIZJ();
            } else {
                strLJIIL2 = null;
                strLJIIL3 = null;
            }
            if (c19608111gq != null) {
                strLJIIL4 = c19608111gq.LIZIZ();
            }
            String appLogCurrentSessionId = HostProxy.getHostService().getHostAppService().getAppLogCurrentSessionId();
            if (jSONObject == null) {
                strOptString2 = "";
                strOptString3 = "";
                jOptLong = 0;
            } else {
                jOptLong = jSONObject.optLong(Scene.SCENE_SERVICE);
                if (jOptLong == 0) {
                    lValueOf = Long.valueOf(jSONObject.optLong("content_id"));
                    lValueOf2 = 0L;
                } else if (jOptLong == 1) {
                    lValueOf2 = Long.valueOf(jSONObject.optLong("content_id"));
                    lValueOf = 0L;
                }
                strOptString = jSONObject.optString("promoter_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString4 = jSONObject.optString("user_nick_name");
                Intrinsics.checkNotNull(strOptString4);
                if (strOptString4.length() > 0) {
                    nickName = strOptString4;
                }
                strOptString2 = jSONObject.optString("sub_scene");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                if (jSONObject.optBoolean("is_ad")) {
                    iValueOf = 1;
                }
                strLJIIL = LJIIL("traffic_source", strLJIIL, jSONObject);
                strLJIIL2 = LJIIL("ad_id", strLJIIL2, jSONObject);
                strLJIIL3 = LJIIL("creative_id", strLJIIL3, jSONObject);
                strLJIIL4 = LJIIL("enter_method", strLJIIL4, jSONObject);
                strOptString3 = jSONObject.optString("promote_instance_id");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            }
            JSONObject jSONObject2 = new JSONObject();
            if (c19608111gq != null && (strLIZJ = c19608111gq.LIZJ()) != null) {
                str3 = strLIZJ;
            }
            jSONObject2.put("is_other_channel", str3);
            AudienceGamePromoteDetailApi audienceGamePromoteDetailApi = (AudienceGamePromoteDetailApi) C12CK.LIZ().LIZIZ(AudienceGamePromoteDetailApi.class);
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 0;
            }
            Observable<C19759412Cn<JsonObject>> observableOrderGame = audienceGamePromoteDetailApi.orderGame(str, strOptString, jLongValue, nickName, lValueOf2, jOptLong, strOptString2, strLJIIL, iValueOf, strLJIIL2, strLJIIL3, strLJIIL4, appLogCurrentSessionId, strOptString3, i, str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
            Observable<R> observableCompose = observableOrderGame.compose(new C1631580sS1());
            Intrinsics.checkNotNullExpressionValue(observableCompose, "compose(...)");
            return observableCompose;
        }

        public static void LJI(int i, String str, String str2, boolean z, boolean z2, String str3) {
            C19612811hb c19612811hb = new C19612811hb(str, z, str2, z2, 8);
            C1478570oTE.LIZ().LIZIZ(c19612811hb);
            InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
            if (interfaceC19641011m9 != null) {
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("gameID", str);
                pairArr[1] = TuplesKt.to("reserveStatus", Integer.valueOf(c19612811hb.LIZLLL));
                pairArr[2] = TuplesKt.to("reserveType", Integer.valueOf(i));
                if (str3 == null) {
                    str3 = "";
                }
                pairArr[3] = TuplesKt.to("reserveVersionNum", str3);
                interfaceC19641011m9.sendJsEventToEventCenter("gamecpReserveStatusUpdate", MapsKt__MapsKt.mapOf(pairArr));
            }
        }

        public final Disposable LJII(final Context context, final String anchorId, final C19545011Sb orderInfo, C19612511hY c19612511hY, final JSONObject jSONObject, final InterfaceC19612711ha interfaceC19612711ha) {
            final boolean zOptBoolean;
            final boolean zOptBoolean2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(anchorId, "anchorId");
            Intrinsics.checkNotNullParameter(orderInfo, "orderInfo");
            String str = orderInfo.LIZJ;
            String str2 = orderInfo.LIZIZ;
            String str3 = c19612511hY.LIZ;
            String str4 = c19612511hY.LIZIZ;
            C19617811iP.LIZIZ(c19612511hY.LIZLLL, str, str2, Boolean.valueOf(c19612511hY.LIZJ), str3, str4);
            interfaceC19612711ha.LIZJ();
            final int iOptInt = 0;
            if (jSONObject != null) {
                zOptBoolean = jSONObject.optBoolean("called_from_jsb");
                zOptBoolean2 = jSONObject.optBoolean("need_show_success_notice");
            } else {
                zOptBoolean = false;
                zOptBoolean2 = false;
            }
            final boolean zOptBoolean3 = true;
            if (jSONObject != null) {
                zOptBoolean3 = jSONObject.optBoolean("need_show_success_notice_native", true);
            }
            if (jSONObject != null) {
                iOptInt = jSONObject.optInt("reserve_alert_type", 0);
            }
            Observable observableLJIIIIZZ = LJIIIIZZ(this, context, orderInfo.LIZIZ, jSONObject, null, orderInfo.LJIIIIZZ, orderInfo.LJIIIZ, 8);
            if (observableLJIIIIZZ != null) {
                AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
                Observable observableCompose = observableLJIIIIZZ.compose(new C1631580sS1());
                if (observableCompose != null) {
                    AConsumerS126S0100000_39 aConsumerS126S0100000_39 = new AConsumerS126S0100000_39((Function1) new Function1<C19759412Cn<JsonObject>, Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect$Companion$orderGame$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C19759412Cn<JsonObject> c19759412Cn) throws JSONException {
                            String asString;
                            boolean asBoolean;
                            String asString2;
                            String asString3;
                            C19759412Cn<JsonObject> c19759412Cn2 = c19759412Cn;
                            C1EWE.LIZIZ(3, "GameOrder-AudienceOrder", "预约请求成功");
                            try {
                                String json = GsonProtectorUtils.toJson(new Gson(), (JsonElement) c19759412Cn2.LIZIZ);
                                String asString4 = "";
                                if (!c19759412Cn2.LIZIZ.has("dialog_tips")) {
                                    asString = "";
                                } else {
                                    asString = c19759412Cn2.LIZIZ.get("dialog_tips").getAsString();
                                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                                }
                                if (c19759412Cn2.LIZIZ.has("is_select_wifi_auto_download")) {
                                    asBoolean = c19759412Cn2.LIZIZ.get("is_select_wifi_auto_download").getAsBoolean();
                                } else {
                                    asBoolean = true;
                                }
                                if (!c19759412Cn2.LIZIZ.has("order_id")) {
                                    asString2 = "";
                                } else {
                                    asString2 = c19759412Cn2.LIZIZ.get("order_id").getAsString();
                                    Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                                }
                                if (!c19759412Cn2.LIZIZ.has("reserve_id")) {
                                    asString3 = "";
                                } else {
                                    asString3 = c19759412Cn2.LIZIZ.get("reserve_id").getAsString();
                                    Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
                                }
                                if (c19759412Cn2.LIZIZ.has("dialog_schema")) {
                                    asString4 = c19759412Cn2.LIZIZ.get("dialog_schema").getAsString();
                                    Intrinsics.checkNotNullExpressionValue(asString4, "getAsString(...)");
                                }
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.putOpt("dialog_tips", asString);
                                jSONObject2.putOpt("is_select_wifi_auto_download", Boolean.valueOf(asBoolean));
                                jSONObject2.putOpt("reserve_response", json);
                                InterfaceC19612711ha interfaceC19612711ha2 = interfaceC19612711ha;
                                if (interfaceC19612711ha2 != null) {
                                    interfaceC19612711ha2.onSuccess(jSONObject2);
                                }
                                C19545011Sb c19545011Sb = orderInfo;
                                c19545011Sb.getClass();
                                c19545011Sb.LIZ = asString2;
                                JSONObject jSONObject3 = jSONObject;
                                if (jSONObject3 != null) {
                                    jSONObject3.put("dialog_tips", asString);
                                }
                                JSONObject jSONObject4 = jSONObject;
                                if (jSONObject4 != null) {
                                    jSONObject4.put("is_select_wifi_auto_download", asBoolean);
                                }
                                AudienceOrderEffect.Companion.LJ(orderInfo.LIZIZ, asString3, zOptBoolean, jSONObject);
                                if (zOptBoolean2 || (!zOptBoolean && zOptBoolean3)) {
                                    Context context2 = context;
                                    C19545011Sb c19545011Sb2 = orderInfo;
                                    Intrinsics.checkNotNull(json);
                                    AudienceOrderEffect.Companion.LJIILIIL(context2, c19545011Sb2, asString4, json, iOptInt);
                                }
                                C19545011Sb c19545011Sb3 = orderInfo;
                                AudienceOrderEffect.Companion.LJI(c19545011Sb3.LJIIIIZZ, c19545011Sb3.LIZIZ, anchorId, true, false, c19545011Sb3.LJIIIZ);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.ord7.AudienceOrderEffect$Companion$orderGame$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("e = ");
                                sb.append(e);
                                GameCPLogger.LIZIZ("GameOrder-AudienceOrder", StringBuilderCache.release(sb));
                            }
                            return Unit.INSTANCE;
                        }
                    }, 50);
                    final boolean z = zOptBoolean;
                    final boolean z2 = zOptBoolean3;
                    return observableCompose.subscribe(aConsumerS126S0100000_39, new AConsumerS126S0100000_39((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect$Companion$orderGame$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            Throwable th2 = th;
                            Intrinsics.checkNotNull(th2);
                            AudienceOrderEffect.Companion.LIZLLL(th2);
                            if (C19713611xr.LIZ(th2) != 4014112 && !z && z2) {
                                String strLIZLLL = C19713611xr.LIZLLL(th2);
                                if (strLIZLLL == null) {
                                    strLIZLLL = C826900WPd.LJIIJ(R.string.__res_0x7f1135c6);
                                }
                                ToastUtil.LIZIZ(strLIZLLL, 0);
                            }
                            if (C19713611xr.LIZ(th2) == 4014137) {
                                C19545011Sb c19545011Sb = orderInfo;
                                AudienceOrderEffect.Companion.LJI(c19545011Sb.LJIIIIZZ, c19545011Sb.LIZIZ, anchorId, true, false, c19545011Sb.LJIIIZ);
                            }
                            InterfaceC19612711ha interfaceC19612711ha2 = interfaceC19612711ha;
                            if (interfaceC19612711ha2 != null) {
                                interfaceC19612711ha2.LIZ(th2);
                            }
                            return Unit.INSTANCE;
                        }
                    }, 50));
                }
                return null;
            }
            return null;
        }

        public static Observable LJIIIIZZ(Companion companion, Context context, String str, JSONObject jSONObject, Long l, int i, String str2, int i2) {
            String str3 = str2;
            int i3 = i;
            Long l2 = l;
            JSONObject jSONObject2 = jSONObject;
            if ((i2 & 4) != 0) {
                jSONObject2 = null;
            }
            if ((i2 & 8) != 0) {
                l2 = 0L;
            }
            if ((i2 & 16) != 0) {
                i3 = 1;
            }
            if ((i2 & 32) != 0) {
                str3 = "";
            }
            companion.getClass();
            if (!HostProxy.getHostService().getUserService().user().isLogin()) {
                if (Intrinsics.areEqual(new SettingKey<Boolean>() { // from class: X.0Fqo
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue(), Boolean.TRUE)) {
                    InterfaceC19642211mL interfaceC19642211mLUser = HostProxy.getHostService().getUserService().user();
                    C19612611hZ c19612611hZ = new C19612611hZ();
                    c19612611hZ.LIZ = C826900WPd.LJIIJ(R.string.__res_0x7f11a566);
                    c19612611hZ.LIZJ = "game_promote";
                    c19612611hZ.LIZIZ = -1;
                    return interfaceC19642211mLUser.LIZIZ(context, new C19604111gC(c19612611hZ)).concatMap(new AFunctionS471S0100000_39((Function1) new ALambdaS5S2201000_39(str, jSONObject2, l2, i3, str3, 1), 6));
                }
                InterfaceC19642211mL interfaceC19642211mLUser2 = HostProxy.getHostService().getUserService().user();
                C19612611hZ c19612611hZ2 = new C19612611hZ();
                c19612611hZ2.LIZ = C826900WPd.LJIIJ(R.string.__res_0x7f11a566);
                c19612611hZ2.LIZJ = "game_promote";
                c19612611hZ2.LIZIZ = -1;
                interfaceC19642211mLUser2.LIZIZ(context, new C19604111gC(c19612611hZ2));
                Observable observableError = Observable.error(new IllegalStateException("用户未登录"));
                AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
                return observableError.compose(new C1631580sS1());
            }
            return LJIIIZ(str, jSONObject2, l2, i3, str3);
        }

        public static void LIZJ(final Context ctx, final String gameId, final String anchorId, String enterFrom, final int i, final String str, String isRsvp, final int i2, String promoteInstanceId, boolean z, boolean z2, final C19613011hd c19613011hd) throws JSONException, NumberFormatException {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Intrinsics.checkNotNullParameter(anchorId, "anchorId");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(isRsvp, "isRsvp");
            Intrinsics.checkNotNullParameter(promoteInstanceId, "promoteInstanceId");
            GamePromoteMonitorLinkHandler.LIZ(i2, "livesdk_game_promote_user_btn_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("game_id", gameId), TuplesKt.to("promote_id", anchorId), TuplesKt.to("is_rsvp", isRsvp), TuplesKt.to("btn_type", "cancel_book"), TuplesKt.to("promote_instance_id", promoteInstanceId), TuplesKt.to("reserve_type", String.valueOf(i)), TuplesKt.to("reserve_version_num", str)), z);
            if (!z2) {
                Observable observableLIZIZ = LIZIZ(i, gameId, str);
                AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
                observableLIZIZ.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS0S3202000_39(c19613011hd, gameId, anchorId, i, str, ctx, i2, 0), 50), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c19613011hd, CameraPositionSearchWaitTime.DEFAULT), 50));
            } else {
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect$Companion$cancelOrderGame$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException, NumberFormatException {
                        InterfaceC19612711ha interfaceC19612711ha = c19613011hd;
                        if (interfaceC19612711ha != null) {
                            interfaceC19612711ha.LIZJ();
                        }
                        Observable observableLIZIZ2 = AudienceOrderEffect.Companion.LIZIZ(i, gameId, str);
                        AConsumerS191S0000000_39 aConsumerS191S0000000_392 = C19613911hm.LIZ;
                        observableLIZIZ2.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS0S3202000_39(c19613011hd, gameId, anchorId, i, str, ctx, i2, 1), 50), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c19613011hd, 201), 50));
                        return Unit.INSTANCE;
                    }
                };
                ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(c19613011hd, 109);
                OrderCancelTipsDialog orderCancelTipsDialog = new OrderCancelTipsDialog(ctx);
                orderCancelTipsDialog.onConfirm(new ALambdaS870S0100000_39((Function0) function0, (Function0<Unit>) 110));
                orderCancelTipsDialog.onCancel(new ALambdaS870S0100000_39((Function0) aLambdaS870S0100000_39, (Function0<Unit>) 111));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(orderCancelTipsDialog);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c4  */
    @Override // X.InterfaceC19675411rh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC19618211iT r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect.LIZ(X.11iT):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceOrderEffect(String gameName, Context context, int i2, int i3, Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
        this.e = gameName;
        this.f = context;
        this.g = i2;
        this.h = i3;
    }
}
