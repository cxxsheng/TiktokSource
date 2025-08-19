package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.DownloadABTest;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EpABConfig;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.task.algorithm.DownloadRemoteAssetTask;
import com.ss.ugc.effectplatform.task.algorithm.FetchModelTask;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314851FcW extends C2314901Fcb<C2316131Fea> {
    public static final /* synthetic */ int LJIILL = 0;
    public final C2314901Fcb<C2316131Fea> LIZLLL;
    public final C2301681EwN LJ;
    public final ModelConfigArbiter LJFF;
    public final C2315271FdC LJI;
    public final C2314921Fcd LJII;
    public final EffectConfig LJIIIIZZ;
    public FetchModelTask LJIIIZ;
    public final C2315531Fdc LJIIJ;
    public final C2314451Fbs LJIIJJI;
    public DownloadRemoteAssetTask LJIIL;
    public final C2315531Fdc LJIILIIL;
    public final C2314451Fbs LJIILJJIL;

    @Override // X.C2314901Fcb
    public final void LIZ() {
        this.LIZIZ = true;
        C2314901Fcb<C2316131Fea> c2314901Fcb = this.LIZLLL;
        if (c2314901Fcb != null) {
            c2314901Fcb.LIZ();
        }
        FetchModelTask fetchModelTask = this.LJIIIZ;
        if (fetchModelTask != null) {
            fetchModelTask.cancel();
        }
    }

    @Override // X.C2314901Fcb
    public final void LJIIIZ() {
        this.LIZJ = true;
        C2314901Fcb<C2316131Fea> c2314901Fcb = this.LIZLLL;
        if (c2314901Fcb != null) {
            c2314901Fcb.LJIIIZ();
        }
        FetchModelTask fetchModelTask = this.LJIIIZ;
        if (fetchModelTask != null) {
            fetchModelTask.pause();
        }
    }

    @Override // X.C2314901Fcb
    public final void LIZIZ() throws Exception {
        String name;
        Effect effect;
        Exception exc;
        Exception exc2;
        Effect effect2;
        try {
            C2301681EwN c2301681EwN = this.LJ;
            if (c2301681EwN != null && (effect2 = c2301681EwN.LIZ) != null) {
                C2314671FcE.LIZ.LIZJ(effect2);
            }
            LJIIIIZZ(this);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2301681EwN c2301681EwN2 = this.LJ;
            if (c2301681EwN2 != null) {
                DownloadABTest downloadABTest = c2301681EwN2.LIZLLL;
                if (downloadABTest != null && downloadABTest.LIZ(c2301681EwN2.LIZ)) {
                    this.LJIIIZ = LJIIL(this, c2301681EwN2);
                } else {
                    this.LJIIIZ = LJIIJJI(this, c2301681EwN2);
                }
                FetchModelTask fetchModelTask = this.LJIIIZ;
                if (fetchModelTask != null) {
                    fetchModelTask.LJJI = this.LJIIJJI;
                }
                this.LJIIL = LJIIJ(this.LJ);
            }
            C2314901Fcb<C2316131Fea> c2314901Fcb = this.LIZLLL;
            if (c2314901Fcb instanceof C2314841FcV) {
                ((C2314841FcV) c2314901Fcb).LJIIJJI = this.LJIIJ;
                ((C2314841FcV) c2314901Fcb).LJIIL = this.LJIIJJI;
                if (this.LJIIL != null) {
                    ((C2314841FcV) c2314901Fcb).LJIILIIL = this.LJIILIIL;
                    ((C2314841FcV) c2314901Fcb).LJIILJJIL = this.LJIILJJIL;
                }
            }
            if (c2314901Fcb != null) {
                c2314901Fcb.LIZIZ();
            }
            C2301681EwN c2301681EwN3 = this.LJ;
            if (c2301681EwN3 != null) {
                DownloadABTest downloadABTest2 = c2301681EwN3.LIZLLL;
                if (downloadABTest2 != null && downloadABTest2.LIZ(c2301681EwN3.LIZ) && (exc2 = this.LJIIJJI.LIZ) != null) {
                    throw exc2;
                }
                DownloadABTest downloadABTest3 = c2301681EwN3.LIZLLL;
                if (downloadABTest3 != null && downloadABTest3.LIZ(c2301681EwN3.LIZ)) {
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Mob][");
                    sb.append(this.LJ.LIZ.getName());
                    sb.append("][Effect+Model][Duration:");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append(']');
                    String strRelease = StringBuilderCache.release(sb);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZ("JKL", strRelease);
                }
                EpABConfig.INSTANCE.getClass();
                if (EpABConfig.LJIIL && (exc = this.LJIILJJIL.LIZ) != null) {
                    throw exc;
                }
            }
            LJIILJJIL(System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.alg.FetchModelAndEffectTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
            try {
                ExceptionResult exceptionResult = new ExceptionResult(e);
                String str = exceptionResult.LIZIZ;
                if (str == null || str.length() == 0) {
                    exceptionResult.LIZIZ = C444680HPb.LIZ(2, e);
                }
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[流程][结束][失败][Effect+Model][");
                C2301681EwN c2301681EwN4 = this.LJ;
                if (c2301681EwN4 != null && (effect = c2301681EwN4.LIZ) != null) {
                    name = effect.getName();
                } else {
                    name = null;
                }
                sb2.append((Object) name);
                sb2.append("][");
                sb2.append(exceptionResult.LIZ);
                sb2.append("][");
                sb2.append((Object) exceptionResult.LIZIZ);
                sb2.append(']');
                String strRelease2 = StringBuilderCache.release(sb2);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZIZ("JKL", strRelease2, null);
                LIZLLL(this, exceptionResult);
                LJIILIIL(exceptionResult);
            } finally {
                LJ(this);
            }
        }
    }

    public final DownloadRemoteAssetTask LJIIJ(C2301681EwN c2301681EwN) {
        EpABConfig.INSTANCE.getClass();
        if (!EpABConfig.LJIIL) {
            return null;
        }
        Effect effect = c2301681EwN.LIZ;
        if (C2314411Fbo.LIZ(effect, this.LJIIIIZZ).isEmpty()) {
            return null;
        }
        DownloadRemoteAssetTask downloadRemoteAssetTask = new DownloadRemoteAssetTask(this.LJIIIIZZ, effect, c2301681EwN.LJ, this.LJIILIIL, effect.getName());
        downloadRemoteAssetTask.LJIILJJIL = this.LJIILJJIL;
        downloadRemoteAssetTask.run();
        return downloadRemoteAssetTask;
    }

    public final void LJIILIIL(ExceptionResult exceptionResult) {
        String effect_id;
        String name;
        String panel;
        String strLIZIZ;
        boolean z;
        C2316831Ffi c2316831Ffi;
        String str;
        C2316831Ffi c2316831Ffi2;
        Effect effect;
        String strLIZJ;
        Effect effect2;
        Effect effect3;
        Effect effect4;
        Effect effect5;
        Effect effect6;
        C2301681EwN c2301681EwN = this.LJ;
        C2314661FcD c2314661FcDLIZ = null;
        if (c2301681EwN != null && (effect6 = c2301681EwN.LIZ) != null) {
            c2314661FcDLIZ = C2314671FcE.LIZ.LIZ(effect6);
        }
        Pair[] pairArr = new Pair[9];
        C2301681EwN c2301681EwN2 = this.LJ;
        String str2 = "";
        if (c2301681EwN2 == null || (effect5 = c2301681EwN2.LIZ) == null || (effect_id = effect5.getEffect_id()) == null) {
            effect_id = "";
        }
        pairArr[0] = TuplesKt.to("effect_id", effect_id);
        C2301681EwN c2301681EwN3 = this.LJ;
        if (c2301681EwN3 == null || (effect4 = c2301681EwN3.LIZ) == null || (name = effect4.getName()) == null) {
            name = "";
        }
        pairArr[1] = TuplesKt.to("effect_name", name);
        C2301681EwN c2301681EwN4 = this.LJ;
        String str3 = "null";
        if (c2301681EwN4 == null || (effect3 = c2301681EwN4.LIZ) == null || (panel = effect3.getPanel()) == null) {
            panel = "null";
        }
        pairArr[2] = TuplesKt.to("panel", panel);
        C2301681EwN c2301681EwN5 = this.LJ;
        if (c2301681EwN5 == null || (effect2 = c2301681EwN5.LIZ) == null || c2314661FcDLIZ == null || !C2314671FcE.LIZLLL || (strLIZIZ = c2314661FcDLIZ.LIZIZ(effect2.getName(), effect2.getPanel())) == null) {
            strLIZIZ = "null";
        }
        pairArr[3] = TuplesKt.to("block", strLIZIZ);
        C2301681EwN c2301681EwN6 = this.LJ;
        if (c2301681EwN6 != null && (effect = c2301681EwN6.LIZ) != null && c2314661FcDLIZ != null && (strLIZJ = c2314661FcDLIZ.LIZJ(effect.getName(), effect.getPanel())) != null) {
            str3 = strLIZJ;
        }
        pairArr[4] = TuplesKt.to("block_list", str3);
        pairArr[5] = TuplesKt.to("error_code", String.valueOf(exceptionResult.LIZ));
        String str4 = exceptionResult.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[6] = TuplesKt.to("error_msg", str4);
        C2301681EwN c2301681EwN7 = this.LJ;
        if (c2301681EwN7 != null && (c2316831Ffi2 = c2301681EwN7.LJFF) != null) {
            z = c2316831Ffi2.LJFF;
        } else {
            z = false;
        }
        pairArr[7] = TuplesKt.to("is_preload", Boolean.valueOf(z));
        C2301681EwN c2301681EwN8 = this.LJ;
        if (c2301681EwN8 != null && (c2316831Ffi = c2301681EwN8.LJFF) != null && (str = c2316831Ffi.LJ) != null) {
            str2 = str;
        }
        pairArr[8] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        EffectConfig effectConfig = this.LJIIIIZZ;
        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            C2314631FcA.LJ(interfaceC965670b7y, false, effectConfig, mapMapOf);
        }
    }

    public final void LJIILJJIL(long j) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        C2314661FcD c2314661FcDLIZ;
        String effect_id;
        String name;
        long jLongValue4;
        int iIntValue;
        int iIntValue2;
        String panel;
        String strLIZIZ;
        boolean z;
        C2316831Ffi c2316831Ffi;
        String str;
        C2316831Ffi c2316831Ffi2;
        Effect effect;
        String strLIZJ;
        Effect effect2;
        Effect effect3;
        C2317631Fh0<Integer> c2317631Fh0;
        Integer num;
        C2317631Fh0<Integer> c2317631Fh02;
        Integer num2;
        C2317631Fh0<Long> c2317631Fh03;
        Long l;
        Effect effect4;
        Effect effect5;
        String name2;
        String effect_id2;
        String panel2;
        Effect effect6;
        Effect effect7;
        Effect effect8;
        Effect effect9;
        C2317631Fh0<Long> c2317631Fh04;
        Long l2;
        C2314901Fcb<C2316131Fea> c2314901Fcb = this.LIZLLL;
        if (c2314901Fcb instanceof C2314841FcV) {
            jLongValue = ((C2314841FcV) c2314901Fcb).LJIIIZ.LIZ.longValue();
            jLongValue2 = ((C2314841FcV) this.LIZLLL).LJII.LIZ.longValue();
        } else {
            jLongValue = 0;
            jLongValue2 = 0;
        }
        FetchModelTask fetchModelTask = this.LJIIIZ;
        if (fetchModelTask != null && (c2317631Fh04 = fetchModelTask.LJIJJLI) != null && (l2 = c2317631Fh04.LIZ) != null) {
            jLongValue3 = l2.longValue();
        } else {
            jLongValue3 = 0;
        }
        long j2 = jLongValue + jLongValue3;
        C2301681EwN c2301681EwN = this.LJ;
        if (c2301681EwN != null && (effect9 = c2301681EwN.LIZ) != null) {
            c2314661FcDLIZ = C2314671FcE.LIZ.LIZ(effect9);
        } else {
            c2314661FcDLIZ = null;
        }
        if (j2 == 0) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = new StringBuilder("[Mob][Effect&Model][重复触发下载][Name:");
            C2301681EwN c2301681EwN2 = this.LJ;
            if (c2301681EwN2 != null && (effect8 = c2301681EwN2.LIZ) != null) {
                name2 = effect8.getName();
            } else {
                name2 = null;
            }
            sb.append((Object) name2);
            sb.append("][EffectID:");
            C2301681EwN c2301681EwN3 = this.LJ;
            if (c2301681EwN3 != null && (effect7 = c2301681EwN3.LIZ) != null) {
                effect_id2 = effect7.getEffect_id();
            } else {
                effect_id2 = null;
            }
            sb.append((Object) effect_id2);
            sb.append("][Panel:");
            C2301681EwN c2301681EwN4 = this.LJ;
            if (c2301681EwN4 != null && (effect6 = c2301681EwN4.LIZ) != null) {
                panel2 = effect6.getPanel();
            } else {
                panel2 = null;
            }
            sb.append((Object) panel2);
            sb.append(']');
            String string = sb.toString();
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("JKL", string, null);
            return;
        }
        Pair[] pairArr = new Pair[15];
        pairArr[0] = TuplesKt.to("total_duration", Long.valueOf(j));
        pairArr[1] = TuplesKt.to("total_size", Long.valueOf(j2));
        C2301681EwN c2301681EwN5 = this.LJ;
        String str2 = "";
        if (c2301681EwN5 == null || (effect5 = c2301681EwN5.LIZ) == null || (effect_id = effect5.getEffect_id()) == null) {
            effect_id = "";
        }
        pairArr[2] = TuplesKt.to("effect_id", effect_id);
        C2301681EwN c2301681EwN6 = this.LJ;
        if (c2301681EwN6 == null || (effect4 = c2301681EwN6.LIZ) == null || (name = effect4.getName()) == null) {
            name = "";
        }
        pairArr[3] = TuplesKt.to("effect_name", name);
        pairArr[4] = TuplesKt.to("effect_duration", Long.valueOf(jLongValue2));
        pairArr[5] = TuplesKt.to("effect_size", Long.valueOf(jLongValue));
        pairArr[6] = TuplesKt.to("model_size", Long.valueOf(jLongValue3));
        FetchModelTask fetchModelTask2 = this.LJIIIZ;
        if (fetchModelTask2 != null && (c2317631Fh03 = fetchModelTask2.LJIJJ) != null && (l = c2317631Fh03.LIZ) != null) {
            jLongValue4 = l.longValue();
        } else {
            jLongValue4 = 0;
        }
        pairArr[7] = TuplesKt.to("model_duration", Long.valueOf(jLongValue4));
        FetchModelTask fetchModelTask3 = this.LJIIIZ;
        if (fetchModelTask3 != null && (c2317631Fh02 = fetchModelTask3.LJIL) != null && (num2 = c2317631Fh02.LIZ) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        pairArr[8] = TuplesKt.to("dependent_model_count", Integer.valueOf(iIntValue));
        FetchModelTask fetchModelTask4 = this.LJIIIZ;
        if (fetchModelTask4 != null && (c2317631Fh0 = fetchModelTask4.LJJ) != null && (num = c2317631Fh0.LIZ) != null) {
            iIntValue2 = num.intValue();
        } else {
            iIntValue2 = 0;
        }
        pairArr[9] = TuplesKt.to("download_model_count", Integer.valueOf(iIntValue2));
        C2301681EwN c2301681EwN7 = this.LJ;
        if (c2301681EwN7 == null || (effect3 = c2301681EwN7.LIZ) == null || (panel = effect3.getPanel()) == null) {
            panel = "";
        }
        pairArr[10] = TuplesKt.to("panel", panel);
        C2301681EwN c2301681EwN8 = this.LJ;
        String str3 = "null";
        if (c2301681EwN8 == null || (effect2 = c2301681EwN8.LIZ) == null || c2314661FcDLIZ == null || !C2314671FcE.LIZLLL || (strLIZIZ = c2314661FcDLIZ.LIZIZ(effect2.getName(), effect2.getPanel())) == null) {
            strLIZIZ = "null";
        }
        pairArr[11] = TuplesKt.to("block", strLIZIZ);
        C2301681EwN c2301681EwN9 = this.LJ;
        if (c2301681EwN9 != null && (effect = c2301681EwN9.LIZ) != null && c2314661FcDLIZ != null && (strLIZJ = c2314661FcDLIZ.LIZJ(effect.getName(), effect.getPanel())) != null) {
            str3 = strLIZJ;
        }
        pairArr[12] = TuplesKt.to("block_list", str3);
        C2301681EwN c2301681EwN10 = this.LJ;
        if (c2301681EwN10 != null && (c2316831Ffi2 = c2301681EwN10.LJFF) != null) {
            z = c2316831Ffi2.LJFF;
        } else {
            z = false;
        }
        pairArr[13] = TuplesKt.to("is_preload", Boolean.valueOf(z));
        C2301681EwN c2301681EwN11 = this.LJ;
        if (c2301681EwN11 != null && (c2316831Ffi = c2301681EwN11.LJFF) != null && (str = c2316831Ffi.LJ) != null) {
            str2 = str;
        }
        pairArr[14] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        EffectConfig effectConfig = this.LJIIIIZZ;
        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            C2314631FcA.LJ(interfaceC965670b7y, true, effectConfig, mapMapOf);
        }
        C2318031Fhe.LIZ.getClass();
        C2318031Fhe.LIZ("JKL", "[Mob][Effect&Model][" + mapMapOf + ']');
    }

    public static FetchModelTask LJIIJJI(C2314851FcW c2314851FcW, C2301681EwN c2301681EwN) {
        String strLIZIZ;
        List list;
        int i = 0;
        c2314851FcW.getClass();
        Effect effect = c2301681EwN.LIZ;
        try {
            if (C1394680mHv.LIZIZ(effect)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Effect Requirements Decrypt Failed, effect: ");
                sb.append(effect.getEffect_id());
                sb.append(", name: ");
                sb.append(effect.getName());
                sb.append(", toDownloadRequirements: ");
                List<String> requirements_sec = effect.getRequirements_sec();
                if (requirements_sec == null) {
                    list = null;
                } else {
                    list = CollectionsKt___CollectionsKt.toList(requirements_sec);
                }
                sb.append(list);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            Effect effect2 = c2301681EwN.LIZ;
            EffectConfig effectConfig = c2314851FcW.LJIIIIZZ;
            FetchModelTask fetchModelTask = new FetchModelTask(c2314851FcW.LJIIIIZZ, c2314851FcW.LJFF, c2314851FcW.LJI, c2314851FcW.LJII, C1394680mHv.LIZ(effect2, effectConfig.LJIJJLI, effectConfig.LJJIJIIJI), i, effect.getName(), c2301681EwN.LIZLLL, effect, CameraPositionConfigMaxFrameSize.DEFAULT);
            fetchModelTask.run();
            return fetchModelTask;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.alg.FetchModelAndEffectTask", "fetchModels", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionResult exceptionResult = new ExceptionResult(e);
            String message = e.getMessage();
            if (message != null && message.length() != 0) {
                strLIZIZ = e.getMessage();
            } else {
                strLIZIZ = C444680HPb.LIZIZ(e);
            }
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[流程][结束][失败][模型][");
            sb2.append(c2301681EwN.LIZ.getName());
            sb2.append("][");
            sb2.append(exceptionResult.LIZ);
            sb2.append("][");
            sb2.append((Object) strLIZIZ);
            sb2.append(']');
            String strRelease = StringBuilderCache.release(sb2);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("JKL", strRelease, null);
            int i2 = exceptionResult.LIZ;
            if (i2 != 10001 && i2 != 10019) {
                if (Intrinsics.areEqual(effect.getEffect_id(), "1111111")) {
                    EffectConfig effectConfig2 = c2314851FcW.LJIIIIZZ;
                    InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                    if (interfaceC965670b7y != null) {
                        String model_names = effect.getModel_names();
                        if (model_names == null) {
                            model_names = "";
                        }
                        C2314631FcA.LJIIIZ(interfaceC965670b7y, false, effectConfig2, effect, model_names, "unknown", c2314851FcW.LJIIIIZZ.LJJIJIIJIL.toString(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error_code", 10026)), String.valueOf(strLIZIZ));
                    }
                } else {
                    EffectConfig effectConfig3 = c2314851FcW.LJIIIIZZ;
                    InterfaceC965670b7y interfaceC965670b7y2 = effectConfig3.LJJ.LIZ;
                    if (interfaceC965670b7y2 != null) {
                        C2314631FcA.LIZLLL(interfaceC965670b7y2, false, effectConfig3, effect, MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", 10018), TuplesKt.to("is_preload", Boolean.valueOf(c2301681EwN.LJFF.LJFF)), TuplesKt.to(Scene.SCENE_SERVICE, c2301681EwN.LJFF.LJ), TuplesKt.to("wait_duration", Long.valueOf(effect.getTaskStartWaitDuration()))), Intrinsics.stringPlus("Download Model Failed: ", strLIZIZ));
                        throw e;
                    }
                }
            }
            throw e;
        }
    }

    public static FetchModelTask LJIIL(C2314851FcW c2314851FcW, C2301681EwN c2301681EwN) throws Exception {
        String strLIZIZ;
        List list;
        c2314851FcW.getClass();
        Effect effect = c2301681EwN.LIZ;
        try {
            if (C1394680mHv.LIZIZ(effect)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Effect Requirements Decrypt Failed, effect: ");
                sb.append(effect.getEffect_id());
                sb.append(", name: ");
                sb.append(effect.getName());
                sb.append(", toDownloadRequirements: ");
                List<String> requirements_sec = effect.getRequirements_sec();
                if (requirements_sec == null) {
                    list = null;
                } else {
                    list = CollectionsKt___CollectionsKt.toList(requirements_sec);
                }
                sb.append(list);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            Effect effect2 = c2301681EwN.LIZ;
            EffectConfig effectConfig = c2314851FcW.LJIIIIZZ;
            try {
                FetchModelTask fetchModelTask = new FetchModelTask(c2314851FcW.LJIIIIZZ, c2314851FcW.LJFF, c2314851FcW.LJI, c2314851FcW.LJII, C1394680mHv.LIZ(effect2, effectConfig.LJIJJLI, effectConfig.LJJIJIIJI), 0, effect.getName(), c2301681EwN.LIZLLL, c2314851FcW.LJIIJ, c2301681EwN.LJ, effect);
                fetchModelTask.run();
                return fetchModelTask;
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.alg.FetchModelAndEffectTask", "fetchModels2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ExceptionResult exceptionResult = new ExceptionResult(e);
                String message = e.getMessage();
                if (message != null && message.length() != 0) {
                    strLIZIZ = e.getMessage();
                } else {
                    strLIZIZ = C444680HPb.LIZIZ(e);
                }
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[流程][结束][失败][模型][");
                sb2.append(c2301681EwN.LIZ.getName());
                sb2.append("][");
                sb2.append(exceptionResult.LIZ);
                sb2.append("][");
                sb2.append((Object) strLIZIZ);
                sb2.append(']');
                String strRelease = StringBuilderCache.release(sb2);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("JKL", strRelease, null);
                int i = exceptionResult.LIZ;
                if (i != 10001 && i != 10019) {
                    EffectConfig effectConfig2 = c2314851FcW.LJIIIIZZ;
                    InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                    if (interfaceC965670b7y != null) {
                        C2314631FcA.LIZLLL(interfaceC965670b7y, false, effectConfig2, effect, MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", 10018), TuplesKt.to("is_preload", Boolean.valueOf(c2301681EwN.LJFF.LJFF)), TuplesKt.to(Scene.SCENE_SERVICE, c2301681EwN.LJFF.LJ), TuplesKt.to("wait_duration", Long.valueOf(effect.getTaskStartWaitDuration()))), Intrinsics.stringPlus("download effect failed because of model fetcher failed! detail: ", strLIZIZ));
                    }
                }
                throw e;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [V, X.1Fcq] */
    public C2314851FcW(C2314841FcV c2314841FcV, C2301681EwN c2301681EwN, ModelConfigArbiter modelConfigArbiter, C2315271FdC buildInAssetsManager, C2314921Fcd algorithmModelCache, EffectConfig config) {
        Intrinsics.checkNotNullParameter(buildInAssetsManager, "buildInAssetsManager");
        Intrinsics.checkNotNullParameter(algorithmModelCache, "algorithmModelCache");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZLLL = c2314841FcV;
        this.LJ = c2301681EwN;
        this.LJFF = modelConfigArbiter;
        this.LJI = buildInAssetsManager;
        this.LJII = algorithmModelCache;
        this.LJIIIIZZ = config;
        if (c2314841FcV != null) {
            c2314841FcV.LIZ.LIZ = new InterfaceC2315071Fcs<C2316131Fea>() { // from class: X.1Fcq
                @Override // X.InterfaceC2315071Fcs
                public final void LIZ(C2314901Fcb<C2316131Fea> syncTask) {
                    Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                    this.LIZ.LIZJ(syncTask);
                }

                @Override // X.InterfaceC2315071Fcs
                public final void LIZIZ(C2314901Fcb<C2316131Fea> syncTask) {
                    Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                    this.LIZ.LJIIIIZZ(syncTask);
                }

                @Override // X.InterfaceC2315071Fcs
                public final void LIZLLL(C2314901Fcb<C2316131Fea> syncTask) {
                    Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                    this.LIZ.LJ(syncTask);
                }

                @Override // X.InterfaceC2315071Fcs
                public final void LJI(C2314901Fcb<C2316131Fea> syncTask) {
                    Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                    this.LIZ.LJFF(syncTask);
                }

                @Override // X.InterfaceC2315071Fcs
                public final void LIZJ(C2314901Fcb<C2316131Fea> syncTask, C2316131Fea response) {
                    Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.LIZ.LJII(syncTask, response);
                }

                @Override // X.InterfaceC2315071Fcs
                public final void LJ(C2314901Fcb<C2316131Fea> syncTask, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.LIZ.LIZLLL(syncTask, e);
                }

                @Override // X.InterfaceC2315071Fcs
                public final void LJFF(C2314841FcV syncTask, int i, long j) {
                    Intrinsics.checkNotNullParameter(syncTask, "syncTask");
                    this.LIZ.LJI(syncTask, i, j);
                }
            };
        }
        this.LJIIJ = new C2315531Fdc();
        this.LJIIJJI = new C2314451Fbs();
        this.LJIILIIL = new C2315531Fdc();
        this.LJIILJJIL = new C2314451Fbs();
    }
}
