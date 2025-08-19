package Y;

import X.AbstractC1267890izQ;
import X.C0I85;
import X.C1258780ikj;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1261880ipj;
import X.C1262060iq1;
import X.C1262860irJ;
import X.C1267830izK;
import X.C1267870izO;
import X.C1267880izP;
import X.C1267940izV;
import X.C1289590jYQ;
import android.content.Context;
import android.text.TextUtils;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.JavaAllocAnrMonitorAB;
import com.ss.android.ugc.aweme.experiment.JavaAllocMonitorOpenAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jarvis.ExpMapFeedComponent;
import com.ss.android.ugc.aweme.legoImp.task.jarvis.IAnrUploadApi;
import com.ss.ugc.aweme.DanmakuControlStruct;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ARunnableS11S0200100_27 implements Runnable {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS11S0200100_27 aRunnableS11S0200100_27) {
        File hprofFile = (File) aRunnableS11S0200100_27.l0;
        C1262860irJ baseInfo = (C1262860irJ) aRunnableS11S0200100_27.l1;
        long j = aRunnableS11S0200100_27.j2;
        Intrinsics.checkNotNullParameter(hprofFile, "$hprofFile");
        Intrinsics.checkNotNullParameter(baseInfo, "$baseInfo");
        if (hprofFile.exists() && hprofFile.length() > 0) {
            C1261880ipj.LIZ(1, System.currentTimeMillis() - j, baseInfo.LIZJ());
        }
    }

    public static final void run$1(ARunnableS11S0200100_27 aRunnableS11S0200100_27) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        long j = aRunnableS11S0200100_27.j2;
        Context context = (Context) aRunnableS11S0200100_27.l0;
        JSONObject jSONObject = (JSONObject) aRunnableS11S0200100_27.l1;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0I85.LIZIZ(context));
            sb.append("/");
            sb.append(j);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C0I85.LIZIZ(context));
            sb2.append("/");
            sb2.append(j);
            sb2.append(".zip");
            String strRelease2 = StringBuilderCache.release(sb2);
            File file = new File(strRelease);
            File file2 = new File(strRelease2);
            if (file.exists() && C0I85.LIZJ(file, file2)) {
                C0I85.LIZ(file);
            }
            if (jSONObject == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = C1258780ikj.LIZ(jSONObject);
                }
            }
            JSONObject jSONObjectLIZJ = C1258780ikj.LIZJ(j);
            if (jSONObjectLIZJ == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ);
            }
            IAnrUploadApi.CC.reportAnr(new File(strRelease2), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, j);
            if (JavaAllocMonitorOpenAB.LIZ() && JavaAllocAnrMonitorAB.LIZ().LJFF() > 0) {
                C1262060iq1.LIZIZ().LIZ(j);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ja.anr4", "lam4anr2", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(th);
            StringBuilderCache.release(sb3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [T extends X.0izQ<?>, X.0izK, X.0izQ] */
    public static final void run$2(ARunnableS11S0200100_27 aRunnableS11S0200100_27) {
        C1267870izO c1267870izOLIZ;
        String str;
        ExpMapFeedComponent expMapFeedComponent = (ExpMapFeedComponent) aRunnableS11S0200100_27.l0;
        long j = aRunnableS11S0200100_27.j2;
        WeakReference weakReference = (WeakReference) aRunnableS11S0200100_27.l1;
        expMapFeedComponent.getClass();
        Aweme aweme = (Aweme) weakReference.get();
        if (aweme != null) {
            String strLJFF = C1289590jYQ.LJFF(aweme);
            final RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
            renamedArrayMap.put("type", strLJFF);
            renamedArrayMap.put("aHash", String.valueOf(System.identityHashCode(expMapFeedComponent.getNullableActivity())));
            renamedArrayMap.put("fHash", String.valueOf(System.identityHashCode(expMapFeedComponent.getFragment())));
            String str2 = aweme.configType;
            if (str2 != null) {
                renamedArrayMap.put("cType", str2);
            }
            if (aweme.getAnchorType() > 0) {
                renamedArrayMap.put("anType", String.valueOf(aweme.getAnchorType()));
            }
            if (aweme.getVideo() != null) {
                renamedArrayMap.put("vTime", String.valueOf(aweme.getVideo().getDuration()));
            }
            DanmakuControlStruct danmakuControlStruct = aweme.danmakuControl;
            if (danmakuControlStruct != null) {
                if (danmakuControlStruct.enableDanmaku) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                renamedArrayMap.put("dmEn", str);
                renamedArrayMap.put("dmCnt", String.valueOf(aweme.danmakuControl.danmakuCnt));
            }
            final String aid = aweme.getAid();
            if (C1261570ipE.LIZIZ() && C1261510ip8.LJFF) {
                String str3 = (String) renamedArrayMap.get("aHash");
                String str4 = (String) renamedArrayMap.get("fHash");
                C1267880izP c1267880izP = C1267940izV.LIZ;
                C1267870izO<AbstractC1267890izQ<?>> c1267870izOLIZIZ = c1267880izP.LIZIZ(str3);
                C1267870izO c1267870izO = null;
                if (c1267870izOLIZIZ != null) {
                    C1267870izO<AbstractC1267890izQ<?>> c1267870izO2 = c1267880izP.LIZJ;
                    if (c1267870izO2 != null && str4 != null && str4.equals(c1267870izO2.LIZJ.LIZIZ)) {
                        c1267870izOLIZ = c1267880izP.LIZJ;
                    } else {
                        c1267870izOLIZ = C1267880izP.LIZ(c1267870izOLIZIZ, str4);
                    }
                    if (c1267870izOLIZ != null) {
                        Iterator it = ((CopyOnWriteArrayList) c1267870izOLIZ.LIZIZ).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C1267870izO c1267870izO3 = (C1267870izO) it.next();
                            if (c1267870izO3.LIZJ instanceof C1267830izK) {
                                c1267870izO = c1267870izO3;
                                break;
                            }
                        }
                        ?? r4 = new AbstractC1267890izQ<Object>(aid, aid, renamedArrayMap) { // from class: X.0izK
                            @Override // X.AbstractC1267890izQ
                            public final boolean LIZIZ() {
                                return this.LIZLLL;
                            }

                            @Override // X.AbstractC1267890izQ
                            public final void LIZJ(long j2, boolean z, boolean z2) {
                                C1261580ipF c1261580ipFLIZLLL;
                                if (z) {
                                    if (!this.LIZLLL) {
                                        c1261580ipFLIZLLL = LIZLLL(C1282220jMX.LJJIFFI, j2, LIZ(z2));
                                        if (c1261580ipFLIZLLL != null && C1261340ior.LJIIJ.LIZLLL()) {
                                            C1261340ior.LJFF(c1261580ipFLIZLLL, false);
                                        }
                                    }
                                } else if (this.LIZLLL) {
                                    c1261580ipFLIZLLL = LIZLLL(C1282220jMX.LJJII, j2, LIZ(z2));
                                    if (c1261580ipFLIZLLL != null) {
                                        C1261340ior.LJFF(c1261580ipFLIZLLL, false);
                                    }
                                }
                                this.LIZLLL = z;
                            }

                            public final C1261580ipF LIZLLL(long j2, long j3, Map<String, String> map) {
                                C1267860izN c1267860izN = new C1267860izN();
                                c1267860izN.LIZ = j3;
                                c1267860izN.LIZIZ = this.LIZJ;
                                c1267860izN.LIZJ = map.get("type");
                                map.get("cType");
                                c1267860izN.LIZLLL = C0H8N.LIZ(map.get("anType"), 0);
                                C0H8N.LIZ(map.get("vTime"), 0);
                                String str5 = map.get("dmEn");
                                if (!TextUtils.isEmpty(str5)) {
                                    ProfileManager.VERSION.equals(str5);
                                }
                                C0H8N.LIZIZ(map.get("dmCnt"));
                                return new C1261580ipF(j2, j3, c1267860izN, map);
                            }
                        };
                        if (c1267870izO != null) {
                            c1267870izO.LIZJ.LIZJ(j, false, true);
                            c1267870izO.LIZJ = r4;
                        } else {
                            C1267870izO c1267870izO4 = new C1267870izO(r4);
                            c1267870izO4.LIZ = c1267870izOLIZ;
                            ((CopyOnWriteArrayList) c1267870izOLIZ.LIZIZ).add(c1267870izO4);
                        }
                        r4.LIZJ(j, true, false);
                    }
                }
            }
        }
    }

    public ARunnableS11S0200100_27(Object obj, Object obj2, long j, int i) {
        this.$t = i;
        this.j2 = j;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
