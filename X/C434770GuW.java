package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0GuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C434770GuW {
    public static Class<?> VideoLiveManagerClass;
    public final WeakReference<VideoLiveManager> mVideoLiveManagerRef;

    public VideoLiveManager videoLiveManager() {
        return this.mVideoLiveManagerRef.get();
    }

    public C434770GuW(VideoLiveManager videoLiveManager) {
        this.mVideoLiveManagerRef = new WeakReference<>(videoLiveManager);
        if (VideoLiveManagerClass == null) {
            try {
                VideoLiveManagerClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.videoarch.liveplayer.VideoLiveManager");
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.ut.Modularization", "<i", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public Object performVideoLiveManagerMethod(String str, Object... objArr) {
        Class<?>[] clsArr;
        if (objArr != null && objArr.length > 0) {
            clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr[i] = objArr[i].getClass();
            }
        } else {
            clsArr = null;
        }
        return performVideoLiveManagerMethod(str, clsArr, objArr);
    }

    public Object performVideoLiveManagerMethod(String str, Class<?>[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException, InvocationTargetException {
        VideoLiveManager videoLiveManager = videoLiveManager();
        if (VideoLiveManagerClass != null && videoLiveManager != null) {
            if (clsArr != null ? !(objArr == null || clsArr.length != objArr.length) : objArr == null) {
                for (int i = 0; i < objArr.length; i++) {
                    Class<?> cls = clsArr[i];
                    Object obj = objArr[i];
                    if (obj == null || cls.isInstance(obj)) {
                    }
                }
                Method declaredMethod = VideoLiveManagerClass.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, videoLiveManager, objArr);
            }
            throw new IllegalArgumentException();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoLiveManager class or instance invalid, class: ");
        sb.append(VideoLiveManagerClass);
        sb.append(", instance: ");
        sb.append(videoLiveManager);
        throw new InvocationTargetException(new Throwable(StringBuilderCache.release(sb)));
    }
}
