package X;

import O.O;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.model.Result;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.push.settings.PushOnlineSettings$$SettingImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.pull.constants.PullVersion;
import com.ss.android.pull.support.impl.PullEventServiceImpl;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450450Hei implements InterfaceC450400Hed {
    public static C450450Hei LIZIZ;
    public static volatile InterfaceC450500Hen LIZJ;
    public static volatile C450410Hee LIZLLL;
    public static volatile InterfaceC451700Hgj LJ;
    public static volatile PullEventServiceImpl LJFF;
    public static volatile C450490Hem LJI;
    public static volatile C451730Hgm LJII;
    public PullVersion LIZ;

    public static InterfaceC450400Hed LIZ() {
        if (LIZIZ == null) {
            synchronized (C450450Hei.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C450450Hei();
                }
            }
        }
        return LIZIZ;
    }

    public final InterfaceC451830Hgw LIZIZ() {
        if (LJFF == null) {
            synchronized (this) {
                if (LJFF == null) {
                    LJFF = new PullEventServiceImpl();
                }
            }
        }
        return LJFF;
    }

    public final InterfaceC450510Heo LIZJ() {
        if (LIZLLL == null) {
            synchronized (this) {
                if (LIZLLL == null) {
                    LIZLLL = new C450410Hee();
                }
            }
        }
        return LIZLLL;
    }

    public final InterfaceC450520Hep LJFF() {
        if (LJII == null) {
            synchronized (this) {
                if (LJII == null) {
                    LJII = new C451730Hgm();
                }
            }
        }
        return LJII;
    }

    public final InterfaceC450500Hen LIZLLL() {
        if (LIZJ == null) {
            synchronized (this) {
                if (LIZJ == null) {
                    PullVersion pullVersionLJI = LJI();
                    if (pullVersionLJI == PullVersion.V3) {
                        LIZJ = new C451660Hgf();
                    } else if (pullVersionLJI == PullVersion.V2) {
                        LIZJ = new C451650Hge();
                    } else {
                        LIZJ = new C451640Hgd();
                    }
                }
            }
        }
        return LIZJ;
    }

    public final InterfaceC451700Hgj LJ() {
        if (LJ == null) {
            synchronized (this) {
                if (LJ == null) {
                    PullVersion pullVersionLJI = LJI();
                    if (pullVersionLJI == PullVersion.V3) {
                        final Application application = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
                        LJ = new InterfaceC451700Hgj(application) { // from class: X.0Heh
                            public final Context LIZ;
                            public final PushOnlineSettings LIZIZ;
                            public final LocalSettings LIZJ;
                            public final Map<String, Long> LIZLLL = new HashMap();
                            public final Map<String, Long> LJ = new HashMap();
                            public final String LJFF = "badge";
                            public final String LJI = "local_push";
                            public final String LJII = "request_time";
                            public final String LJIIIIZZ = "request_interval";
                            public C451720Hgl LJIIIZ;
                            public C450480Hel LJIIJ;

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LIZJ() {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJI() {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIIIIZZ() {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ void LJIIJ(C451740Hgn c451740Hgn) {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIIL() {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ C448210Hb6 LJIILL() {
                                return null;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIILLIIL(long j) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ C451740Hgn LJIIZILJ() {
                                return null;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIJ(long j) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ void LJIJJ(boolean z, boolean z2) {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIJJLI(int i, String str, String str2) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIL(int i, String str, String str2) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJJ(int i, String str, String str2) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJJI(int i, String str, String str2) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ void LJJIIJ(C451630Hgc c451630Hgc, boolean z, boolean z2) {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJJJJJ() {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isNeedRequestOldComposeApi(int i) {
                                return ((i & MessageConstant.CommandId.COMMAND_BASE) == 12288 && (i & CameraPositionConfigMaxFrameSize.DEFAULT) == 768) ? false : true;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewApi(int i) {
                                return i != 0;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean LIZ() {
                                return this.LIZJ.LIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final int LIZIZ() {
                                return this.LIZJ.LIZIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final String LJIIIZ() {
                                return this.LIZIZ.LJIIIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final Result LJIILIIL() {
                                return new Result();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final int LJJIFFI() {
                                return this.LIZIZ.LLIIII();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final String getAbVersion() {
                                return this.LIZJ.getAbVersion();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewAllianceLocalPushApi() {
                                if ((this.LIZIZ.LLIIII() & MessageConstant.CommandId.COMMAND_BASE) == 12288) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewAllianceRedBadgeApi() {
                                if ((this.LIZIZ.LLIIII() & CameraPositionConfigMaxFrameSize.DEFAULT) == 768) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewOnlineLocalPushApi() {
                                if ((this.LIZIZ.LLIIII() & 48) == 48) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewOnlineRedBadgeApi() {
                                if ((this.LIZIZ.LLIIII() & 3) == 3) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final int LJJIIZ() {
                                if (!LIZ()) {
                                    return -1;
                                }
                                long jLLLIZZ = this.LIZJ.LLLIZZ();
                                if (jLLLIZZ <= 0) {
                                    return -1;
                                }
                                return (int) ((System.currentTimeMillis() - jLLLIZZ) / 86400000);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJIIJJI() {
                                C450460Hej c450460HejLJIILJJIL = LJIILJJIL();
                                if (!DateUtils.isToday(c450460HejLJIILJJIL.LIZIZ)) {
                                    c450460HejLJIILJJIL.LIZ = 0;
                                }
                                c450460HejLJIILJJIL.LIZ++;
                                c450460HejLJIILJJIL.LIZJ = c450460HejLJIILJJIL.LIZIZ;
                                c450460HejLJIILJJIL.LIZIZ = System.currentTimeMillis();
                                this.LIZJ.LLLLILI(c450460HejLJIILJJIL.toString());
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final C450460Hej LJIILJJIL() {
                                C450460Hej c450460Hej = new C450460Hej(this.LIZJ.LJJIZ());
                                if (!DateUtils.isToday(c450460Hej.LIZIZ) && c450460Hej.LIZ > 0) {
                                    c450460Hej.LIZ = 0;
                                    this.LIZJ.LLLLILI(c450460Hej.toString());
                                }
                                return c450460Hej;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewApi() {
                                int iLLIIII = this.LIZIZ.LLIIII();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("pullApiStrategy is for ");
                                sb.append(iLLIIII);
                                C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb));
                                if (iLLIIII != 0) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final C451720Hgl LJJII() {
                                C451720Hgl c451720Hgl = this.LJIIIZ;
                                if (c451720Hgl != null) {
                                    return c451720Hgl;
                                }
                                String strLLLLLIL = this.LIZJ.LLLLLIL();
                                if (!TextUtils.isEmpty(strLLLLLIL)) {
                                    try {
                                        C450470Hek.LIZIZ("PullSettingsService", O.C("[getPullStrategyFromCache]:", strLLLLLIL));
                                        C451720Hgl c451720HglLIZ = C451720Hgl.LIZ(strLLLLLIL);
                                        this.LJIIIZ = c451720HglLIZ;
                                        return c451720HglLIZ;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.pul.sup.im.v3p", "gpulstr3fca", "java/lang/Throwable", ProfileManager.VERSION);
                                        C450470Hek.LIZ("PullSettingsService", O.C("error when getPullStrategyFromCache:", th.getLocalizedMessage()));
                                    }
                                }
                                C450470Hek.LIZJ("PullSettingsService", "use default PullStrategy");
                                return new C451720Hgl();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final C450480Hel LJJIII() {
                                if (this.LJIIJ == null) {
                                    this.LJIIJ = this.LIZIZ.LJLLI();
                                }
                                C450480Hel c450480Hel = this.LJIIJ;
                                if (c450480Hel == null) {
                                    return new C450480Hel();
                                }
                                if (c450480Hel.LIZJ == null) {
                                    c450480Hel.LIZJ = new ArrayList();
                                }
                                C450480Hel c450480Hel2 = this.LJIIJ;
                                if (c450480Hel2.LIZLLL == null) {
                                    c450480Hel2.LIZLLL = new ArrayList();
                                }
                                C450480Hel c450480Hel3 = this.LJIIJ;
                                if (c450480Hel3.LJ == null) {
                                    c450480Hel3.LJ = new ArrayList();
                                }
                                C450480Hel c450480Hel4 = this.LJIIJ;
                                if (c450480Hel4.LJFF == null) {
                                    c450480Hel4.LJFF = new ArrayList();
                                }
                                return this.LJIIJ;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LIZLLL(int i) {
                                this.LIZJ.LIZLLL(i);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJIJI(String str) {
                                this.LIZJ.LIZJ(str);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJ(C451720Hgl c451720Hgl) {
                                String strLIZIZ = C0HW1.LIZIZ(c451720Hgl);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[savePullStrategyToCache]");
                                sb.append(strLIZIZ);
                                C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb));
                                this.LIZJ.LJJZZIII(strLIZIZ);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJJIIZI(boolean z) {
                                if (!z) {
                                    this.LIZJ.LJLJI(-1L);
                                } else {
                                    this.LIZJ.LJLJI(System.currentTimeMillis());
                                }
                                this.LIZJ.LJLLLLLL(z);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void updateSettings(JSONObject jSONObject) {
                                int iOptInt;
                                if (jSONObject != null && (iOptInt = jSONObject.optInt("api_strategy", -1)) != -1) {
                                    this.LIZIZ.LJJJJI(iOptInt);
                                }
                            }

                            {
                                this.LIZ = application;
                                this.LIZIZ = (PushOnlineSettings) C0HTK.LIZ(application, PushOnlineSettings.class);
                                this.LIZJ = (LocalSettings) C0HTK.LIZ(application, LocalSettings.class);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean LJII(int i) {
                                if (i == 1) {
                                    if (!isUseNewOnlineRedBadgeApi() && !isUseNewOnlineLocalPushApi()) {
                                        return false;
                                    }
                                    return true;
                                }
                                if (i != 2) {
                                    return false;
                                }
                                if (!isUseNewAllianceRedBadgeApi() && !isUseNewAllianceLocalPushApi()) {
                                    return false;
                                }
                                return true;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final Result LJJIIJZLJL(int i, String str, String str2) {
                                boolean z;
                                long jLongValue;
                                long jLongValue2;
                                Result result = new Result();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                int iLLIIII = this.LIZIZ.LLIIII();
                                if (((C450450Hei) C450450Hei.LIZ()).LIZLLL().LIZ().getSceneId() != 1 ? !(((C450450Hei) C450450Hei.LIZ()).LIZLLL().LIZ().getSceneId() != 2 || (iLLIIII & CameraPositionConfigMaxFrameSize.DEFAULT) != 768) : (iLLIIII & 3) == 3) {
                                    z = true;
                                    String strLJJIJ = LJJIJ(i, str, str2, this.LJFF, this.LJII);
                                    Long l = (Long) ((HashMap) this.LIZLLL).get(strLJJIJ);
                                    if (l != null) {
                                        jLongValue = l.longValue();
                                    } else {
                                        ((HashMap) this.LIZLLL).put(strLJJIJ, Long.valueOf(PushMultiProcessSharedProvider.getMultiprocessShared(this.LIZ).LIZLLL(strLJJIJ, 0L)));
                                        Long l2 = (Long) ((HashMap) this.LIZLLL).get(strLJJIJ);
                                        if (l2 == null) {
                                            jLongValue = 0;
                                        } else {
                                            jLongValue = l2.longValue();
                                        }
                                    }
                                    String strLJJIJ2 = LJJIJ(i, str, str2, this.LJFF, this.LJIIIIZZ);
                                    Long l3 = (Long) ((HashMap) this.LJ).get(strLJJIJ2);
                                    if (l3 != null) {
                                        jLongValue2 = l3.longValue();
                                    } else {
                                        ((HashMap) this.LJ).put(strLJJIJ2, Long.valueOf(PushMultiProcessSharedProvider.getMultiprocessShared(this.LIZ).LIZLLL(strLJJIJ2, 1800L)));
                                        Long l4 = (Long) ((HashMap) this.LJ).get(strLJJIJ2);
                                        if (l4 == null) {
                                            jLongValue2 = 0;
                                        } else {
                                            jLongValue2 = l4.longValue();
                                        }
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("lastPullRedBadgeTime:");
                                    sb.append(jLongValue);
                                    sb.append(" pullRedBadgeRequestIntervalInSecond:");
                                    sb.append(jLongValue2);
                                    C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb));
                                    if (jCurrentTimeMillis - jLongValue <= jLongValue2 * 1000) {
                                    }
                                    result.withCode(1);
                                    return result;
                                }
                                z = false;
                                if (z) {
                                    if (0 == 0) {
                                        result.withCode(-1);
                                        result.withMessage("frequency controlled");
                                        return result;
                                    }
                                    result.withCode(1);
                                    return result;
                                }
                                result.withCode(-1);
                                result.withMessage("settings of api_strategy is disable");
                                return result;
                            }

                            public final String LJJIJ(int i, String str, String str2, String str3, String str4) {
                                return String.format("%s-%s-%s-%s-%s", Integer.valueOf(i), str, str2, str3, str4);
                            }

                            public final void LJJIJIIJI(int i, long j, String str, String str2, String str3) {
                                String strLJJIJ = LJJIJ(i, str, str2, str3, this.LJII);
                                ((HashMap) this.LIZLLL).put(strLJJIJ, Long.valueOf(j));
                                C441100HBh c441100HBhLIZ = PushMultiProcessSharedProvider.getMultiprocessShared(this.LIZ).LIZ();
                                c441100HBhLIZ.LIZJ(j, strLJJIJ);
                                c441100HBhLIZ.LIZ();
                            }

                            public final void LJJIJIIJIL(int i, long j, String str, String str2, String str3) {
                                String strLJJIJ = LJJIJ(i, str, str2, str3, this.LJIIIIZZ);
                                ((HashMap) this.LJ).put(strLJJIJ, Long.valueOf(j));
                                C441100HBh c441100HBhLIZ = PushMultiProcessSharedProvider.getMultiprocessShared(this.LIZ).LIZ();
                                c441100HBhLIZ.LIZJ(j, strLJJIJ);
                                c441100HBhLIZ.LIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJFF(C451630Hgc c451630Hgc, boolean z, boolean z2, int i, String str, String str2) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (z) {
                                    LJJIJIIJI(i, jCurrentTimeMillis, str, str2, this.LJFF);
                                    long j = c451630Hgc.LJI;
                                    if (j < 0) {
                                        j = c451630Hgc.LJ;
                                    }
                                    LJJIJIIJIL(i, j, str, str2, this.LJFF);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("[onRequestSuccess] set  RedBadgeRequestInterval to ");
                                    sb.append(j);
                                    C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb));
                                }
                                if (z2) {
                                    LJJIJIIJI(i, jCurrentTimeMillis, str, str2, this.LJI);
                                    long j2 = c451630Hgc.LJII;
                                    if (j2 < 0) {
                                        j2 = c451630Hgc.LJ;
                                    }
                                    LJJIJIIJIL(i, j2, str, str2, this.LJI);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[onRequestSuccess] set  LocalPushRequestInterval to ");
                                    sb2.append(j2);
                                    C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb2));
                                }
                            }
                        };
                    } else if (pullVersionLJI == PullVersion.V2) {
                        final Application application2 = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
                        LJ = new InterfaceC451700Hgj(application2) { // from class: X.0Heg
                            public final Context LIZ;
                            public final PushOnlineSettings LIZIZ;
                            public final LocalSettings LIZJ;
                            public final Map<String, Long> LIZLLL = new HashMap();
                            public final Map<String, Long> LJ = new HashMap();
                            public final String LJFF = "badge";
                            public final String LJI = "local_push";
                            public final String LJII = "request_time";
                            public final String LJIIIIZZ = "request_interval";
                            public C450480Hel LJIIIZ;

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LIZJ() {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ void LJ(C451720Hgl c451720Hgl) {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJI() {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIIIIZZ() {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIIL() {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ C448210Hb6 LJIILL() {
                                return null;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIILLIIL(long j) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIJ(long j) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ void LJIJJ(boolean z, boolean z2) {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ C451720Hgl LJJII() {
                                return null;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ void LJJIIJ(C451630Hgc c451630Hgc, boolean z, boolean z2) {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJJJJJ() {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isNeedRequestOldComposeApi(int i) {
                                return ((i & 8192) == 8192 && (i & 512) == 512) ? false : true;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewApi(int i) {
                                return i != 0;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean LIZ() {
                                return this.LIZJ.LIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final int LIZIZ() {
                                return this.LIZJ.LIZIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final String LJIIIZ() {
                                return this.LIZIZ.LJIIIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final Result LJIILIIL() {
                                return new Result();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final int LJJIFFI() {
                                return this.LIZIZ.LLIIII();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final String getAbVersion() {
                                return this.LIZJ.getAbVersion();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewAllianceLocalPushApi() {
                                if ((this.LIZIZ.LLIIII() & 8192) == 8192) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewAllianceRedBadgeApi() {
                                if ((this.LIZIZ.LLIIII() & 512) == 512) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewOnlineLocalPushApi() {
                                if ((this.LIZIZ.LLIIII() & 32) == 32) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewOnlineRedBadgeApi() {
                                if ((this.LIZIZ.LLIIII() & 2) == 2) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final int LJJIIZ() {
                                if (!LIZ()) {
                                    return -1;
                                }
                                long jLLLIZZ = this.LIZJ.LLLIZZ();
                                if (jLLLIZZ <= 0) {
                                    return -1;
                                }
                                return (int) ((System.currentTimeMillis() - jLLLIZZ) / 86400000);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJIIJJI() {
                                C450460Hej c450460HejLJIILJJIL = LJIILJJIL();
                                if (!DateUtils.isToday(c450460HejLJIILJJIL.LIZIZ)) {
                                    c450460HejLJIILJJIL.LIZ = 0;
                                }
                                c450460HejLJIILJJIL.LIZ++;
                                c450460HejLJIILJJIL.LIZJ = c450460HejLJIILJJIL.LIZIZ;
                                c450460HejLJIILJJIL.LIZIZ = System.currentTimeMillis();
                                this.LIZJ.LLLLILI(c450460HejLJIILJJIL.toString());
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final C450460Hej LJIILJJIL() {
                                C450460Hej c450460Hej = new C450460Hej(this.LIZJ.LJJIZ());
                                if (!DateUtils.isToday(c450460Hej.LIZIZ) && c450460Hej.LIZ > 0) {
                                    c450460Hej.LIZ = 0;
                                    this.LIZJ.LLLLILI(c450460Hej.toString());
                                }
                                return c450460Hej;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final C451740Hgn LJIIZILJ() {
                                String strLLJJL = this.LIZJ.LLJJL();
                                if (!TextUtils.isEmpty(strLLJJL)) {
                                    try {
                                        return new C451740Hgn(new JSONObject(strLLJJL));
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.pul.sup.im.v2p1", "gredbadbofca", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        return null;
                                    }
                                }
                                return null;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewApi() {
                                int iLLIIII = this.LIZIZ.LLIIII();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("pullApiStrategy is for ");
                                sb.append(iLLIIII);
                                C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb));
                                if (iLLIIII != 0) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final C450480Hel LJJIII() {
                                if (this.LJIIIZ == null) {
                                    this.LJIIIZ = this.LIZIZ.LJLLI();
                                }
                                C450480Hel c450480Hel = this.LJIIIZ;
                                if (c450480Hel == null) {
                                    return new C450480Hel();
                                }
                                if (c450480Hel.LIZJ == null) {
                                    c450480Hel.LIZJ = new ArrayList();
                                }
                                C450480Hel c450480Hel2 = this.LJIIIZ;
                                if (c450480Hel2.LIZLLL == null) {
                                    c450480Hel2.LIZLLL = new ArrayList();
                                }
                                C450480Hel c450480Hel3 = this.LJIIIZ;
                                if (c450480Hel3.LJ == null) {
                                    c450480Hel3.LJ = new ArrayList();
                                }
                                C450480Hel c450480Hel4 = this.LJIIIZ;
                                if (c450480Hel4.LJFF == null) {
                                    c450480Hel4.LJFF = new ArrayList();
                                }
                                return this.LJIIIZ;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LIZLLL(int i) {
                                this.LIZJ.LIZLLL(i);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJIJI(String str) {
                                this.LIZJ.LIZJ(str);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJIIJ(C451740Hgn c451740Hgn) {
                                if (c451740Hgn == null) {
                                    return;
                                }
                                String string = c451740Hgn.toString();
                                if (!TextUtils.isEmpty(string)) {
                                    this.LIZJ.LJIL(string);
                                }
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJJIIZI(boolean z) {
                                if (!z) {
                                    this.LIZJ.LJLJI(-1L);
                                } else {
                                    this.LIZJ.LJLJI(System.currentTimeMillis());
                                }
                                this.LIZJ.LJLLLLLL(z);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void updateSettings(JSONObject jSONObject) {
                                if (jSONObject != null) {
                                    int iOptInt = jSONObject.optInt("api_strategy", -1);
                                    jSONObject.optString("red_badge_strategy");
                                    if (iOptInt != -1) {
                                        this.LIZIZ.LJJJJI(iOptInt);
                                    }
                                }
                            }

                            {
                                this.LIZ = application2;
                                this.LIZIZ = (PushOnlineSettings) C0HTK.LIZ(application2, PushOnlineSettings.class);
                                this.LIZJ = (LocalSettings) C0HTK.LIZ(application2, LocalSettings.class);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean LJII(int i) {
                                if (i == 1) {
                                    if (!isUseNewOnlineRedBadgeApi() && !isUseNewOnlineLocalPushApi()) {
                                        return false;
                                    }
                                    return true;
                                }
                                if (i != 2) {
                                    return false;
                                }
                                if (!isUseNewAllianceRedBadgeApi() && !isUseNewAllianceLocalPushApi()) {
                                    return false;
                                }
                                return true;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final long LJIL(int i, String str, String str2) {
                                return LJJIJ(i, str, str2, this.LJFF);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final long LJJI(int i, String str, String str2) {
                                return LJJIJ(i, str, str2, this.LJI);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final long LJIJJLI(int i, String str, String str2) {
                                long jLJIL = LJIL(i, str, str2);
                                if (jLJIL == 0) {
                                    return 0L;
                                }
                                return jLJIL + (LJJIJIIJI(i, str, str2, this.LJFF) * 1000);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final long LJJ(int i, String str, String str2) {
                                long jLJJI = LJJI(i, str, str2);
                                if (jLJJI == 0) {
                                    return 0L;
                                }
                                return jLJJI + (LJJIJIIJI(i, str, str2, this.LJI) * 1000);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:26:0x00ca  */
                            /* JADX WARN: Removed duplicated region for block: B:27:0x00cc  */
                            @Override // X.InterfaceC451700Hgj
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final com.bytedance.common.model.Result LJJIIJZLJL(int r19, java.lang.String r20, java.lang.String r21) {
                                /*
                                    Method dump skipped, instructions count: 287
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C450430Heg.LJJIIJZLJL(int, java.lang.String, java.lang.String):com.bytedance.common.model.Result");
                            }

                            public final long LJJIJ(int i, String str, String str2, String str3) {
                                String strLJJIJIIJIL = LJJIJIIJIL(i, str, str2, str3, this.LJII);
                                Long l = (Long) ((HashMap) this.LIZLLL).get(strLJJIJIIJIL);
                                if (l != null) {
                                    return l.longValue();
                                }
                                ((HashMap) this.LIZLLL).put(strLJJIJIIJIL, Long.valueOf(PushMultiProcessSharedProvider.getMultiprocessShared(this.LIZ).LIZLLL(strLJJIJIIJIL, 0L)));
                                return ((Long) ((HashMap) this.LIZLLL).get(strLJJIJIIJIL)).longValue();
                            }

                            public final long LJJIJIIJI(int i, String str, String str2, String str3) {
                                String strLJJIJIIJIL = LJJIJIIJIL(i, str, str2, str3, this.LJIIIIZZ);
                                Long l = (Long) ((HashMap) this.LJ).get(strLJJIJIIJIL);
                                if (l != null) {
                                    return l.longValue();
                                }
                                ((HashMap) this.LJ).put(strLJJIJIIJIL, Long.valueOf(PushMultiProcessSharedProvider.getMultiprocessShared(this.LIZ).LIZLLL(strLJJIJIIJIL, 1800L)));
                                return ((Long) ((HashMap) this.LJ).get(strLJJIJIIJIL)).longValue();
                            }

                            public final String LJJIJIIJIL(int i, String str, String str2, String str3, String str4) {
                                return String.format("%s-%s-%s-%s-%s", Integer.valueOf(i), str, str2, str3, str4);
                            }

                            public final void LJJIJIL(int i, long j, String str, String str2, String str3) {
                                String strLJJIJIIJIL = LJJIJIIJIL(i, str, str2, str3, this.LJII);
                                ((HashMap) this.LIZLLL).put(strLJJIJIIJIL, Long.valueOf(j));
                                C441100HBh c441100HBhLIZ = PushMultiProcessSharedProvider.getMultiprocessShared(this.LIZ).LIZ();
                                c441100HBhLIZ.LIZJ(j, strLJJIJIIJIL);
                                c441100HBhLIZ.LIZ();
                            }

                            public final void LJJIJL(int i, long j, String str, String str2, String str3) {
                                String strLJJIJIIJIL = LJJIJIIJIL(i, str, str2, str3, this.LJIIIIZZ);
                                ((HashMap) this.LJ).put(strLJJIJIIJIL, Long.valueOf(j));
                                C441100HBh c441100HBhLIZ = PushMultiProcessSharedProvider.getMultiprocessShared(this.LIZ).LIZ();
                                c441100HBhLIZ.LIZJ(j, strLJJIJIIJIL);
                                c441100HBhLIZ.LIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJFF(C451630Hgc c451630Hgc, boolean z, boolean z2, int i, String str, String str2) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (z) {
                                    LJJIJIL(i, jCurrentTimeMillis, str, str2, this.LJFF);
                                    long j = c451630Hgc.LJI;
                                    if (j < 0) {
                                        j = c451630Hgc.LJ;
                                    }
                                    LJJIJL(i, j, str, str2, this.LJFF);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("[onRequestSuccess] set  RedBadgeRequestInterval to ");
                                    sb.append(j);
                                    C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb));
                                }
                                if (z2) {
                                    LJJIJIL(i, jCurrentTimeMillis, str, str2, this.LJI);
                                    long j2 = c451630Hgc.LJII;
                                    if (j2 < 0) {
                                        j2 = c451630Hgc.LJ;
                                    }
                                    LJJIJL(i, j2, str, str2, this.LJI);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[onRequestSuccess] set  LocalPushRequestInterval to ");
                                    sb2.append(j2);
                                    C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb2));
                                }
                            }
                        };
                    } else {
                        final Application application3 = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
                        LJ = new InterfaceC451700Hgj(application3) { // from class: X.0Hef
                            public final PushOnlineSettings LIZ;
                            public final LocalSettings LIZIZ;
                            public long LIZJ;
                            public long LIZLLL;
                            public long LJ;
                            public long LJFF;
                            public final C448210Hb6 LJI;

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ void LJ(C451720Hgl c451720Hgl) {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ void LJFF(C451630Hgc c451630Hgc, boolean z, boolean z2, int i, String str, String str2) {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIJJLI(int i, String str, String str2) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJIL(int i, String str, String str2) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJJ(int i, String str, String str2) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ long LJJI(int i, String str, String str2) {
                                return -1L;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ C451720Hgl LJJII() {
                                return null;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ C450480Hel LJJIII() {
                                return null;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final /* synthetic */ void LJJJJJ() {
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isNeedRequestOldComposeApi(int i) {
                                return ((i & 4096) == 4096 && (i & 256) == 256) ? false : true;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewApi(int i) {
                                return i != 0;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final long LIZJ() {
                                return this.LIZJ;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final long LJIIL() {
                                return this.LJ;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final C448210Hb6 LJIILL() {
                                return this.LJI;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean LIZ() {
                                return this.LIZIZ.LIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final int LIZIZ() {
                                return this.LIZIZ.LIZIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final String LJIIIZ() {
                                return this.LIZ.LJIIIZ();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final int LJJIFFI() {
                                return this.LIZ.LLIIII();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final String getAbVersion() {
                                return this.LIZIZ.getAbVersion();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final long LJI() {
                                long j = this.LIZJ;
                                if (j == 0) {
                                    return 0L;
                                }
                                return j + (this.LIZLLL * 1000);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final long LJIIIIZZ() {
                                long j = this.LJ;
                                if (j == 0) {
                                    return 0L;
                                }
                                return j + (this.LJFF * 1000);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewAllianceLocalPushApi() {
                                if ((this.LIZ.LLIIII() & 4096) == 4096) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewAllianceRedBadgeApi() {
                                if ((this.LIZ.LLIIII() & 256) == 256) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewOnlineLocalPushApi() {
                                if ((this.LIZ.LLIIII() & 16) == 16) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewOnlineRedBadgeApi() {
                                if ((this.LIZ.LLIIII() & 1) == 1) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final int LJJIIZ() {
                                if (!LIZ()) {
                                    return -1;
                                }
                                long jLLLIZZ = this.LIZIZ.LLLIZZ();
                                if (jLLLIZZ <= 0) {
                                    return -1;
                                }
                                return (int) ((System.currentTimeMillis() - jLLLIZZ) / 86400000);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJIIJJI() {
                                C450460Hej c450460HejLJIILJJIL = LJIILJJIL();
                                if (!DateUtils.isToday(c450460HejLJIILJJIL.LIZIZ)) {
                                    c450460HejLJIILJJIL.LIZ = 0;
                                }
                                c450460HejLJIILJJIL.LIZ++;
                                c450460HejLJIILJJIL.LIZJ = c450460HejLJIILJJIL.LIZIZ;
                                c450460HejLJIILJJIL.LIZIZ = System.currentTimeMillis();
                                this.LIZIZ.LLLLILI(c450460HejLJIILJJIL.toString());
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final C450460Hej LJIILJJIL() {
                                C450460Hej c450460Hej = new C450460Hej(this.LIZIZ.LJJIZ());
                                if (!DateUtils.isToday(c450460Hej.LIZIZ) && c450460Hej.LIZ > 0) {
                                    c450460Hej.LIZ = 0;
                                    this.LIZIZ.LLLLILI(c450460Hej.toString());
                                }
                                return c450460Hej;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final C451740Hgn LJIIZILJ() {
                                String strLLJJL = this.LIZIZ.LLJJL();
                                if (!TextUtils.isEmpty(strLLJJL)) {
                                    try {
                                        return new C451740Hgn(new JSONObject(strLLJJL));
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.pul.sup.im.v1p1", "gredbadbofca", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        return null;
                                    }
                                }
                                return null;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean isUseNewApi() {
                                int iLLIIII = this.LIZ.LLIIII();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("pullApiStrategy is for ");
                                sb.append(iLLIIII);
                                C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb));
                                if (iLLIIII != 0) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
                            @Override // X.InterfaceC451700Hgj
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final com.bytedance.common.model.Result LJIILIIL() {
                                /*
                                    r18 = this;
                                    com.bytedance.common.model.Result r1 = new com.bytedance.common.model.Result
                                    r1.<init>()
                                    long r16 = java.lang.System.currentTimeMillis()
                                    r2 = r18
                                    com.bytedance.push.settings.PushOnlineSettings r0 = r2.LIZ
                                    int r5 = r0.LLIIII()
                                    X.0Hed r0 = X.C450450Hei.LIZ()
                                    X.0Hei r0 = (X.C450450Hei) r0
                                    X.0Hen r0 = r0.LIZLLL()
                                    com.bytedance.android.service.manager.pull.PullConfiguration r0 = r0.LIZ()
                                    int r0 = r0.getSceneId()
                                    r3 = 2
                                    r4 = 1
                                    r15 = 0
                                    if (r0 != r4) goto L9a
                                    r0 = r5 & 1
                                    if (r0 != r4) goto Lb5
                                L2c:
                                    r14 = 1
                                L2d:
                                    com.bytedance.push.settings.PushOnlineSettings r0 = r2.LIZ
                                    int r5 = r0.LLIIII()
                                    X.0Hed r0 = X.C450450Hei.LIZ()
                                    X.0Hei r0 = (X.C450450Hei) r0
                                    X.0Hen r0 = r0.LIZLLL()
                                    com.bytedance.android.service.manager.pull.PullConfiguration r0 = r0.LIZ()
                                    int r0 = r0.getSceneId()
                                    if (r0 != r4) goto L7e
                                    r3 = 16
                                    r0 = r5 & 16
                                    if (r0 != r3) goto L98
                                L4d:
                                    r13 = 1
                                L4e:
                                    r11 = 1000(0x3e8, double:4.94E-321)
                                    if (r14 == 0) goto L7c
                                    long r9 = r2.LIZJ
                                    long r7 = r2.LIZLLL
                                    long r5 = r16 - r9
                                    long r7 = r7 * r11
                                    int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                                    if (r0 <= 0) goto L7c
                                    r7 = 1
                                L5e:
                                    if (r13 == 0) goto L6d
                                    long r5 = r2.LJ
                                    long r2 = r2.LJFF
                                    long r16 = r16 - r5
                                    long r2 = r2 * r11
                                    int r0 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
                                    if (r0 > 0) goto L6c
                                    r4 = 0
                                L6c:
                                    r15 = r4
                                L6d:
                                    r0 = -1
                                    if (r13 != 0) goto Lb8
                                    if (r14 != 0) goto Lb8
                                    r1.withCode(r0)
                                    java.lang.String r0 = "settings of api_strategy is disable"
                                    r1.withMessage(r0)
                                    return r1
                                L7c:
                                    r7 = 0
                                    goto L5e
                                L7e:
                                    X.0Hed r0 = X.C450450Hei.LIZ()
                                    X.0Hei r0 = (X.C450450Hei) r0
                                    X.0Hen r0 = r0.LIZLLL()
                                    com.bytedance.android.service.manager.pull.PullConfiguration r0 = r0.LIZ()
                                    int r0 = r0.getSceneId()
                                    if (r0 != r3) goto L98
                                    r0 = 4096(0x1000, float:5.74E-42)
                                    r5 = r5 & r0
                                    if (r5 != r0) goto L98
                                    goto L4d
                                L98:
                                    r13 = 0
                                    goto L4e
                                L9a:
                                    X.0Hed r0 = X.C450450Hei.LIZ()
                                    X.0Hei r0 = (X.C450450Hei) r0
                                    X.0Hen r0 = r0.LIZLLL()
                                    com.bytedance.android.service.manager.pull.PullConfiguration r0 = r0.LIZ()
                                    int r0 = r0.getSceneId()
                                    if (r0 != r3) goto Lb5
                                    r0 = 256(0x100, float:3.59E-43)
                                    r5 = r5 & r0
                                    if (r5 != r0) goto Lb5
                                    goto L2c
                                Lb5:
                                    r14 = 0
                                    goto L2d
                                Lb8:
                                    if (r7 != 0) goto Lc5
                                    if (r15 != 0) goto Lc7
                                    r1.withCode(r0)
                                    java.lang.String r0 = "frequency controlled"
                                    r1.withMessage(r0)
                                    return r1
                                Lc5:
                                    if (r15 == 0) goto Lc9
                                Lc7:
                                    r7 = r7 | 16
                                Lc9:
                                    r1.withCode(r7)
                                    return r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C450420Hef.LJIILIIL():com.bytedance.common.model.Result");
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LIZLLL(int i) {
                                this.LIZIZ.LIZLLL(i);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJIJI(String str) {
                                this.LIZIZ.LIZJ(str);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJIIJ(C451740Hgn c451740Hgn) {
                                if (c451740Hgn == null) {
                                    return;
                                }
                                String string = c451740Hgn.toString();
                                if (!TextUtils.isEmpty(string)) {
                                    this.LIZIZ.LJIL(string);
                                }
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final long LJIILLIIL(long j) {
                                long j2 = this.LIZJ;
                                long j3 = this.LIZLLL * 1000;
                                long j4 = j2 + j3;
                                if (j < j4) {
                                    return j4 - j;
                                }
                                if (j3 > 0 && j2 > 0) {
                                    return 0L;
                                }
                                return j3;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final long LJIJ(long j) {
                                long j2 = this.LJ;
                                long j3 = this.LJFF * 1000;
                                long j4 = j2 + j3;
                                if (j < j4) {
                                    return j4 - j;
                                }
                                if (j3 > 0 && j2 > 0) {
                                    return 0L;
                                }
                                return j3;
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJJIIZI(boolean z) {
                                if (!z) {
                                    this.LIZIZ.LJLJI(-1L);
                                } else {
                                    this.LIZIZ.LJLJI(System.currentTimeMillis());
                                }
                                this.LIZIZ.LJLLLLLL(z);
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void updateSettings(JSONObject jSONObject) {
                                if (jSONObject != null) {
                                    int iOptInt = jSONObject.optInt("api_strategy", -1);
                                    jSONObject.optString("red_badge_strategy");
                                    if (iOptInt != -1) {
                                        this.LIZ.LJJJJI(iOptInt);
                                    }
                                }
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final boolean LJII(int i) {
                                if (i == 1) {
                                    if (!isUseNewOnlineRedBadgeApi() && !isUseNewOnlineLocalPushApi()) {
                                        return false;
                                    }
                                    return true;
                                }
                                if (i != 2) {
                                    return false;
                                }
                                if (!isUseNewAllianceRedBadgeApi() && !isUseNewAllianceLocalPushApi()) {
                                    return false;
                                }
                                return true;
                            }

                            {
                                this.LIZ = (PushOnlineSettings) C0HTK.LIZ(application3, PushOnlineSettings.class);
                                LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(application3, LocalSettings.class);
                                this.LIZIZ = localSettings;
                                this.LIZJ = localSettings.LJJJZ();
                                this.LJ = localSettings.LLLLLLLLLL();
                                this.LJFF = localSettings.LLJJLIIIJLLLLLLLZ();
                                this.LIZLLL = localSettings.LLJJJJLIIL();
                                this.LJI = PushServiceManager.get().getPushExternalService().getClientIntelligenceService().getLocalPushClientIntelligenceSettings();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJIJJ(boolean z, boolean z2) {
                                if (z) {
                                    this.LIZIZ.LJJLIL(this.LIZLLL + 1800);
                                }
                                if (z2) {
                                    this.LIZIZ.LJIJI(this.LJFF + 1800);
                                }
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final Result LJJIIJZLJL(int i, String str, String str2) {
                                return new Result();
                            }

                            @Override // X.InterfaceC451700Hgj
                            public final void LJJIIJ(C451630Hgc c451630Hgc, boolean z, boolean z2) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (z) {
                                    this.LIZJ = jCurrentTimeMillis;
                                    long j = c451630Hgc.LJI;
                                    if (j <= 0) {
                                        j = c451630Hgc.LJ;
                                    }
                                    this.LIZLLL = j;
                                    this.LIZIZ.LJJJJLI(jCurrentTimeMillis);
                                    this.LIZIZ.LJJLIL(j);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("[onRequestSuccess] set  RedBadgeRequestInterval to ");
                                    sb.append(j);
                                    C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb));
                                }
                                if (z2) {
                                    this.LJ = jCurrentTimeMillis;
                                    long j2 = c451630Hgc.LJII;
                                    if (j2 <= 0) {
                                        j2 = c451630Hgc.LJ;
                                    }
                                    this.LJFF = j2;
                                    this.LIZIZ.LLLLLLIL(jCurrentTimeMillis);
                                    this.LIZIZ.LJIJI(j2);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[onRequestSuccess] set  LocalPushRequestInterval to ");
                                    sb2.append(j2);
                                    C450470Hek.LIZIZ("PullSettingsService", StringBuilderCache.release(sb2));
                                }
                            }
                        };
                    }
                }
            }
        }
        return LJ;
    }

    public final PullVersion LJI() {
        PushOnlineSettings pushOnlineSettings$$SettingImpl;
        if (this.LIZ == null) {
            Application application = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
            if (ToolUtils.LJJIFFI(application)) {
                C450470Hek.LIZIZ("PullSupport", "cur is main process,update LocalSettings to OnlineSettings");
                pushOnlineSettings$$SettingImpl = (PushOnlineSettings) C0HTK.LIZ(application, PushOnlineSettings.class);
                LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(application, LocalSettings.class);
                int iLJJJ = localSettings.LJJJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pullApiStrategyOfOnlineSettings from localSettings is ");
                sb.append(iLJJJ);
                C450470Hek.LIZIZ("PullSupport", StringBuilderCache.release(sb));
                if (iLJJJ != -1) {
                    pushOnlineSettings$$SettingImpl.LJJJJI(iLJJJ);
                    localSettings.LLJJ(-1);
                }
            } else {
                pushOnlineSettings$$SettingImpl = new PushOnlineSettings$$SettingImpl(new C0HCM(application, "push_multi_process_config"));
            }
            int iLLIIII = pushOnlineSettings$$SettingImpl.LLIIII();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pullApiStrategy is for ");
            sb2.append(iLLIIII);
            C450470Hek.LIZIZ("PullSupport", StringBuilderCache.release(sb2));
            this.LIZ = PullVersion.parseFromPullApiStrategy(iLLIIII);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mPullVersion is ");
            sb3.append(this.LIZ);
            C450470Hek.LIZIZ("PullSupport", StringBuilderCache.release(sb3));
        }
        return this.LIZ;
    }
}
