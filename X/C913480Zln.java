package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.anchor.IVideoCallback;
import com.bytedance.android.live.ai.impl.recognition.vision.helper.VisionTraceHelper;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter;
import com.bytedance.android.live.ai.impl.recognition.vision.task.DetectTaskException;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913480Zln extends AbstractC912730Zka implements InterfaceC913470Zlm, IVideoCallback, InterfaceC913700Zm9 {
    public static final C913510Zlq g;
    public static final boolean h;
    public static final long i;
    public static final boolean j;
    public static final int k;
    public static final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f2686m;
    public static final int n;
    public static final float o;
    public static final boolean p;
    public static final Map<String, Double> q;
    public static final boolean r;
    public static final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f2687t;
    public static final int u;
    public static final float v;
    public static final List<String> w;
    public static final ConcurrentHashMap<Long, String> x;
    public static final String y;
    public C913560Zlv d;
    public ImageFeatureReporter e;
    public long f;

    @Override // X.AbstractC912730Zka
    public final String LJJI() {
        return "live_qr_code";
    }

    @Override // X.InterfaceC912680ZkV
    public final ServiceType getServiceType() {
        return ServiceType.AI_CV;
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIII() {
        try {
            this.f = 0L;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.AnchorQrCodeScanService", "onDeactivateInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJII() {
        InterfaceC912590ZkM featureManager;
        boolean zContains = false;
        try {
            this.f = 0L;
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
                return false;
            }
            String str = (String) featureManager.getFeature("start_live_mode", "");
            List<String> listLJIJ = g.LJIJ();
            if (listLJIJ == null) {
                return false;
            }
            zContains = listLJIJ.contains(str);
            return zContains;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.AnchorQrCodeScanService", "onActivateInternal", "java/lang/Exception", ProfileManager.VERSION);
            return zContains;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIIJ() {
        try {
            C913560Zlv c913560Zlv = this.d;
            if (c913560Zlv != null) {
                c913560Zlv.LJI();
            }
            this.d = null;
            ImageFeatureReporter imageFeatureReporter = this.e;
            if (imageFeatureReporter != null) {
                imageFeatureReporter.LJ = null;
                imageFeatureReporter.LIZLLL.clear();
            }
            this.f = 0L;
            x.clear();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.AnchorQrCodeScanService", "onDestroyInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIIJZLJL() {
        try {
            if (this.d == null) {
                this.d = new C913560Zlv();
            }
            if (this.e == null) {
                ImageFeatureReporter imageFeatureReporter = new ImageFeatureReporter();
                this.e = imageFeatureReporter;
                Intrinsics.checkNotNull(imageFeatureReporter);
                imageFeatureReporter.LJ = this;
            }
            this.f = 0L;
            x.clear();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.AnchorQrCodeScanService", "onInitializeInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    static {
        C913510Zlq value = C911940ZjJ.LIZ.getValue();
        g = value;
        h = value.LIZLLL();
        i = value.LJIJJLI();
        j = value.LJ();
        k = value.LIZIZ();
        l = value.LJIIIZ();
        f2686m = value.LJIILL();
        n = value.LJIILIIL();
        o = value.LJIILJJIL();
        p = value.LJFF();
        q = value.LIZJ();
        r = value.LJIIIIZZ();
        s = value.LJII();
        f2687t = value.LJIL();
        int iLJJ = value.LJJ();
        u = iLJJ;
        v = value.LIZ() * 60 * 1000;
        w = value.LJIJ();
        x = new ConcurrentHashMap<>();
        String strLJIIZILJ = value.LJIIZILJ();
        if (strLJIIZILJ == null && (strLJIIZILJ = (String) MapsKt__MapsKt.mapOf(TuplesKt.to(1, "zxing"), TuplesKt.to(2, "ve"), TuplesKt.to(3, "zxing+ve")).get(Integer.valueOf(iLJJ))) == null) {
            strLJIIZILJ = "0";
        }
        y = strLJIIZILJ;
    }

    public final void LJJIIZ(int i2, Bitmap bitmap) {
        C913450Zlk.LIZJ(bitmap);
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJII(final int i2, final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (l) {
            TTExecutors.getNormalExecutor().submit(new Runnable(i2, bitmap) { // from class: X.0Zly
                public CallbackRunnable _d_p;
                public final /* synthetic */ Bitmap a;

                {
                    this.a = bitmap;
                }

                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    VisionTraceHelper.LIZLLL("live_qr_code", this.a);
                }
            });
        }
    }

    @Override // X.InterfaceC913470Zlm
    public final void LJIJJ(int i2, C910250Zga c910250Zga, String str) {
        C913450Zlk.LIZIZ(c910250Zga, str);
    }

    @Override // X.InterfaceC913470Zlm
    public final void LJIJJLI(int i2, String str, Throwable th) {
        C913450Zlk.LIZ(th, str);
    }

    @Override // X.InterfaceC913470Zlm
    public final void LJIILLIIL(int i2, String scene, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LJJIIZ(i2, bitmap);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d5  */
    @Override // X.InterfaceC913700Zm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r17, android.graphics.Bitmap r18, X.C913570Zlw r19) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C913480Zln.LJIIIIZZ(int, android.graphics.Bitmap, X.0Zlw):void");
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIILL(int i2, Bitmap bitmap, C913570Zlw result, DetectTaskException error) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(error, "error");
        C913450Zlk.LIZJ(bitmap);
        HashMap map = new HashMap();
        map.put("status", "0");
        map.put(Scene.SCENE_SERVICE, "live_qr_code");
        map.put("error", String.valueOf(error.getMessage()));
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect_result", map, new Object[0]);
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IVideoCallback
    public final void onVideoFrameReceived(ByteBuffer byteBuffer, int i2, int i3, long j2) {
        String currentUserIdStr;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        boolean zLIZIZ;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        if (byteBuffer == null || j2 - this.f < i) {
            return;
        }
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "live_qr_code");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        if (p) {
            Pair<Boolean, Map<String, String>> pairLIZ = this.b.LIZ(q);
            if (!pairLIZ.getFirst().booleanValue()) {
                String str = pairLIZ.getSecond().get("failed_reason");
                map.put("status", GeckoXAdapter.INVALID_BUCKET_ID);
                map.put("error", String.valueOf(str));
                map.putAll(pairLIZ.getSecond());
                C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, Room.class, C274780Aj3.class);
                return;
            }
        }
        if (s) {
            int iNextInt = new Random().nextInt(100);
            int i4 = f2687t;
            if (iNextInt < i4) {
                map.put("status", "-2");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sample int lower than sampleThreshold: ");
                sb.append(i4);
                map.put("error", StringBuilderCache.release(sb));
                C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, Room.class, C274780Aj3.class);
                return;
            }
        }
        this.f = j2;
        byteBuffer.rewind();
        if (j) {
            int i5 = k;
            if (i5 != 0) {
                if (i5 == 1) {
                    float f = o;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.copyPixelsFromBuffer(byteBuffer);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = VisionTraceHelper.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, f);
                } else {
                    return;
                }
            } else {
                int i6 = f2686m;
                int i7 = n;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, "createBitmap(...)");
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3.copyPixelsFromBuffer(byteBuffer);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = VisionTraceHelper.LIZIZ(i6, i7, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3);
            }
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
                return;
            }
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer);
        }
        if (g.LJIIJJI()) {
            System.currentTimeMillis();
            String strLIZ = C0LBL.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            String str2 = this.c;
            if (str2 != null && strLIZ != null) {
                Intrinsics.checkNotNull(str2);
                zLIZIZ = C0LBL.LIZIZ(5, str2, strLIZ);
            } else {
                zLIZIZ = true;
            }
            Pair pair = new Pair(Boolean.valueOf(zLIZIZ), strLIZ);
            if (!((Boolean) pair.getFirst()).booleanValue()) {
                map.put("status", "0");
                map.put("failed_reason", "similar image");
                C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, Room.class, C274780Aj3.class);
                return;
            }
            this.c = (String) pair.getSecond();
        }
        C913560Zlv c913560Zlv = this.d;
        if (c913560Zlv != null) {
            c913560Zlv.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, this);
        }
        map.put("status", ProfileManager.VERSION);
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, Room.class, C274780Aj3.class);
    }
}
