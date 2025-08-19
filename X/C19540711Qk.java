package X;

import X.C11N2;
import X.C11N9;
import X.C11NQ;
import X.C11OZ;
import X.InterfaceC19531711My;
import Y.AConsumerS126S0100000_39;
import Y.AFunctionS471S0100000_39;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld;
import com.bytedance.android.gamecp.business.downloadopt.GamePromoteDownloaderOpt;
import com.bytedance.android.gamecp.business.downloadopt.localinfo.DownloadLocalInfoManager;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameCustomOrderItem;
import com.bytedance.android.gamecp.common.download.GameCenterDownloader;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19540711Qk {
    public static final C19540711Qk LIZ = new C19540711Qk();

    public static void LJFF(C19545211Sd c19545211Sd) {
        boolean zLJJIIJZLJL;
        C19542011Qx c19542011Qx;
        C11RP c11rp;
        JSONObject jSONObject;
        if (c19545211Sd != null && (c19542011Qx = c19545211Sd.LJLJJLL) != null && (c11rp = c19542011Qx.LIZ) != null && (jSONObject = c11rp.LJFF) != null) {
            zLJJIIJZLJL = jSONObject.optBoolean("cancel_from_restore_fail");
        } else {
            zLJJIIJZLJL = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("处理取消下载回调 isRestoreFailed = ");
        sb.append(zLJJIIJZLJL);
        sb.append(", ");
        String str = null;
        sb.append(GameCPLogger.getStack(null));
        GameCPLogger.LIZJ("GamePromoteDownloader", StringBuilderCache.release(sb));
        if (!zLJJIIJZLJL) {
            AirCompressManager airCompressManager = AirCompressManager.LIZ;
            if (c19545211Sd != null) {
                str = c19545211Sd.LJIIJ;
            }
            zLJJIIJZLJL = AirCompressManager.LJJIIJZLJL(str);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("处理取消下载回调 isRestoreFailed = ");
        sb2.append(zLJJIIJZLJL);
        GameCPLogger.LIZJ("GamePromoteDownloader", StringBuilderCache.release(sb2));
        if (zLJJIIJZLJL) {
            GameCPLogger.LIZJ("GamePromoteDownloader", "处理取消下载回调 来自还原失败取消 重新触发完整包下载");
            AirCompressManager airCompressManager2 = AirCompressManager.LIZ;
            AirCompressManager.LJIL(c19545211Sd, "");
            return;
        }
        GameCPLogger.LIZJ("GamePromoteDownloader", "处理取消下载回调 来自非空压还原失败 不做处理");
    }

    public static boolean LJII(C19545211Sd c19545211Sd) {
        String str;
        Pair pair;
        Integer num;
        boolean z;
        Object obj = null;
        if (c19545211Sd != null) {
            str = c19545211Sd.LJJLIIIJLLLLLLLZ;
        } else {
            str = null;
        }
        DownloadLocalInfoManager downloadLocalInfoManager = DownloadLocalInfoManager.LIZ;
        if (str != null && str.length() != 0) {
            Map<String, ?> all = DownloadLocalInfoManager.LIZLLL.getAll();
            if (all == null) {
                Boolean bool = Boolean.FALSE;
                pair = new Pair(bool, bool);
            } else {
                Iterator<T> it = all.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str2 = (String) ((Map.Entry) next).getKey();
                    String string = DownloadLocalInfoManager.LJ.getString(str2, "");
                    if (!TextUtils.isEmpty(string)) {
                        str2 = string;
                    }
                    String string2 = DownloadLocalInfoManager.LJFF.getString(str2, "");
                    if (!TextUtils.isEmpty(string2) && TextUtils.equals(string2, str)) {
                        obj = next;
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry == null) {
                    Boolean bool2 = Boolean.FALSE;
                    pair = new Pair(bool2, bool2);
                } else {
                    String string3 = DownloadLocalInfoManager.LJ.getString((String) entry.getKey(), "");
                    if (TextUtils.isEmpty(string3)) {
                        string3 = (String) entry.getKey();
                    }
                    Boolean bool3 = Boolean.TRUE;
                    if (DownloadLocalInfoManager.LJI.getInt(string3, 0) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pair = new Pair(bool3, Boolean.valueOf(z));
                }
            }
        } else {
            Boolean bool4 = Boolean.FALSE;
            pair = new Pair(bool4, bool4);
        }
        if (((Boolean) pair.getFirst()).booleanValue()) {
            if (!((Boolean) pair.getSecond()).booleanValue()) {
                return false;
            }
            return HostProxy.getHostService().getHostDownloadService().LJFF();
        }
        if (HostProxy.getHostService().getHostDownloadService().LJFF() && c19545211Sd != null && (num = c19545211Sd.LJJIZ) != null && num.intValue() == 0) {
            if (!c19545211Sd.LIZIZ() || c19545211Sd.LJLIIIL == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZIZ(Context context, C19545211Sd c19545211Sd) {
        if (LJII(c19545211Sd)) {
            if (GamePromoteDownloaderOpt.LIZ.LIZIZ(context, c19545211Sd)) {
                GamePromoteDownloaderOpt.LIZ(context);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cancelDownload: ");
                Intrinsics.checkNotNull(c19545211Sd);
                sb.append(c19545211Sd.LJJJJZI);
                GameCPLogger.LIZJ("GamePromoteDownloader", StringBuilderCache.release(sb));
                InterfaceC19541411Qr interfaceC19541411Qr = (InterfaceC19541411Qr) GamePromoteDownloaderOpt.LIZIZ.getValue();
                Intrinsics.checkNotNull(context);
                interfaceC19541411Qr.LIZ(context, c19545211Sd);
                return;
            }
            return;
        }
        GamePromoteDownloaderOld.LIZ.LIZIZ(context, c19545211Sd);
    }

    public static boolean LIZJ(Context context, JSONObject params) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
        String strOptString = params.optString("order_key");
        if (strOptString != null && !strOptString.isEmpty()) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(appContext, "sp_g_order_download", 0).edit();
            editorEdit.remove(strOptString);
            editorEdit.apply();
            bool = Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        Intrinsics.checkNotNullExpressionValue(bool, "cancelGameCenterOrder(...)");
        return bool.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r10, X.C19545211Sd r11) {
        /*
            r9 = this;
            boolean r0 = LJII(r11)
            if (r0 == 0) goto Lc6
            com.bytedance.android.gamecp.business.downloadopt.GamePromoteDownloaderOpt r7 = com.bytedance.android.gamecp.business.downloadopt.GamePromoteDownloaderOpt.LIZ
            boolean r0 = r7.LIZIZ(r10, r11)
            if (r0 == 0) goto Lc0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "action: "
            r1.append(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            java.lang.String r0 = r11.LJJJJZI
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "GamePromoteDownloader"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZJ(r0, r1)
            java.lang.String r0 = r11.LJJLIIIJLLLLLLLZ
            r6 = 0
            if (r0 == 0) goto La7
            int r0 = r0.length()
            if (r0 <= 0) goto La7
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.11Sd> r1 = com.bytedance.android.gamecp.business.downloadopt.GamePromoteDownloaderOpt.LJFF
            java.lang.String r0 = r11.LJJLIIIJLLLLLLLZ
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto La7
            java.lang.String r0 = r11.LJJLIIIJLLLLLLLZ
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object r8 = r1.get(r0)
            X.11Sd r8 = (X.C19545211Sd) r8
            if (r8 == 0) goto Lc4
            java.lang.String r1 = r8.LJJJLL
        L51:
            java.lang.String r0 = r11.LJJJLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5c
            r7.LJ(r10, r8)
        L5c:
            r2 = 0
            if (r8 == 0) goto La7
            X.11Qx r0 = r8.LJLJJLL
            if (r0 == 0) goto L75
            float r0 = r0.LJIIIIZZ
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L75
            X.11Qx r1 = r11.LJLJJLL
            if (r8 == 0) goto L73
            X.11Qx r0 = r8.LJLJJLL
            if (r0 == 0) goto L73
            float r2 = r0.LJIIIIZZ
        L73:
            r1.LJIIIIZZ = r2
        L75:
            r2 = 0
            if (r8 == 0) goto La7
            X.11Qx r0 = r8.LJLJJLL
            if (r0 == 0) goto L91
            long r0 = r0.LJIIL
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L8f
            X.11Qx r4 = r11.LJLJJLL
            if (r8 == 0) goto Lc1
            X.11Qx r0 = r8.LJLJJLL
            if (r0 == 0) goto Lc1
            long r0 = r0.LJIIL
        L8d:
            r4.LJIIL = r0
        L8f:
            if (r8 == 0) goto La7
        L91:
            X.11Qx r0 = r8.LJLJJLL
            if (r0 == 0) goto La7
            long r4 = r0.LJIILIIL
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto La7
            X.11Qx r1 = r11.LJLJJLL
            if (r8 == 0) goto La5
            X.11Qx r0 = r8.LJLJJLL
            if (r0 == 0) goto La5
            long r2 = r0.LJIILIIL
        La5:
            r1.LJIILIIL = r2
        La7:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            r7.LIZLLL(r10, r11)
            com.bytedance.android.gamecp.business.GamePromoteTrack.LJIIJ(r11)
            java.util.concurrent.atomic.AtomicBoolean r0 = com.bytedance.android.gamecp.business.download.DownloadListManager.LIZ
            com.bytedance.android.gamecp.business.download.DownloadListManager.LIZ(r10, r11, r6)
            kotlin.Lazy r0 = com.bytedance.android.gamecp.business.downloadopt.GamePromoteDownloaderOpt.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.11Qr r0 = (X.InterfaceC19541411Qr) r0
            r0.LIZJ(r10, r11)
        Lc0:
            return
        Lc1:
            r0 = 0
            goto L8d
        Lc4:
            r1 = 0
            goto L51
        Lc6:
            com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld r0 = com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld.LIZ
            r0.LIZ(r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19540711Qk.LIZ(android.content.Context, X.11Sd):void");
    }

    public static JSONArray LJIIIIZZ(Context context, JSONObject params) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("zhao_xi_game_ids");
        boolean zOptBoolean = params.optBoolean("switch_zhao_xi_game", false);
        boolean zOptBoolean2 = params.optBoolean("switch_from_source", false);
        boolean zOptBoolean3 = params.optBoolean("switch_enter_from", false);
        C11LO.LJ("switchOne=" + zOptBoolean + ",switchTwo=" + zOptBoolean2 + ",switchThree=" + zOptBoolean3);
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i, "");
                if (strOptString != null && !strOptString.isEmpty()) {
                    arrayList.add(strOptString);
                }
            }
        }
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(appContext, "sp_g_order_download", 0).getAll();
        if (all != null) {
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                GameCustomOrderItem gameCustomOrderItemLIZIZ = GameCustomOrderItem.LIZIZ(String.valueOf(it.next().getValue()));
                String str = gameCustomOrderItemLIZIZ.LIZJ;
                if (arrayList.contains(str)) {
                    if (zOptBoolean) {
                        C11LO.LJ("orderId=" + str + ",属于朝夕，也需要迁移");
                    }
                }
                C11UI c11ui = gameCustomOrderItemLIZIZ.LJI;
                if (c11ui != null && (jSONObject = c11ui.LJIIIZ) != null) {
                    String strOptString2 = jSONObject.optString("from_source", "");
                    String strOptString3 = jSONObject.optString("enter_from", "");
                    if (zOptBoolean2 || strOptString2.equals("micro_app") || zOptBoolean3 || strOptString3.equals("general_search")) {
                        String strOptString4 = jSONObject.optString("product_type", "");
                        C11LO.LJ("orderId:= " + str + ";fromSource:= " + strOptString2 + ",enterFrom =" + strOptString3 + ",productType =" + strOptString4);
                        if (!strOptString4.equals("live_union") && !strOptString4.equals("search_union")) {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                String strOptString5 = jSONObject.optString("app_name", "");
                                jSONObject2.put("game_id", str);
                                jSONObject2.put("game_name", strOptString5);
                                jSONObject2.put("order_key", gameCustomOrderItemLIZIZ.LIZ());
                                jSONArray.put(jSONObject2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ut.GameOrderDownloaderUtils", "qgaceord", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }
        }
        return jSONArray;
    }

    public final void LJIIJ(Context context, C19545211Sd c19545211Sd) {
        Long l;
        String str;
        Integer num;
        String str2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        if (LJII(c19545211Sd)) {
            GamePromoteDownloaderOpt gamePromoteDownloaderOpt = GamePromoteDownloaderOpt.LIZ;
            if (!gamePromoteDownloaderOpt.LIZIZ(context, c19545211Sd)) {
                GameCPLogger.LIZIZ("GamePromoteDownloader", "unSubscribe !isParamsValid");
                return;
            }
            Intrinsics.checkNotNull(c19545211Sd);
            String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
            if (str3 != null && str3.length() > 0) {
                ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap = GamePromoteDownloaderOpt.LIZJ;
                if (concurrentHashMap.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                    ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap2 = concurrentHashMap.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                    ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap3 = GamePromoteDownloaderOpt.LJ.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                    Integer num2 = c19545211Sd.LJIJI;
                    if (num2 != null) {
                        if (concurrentHashMap2 != null && concurrentHashMap2.containsKey(Integer.valueOf(num2.intValue()))) {
                            Integer num3 = c19545211Sd.LJIJI;
                            if (num3 != null) {
                                iIntValue6 = num3.intValue();
                            } else {
                                iIntValue6 = 0;
                            }
                            concurrentHashMap2.remove(Integer.valueOf(iIntValue6));
                        }
                        if (concurrentHashMap3 != null) {
                            Integer num4 = c19545211Sd.LJIJI;
                            if (num4 != null) {
                                iIntValue4 = num4.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            if (concurrentHashMap3.containsKey(Integer.valueOf(iIntValue4))) {
                                Integer num5 = c19545211Sd.LJIJI;
                                if (num5 != null) {
                                    iIntValue5 = num5.intValue();
                                } else {
                                    iIntValue5 = 0;
                                }
                                concurrentHashMap3.remove(Integer.valueOf(iIntValue5));
                            }
                        }
                    }
                    if (concurrentHashMap2 != null && (!concurrentHashMap2.isEmpty())) {
                        return;
                    }
                }
            }
            String str4 = c19545211Sd.LJJLIIIJLLLLLLLZ;
            if (str4 != null && str4.length() > 0) {
                GamePromoteDownloaderOpt.LIZJ.remove(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
            }
            gamePromoteDownloaderOpt.LJ(context, c19545211Sd);
            return;
        }
        GamePromoteDownloaderOld gamePromoteDownloaderOld = GamePromoteDownloaderOld.LIZ;
        String str5 = null;
        if (c19545211Sd != null) {
            l = c19545211Sd.LJJJIL;
        } else {
            l = null;
        }
        if (!C11U6.LJII(l)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unSubscribe: ");
        if (c19545211Sd != null) {
            str = c19545211Sd.LJJJJZI;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(' ');
        if (c19545211Sd != null) {
            num = c19545211Sd.LJIJI;
        } else {
            num = null;
        }
        sb.append(num);
        GameCPLogger.LIZJ("GamePromoteDownloader", StringBuilderCache.release(sb));
        if (context != null && c19545211Sd != null && (str2 = c19545211Sd.LJJLIIIJLLLLLLLZ) != null && str2.length() != 0) {
            String str6 = c19545211Sd.LJJLIIIJLLLLLLLZ;
            if (str6 != null && str6.length() > 0) {
                ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap4 = GamePromoteDownloaderOld.LIZJ;
                if (concurrentHashMap4.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                    ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap5 = concurrentHashMap4.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                    ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap6 = GamePromoteDownloaderOld.LJ.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                    Integer num6 = c19545211Sd.LJIJI;
                    if (num6 != null) {
                        if (concurrentHashMap5 != null && concurrentHashMap5.containsKey(Integer.valueOf(num6.intValue()))) {
                            Integer num7 = c19545211Sd.LJIJI;
                            if (num7 != null) {
                                iIntValue3 = num7.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            concurrentHashMap5.remove(Integer.valueOf(iIntValue3));
                        }
                        if (concurrentHashMap6 != null) {
                            Integer num8 = c19545211Sd.LJIJI;
                            if (num8 != null) {
                                iIntValue = num8.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (concurrentHashMap6.containsKey(Integer.valueOf(iIntValue))) {
                                Integer num9 = c19545211Sd.LJIJI;
                                if (num9 != null) {
                                    iIntValue2 = num9.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                concurrentHashMap6.remove(Integer.valueOf(iIntValue2));
                            }
                        }
                    }
                    if (concurrentHashMap5 != null && (!concurrentHashMap5.isEmpty())) {
                        return;
                    }
                }
            }
            String str7 = c19545211Sd.LJJLIIIJLLLLLLLZ;
            if (str7 != null && str7.length() > 0) {
                GamePromoteDownloaderOld.LIZJ.remove(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
            }
            gamePromoteDownloaderOld.LJI(context, c19545211Sd);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unSubscribe but error: ");
        if (c19545211Sd != null) {
            str5 = c19545211Sd.LJJLIIIJLLLLLLLZ;
        }
        sb2.append(str5);
        GameCPLogger.LIZIZ("GamePromoteDownloader", StringBuilderCache.release(sb2));
    }

    public final void LJI(Context context, final String str, final InterfaceC19541111Qo callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (context != null && str != null && str.length() != 0) {
            LJ(context, "download_finished", new C11N9() { // from class: X.11Ql
                @Override // X.C11N9
                public final void LIZ(JSONObject jSONObject) {
                }

                @Override // X.C11N9
                public final void LIZIZ(List<C19545211Sd> downloadList) {
                    Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                    for (C19545211Sd c19545211Sd : downloadList) {
                        if (Intrinsics.areEqual(c19545211Sd.LJIIJ, str)) {
                            callback.onResult(c19545211Sd);
                            return;
                        }
                    }
                    callback.onResult(null);
                }
            });
        } else {
            callback.onResult(null);
        }
    }

    public final void LJ(Context context, String status, C11N9 c11n9) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(status, "status");
        if (context == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("status", status);
            jSONObject2.put("biz_type", "live_union");
            String value = C19541211Qp.LIZ.getValue();
            if (!TextUtils.isEmpty(value)) {
                jSONObject = new JSONObject(value);
            } else {
                jSONObject = new JSONObject();
            }
            Boolean value2 = C19541311Qq.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            jSONObject.put("live_download_get_install_status_parse_package_info", value2.booleanValue());
            jSONObject2.put("download_settings", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.gam155", "gdowli", "org/json/JSONException", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("", String.valueOf(e.getMessage()));
        }
        LIZLLL(context, c11n9, jSONObject2, false);
    }

    public final void LJIIIZ(Context context, C19545211Sd c19545211Sd, IGameDownloadListener iGameDownloadListener, boolean z) {
        if (LJII(c19545211Sd)) {
            C19541011Qn.LIZ.LIZ(context, c19545211Sd, iGameDownloadListener, z);
        } else {
            GamePromoteDownloaderOld.LIZ.LJ(context, c19545211Sd, iGameDownloadListener, z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.11N5] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.11Mz] */
    public final void LIZLLL(final Context context, final C11N9 c11n9, final JSONObject json, final boolean z) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (context == null) {
            return;
        }
        if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
            GamePromoteDownloaderOpt gamePromoteDownloaderOpt = GamePromoteDownloaderOpt.LIZ;
            DownloadLocalInfoManager downloadLocalInfoManager = DownloadLocalInfoManager.LIZ;
            final ?? r0 = new InterfaceC19531711My() { // from class: X.11N5
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException
                 */
                @Override // X.InterfaceC19531711My
                public final void onResult(final JSONObject jSONObject) {
                    TransmitHandler transmitHandler = GamePromoteDownloaderOpt.LJI;
                    final C11N9 c11n92 = c11n9;
                    transmitHandler.post(new Runnable() { // from class: X.11N8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C11N9 c11n93 = c11n92;
                            if (c11n93 != null) {
                                c11n93.LIZ(jSONObject);
                            }
                        }
                    });
                    if (z) {
                        return;
                    }
                    if (jSONObject == null) {
                        final C11N9 c11n93 = c11n9;
                        transmitHandler.post(new Runnable() { // from class: X.11N7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C11N9 c11n94 = c11n93;
                                if (c11n94 != null) {
                                    c11n94.LIZIZ(new ArrayList());
                                }
                            }
                        });
                        return;
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("downloadList");
                    if (jSONArrayOptJSONArray != null) {
                        final ArrayList arrayList = new ArrayList();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("appad");
                            DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
                            C19545211Sd c19545211SdLJIIIZ = DownloadInfoFactory.LJIIIZ(jSONObjectOptJSONObject2);
                            if (c19545211SdLJIIIZ != null) {
                                String strOptString = jSONObjectOptJSONObject.optString("status");
                                if (strOptString != null) {
                                    switch (strOptString.hashCode()) {
                                        case -859291063:
                                            if (strOptString.equals("download_finished")) {
                                                c19545211SdLJIIIZ.LJJZZIII = 3;
                                                break;
                                            }
                                            break;
                                        case 15960733:
                                            if (strOptString.equals("download_active")) {
                                                c19545211SdLJIIIZ.LJJZZIII = 1;
                                                break;
                                            }
                                            break;
                                        case 29046650:
                                            if (strOptString.equals("installed")) {
                                                c19545211SdLJIIIZ.LJJZZIII = 6;
                                                break;
                                            }
                                            break;
                                        case 156934100:
                                            if (strOptString.equals("download_failed")) {
                                                c19545211SdLJIIIZ.LJJZZIII = 5;
                                                break;
                                            }
                                            break;
                                        case 443589829:
                                            if (strOptString.equals("download_paused")) {
                                                c19545211SdLJIIIZ.LJJZZIII = 2;
                                                break;
                                            }
                                            break;
                                    }
                                }
                                arrayList.add(c19545211SdLJIIIZ);
                            }
                        }
                        TransmitHandler transmitHandler2 = GamePromoteDownloaderOpt.LJI;
                        final C11N9 c11n94 = c11n9;
                        transmitHandler2.post(new Runnable() { // from class: X.11N6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C11N9 c11n95 = c11n94;
                                if (c11n95 != null) {
                                    c11n95.LIZIZ(arrayList);
                                }
                            }
                        });
                    }
                }
            };
            final ?? r2 = new Runnable() { // from class: X.11Mz
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:64:0x01b4 A[Catch: all -> 0x01ea, TryCatch #0 {all -> 0x01ea, blocks: (B:3:0x0012, B:5:0x0024, B:7:0x002b, B:9:0x0033, B:11:0x003c, B:14:0x0061, B:16:0x0067, B:17:0x0076, B:19:0x007c, B:21:0x0084, B:24:0x0097, B:26:0x009d, B:29:0x00a3, B:30:0x00b8, B:32:0x00c4, B:33:0x00dc, B:35:0x0102, B:38:0x012f, B:39:0x0133, B:51:0x0171, B:53:0x017c, B:55:0x018d, B:56:0x0192, B:58:0x019c, B:60:0x01a2, B:62:0x01a8, B:64:0x01b4, B:68:0x01bd, B:69:0x01c2, B:41:0x0138, B:46:0x014b, B:48:0x0155, B:36:0x0123, B:71:0x01ce, B:73:0x01db), top: B:78:0x0012 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 534
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC19531811Mz.run():void");
                }
            };
            DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: X.11Qm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C11UL c11ul = C11MF.LIZ;
                    Runnable runnable = r2;
                    c11ul.getClass();
                    runnable.run();
                }
            });
            return;
        }
        GamePromoteDownloaderOld gamePromoteDownloaderOld = GamePromoteDownloaderOld.LIZ;
        Runnable runnable = new Runnable() { // from class: com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld$getDownloadList$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C11NQ.LIZJ(context);
                GameCenterBase gameCenterBaseLJIIIIZZ = GameCenterBase.LJIIIIZZ();
                Context context2 = context;
                JSONObject jSONObject = json;
                final C11N9 c11n92 = c11n9;
                final boolean z2 = z;
                InterfaceC19531711My interfaceC19531711My = new InterfaceC19531711My() { // from class: com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld$getDownloadList$runnable$1.1
                    @Override // X.InterfaceC19531711My
                    public final void onResult(JSONObject jSONObject2) {
                        C11N9 c11n93 = c11n92;
                        if (c11n93 != null) {
                            c11n93.LIZ(jSONObject2);
                        }
                        if (z2) {
                            return;
                        }
                        if (jSONObject2 == null) {
                            C11N9 c11n94 = c11n92;
                            if (c11n94 != null) {
                                c11n94.LIZIZ(new ArrayList());
                                return;
                            }
                            return;
                        }
                        Observable.just(jSONObject2).subscribeOn(Schedulers.computation()).map(new AFunctionS471S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(88), 0)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c11n92, 35), 16));
                    }
                };
                if (gameCenterBaseLJIIIIZZ.LJII == null) {
                    gameCenterBaseLJIIIIZZ.LJII = new C11OZ(context2);
                }
                C11OZ c11oz = gameCenterBaseLJIIIIZZ.LJII;
                c11oz.getClass();
                if (context2 != null && jSONObject != null) {
                    DownloadComponentManager.getInstance().submitCPUTask(new C11N2(c11oz, context2, jSONObject, interfaceC19531711My));
                }
            }
        };
        if (HostProxy.getHostService().getHostSettingService().LJJIIJ() && !GameCenterDownloader.LJ) {
            DownloadComponentManager.getInstance().submitCPUTask(runnable);
        } else {
            runnable.run();
        }
    }
}
