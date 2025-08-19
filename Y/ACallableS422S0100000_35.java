package Y;

import X.C0IQJ;
import X.C1765930vwi;
import X.C1766020vwr;
import X.C1766150vx4;
import X.C1771190w5C;
import X.C1771700w61;
import X.C1771850w6G;
import X.C1771910w6M;
import X.C1773090w8G;
import X.C1773240w8V;
import X.C1773450w8q;
import X.C1786450wTo;
import X.C1786510wTu;
import X.C1798110wmc;
import X.C2293821Ejh;
import X.C540660L2f;
import X.InterfaceC1773250w8W;
import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import com.bytedance.alligator.tools.now.camera.utils.NowCameraAndroidSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiAudioController;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.MomentCameraRemoteSettings;
import com.ss.android.ugc.aweme.closefriends.runtime.data.draft.MomentDraft;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraLifeManager;
import com.ss.android.ugc.closefriends.camera.shoot.beauty.MomentBeautyWidget;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ttm.player.TTPlayerClient;
import com.tt.miniapphost.AppBrandLogger;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ACallableS422S0100000_35 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        ((C1771700w61) aCallableS422S0100000_35.l0).c.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        ((CloseFriendsCameraLifeManager) aCallableS422S0100000_35.l0).c.LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        ((CloseFriendsCameraLifeManager) aCallableS422S0100000_35.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        ((Runnable) aCallableS422S0100000_35.l0).run();
        return null;
    }

    public static final Object call$19(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        ((C1786510wTu) aCallableS422S0100000_35.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        ((C1771700w61) aCallableS422S0100000_35.l0).c.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        ((C1786510wTu) aCallableS422S0100000_35.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        ((C1798110wmc) aCallableS422S0100000_35.l0).LIZ.clearShownLen();
        return Boolean.TRUE;
    }

    public static final Object call$11(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        C1766020vwr c1766020vwr = (C1766020vwr) aCallableS422S0100000_35.l0;
        if (!c1766020vwr.LIZIZ) {
            c1766020vwr.LIZJ(((C1766150vx4) c1766020vwr.LIZJ).LIZ());
            return null;
        }
        return null;
    }

    public static final Object call$15(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        Bitmap bitmapLIZ = C2293821Ejh.LIZ((Bitmap) aCallableS422S0100000_35.l0, 20.0f);
        if (bitmapLIZ == null) {
            return ((Bitmap) aCallableS422S0100000_35.l0).copy(Bitmap.Config.RGB_565, false);
        }
        return bitmapLIZ;
    }

    public static final Object call$3(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        Bitmap bitmapLIZ = C2293821Ejh.LIZ((Bitmap) aCallableS422S0100000_35.l0, 20.0f);
        if (bitmapLIZ == null) {
            return ((Bitmap) aCallableS422S0100000_35.l0).copy(Bitmap.Config.RGB_565, false);
        }
        return bitmapLIZ;
    }

    public static final Object call$4(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        if (((BizApiAudioController) aCallableS422S0100000_35.l0).LIZ.getRecordControl().LJJIJ() == 0) {
            ((BizApiAudioController) aCallableS422S0100000_35.l0).LJIIJJI(null);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        return Long.valueOf(((C1798110wmc) aCallableS422S0100000_35.l0).LIZ.mAntiConfig.LIZ - ((C1798110wmc) aCallableS422S0100000_35.l0).LIZ.getShownLen());
    }

    public static final Object call$8(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        InterfaceC1773250w8W interfaceC1773250w8WLIZJ = C1773240w8V.LIZJ();
        if (interfaceC1773250w8WLIZJ != null) {
            interfaceC1773250w8WLIZJ.LIZIZ(C1773450w8q.LIZ((IMomentPublishModel) aCallableS422S0100000_35.l0));
        }
        MomentPublishManager.LIZIZ.LIZ((IMomentPublishModel) aCallableS422S0100000_35.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        MomentDraft momentDraftLIZ = C1773450w8q.LIZ((IMomentPublishModel) aCallableS422S0100000_35.l0);
        momentDraftLIZ.setPublished(true);
        InterfaceC1773250w8W interfaceC1773250w8WLIZJ = C1773240w8V.LIZJ();
        if (interfaceC1773250w8WLIZJ != null) {
            interfaceC1773250w8WLIZJ.LIZIZ(momentDraftLIZ);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$10(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        InterfaceC1773250w8W interfaceC1773250w8WLIZJ = C1773240w8V.LIZJ();
        if (interfaceC1773250w8WLIZJ != null) {
            interfaceC1773250w8WLIZJ.LIZ(CollectionsKt__CollectionsJVMKt.listOf(C1773450w8q.LIZ((IMomentPublishModel) aCallableS422S0100000_35.l0)));
        }
        MomentPublishManager.LIZIZ.LIZ((IMomentPublishModel) aCallableS422S0100000_35.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        try {
            ((C1786450wTo) aCallableS422S0100000_35.l0).LIZ.LJ().LIZ();
            ((C1786450wTo) aCallableS422S0100000_35.l0).LIZ.LIZJ().LIZIZ();
            ((C1786450wTo) aCallableS422S0100000_35.l0).LIZ.LIZLLL().LIZIZ();
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre1.FreeFlowDataHelper$3", "cal", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$14(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        boolean zLIZ;
        MomentCamera momentCamera;
        MomentBeautyWidget momentBeautyWidget = (MomentBeautyWidget) aCallableS422S0100000_35.l0;
        momentBeautyWidget.getClass();
        C1771190w5C c1771190w5CLIZ = MomentCameraRemoteSettings.LIZ();
        if (c1771190w5CLIZ.LJFF()) {
            Keva keva = C1771910w6M.LIZ;
            zLIZ = C1771910w6M.LIZ.getBoolean("beauty_toggle", c1771190w5CLIZ.LIZ());
        } else {
            zLIZ = c1771190w5CLIZ.LIZ();
        }
        CloseFriendsCameraController closeFriendsCameraController = momentBeautyWidget.b.c;
        if (closeFriendsCameraController != null && (momentCamera = closeFriendsCameraController.a) != null) {
            Disposable disposableSubscribe = momentCamera.LJIL.subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(momentBeautyWidget, 180), 28), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(639), 28));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            momentBeautyWidget.b.d.add(disposableSubscribe);
        }
        momentBeautyWidget.b.e.postValue(Boolean.valueOf(zLIZ));
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS422S0100000_35 aCallableS422S0100000_35) throws InterruptedException {
        try {
            ((TTPlayerClient) aCallableS422S0100000_35.l0).mReadLock.lockInterruptibly();
            try {
                if (((TTPlayerClient) aCallableS422S0100000_35.l0).isValid()) {
                    ((TTPlayerClient) aCallableS422S0100000_35.l0).mPlayer.LJFF(null, 0);
                }
                ((TTPlayerClient) aCallableS422S0100000_35.l0).mReadLock.unlock();
                return "OK";
            } catch (Throwable th) {
                ((TTPlayerClient) aCallableS422S0100000_35.l0).mReadLock.unlock();
                throw th;
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTPlayerClient$2", "cal", "java/lang/InterruptedException", ProfileManager.VERSION);
            C0IQJ.LIZ(aCallableS422S0100000_35, TTPlayerClient.TAG, "mPlayer setsurface null failed.");
            return "OK";
        }
    }

    public static final Object call$5(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        AntiAddictionMgr antiAddictionMgr = ((C1798110wmc) aCallableS422S0100000_35.l0).LIZ;
        if (antiAddictionMgr.mDialogFlag == 0 && !antiAddictionMgr.mIsBackground) {
            long shownLen = antiAddictionMgr.getShownLen();
            if (shownLen < ((C1798110wmc) aCallableS422S0100000_35.l0).LIZ.mAntiConfig.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Task cancel.not enough.");
                sb.append(shownLen);
                AppBrandLogger.d("Anti-Mgr", StringBuilderCache.release(sb));
                return Boolean.FALSE;
            }
            ((C1798110wmc) aCallableS422S0100000_35.l0).LIZ.clearShownLen();
            return Boolean.TRUE;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Task cancel.un rendered.");
        sb2.append(((C1798110wmc) aCallableS422S0100000_35.l0).LIZ.mGameCnt);
        AppBrandLogger.d("Anti-Mgr", StringBuilderCache.release(sb2));
        return Boolean.FALSE;
    }

    public static final Object call$0(ACallableS422S0100000_35 aCallableS422S0100000_35) {
        File fileLJIIJJI;
        File absoluteFile;
        Keva keva = C1773090w8G.LIZ;
        Bitmap bitmap = ((C1765930vwi) aCallableS422S0100000_35.l0).LIZ;
        AtomicBoolean atomicBoolean = C1773090w8G.LIZIZ;
        if (!atomicBoolean.get() && bitmap != null && !bitmap.isRecycled() && (fileLJIIJJI = FileUtils.LJIIJJI(CukaieManifest.LIZ())) != null && (absoluteFile = fileLJIIJJI.getAbsoluteFile()) != null && atomicBoolean.compareAndSet(false, true)) {
            NowCameraAndroidSettings.LIZ.getClass();
            Bitmap bitmapLIZ = C2293821Ejh.LIZ(bitmap, NowCameraAndroidSettings.LIZ().LJ());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absoluteFile);
            sb.append("/moment");
            FileUtils.LJII(StringBuilderCache.release(sb), false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(absoluteFile);
            sb2.append("/moment/now_camera_msg_frame_");
            sb2.append(System.currentTimeMillis());
            sb2.append(".jpeg");
            String strRelease = StringBuilderCache.release(sb2);
            boolean zLJII = C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strRelease));
            C540660L2f.LJI(bitmapLIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("save frame bitmap to ");
            sb3.append(strRelease);
            sb3.append(", result=");
            sb3.append(zLJII);
            C1771850w6G.LJII(StringBuilderCache.release(sb3));
            Keva keva2 = C1773090w8G.LIZ;
            String string = keva2.getString("now_preview_frame_path", "");
            if (!zLJII) {
                strRelease = "";
            }
            keva2.storeString("now_preview_frame_path", strRelease);
            FileUtils.LJIJI(string);
            atomicBoolean.set(false);
        }
        return Unit.INSTANCE;
    }

    public ACallableS422S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
