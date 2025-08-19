package X;

import android.content.Context;
import android.view.Surface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.partshow.SearchPartShowService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0tK7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665120tK7 implements ISlidesSharePlayerManager {
    public static final C1665120tK7 LIZ = new C1665120tK7();
    public static final HashMap<String, Aweme> LIZIZ = new HashMap<>();
    public static final HashMap<String, IPlayerManager> LIZJ = new HashMap<>();
    public static final HashMap<String, Integer> LIZLLL = new HashMap<>();
    public static final HashMap<String, Integer> LJ = new HashMap<>();
    public static final HashMap<String, OnUIPlayListener> LJFF = new HashMap<>();
    public static final HashMap<String, Surface> LJI = new HashMap<>();
    public static final HashMap<String, Boolean> LJII = new HashMap<>();
    public static final HashMap<String, InterfaceC1662920tGZ> LJIIIIZZ = new HashMap<>();
    public static final C1664960tJr LJIIIZ = new C1664960tJr();
    public static boolean LJIIJ;
    public static boolean LJIIJJI;
    public static boolean LJIIL;

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final void onStop() {
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final boolean LJJLIIJ() {
        return LJIIL;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final boolean LJJLI() {
        return LJIIIZ.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final void setInterruptPauseLoop(boolean z) {
        LJIIL = z;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final Aweme LJJLIIIJJI(String str) {
        if (str == null) {
            return null;
        }
        return LIZIZ.get(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final Surface LJJLIIIJLJLI(String str) {
        if (str == null) {
            return null;
        }
        return LJI.get(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final OnUIPlayListener LJJLIL(String str) {
        if (str == null) {
            return null;
        }
        return LJFF.get(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final IPlayerManager LJJLIIIJ(String str) {
        if (str == null) {
            return null;
        }
        HashMap<String, IPlayerManager> map = LIZJ;
        if (map.get(str) == null) {
            return C1690690tzM.LIZJ();
        }
        return map.get(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final boolean LJJLIIIJJIZ(String str) {
        if (str == null) {
            return false;
        }
        return Intrinsics.areEqual(LJII.get(str), Boolean.TRUE);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final int LJJLL(String str) {
        Integer num;
        if (str == null || (num = LIZLLL.get(str)) == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final void LJJL(String str) {
        if (str == null) {
            return;
        }
        HashMap<String, IPlayerManager> map = LIZJ;
        map.put(str, null);
        map.remove(str);
        HashMap<String, Aweme> map2 = LIZIZ;
        map2.put(str, null);
        map2.remove(str);
        LJFF.remove(str);
        HashMap<String, Surface> map3 = LJI;
        map3.put(str, null);
        map3.remove(str);
        HashMap<String, InterfaceC1662920tGZ> map4 = LJIIIIZZ;
        map4.put(str, null);
        map4.remove(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final void LJJLIIIJL(int i, String str) {
        if (str == null) {
            return;
        }
        LJ.put(str, Integer.valueOf(i));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final void LJJLIIIJLLLLLLLZ(String str, InterfaceC1662920tGZ interfaceC1662920tGZ) {
        if (str != null && str.length() != 0 && interfaceC1662920tGZ != null) {
            LJIIIIZZ.put(str, interfaceC1662920tGZ);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final void LJJLJ(Aweme aweme, String str) {
        if (str != null && str.length() != 0 && aweme != null) {
            LIZIZ.put(str, aweme);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final String LJJLIIIJILLIZJL(Context context, Aweme aweme, String str) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        String aid = null;
        if (context != null) {
            string = Integer.valueOf(context.hashCode()).toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(str);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final boolean LJJLJLI(Context context, Aweme aweme, String str) {
        boolean z;
        SearchPartShowService searchPartShowServiceD;
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        String aid;
        if (!C21629519e6.LJJJIL(aweme)) {
            return false;
        }
        String strLJJLIIIJILLIZJL = LJJLIIIJILLIZJL(context, aweme, str);
        HashMap<String, Integer> map = LIZLLL;
        Integer num = map.get(strLJJLIIIJILLIZJL);
        HashMap<String, Integer> map2 = LJ;
        Integer num2 = map2.get(strLJJLIIIJILLIZJL);
        map2.remove(strLJJLIIIJILLIZJL);
        map.remove(strLJJLIIIJILLIZJL);
        if (num != null && num.intValue() == 0 && num2 != null && num2.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        FragmentActivity fragmentActivityTryAsFragmentActivity2 = null;
        if (z) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            if (context != null) {
                fragmentActivityTryAsFragmentActivity2 = ObjectExtKt.tryAsFragmentActivity(context);
            }
            if (str == null) {
                str = "";
            }
            IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragmentActivityTryAsFragmentActivity2, str);
            if (pinchViewModel != null) {
                pinchViewModel.Fg0();
            }
            return true;
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJJJJL(context)) {
            return true;
        }
        if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getFeedService().LJ()) {
            CrashlyticsWrapper.log("pine_logcat", "拦截IM resume play轮播");
            return true;
        }
        if (context != null && (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context)) != null && PhotosScaleService.INSTANCE.LJIIZILJ(fragmentActivityTryAsFragmentActivity.hashCode())) {
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (iPoiServiceLLJJJJLIIL.LJLJJI(aid)) {
                CrashlyticsWrapper.log("pine_logcat", "拦截poi轮播");
                return true;
            }
        }
        CrashlyticsWrapper.log("pine_logcat", "未拦截poi轮播");
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
        if (iSearchService != null && (searchPartShowServiceD = iSearchService.D()) != null) {
            if (context != null) {
                fragmentActivityTryAsFragmentActivity2 = ObjectExtKt.tryAsFragmentActivity(context);
            }
            if (searchPartShowServiceD.isSearchPartShowFinished(fragmentActivityTryAsFragmentActivity2)) {
                CrashlyticsWrapper.log("pine_logcat", "拦截搜索七分屏退出轮播");
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager
    public final void LJJLIIIIJ(String str, Aweme aweme, IPlayerManager iPlayerManager, Surface surface) {
        OnUIPlayListener onUIPlayListener;
        if (str == null) {
            return;
        }
        LIZIZ.put(str, aweme);
        if (iPlayerManager == null) {
            LIZJ.put(str, C1690690tzM.LIZJ());
            LJII.put(str, Boolean.FALSE);
        } else {
            LIZJ.put(str, iPlayerManager);
            LJII.put(str, Boolean.TRUE);
        }
        int i = 1;
        if (!Intrinsics.areEqual(LJII.get(str), Boolean.FALSE) && (iPlayerManager == null || !iPlayerManager.isPlaying())) {
            i = 0;
        }
        HashMap<String, OnUIPlayListener> map = LJFF;
        if (iPlayerManager != null) {
            onUIPlayListener = iPlayerManager.getOnUIPlayListener();
        } else {
            onUIPlayListener = null;
        }
        map.put(str, onUIPlayListener);
        LIZLLL.put(str, Integer.valueOf(i));
        LJI.put(str, surface);
    }
}
