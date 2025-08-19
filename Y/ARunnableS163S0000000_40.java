package Y;

import X.C1233880i6Z;
import X.C19944512u0;
import X.C20048513Ps;
import X.C20057313Tc;
import X.C20091913cg;
import X.C20099913dy;
import X.C813980Vph;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.experiment.PreloadParseAdapterAB;
import com.ss.android.ugc.aweme.feed.group.FollowFeedGroupManager;
import com.ss.android.ugc.aweme.feed.model.ComponentInfo;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiGrouponIndirectPoiInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.power.degrade.DegradeManager;
import com.ss.android.ugc.aweme.simkit.SimKitService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.video.bean.GetPlayAddressScene;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.ss.android.ugc.aweme.video.preload.VideoCachePreloader;
import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.aweme.video.preload.experiment.SaveLastPlayerConfigExp;
import com.ss.android.ugc.playerkit.model.Config;

/* loaded from: classes36.dex */
public class ARunnableS163S0000000_40 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.$t) {
            case 0:
                C19944512u0.LIZ(2);
                break;
            case 1:
                C19944512u0.LIZ(999);
                break;
            case 2:
                C19944512u0.LIZ(1);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                C1233880i6Z.LIZIZ("feed_frame_end");
                break;
            case 5:
                FollowFeedGroupManager.LJ();
                break;
            case 6:
                EnginePreloader.LJJIIJZLJL;
                break;
            case 7:
                VideoCachePreloader.LJIILLIIL;
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                SimKitService.lambda$semisugar$init$0();
                break;
            case 12:
                run$12(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$12(ARunnableS163S0000000_40 aRunnableS163S0000000_40) {
        DegradeManager.LIZLLL().LIZIZ(0, 6, false);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ARunnableS163S0000000_40(int r2) {
        /*
            r1 = this;
            r1.$t = r2
            switch(r2) {
                case 0: goto La;
                case 1: goto La;
                case 2: goto La;
                case 3: goto La;
                case 4: goto L5;
                case 5: goto La;
                case 6: goto La;
                case 7: goto La;
                case 8: goto La;
                case 9: goto La;
                case 10: goto La;
                case 11: goto La;
                case 12: goto La;
                default: goto L5;
            }
        L5:
            r0 = r1
        L6:
            r0.<init>()
            return
        La:
            r0 = r1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS163S0000000_40.<init>(int):void");
    }

    public static final void run$10(ARunnableS163S0000000_40 aRunnableS163S0000000_40) throws Throwable {
        SaveLastPlayerConfigExp.LIZ.getClass();
        if (((Boolean) SaveLastPlayerConfigExp.LIZIZ.getValue()).booleanValue()) {
            try {
                C20099913dy.LJIIIIZZ(Config.getInstance().getPlayerType(), false, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.PlayerKitInitHelper2", "lambda$doCheckInit$2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static final void run$3(ARunnableS163S0000000_40 aRunnableS163S0000000_40) {
        if (PreloadParseAdapterAB.LIZIZ(2)) {
            Gson gson = GsonProvider.CC.get().getGson();
            gson.getAdapter(VideoUrlModel.class);
            gson.getAdapter(ComponentInfo.class);
            gson.getAdapter(PoiGrouponIndirectPoiInfo.class);
            gson.getAdapter(PoiExtJsonStruct.class);
            gson.getAdapter(PoiItemExtStruct.class);
            gson.getAdapter(LinkData.class);
        }
    }

    public static final void run$8(ARunnableS163S0000000_40 aRunnableS163S0000000_40) throws Throwable {
        SaveLastPlayerConfigExp.LIZ.getClass();
        if (((Boolean) SaveLastPlayerConfigExp.LIZIZ.getValue()).booleanValue()) {
            try {
                C20099913dy.LJIIIIZZ(Config.getInstance().getPlayerType(), false, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pla119", "lambda$doCheckInit$8", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static final void run$9(ARunnableS163S0000000_40 aRunnableS163S0000000_40) {
        try {
            VideoUrlModel videoUrlModel = new VideoUrlModel();
            videoUrlModel.setSourceId("tryLoadCacheInfo");
            LocalVideoPlayerManager.LIZLLL().LIZJ(GetPlayAddressScene.LOCAL_URL_HOOK, videoUrlModel);
            C813980Vph<C20057313Tc> c813980Vph = C20091913cg.LJIJI.LIZJ;
            c813980Vph.LIZIZ.remove(C20048513Ps.c);
            Log.i("PersonalVideoLocalUrlHook", "tryLoadCacheInfo success");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ur.per15", "lam7locainf14", "java/lang/Throwable", ProfileManager.VERSION);
            Log.i("PersonalVideoLocalUrlHook", "tryLoadCacheInfo failed");
        }
    }
}
