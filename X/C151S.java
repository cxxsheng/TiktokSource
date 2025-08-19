package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.settings.IndividualManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.network.NetUtil;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishDataListener;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogCommonSettingRequestApi;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.utils.PollingSettingsDataUtils;
import com.bytedance.ug.sdk.luckydog.api.util.livedata.ObserverLocal;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.151S, reason: invalid class name */
/* loaded from: classes37.dex */
public abstract class C151S extends ObserverLocal<String> {
    public ILuckyDogCommonSettingRequestApi LIZ;
    public final ILuckyDogCommonSettingRequestApi LIZIZ;
    public JSONObject LIZJ;
    public final CopyOnWriteArrayList<IUpdateSettingFinishListener> LIZLLL;
    public final CopyOnWriteArrayList<IUpdateSettingFinishDataListener> LJ;
    public final CopyOnWriteArrayList<IUpdateSettingFinishDataListener> LJFF;
    public final CopyOnWriteArrayList<C151R> LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final AtomicBoolean LJIIIZ;
    public int LJIIJ;
    public ScheduledFuture<?> LJIIJJI;
    public final LuckyDogLocalSettings LJIIL;
    public final HashMap<String, Object> LJIILIIL;
    public volatile boolean LJIILJJIL;
    public String LJIILL;
    public final Gson LJIILLIIL;
    public final AtomicBoolean LJIIZILJ;
    public String LJIJ;

    public boolean LIZLLL() {
        return false;
    }

    public abstract ILuckyDogCommonSettingsService.Channel LJFF();

    public abstract long LJI();

    public abstract int LJII(JSONObject jSONObject);

    public abstract String LJIIJJI();

    public abstract void LJIIL();

    public void LJIILIIL() {
    }

    public void LJIIZILJ() {
    }

    public abstract Call<C151X<JsonObject>> LJIJI(int i);

    public abstract void LJIL(JSONObject jSONObject);

    public abstract void LJJ();

    public void LJJI(JSONObject jSONObject) {
    }

    public boolean LJJII() {
        return !(this instanceof C151V);
    }

    public boolean LJ() {
        return this.LJIILJJIL;
    }

    public boolean LIZ() {
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (!luckyDogApiConfigManager.isTeenMode() && !luckyDogApiConfigManager.isBasicMode()) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (LJFF() == ILuckyDogCommonSettingsService.Channel.POLL) {
            if (this.LJIIJ != 1) {
                return false;
            }
            return true;
        }
        if (this.LJIIJ != 2) {
            return false;
        }
        return true;
    }

    public final void LJIILJJIL() {
        if (!this.LJIIIIZZ) {
            this.LJIIIIZZ = true;
        }
        Iterator<C151R> it = this.LJI.iterator();
        while (it.hasNext()) {
            it.next().LIZ(LJFF());
        }
    }

