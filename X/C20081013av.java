package X;

import O.O;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.aweme.video.simplayer.tt.IVideoThumbAbility;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.ttvideoengine.model.VideoModel;
import java.io.File;
import java.util.ArrayList;

/* renamed from: X.13av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20081013av {
    public static String LIZ = "";
    public static BitmapRegionDecoder LIZIZ;
    public static final Object LIZJ = new Object();

    public static void LJFF() {
        synchronized (LIZJ) {
            if (LIZIZ != null) {
                C20101313eC.LIZ("VideoThumb", "recycleBitmapDecoder");
                LIZIZ.recycle();
                LIZIZ = null;
            }
        }
    }

    public static BitmapRegionDecoder LJ(String str) {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        synchronized (LIZJ) {
            if (!TextUtils.isEmpty(str)) {
                if (PlayerSettingCenter.INSTANCE.getThumbBitmapReuseDecoder()) {
                    if (LIZIZ != null && LIZ.equals(str)) {
                        C20101313eC.LIZ("VideoThumb", "reuse bitmap decoder");
                    } else {
                        LJFF();
                        C20101313eC.LIZ("VideoThumb", "create bitmap decoder");
                        LIZIZ = BitmapRegionDecoder.newInstance(str, false);
                        LIZ = str;
                    }
                    bitmapRegionDecoderNewInstance = LIZIZ;
                } else {
                    bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(str, false);
                }
            } else {
                bitmapRegionDecoderNewInstance = null;
            }
        }
        return bitmapRegionDecoderNewInstance;
    }

    public static String LIZJ(int i, C20081113aw c20081113aw) {
        ArrayList<String> arrayList;
        if (i != 0 && (arrayList = c20081113aw.LJII) != null && arrayList.size() > 1 && i < c20081113aw.LJII.size()) {
            return String.valueOf(c20081113aw.LJII.get(i).hashCode());
        }
        return String.valueOf(c20081113aw.LIZIZ.hashCode());
    }

    public static void LIZ(int i, C20081113aw c20081113aw) {
        String str;
        String thumbCacheDir = SimPlayerConfigCenter.instance().playerConfig().getThumbCacheDir(C20059413Tx.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(thumbCacheDir);
        sb.append("/");
        sb.append(LIZJ(i, c20081113aw));
        File file = new File(StringBuilderCache.release(sb));
        if (i == 0) {
            str = c20081113aw.LIZIZ;
        } else {
            str = c20081113aw.LJII.get(i);
        }
        if (!file.exists()) {
            SimPlayerConfigCenter.instance().playerConfig().downloadFile(str, LIZJ(i, c20081113aw), SimPlayerConfigCenter.instance().playerConfig().getThumbCacheDir(C20059413Tx.LIZ), "legacy_video_thumb");
        }
    }

    public static void LJI(IPlayer.VideoInfo videoInfo, VideoModel videoModel, C20081113aw c20081113aw) {
        int size;
        C20081113aw c20081113aw2;
        if (videoInfo != null) {
            try {
                if (videoInfo.LJ != null) {
                    videoModel = C13RD.LIZ(videoInfo.LJ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.tt.vid51", "stlothu3", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        int i = 0;
        if (videoModel != null && videoModel.getVideoRef() != null && videoModel.getVideoRef().getThumbInfoList() != null && videoModel.getVideoRef().getThumbInfoList().size() > 0 && (c20081113aw2 = videoModel.getVideoRef().getThumbInfoList().get(0)) != null) {
            c20081113aw = c20081113aw2;
        } else if (c20081113aw == null) {
            return;
        }
        ArrayList<String> arrayList = c20081113aw.LJII;
        if (arrayList != null && arrayList.size() > 1) {
            size = c20081113aw.LJII.size();
        } else {
            size = 0;
        }
        IVideoThumbAbility iVideoThumbAbility = (IVideoThumbAbility) InjectedConfigManager.getConfig(IVideoThumbAbility.class);
        if (iVideoThumbAbility != null && iVideoThumbAbility.enable()) {
            if (size > 0) {
                iVideoThumbAbility.startDownloadThumbs(c20081113aw.LJII);
                return;
            } else {
                iVideoThumbAbility.startDownloadThumbs(c20081113aw.LIZIZ);
                return;
            }
        }
        if (size <= 0) {
            LIZ(0, c20081113aw);
            return;
        }
        do {
            LIZ(i, c20081113aw);
            i++;
        } while (i < size);
    }

    public static Bitmap LIZIZ(float f, IPlayer.VideoInfo videoInfo, VideoModel videoModel, C20081113aw c20081113aw) {
        SparseIntArray sparseIntArray;
        int i;
        if (videoInfo != null && videoInfo.LJ != null) {
            videoModel = C13RD.LIZ(videoInfo.LJ);
        }
        int i2 = 0;
        if (videoModel != null && videoModel.getVideoRef() != null && videoModel.getVideoRef().getThumbInfoList() != null && videoModel.getVideoRef().getThumbInfoList().size() > 0) {
            c20081113aw = videoModel.getVideoRef().getThumbInfoList().get(0);
        }
        if (c20081113aw == null) {
            return null;
        }
        ArrayList<String> arrayList = c20081113aw.LJII;
        if (arrayList != null && arrayList.size() > 1) {
            sparseIntArray = new SparseIntArray();
            int i3 = c20081113aw.LJ * c20081113aw.LJFF;
            if (i3 == 0) {
                i3 = c20081113aw.LIZ;
            }
            for (int i4 = 0; i4 < c20081113aw.LIZ; i4++) {
                sparseIntArray.put(i4, ((i4 / i3) * 10000) + (i4 % i3));
            }
        } else {
            sparseIntArray = null;
        }
        int i5 = c20081113aw.LIZ;
        int iRound = Math.round(f * 0.01f * i5);
        if (iRound >= i5) {
            iRound = i5 - 1;
        }
        if (sparseIntArray != null && (i = sparseIntArray.get(iRound)) != 0) {
            i2 = i / 10000;
            iRound = i % 10000;
        }
        IVideoThumbAbility iVideoThumbAbility = (IVideoThumbAbility) InjectedConfigManager.getConfig(IVideoThumbAbility.class);
        if (iVideoThumbAbility != null && iVideoThumbAbility.enable()) {
            return LIZLLL(C20059413Tx.LIZ, c20081113aw, iRound, i2);
        }
        String thumbCacheDir = SimPlayerConfigCenter.instance().playerConfig().getThumbCacheDir(C20059413Tx.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(thumbCacheDir);
        sb.append("/");
        sb.append(LIZJ(i2, c20081113aw));
        if (!new File(StringBuilderCache.release(sb)).exists()) {
            return null;
        }
        return LIZLLL(C20059413Tx.LIZ, c20081113aw, iRound, i2);
    }

    public static Bitmap LIZLLL(Context context, C20081113aw c20081113aw, int i, int i2) {
        String str;
        ArrayList<String> arrayList;
        if (context != null) {
            Rect rect = new Rect();
            rect.left = (i % c20081113aw.LIZJ(5)) * c20081113aw.LIZJ(3);
            rect.top = (i / c20081113aw.LIZJ(5)) * c20081113aw.LIZJ(4);
            rect.right = rect.left + c20081113aw.LIZJ(3);
            rect.bottom = rect.top + c20081113aw.LIZJ(4);
            IVideoThumbAbility iVideoThumbAbility = (IVideoThumbAbility) InjectedConfigManager.getConfig(IVideoThumbAbility.class);
            if (iVideoThumbAbility != null && iVideoThumbAbility.enable()) {
                if (i2 != 0 && (arrayList = c20081113aw.LJII) != null && arrayList.size() > 1 && i2 < c20081113aw.LJII.size()) {
                    str = c20081113aw.LJII.get(i2);
                } else {
                    str = c20081113aw.LIZIZ;
                }
                return iVideoThumbAbility.getThumbBitmap(str, rect);
            }
            String thumbCacheDir = SimPlayerConfigCenter.instance().playerConfig().getThumbCacheDir(context);
            new StringBuilder();
            try {
                BitmapRegionDecoder bitmapRegionDecoderLJ = LJ(O.C(thumbCacheDir, "/", LIZJ(i2, c20081113aw)));
                if (bitmapRegionDecoderLJ != null) {
                    Bitmap bitmapDecodeRegion = bitmapRegionDecoderLJ.decodeRegion(rect, null);
                    if (!PlayerSettingCenter.INSTANCE.getThumbBitmapReuseDecoder()) {
                        bitmapRegionDecoderLJ.recycle();
                    }
                    return bitmapDecodeRegion;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.tt.vid51", "gthubit", "java/lang/Exception", ProfileManager.VERSION);
                C20101313eC.LIZ("VideoThumb", Log.getStackTraceString(e));
            }
        }
        return null;
    }
}
