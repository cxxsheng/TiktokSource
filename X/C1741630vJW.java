package X;

import Y.ACallableS421S0100000_34;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiXEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiPageLoadSetting;
import com.ss.android.ugc.aweme.emoji.model.UserXEmojiIcon;
import com.ss.android.ugc.aweme.emoji.model.XEmoji;
import com.ss.android.ugc.aweme.emoji.model.XEmojiRawData;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.xemoji.model.XEmojiResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vJW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741630vJW {
    public static boolean LIZJ;
    public static final ReentrantReadWriteLock LIZ = new ReentrantReadWriteLock();
    public static MutableLiveData<XEmojiRawData> LIZIZ = new MutableLiveData<>();
    public static boolean LIZLLL = C1739920vGl.LIZ().LIZ.getBoolean("xmoji_is_generate_polling", false);

    public static void LIZLLL() {
        C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
        c1739920vGlLIZ.LIZ.edit().putLong("key_xemoji_net_req_time", System.currentTimeMillis()).apply();
        Task.callInBackground(new Callable() { // from class: X.0vIS
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ResourcesListAggregationResponse resourcesListAggregationResponseLIZIZ;
                boolean z;
                IMLog.i("EmoticonSourceManager", "网络请求自拍表情数据");
                boolean z2 = false;
                XEmojiResponse xemojiData = null;
                try {
                    resourcesListAggregationResponseLIZIZ = StoreManager.LIZIZ("XMOJI", C1741210vIq.LIZ, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.xemoji.XEmojiModel$reqNetworkInner$1$provider$1
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 1;
                        }
                    }, SelfEmojiPageLoadSetting.LIZ().LIZJ(), false);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.xem.XEmojiModel$reqNetworkInner$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request Store Emoji Data Error: ");
                    sb.append(e.getMessage());
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                    resourcesListAggregationResponseLIZIZ = null;
                }
                if (resourcesListAggregationResponseLIZIZ != null && resourcesListAggregationResponseLIZIZ.status_code == 0) {
                    List<String> errorScenes = resourcesListAggregationResponseLIZIZ.getErrorScenes();
                    if (errorScenes != null && errorScenes.contains("XMOJI")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        z2 = true;
                    }
                }
                ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
                if (resourcesListAggregationResponseLIZIZ != null) {
                    xemojiData = resourcesListAggregationResponseLIZIZ.getXemojiData();
                }
                return Integer.valueOf(C1741630vJW.LJII(xemojiData, z2));
            }
        });
    }

    public static boolean LIZIZ() {
        if (System.currentTimeMillis() - C1739920vGl.LIZ().LIZ.getLong("key_xemoji_net_req_time", -1L) > EmojiXEmojiSetting.LIZ().LJI() * 1000) {
            return true;
        }
        return false;
    }

    public static XEmojiRawData LIZJ() {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = LIZ;
            reentrantReadWriteLock.readLock().lock();
            IMLog.i("EmoticonSourceManager", "加载自拍表情本地缓存数据");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XEMOJIS");
            sb.append(C1740940vIP.LIZLLL());
            XEmojiRawData xEmojiRawData = (XEmojiRawData) ((ArrayList) C2177331A3c.LIZJ(XEmojiRawData.class, StringBuilderCache.release(sb))).get(0);
            reentrantReadWriteLock.readLock().unlock();
            return xEmojiRawData;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.xem.xem2", "reaffi", "java/lang/Throwable", ProfileManager.VERSION);
                LIZ.readLock().unlock();
                return null;
            } catch (Throwable th2) {
                LIZ.readLock().unlock();
                throw th2;
            }
        }
    }

    public static void LIZ(XEmojiRawData xEmojiRawData) {
        if (xEmojiRawData.getAllXEmojis() != null && (!r0.isEmpty())) {
            LIZJ = true;
            List<XEmoji> allXEmojis = xEmojiRawData.getAllXEmojis();
            Intrinsics.checkNotNull(allXEmojis);
            Iterator<XEmoji> it = allXEmojis.iterator();
            while (it.hasNext()) {
                it.next().setStickerInfoSource("shoot_generated");
            }
        }
        IMLog.i("EmoticonSourceManager", "自拍表情数据更新");
        LIZIZ.postValue(xEmojiRawData);
    }

    public static void LJ(boolean z) {
        if (!z && LIZLLL != z) {
            LJI(0, 0, null, true);
            C0HQ8.LJII(C1739920vGl.LIZ().LIZ.getString("xmoji_generate_photo_path", ""));
        }
        C1739920vGl.LIZ().LIZ.edit().putBoolean("xmoji_is_generate_polling", z).apply();
        LIZLLL = z;
    }

    public static void LJFF(XEmojiResponse response) {
        ReentrantReadWriteLock.WriteLock writeLock;
        UrlModel iconUrl;
        List<String> urlList;
        String str;
        Intrinsics.checkNotNullParameter(response, "response");
        XEmojiRawData xEmojiRawDataLIZIZ = C1741640vJX.LIZIZ(response);
        UserXEmojiIcon tabIcon = xEmojiRawDataLIZIZ.getTabIcon();
        if (tabIcon != null && (iconUrl = tabIcon.getIconUrl()) != null && (urlList = iconUrl.getUrlList()) != null && (str = urlList.get(0)) != null) {
            C1739920vGl.LIZ().LIZ.edit().putString("key_xemoji_tab_icon_uri", str).apply();
        }
        Task.call(new ACallableS421S0100000_34(xEmojiRawDataLIZIZ, 18), Task.UI_THREAD_EXECUTOR);
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = LIZ;
            reentrantReadWriteLock.writeLock().lock();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XEMOJIS");
            sb.append(C1740940vIP.LIZLLL());
            C2177331A3c.LJ(StringBuilderCache.release(sb), CollectionsKt__CollectionsJVMKt.listOf(xEmojiRawDataLIZIZ));
            writeLock = reentrantReadWriteLock.writeLock();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.xem.xem2", "wrtfi", "java/lang/Throwable", ProfileManager.VERSION);
                writeLock = LIZ.writeLock();
            } catch (Throwable th2) {
                LIZ.writeLock().unlock();
                throw th2;
            }
        }
        writeLock.unlock();
    }

    public static int LJII(XEmojiResponse xEmojiResponse, boolean z) {
        if (z) {
            C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
            c1739920vGlLIZ.LIZ.edit().putLong("key_xemoji_net_req_time", System.currentTimeMillis()).apply();
            if (xEmojiResponse != null) {
                Integer numLJJLIIJ = xEmojiResponse.LJJLIIJ();
                if (numLJJLIIJ != null) {
                    int iIntValue = numLJJLIIJ.intValue();
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue != 3) {
                                LJ(false);
                                LJFF(xEmojiResponse);
                            }
                            LJ(false);
                        } else {
                            LJ(true);
                        }
                    } else {
                        LJ(false);
                    }
                } else {
                    LJFF(xEmojiResponse);
                }
                C1741640vJX.LIZIZ(xEmojiResponse);
                return 1;
            }
            return -1;
        }
        XEmojiRawData xEmojiRawDataLIZJ = LIZJ();
        if (xEmojiRawDataLIZJ != null) {
            Task.call(new ACallableS421S0100000_34(xEmojiRawDataLIZJ, 19), Task.UI_THREAD_EXECUTOR);
            return 2;
        }
        return -1;
    }

    public static void LJI(int i, int i2, String str, boolean z) {
        C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
        if (z) {
            c1739920vGlLIZ.LIZ.edit().remove("xmoji_generate_photo_path").remove("xmoji_generate_photo_width").remove("xmoji_generate_photo_height").apply();
        } else {
            c1739920vGlLIZ.LIZ.edit().putString("xmoji_generate_photo_path", str).putInt("xmoji_generate_photo_width", i).putInt("xmoji_generate_photo_height", i2).apply();
        }
    }
}
