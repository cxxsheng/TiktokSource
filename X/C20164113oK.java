package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.douyin.janna.api.CapabilityType;
import com.douyin.janna.platform.HONORProcessor;
import com.douyin.janna.platform.VIVOProcessor;
import com.douyin.janna.utils.RomUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.13oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20164113oK {
    public static volatile C20164113oK LIZJ;
    public Context LIZ;
    public AbstractC20163113oA LIZIZ;

    public final void LIZ(Context context) {
        this.LIZ = context;
        if (context != null) {
            int romType = RomUtils.getRomType();
            if (romType != 1) {
                if (romType != 2) {
                    if (romType != 3) {
                        if (romType != 4) {
                            if (romType != 6) {
                                final Context context2 = this.LIZ;
                                this.LIZIZ = new AbstractC20163113oA(context2) { // from class: X.13oR
                                    {
                                        ((HashSet) this.LJII).add(CapabilityType.SET_REFRESH_RATE);
                                        this.LIZJ = true;
                                        LJIIJ(new C20037413Ll(0, null));
                                        C1282260jMb.LIZ("CommonProcessor", "init common processor");
                                    }
                                };
                            } else {
                                this.LIZIZ = new HONORProcessor(this.LIZ);
                            }
                        } else {
                            this.LIZIZ = new C20164213oL(this.LIZ);
                        }
                    } else {
                        this.LIZIZ = new VIVOProcessor(this.LIZ);
                    }
                } else {
                    this.LIZIZ = new C20164513oO(this.LIZ);
                }
            } else {
                final Context context3 = this.LIZ;
                this.LIZIZ = new AbstractC20163113oA(context3) { // from class: X.13oD
                    public Method LJIJ;
                    public String LJIJI;
                    public int LJIJJ = -1;
                    public String LJIJJLI;
                    public PowerManager LJIL;
                    public C20163513oE LJJ;

                    @Override // X.AbstractC20163113oA
                    public final void LJIIJJI() {
                    }

                    @Override // X.AbstractC20163113oA
                    public final void LJIIIIZZ() {
                        try {
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.hwaps.HwApsManagerEx");
                            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                                this.LJIJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("setViewAnimationState", String.class, String.class, Integer.TYPE);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("init method:");
                            sb.append(this.LJIJ);
                            C1282260jMb.LIZ("HWProcessor", StringBuilderCache.release(sb));
                            this.LJIJI = this.LIZ.getPackageName();
                        } catch (Exception e) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("init method exception:");
                            sb2.append(e.getMessage());
                            C1282260jMb.LIZIZ("HWProcessor", StringBuilderCache.release(sb2));
                        }
                        ((HashSet) this.LJII).add(CapabilityType.SET_REFRESH_RATE);
                        if (this.LJIJ != null) {
                            ((HashSet) this.LJII).add(CapabilityType.SET_FPS);
                            ((HashSet) this.LJII).add(CapabilityType.CANCEL_FPS);
                        }
                        this.LIZJ = true;
                    }

                    @Override // X.AbstractC20163113oA
                    public final int LIZ(String str) {
                        return LJIILIIL(str, 0);
                    }

                    /* JADX WARN: Type inference failed for: r0v10, types: [X.13oE] */
                    @Override // X.AbstractC20163113oA
                    public final void LJIIL(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
                        super.LJIIL(interfaceC20165613oZ, list);
                        if (this.LIZJ && list.contains(11)) {
                            if (this.LJIL == null) {
                                this.LJIL = (PowerManager) this.LIZ.getSystemService("power");
                            }
                            if (this.LJIL != null && this.LJJ == null) {
                                IntentFilter intentFilter = new IntentFilter("huawei.intent.action.POWER_MODE_CHANGED_ACTION");
                                this.LJJ = new BroadcastReceiver() { // from class: X.13oE
                                    public AsyncContext _async_context;

                                    @Override // android.content.BroadcastReceiver
                                    public final void onReceive(Context context4, Intent intent) {
                                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                        try {
                                            LIZ(intent);
                                        } finally {
                                            CallbackContextCarrier.restore(zReplay);
                                        }
                                    }

                                    public final void LIZ(Intent intent) {
                                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                        if (!AppMonitor.INSTANCE.isAppBackground()) {
                                            if (intent != null) {
                                                if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                                    PlayerJatoHelper.onReceiverReceive();
                                                }
                                            } else {
                                                return;
                                            }
                                        } else if (intent == null) {
                                            return;
                                        }
                                        if ("huawei.intent.action.POWER_MODE_CHANGED_ACTION".equals(intent.getAction())) {
                                            int intExtra = intent.getIntExtra("state", 2);
                                            C20163413oD c20163413oD = this.LIZ;
                                            int i = 1;
                                            if (intExtra != 1) {
                                                i = 0;
                                            }
                                            c20163413oD.LJFF = i;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("hw oem power save mode changed:");
                                            sb.append(this.LIZ.LJFF);
                                            C1282260jMb.LIZIZ("HWProcessor", StringBuilderCache.release(sb));
                                            C20163413oD c20163413oD2 = this.LIZ;
                                            c20163413oD2.LJIIJ(AbstractC20163113oA.LIZIZ(c20163413oD2.LJFF));
                                        }
                                    }
                                };
                                this.LJFF = this.LJIL.isPowerSaveMode() ? 1 : 0;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("get oem power save mode:");
                                sb.append(this.LJFF);
                                C1282260jMb.LIZIZ("HWProcessor", StringBuilderCache.release(sb));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZ, this.LJJ, intentFilter);
                            }
                            int i = this.LJFF;
                            if (i == 1) {
                                interfaceC20165613oZ.onEvent(AbstractC20163113oA.LIZIZ(i));
                            }
                        }
                    }

                    @Override // X.AbstractC20163113oA
                    public final int LJIILIIL(String str, int i) {
                        if (this.LJIJ != null) {
                            try {
                                if (this.LJIJJ != i) {
                                    if (i == 0 || i > 60) {
                                        str = "SHORT_VIDEO_DYNAMIC_REFRESHRATE_0";
                                    } else if (i == 60) {
                                        str = "AWEME_TARGET_60";
                                    } else if (i > 0) {
                                        str = "SHORT_VIDEO_DYNAMIC_REFRESHRATE_1";
                                    }
                                    if (str != null && !str.equals(this.LJIJJLI)) {
                                        if (str.equals("SHORT_VIDEO_DYNAMIC_REFRESHRATE_1")) {
                                            if ("AWEME_TARGET_60".equals(this.LJIJJLI)) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIJ, null, new Object[]{this.LJIJI, "AWEME_TARGET_60", 2});
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIJ, null, new Object[]{this.LJIJI, "SHORT_VIDEO_DYNAMIC_REFRESHRATE", 1});
                                        } else if (str.equals("AWEME_TARGET_60")) {
                                            if ("SHORT_VIDEO_DYNAMIC_REFRESHRATE_1".equals(this.LJIJJLI)) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIJ, null, new Object[]{this.LJIJI, "SHORT_VIDEO_DYNAMIC_REFRESHRATE", 2});
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIJ, null, new Object[]{this.LJIJI, "AWEME_TARGET_60", 1});
                                        } else if (str.equals("SHORT_VIDEO_DYNAMIC_REFRESHRATE_0")) {
                                            if ("AWEME_TARGET_60".equals(this.LJIJJLI)) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIJ, null, new Object[]{this.LJIJI, "AWEME_TARGET_60", 2});
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIJ, null, new Object[]{this.LJIJI, "SHORT_VIDEO_DYNAMIC_REFRESHRATE", 2});
                                        }
                                    }
                                    this.LJIJJ = i;
                                    this.LJIJJLI = str;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("request fps:");
                                    sb.append(i);
                                    sb.append(",scene:");
                                    sb.append(str);
                                    C1282260jMb.LIZ("HWProcessor", StringBuilderCache.release(sb));
                                    return 0;
                                }
                                return -1;
                            } catch (Exception e) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("request fps exception:");
                                sb2.append(e.getMessage());
                                C1282260jMb.LIZIZ("HWProcessor", StringBuilderCache.release(sb2));
                                return -1;
                            }
                        }
                        return -1;
                    }
                };
            }
        }
        AbstractC20163113oA abstractC20163113oA = this.LIZIZ;
        if (abstractC20163113oA != null) {
            abstractC20163113oA.LJIIIIZZ();
        }
    }
}