    public C151S() {
        String str;
        String str2;
        IndividualManager individualManager = LuckyDogSettingsManager.LIZ;
        StringBuilder sb = new StringBuilder();
        if (!LuckyDogSettingsManager.LIZLLL) {
            LuckyDogSettingsManager.LIZLLL = true;
            LuckyDogSettingsManager.LIZJ = LuckyDogSettingsManager.LIZIZ(sb);
            sb.append(" setupUrl=");
            sb.append(LuckyDogSettingsManager.LIZJ);
        }
        if (TextUtils.isEmpty(LuckyDogSettingsManager.LIZJ) || "https://polaris.zijieapi.com/".equals(LuckyDogSettingsManager.LIZJ)) {
            str = "https://polaris.zijieapi.com/";
        } else {
            str = LuckyDogSettingsManager.LIZJ;
            sb.append(" useServerHost=");
            sb.append(str);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getDogSettingsBaseUrlConfByServer: ");
        sb2.append(sb.toString());
        LuckyDogLogger.i("LuckyDogSettingsManager", StringBuilderCache.release(sb2));
        this.LIZ = (ILuckyDogCommonSettingRequestApi) NetUtil.LIZIZ(str == null ? "https://polaris.zijieapi.com/" : str).create(ILuckyDogCommonSettingRequestApi.class);
        StringBuilder sb3 = new StringBuilder();
        if (!LuckyDogSettingsManager.LIZLLL) {
            LuckyDogSettingsManager.LIZLLL = true;
            LuckyDogSettingsManager.LIZJ = LuckyDogSettingsManager.LIZIZ(sb3);
            sb3.append(" setupUrl=");
            sb3.append(LuckyDogSettingsManager.LIZJ);
        }
        if (TextUtils.isEmpty(LuckyDogSettingsManager.LIZJ) || "https://polaris.zijieapi.com/".equals(LuckyDogSettingsManager.LIZJ)) {
            str2 = "https://polaris.zijieapi.com/";
        } else {
            str2 = LuckyDogSettingsManager.LIZJ;
            sb3.append(" useServerHost=");
            sb3.append(str2);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("getDogSettingsBaseUrlConfByServer: ");
        sb4.append(sb3.toString());
        LuckyDogLogger.i("LuckyDogSettingsManager", StringBuilderCache.release(sb4));
        this.LIZIZ = (ILuckyDogCommonSettingRequestApi) NetUtil.LIZIZ(str2 != null ? str2 : "https://polaris.zijieapi.com/").create(ILuckyDogCommonSettingRequestApi.class);
        this.LIZLLL = new CopyOnWriteArrayList<>();
        this.LJ = new CopyOnWriteArrayList<>();
        this.LJFF = new CopyOnWriteArrayList<>();
        this.LJI = new CopyOnWriteArrayList<>();
        this.LJIIIZ = new AtomicBoolean(false);
        this.LJIIL = LuckyDogSettingsManager.getLocalSettings();
        this.LJIILIIL = new HashMap<>();
        LJIIL();
        this.LJIILL = "";
        this.LJIILLIIL = new Gson();
        this.LJIIZILJ = new AtomicBoolean(false);
        this.LJIJ = "";
    }

    public Object LJIIJ(String str) {
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject != null) {
            return C471280ITj.LIZLLL(str, jSONObject);
        }
        return null;
    }

    public final void LJIILL(boolean z) {
        Iterator<IUpdateSettingFinishListener> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onUpdateSettingFinish(LJFF(), z);
        }
        String strLJIIJJI = LJIIJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notify settings update finish, success ");
        sb.append(z);
        LuckyDogLogger.i(strLJIIJJI, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.Object r7 = r8.LJIIJ(r9)
            com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager r0 = com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager.INSTANCE
            com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig r0 = r0.getAppExtraConfig()
            if (r0 == 0) goto L2a
            boolean r1 = r0.isCloseDataCopy()
            r0 = 1
            if (r1 != r0) goto L2a
            java.lang.String r1 = "xilh"
            java.lang.String r0 = "getSettingsByKey, isCloseDataCopy = true"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.d(r1, r0)
            if (r7 != 0) goto L29
            java.lang.String r1 = r8.LJIIJJI()
            java.lang.String r0 = "setting access error with isEnableMemoryOptimize, key="
            java.lang.String r0 = O.O.C(r0, r9)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.w(r1, r0)
        L29:
            return r7
        L2a:
            boolean r0 = r7 instanceof org.json.JSONArray
            r6 = 0
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "getSettingsByKey"
            java.lang.String r2 = "c.b.ug.sd.luc.api.set1.commonsettings.api.LuckyDogBaseSettings"
            if (r0 == 0) goto L41
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Exception -> L5e
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> L5e
            r1.<init>(r0)     // Catch: java.lang.Exception -> L5e
            goto L4e
        L41:
            boolean r0 = r7 instanceof org.json.JSONObject
            if (r0 == 0) goto L6c
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L50
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> L50
            r1.<init>(r0)     // Catch: java.lang.Exception -> L50
        L4e:
            r7 = r1
            goto L6c
        L50:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            java.lang.String r1 = r8.LJIIJJI()
            java.lang.String r0 = "Exception when parse json object in getSettingByKey"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r1, r0)
            goto L6b
        L5e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            java.lang.String r1 = r8.LJIIJJI()
            java.lang.String r0 = "Exception when parse json array in getSettingByKey"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r1, r0)
        L6b:
            r7 = r6
        L6c:
            if (r7 != 0) goto L7b
            java.lang.String r1 = r8.LJIIJJI()
            java.lang.String r0 = "setting access error, key : "
            java.lang.String r0 = O.O.C(r0, r9)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.w(r1, r0)
        L7b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C151S.LJIIIZ(java.lang.String):java.lang.Object");
    }

    public final boolean LIZJ(JSONObject jSONObject) {
        String str;
        Object objLIZLLL;
        JSONObject jSONObject2;
        C151U c151u = C151N.LIZ;
        ILuckyDogCommonSettingsService.Channel channel = ILuckyDogCommonSettingsService.Channel.STATIC;
        C151S c151sLIZIZ = C151N.LIZIZ(channel);
        String str2 = "https://polaris.zijieapi.com/";
        if (LJFF() == channel) {
            Object objLIZLLL2 = C471280ITj.LIZLLL("common_info.domain.dog_settings_domain", jSONObject);
            if (!(objLIZLLL2 instanceof String)) {
                str = "https://polaris.zijieapi.com/";
            } else {
                str = (String) objLIZLLL2;
            }
            if (c151sLIZIZ != null) {
                c151sLIZIZ.LJIILL = str;
            }
        } else if (c151sLIZIZ == null || (str = c151sLIZIZ.LJIILL) == null) {
            str = "https://polaris.zijieapi.com/";
        }
        C151S c151sLIZIZ2 = C151N.LIZIZ(channel);
        if (c151sLIZIZ2 != null && (jSONObject2 = c151sLIZIZ2.LIZJ) != null) {
            objLIZLLL = C471280ITj.LIZLLL("data.common_info.domain.dog_settings_domain", jSONObject2);
        } else {
            objLIZLLL = null;
        }
        if ((objLIZLLL instanceof String) && !TextUtils.isEmpty((CharSequence) objLIZLLL)) {
            str2 = (String) objLIZLLL;
        }
        String strLJIIJJI = LJIIJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("serviceDomain:");
        sb.append(str);
        sb.append(" lastUrl:");
        sb.append(str2);
        LuckyDogLogger.i(strLJIIJJI, StringBuilderCache.release(sb));
        if (str.length() <= 0 || !(!Intrinsics.areEqual(str, str2))) {
            return false;
        }
        this.LIZ = (ILuckyDogCommonSettingRequestApi) NetUtil.LIZIZ(str).create(ILuckyDogCommonSettingRequestApi.class);
        return true;
    }

    public final void LJIJJ(final String str) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (this.LJIIZILJ.getAndSet(false)) {
            this.LJIIJ = 0;
            LuckyDogLogger.i(LJIIJJI(), "compensate request from retry request");
            onChange(this.LJIJ);
            return;
        }
        if (LJFF() == ILuckyDogCommonSettingsService.Channel.POLL) {
            if (this.LJIIJ >= 1) {
                String strLJIIJJI = LJIIJJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pollingSettingsRetryRequest mHasRetryTimes = ");
                sb.append(this.LJIIJ);
                sb.append(' ');
                LuckyDogLogger.i(strLJIIJJI, StringBuilderCache.release(sb));
                LJIILL(false);
                C151H.LIZ(LJFF(), str);
                JSONObject jSONObject = this.LIZJ;
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                LJIILLIIL(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, true, false);
                this.LJIIJ = 0;
                return;
            }
            this.LJIIJJI = C151W.LIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: X.151Z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C151S c151s = this.a;
                    String str2 = str;
                    c151s.LJIIJJI = null;
                    c151s.onChange(str2);
                }
            });
            this.LJIIJ++;
            LuckyDogLogger.i(LJIIJJI(), "pollingSettingsRetryRequest change");
            return;
        }
        int i = this.LJIIJ + 1;
        this.LJIIJ = i;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    String strLJIIJJI2 = LJIIJJI();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("retryRequest fail channel = ");
                    sb2.append(LJFF());
                    LuckyDogLogger.i(strLJIIJJI2, StringBuilderCache.release(sb2));
                    LJIILL(false);
                    this.LJIIJ = 0;
                    return;
                }
                return;
            }
            this.LJIIJJI = C151W.LIZ(30000L, new Runnable() { // from class: X.151a
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C151S c151s = this.a;
                    String str2 = str;
                    c151s.LJIIJJI = null;
                    c151s.onChange(str2);
                }
            });
            return;
        }
        onChange(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0463 A[Catch: Exception -> 0x049a, all -> 0x0503, TryCatch #1 {Exception -> 0x049a, blocks: (B:7:0x0064, B:9:0x006a, B:11:0x0071, B:13:0x0077, B:15:0x007d, B:17:0x0085, B:19:0x0089, B:21:0x008d, B:25:0x0096, B:32:0x00d6, B:34:0x00e9, B:35:0x00ff, B:41:0x0128, B:42:0x012b, B:44:0x0131, B:46:0x0137, B:47:0x017c, B:49:0x0184, B:50:0x019d, B:52:0x01a5, B:54:0x01ab, B:64:0x0224, B:65:0x023b, B:67:0x023f, B:68:0x0241, B:70:0x024a, B:72:0x0250, B:74:0x025b, B:76:0x0263, B:77:0x0267, B:84:0x027f, B:86:0x028e, B:80:0x026f, B:82:0x0277, B:83:0x027c, B:57:0x01b9, B:59:0x0205, B:61:0x0210, B:26:0x00a9, B:28:0x00af, B:30:0x00be, B:31:0x00c6, B:88:0x02a1, B:90:0x02b6, B:92:0x02c7, B:93:0x02c9, B:98:0x02dc, B:99:0x02e2, B:101:0x02ea, B:105:0x02f3, B:107:0x0307, B:108:0x0309, B:113:0x0318, B:114:0x031e, B:116:0x0326, B:120:0x032f, B:122:0x0341, B:123:0x0343, B:125:0x0349, B:126:0x034b, B:131:0x035a, B:132:0x0360, B:134:0x0368, B:138:0x0371, B:139:0x037b, B:141:0x0381, B:146:0x0396, B:148:0x03ac, B:150:0x03b7, B:152:0x03bf, B:153:0x03c1, B:154:0x03c5, B:161:0x03d8, B:162:0x03e0, B:164:0x03e8, B:168:0x03f3, B:170:0x0407, B:172:0x040f, B:173:0x0411, B:178:0x0420, B:179:0x0428, B:181:0x0430, B:185:0x043b, B:191:0x044d, B:193:0x0455, B:194:0x0457, B:196:0x0463, B:197:0x0465, B:201:0x0471, B:202:0x0479, B:204:0x0481, B:208:0x048c, B:209:0x0496), top: B:230:0x0064, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0481 A[Catch: Exception -> 0x049a, all -> 0x0503, TryCatch #1 {Exception -> 0x049a, blocks: (B:7:0x0064, B:9:0x006a, B:11:0x0071, B:13:0x0077, B:15:0x007d, B:17:0x0085, B:19:0x0089, B:21:0x008d, B:25:0x0096, B:32:0x00d6, B:34:0x00e9, B:35:0x00ff, B:41:0x0128, B:42:0x012b, B:44:0x0131, B:46:0x0137, B:47:0x017c, B:49:0x0184, B:50:0x019d, B:52:0x01a5, B:54:0x01ab, B:64:0x0224, B:65:0x023b, B:67:0x023f, B:68:0x0241, B:70:0x024a, B:72:0x0250, B:74:0x025b, B:76:0x0263, B:77:0x0267, B:84:0x027f, B:86:0x028e, B:80:0x026f, B:82:0x0277, B:83:0x027c, B:57:0x01b9, B:59:0x0205, B:61:0x0210, B:26:0x00a9, B:28:0x00af, B:30:0x00be, B:31:0x00c6, B:88:0x02a1, B:90:0x02b6, B:92:0x02c7, B:93:0x02c9, B:98:0x02dc, B:99:0x02e2, B:101:0x02ea, B:105:0x02f3, B:107:0x0307, B:108:0x0309, B:113:0x0318, B:114:0x031e, B:116:0x0326, B:120:0x032f, B:122:0x0341, B:123:0x0343, B:125:0x0349, B:126:0x034b, B:131:0x035a, B:132:0x0360, B:134:0x0368, B:138:0x0371, B:139:0x037b, B:141:0x0381, B:146:0x0396, B:148:0x03ac, B:150:0x03b7, B:152:0x03bf, B:153:0x03c1, B:154:0x03c5, B:161:0x03d8, B:162:0x03e0, B:164:0x03e8, B:168:0x03f3, B:170:0x0407, B:172:0x040f, B:173:0x0411, B:178:0x0420, B:179:0x0428, B:181:0x0430, B:185:0x043b, B:191:0x044d, B:193:0x0455, B:194:0x0457, B:196:0x0463, B:197:0x0465, B:201:0x0471, B:202:0x0479, B:204:0x0481, B:208:0x048c, B:209:0x0496), top: B:230:0x0064, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x048b  */
    /* JADX WARN: Type inference failed for: r6v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 1288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C151S.LJJIFFI(java.lang.String):void");
    }

    public final Object LJIIIIZZ(Class cls, String str) {
        try {
            return this.LJIILLIIL.fromJson(String.valueOf(LJIIJ(str)), cls);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.commonsettings.api.LuckyDogBaseSettings", "getSettingsByKey", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e(LJIIJJI(), "exception when deserialize " + e);
            return null;
        }
    }

    public final void LJIJ(SsResponse<C151X<JsonObject>> ssResponse, JSONObject jSONObject) throws JSONException {
        String value;
        Object next;
        if (!CollectionUtils.isEmpty(ssResponse.headers())) {
            List<Header> listHeaders = ssResponse.headers();
            Intrinsics.checkExpressionValueIsNotNull(listHeaders, "resp.headers()");
            Iterator<T> it = listHeaders.iterator();
            while (true) {
                value = null;
                if (it.hasNext()) {
                    next = it.next();
                    Header header = (Header) next;
                    Intrinsics.checkExpressionValueIsNotNull(header, "header");
                    if (StringsKt__StringsJVMKt.equals("x-settings-hash", header.getName(), true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Header header2 = (Header) next;
            if (header2 != null) {
                value = header2.getValue();
            }
            if (LJFF() == ILuckyDogCommonSettingsService.Channel.DYNAMIC || LJFF() == ILuckyDogCommonSettingsService.Channel.STATIC) {
                jSONObject.put("key_setting_hash", value);
                String strLJIIJJI = LJIIJJI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current channel");
                sb.append(LJFF());
                sb.append(" hash header is:");
                sb.append(value);
                LuckyDogLogger.i(strLJIIJJI, StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJIILLIIL(String str, boolean z, boolean z2) {
        if (LJFF() != ILuckyDogCommonSettingsService.Channel.POLL) {
            return;
        }
        Iterator<IUpdateSettingFinishDataListener> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().onUpdateSettingFinish(z2, str);
        }
        if (z) {
            Iterator<IUpdateSettingFinishDataListener> it2 = this.LJ.iterator();
            while (it2.hasNext()) {
                it2.next().onUpdateSettingFinish(z2, str);
            }
            PollingSettingsDataUtils.INSTANCE.getClass();
            boolean z3 = true;
            if (PollingSettingsDataUtils.LIZJ.get() != 1) {
                z3 = false;
            }
            String strLJIIJJI = LJIIJJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyUpdateSettingFinishData, isPollingChangeDisaster = ");
            sb.append(z3);
            LuckyDogLogger.i(strLJIIJJI, StringBuilderCache.release(sb));
        }
        String strLJIIJJI2 = LJIIJJI();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("notify settings update data finish, change ");
        sb2.append(z);
        sb2.append(", success ");
        sb2.append(z2);
        sb2.append(", data ");
        sb2.append(str);
        LuckyDogLogger.i(strLJIIJJI2, StringBuilderCache.release(sb2));
    }

    public final void LJIJJLI(int i, int i2, int i3, String str) {
        this.LJIILIIL.put("ttnet_code", Integer.valueOf(i));
        this.LJIILIIL.put("http_code", Integer.valueOf(i2));
        this.LJIILIIL.put("client_err_code", Integer.valueOf(i3));
        this.LJIILIIL.put("error_msg", str);
    }
}
