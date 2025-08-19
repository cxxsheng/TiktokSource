package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardConfigAB;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameConfig;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedGameEvent;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tcI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676390tcI {
    public static final /* synthetic */ int LJIJI = 0;
    public final int LIZ;
    public IBdpAppInstance LIZIZ;
    public InterfaceC1676470tcQ LIZJ;
    public int LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public CountDownTimer LJIIIZ;
    public C1676200tbz LJIIJ;
    public FeedDirectPlayCardInfo LJIIJJI;
    public volatile boolean LJIIL;
    public Bundle LJIILIIL;
    public volatile boolean LJIILJJIL;
    public volatile boolean LJIILL;
    public volatile boolean LJIILLIIL;
    public int LJIIZILJ;
    public final C1676400tcJ LJIJ;

    public final void LIZIZ() {
        try {
            if (this.LIZIZ != null) {
                LIZLLL(new Bundle(), "command_kill_minigame");
            }
            CountDownTimer countDownTimer = this.LJIIIZ;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.LIZIZ = null;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.dir.fee37", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJFF() {
        String mpName;
        if (this.LJII) {
            StringBuilder sb = StringBuilderCache.get();
            FeedDirectPlayCardInfo feedDirectPlayCardInfo = this.LJIIJJI;
            if (feedDirectPlayCardInfo == null || (mpName = feedDirectPlayCardInfo.getMpName()) == null) {
                mpName = "";
            }
            sb.append(mpName);
            sb.append("加载失败，已为你自动播放下一条视频");
            String strRelease = StringBuilderCache.release(sb);
            Fragment fragmentP = this.LJIIJ.LIZ.getFragmentP();
            if (fragmentP != null) {
                DmtToast.makeNeutralToast(fragmentP.getContext(), strRelease).show();
            }
        }
    }

    public final void LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game unbind surface hasBound=");
        sb.append(this.LJIIL);
        C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
        if (this.LJIIL) {
            this.LJIIL = false;
            LIZLLL(null, "command_unbind_direct_play_surface");
        }
    }

    public final void LIZ() {
        try {
            IBdpAppInstance iBdpAppInstance = this.LIZIZ;
            Bundle bundleExecuteCommand = null;
            if (iBdpAppInstance != null) {
                C1676310tcA.LJIIZILJ(null, "game pause");
                Bundle bundle = new Bundle();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event", "onPause");
                bundle.putString("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                bundleExecuteCommand = iBdpAppInstance.executeCommand("command_feed_direct_play_lifecycle", bundle);
            }
            Result.m1866constructorimpl(bundleExecuteCommand);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.dir.fee37", "pau", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZJ() {
        try {
            Bundle bundleExecuteCommand = null;
            C1676310tcA.LJIIZILJ(null, "game resume");
            IBdpAppInstance iBdpAppInstance = this.LIZIZ;
            if (iBdpAppInstance != null) {
                Bundle bundle = new Bundle();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event", "onResume");
                jSONObject.put("is_in_mute_mode", MuteModeService.LIZIZ.LIZIZ());
                bundle.putString("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                bundleExecuteCommand = iBdpAppInstance.executeCommand("command_feed_direct_play_lifecycle", bundle);
            }
            Result.m1866constructorimpl(bundleExecuteCommand);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.dir.fee37", "res3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0tcJ] */
    public C1676390tcI(C1676200tbz playContext) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(playContext, "playContext");
        Integer numLJI = FeedDirectPlayGameConfig.LIZ().LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 2;
        }
        this.LIZ = iIntValue;
        this.LJFF = true;
        this.LJIIZILJ = -1;
        this.LJIIJ = playContext;
        this.LJIIJJI = playContext.LIZJ;
        this.LJIJ = new AbsBdpAppStatusListener() { // from class: X.0tcJ
            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            public final void onAppCreate(IBdpAppInstance instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                C1676390tcI c1676390tcI = this.LIZ;
                if (c1676390tcI.LIZIZ == null) {
                    c1676390tcI.LIZIZ = instance;
                }
            }

            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            public final void onAppExit(int i) {
                C1676310tcA.LJIIZILJ(null, "game onAppExit");
                InterfaceC1676470tcQ interfaceC1676470tcQ = this.LIZ.LIZJ;
                if (interfaceC1676470tcQ != null) {
                    interfaceC1676470tcQ.onAppExit();
                }
            }

            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            public final void onMetaReady(JSONObject jSONObject) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ChildProcess onMetaReady, orientation: ");
                if (jSONObject != null) {
                    numValueOf = Integer.valueOf(jSONObject.optInt("orientation", 0));
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
                InterfaceC1676470tcQ interfaceC1676470tcQ = this.LIZ.LIZJ;
                if (interfaceC1676470tcQ != null) {
                    interfaceC1676470tcQ.onMetaReady(jSONObject);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x00f2  */
            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onLaunchFinish(int r6, java.lang.String r7, android.os.Bundle r8) {
                /*
                    Method dump skipped, instructions count: 301
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1676400tcJ.onLaunchFinish(int, java.lang.String, android.os.Bundle):void");
            }
        };
    }

    public final void LJI(int i, final String str) {
        if (!((C781150Udq) FeedDirectPlayCardConfigAB.LIZIZ.getValue()).LIZ()) {
            return;
        }
        CountDownTimer countDownTimer = this.LJIIIZ;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.LJIIIZ = null;
        CountDownTimer countDownTimer2 = new CountDownTimer(i * 1000, 1000L, new C1141020fgn() { // from class: X.0tc0
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                C1676200tbz c1676200tbz = this.a.LJIIJ;
                Aweme aweme = c1676200tbz.LIZIZ;
                if (aweme != null) {
                    C1676310tcA.LJFF(DeleteCardType.LOADED_TIMEOUT, aweme, c1676200tbz.LIZ, str, FeedGameEvent.LOADED_TIMEOUT, null, 32);
                }
            }
        });
        this.LJIIIZ = countDownTimer2;
        countDownTimer2.start();
    }

    public final void LIZLLL(Bundle bundle, String str) {
        try {
            IBdpAppInstance iBdpAppInstance = this.LIZIZ;
            if (iBdpAppInstance != null) {
                iBdpAppInstance.executeCommand(str, bundle);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIIJJI.getAppId());
            sb.append(" executeCommand: ");
            sb.append(str);
            sb.append(' ');
            sb.append(bundle);
            C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.dir.fee37", "sencom5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJ(boolean z, boolean z2) {
        Bundle bundleExecuteCommand;
        try {
            IBdpAppInstance iBdpAppInstance = this.LIZIZ;
            if (iBdpAppInstance != null) {
                Bundle bundle = new Bundle();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("current_mute_mode_status", z);
                jSONObject.put("need_change_audio_status", z2);
                bundle.putString("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                bundleExecuteCommand = iBdpAppInstance.executeCommand("command_mute_mode_status", bundle);
            } else {
                bundleExecuteCommand = null;
            }
            Result.m1866constructorimpl(bundleExecuteCommand);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.f.dir.fee37", "secumutmod1sta", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJII(C1676390tcI c1676390tcI, InterfaceC1676470tcQ interfaceC1676470tcQ, boolean z, boolean z2, JSONObject jSONObject, int i) {
        boolean zIsAd;
        String aid;
        String schema;
        String schema2;
        Boolean boolIsLandScape;
        JSONObject extraParam = jSONObject;
        String schema3 = null;
        if ((i & 1) != 0) {
            interfaceC1676470tcQ = null;
        }
        boolean zBooleanValue = false;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            extraParam = new JSONObject();
        }
        c1676390tcI.getClass();
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        if (c1676390tcI.LIZJ == null && interfaceC1676470tcQ != null) {
            c1676390tcI.LIZJ = interfaceC1676470tcQ;
        }
        BdpPlatformService bdpPlatformService = (BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class);
        BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_GAME;
        miniAppPluginSelector.getClass();
        bdpStartUpParam.setPluginName(MiniAppPluginSelector.LIZ(bizType).LIZJ());
        Bundle bundle = new Bundle();
        bundle.putBoolean("launch_from_feed_direct_play", true);
        Aweme aweme = c1676390tcI.LJIIJ.LIZIZ;
        if (aweme != null) {
            zIsAd = aweme.isAd();
        } else {
            zIsAd = false;
        }
        bundle.putBoolean("launch_from_feed_ad", zIsAd);
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click enter feed game: ");
            sb.append(extraParam);
            C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
            bundle.putString("open_from_feed_direct_play", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(extraParam));
            bundle.putBoolean("launch_from_feed_direct_play_preboot", false);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preboot feed game, isRetry: ");
            sb2.append(z);
            C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb2));
            bundle.putBoolean("launch_from_feed_direct_play_preboot", true);
            if (c1676390tcI.LJ == 0 || (!z && !c1676390tcI.LJIILL)) {
                c1676390tcI.LJ = System.currentTimeMillis();
                if (!c1676390tcI.LJIIJ.LIZ()) {
                    Aweme aweme2 = c1676390tcI.LJIIJ.LIZIZ;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    C1676310tcA.LIZJ("mp_feedplay_preboot", aid, null, null, null, null);
                }
            }
        }
        FeedDirectPlayCardInfo feedDirectPlayCardInfo = c1676390tcI.LJIIJJI;
        if (feedDirectPlayCardInfo != null && (boolIsLandScape = feedDirectPlayCardInfo.isLandScape()) != null) {
            zBooleanValue = boolIsLandScape.booleanValue();
        }
        bundle.putBoolean("launch_with_landscape_style", zBooleanValue);
        bdpStartUpParam.setExtras(bundle);
        FeedDirectPlayCardInfo feedDirectPlayCardInfo2 = c1676390tcI.LJIIJJI;
        if (feedDirectPlayCardInfo2 != null) {
            schema = feedDirectPlayCardInfo2.getSchema();
        } else {
            schema = null;
        }
        SchemaInfo schemaInfoBuild = C1676310tcA.LJIILIIL(schema, c1676390tcI.LJIIJJI).build();
        if (schemaInfoBuild == null || (schema2 = schemaInfoBuild.toSchema()) == null) {
            FeedDirectPlayCardInfo feedDirectPlayCardInfo3 = c1676390tcI.LJIIJJI;
            if (feedDirectPlayCardInfo3 != null) {
                schema2 = feedDirectPlayCardInfo3.getSchema();
            } else {
                schema2 = null;
            }
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(schema2);
        builder.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
        SchemaInfo schemaInfoBuild2 = builder.build();
        if (schemaInfoBuild2 != null) {
            schema3 = schemaInfoBuild2.toSchema();
        }
        bdpPlatformService.open(schema3, bdpStartUpParam, c1676390tcI.LJIJ);
    }
}
