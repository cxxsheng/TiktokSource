package X;

import android.util.LruCache;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.ProfileListSwipeBackAnimExp;
import com.ss.android.ugc.aweme.experiment.ProfileListSwipeBackMonitorSwitch;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.swipe.DragSwipeServiceImpl;
import com.ss.android.ugc.aweme.swipe.IDragSwipeService;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19452410wp {
    public static final C19452410wp LIZ = new C19452410wp();
    public static final Map<Integer, C1023020ccT> LIZIZ = new LinkedHashMap();

    public static boolean LIZIZ() {
        IDragSwipeService iDragSwipeServiceLIZIZ;
        if (!((Boolean) ProfileListSwipeBackAnimExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDragSwipeService.class, false);
        if (serviceFromMap != null) {
            iDragSwipeServiceLIZIZ = (IDragSwipeService) serviceFromMap;
        } else {
            iDragSwipeServiceLIZIZ = DragSwipeServiceImpl.LIZIZ();
        }
        if (!iDragSwipeServiceLIZIZ.isSupport()) {
            return false;
        }
        return true;
    }

    public static void LIZ(C880910YaM event, final Fragment fragment, final RecyclerView listView, boolean z, Function1 findScrollPos) {
        final String str;
        final int iIntValue;
        C1DXR c1dxr;
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(listView, "listView");
        Intrinsics.checkNotNullParameter(findScrollPos, "findScrollPos");
        int i = event.LIZ;
        if (i == ISwipeBackListener.SwipeState.START.ordinal()) {
            if (ProfileListSwipeBackMonitorSwitch.LIZ()) {
                Map<Integer, C1023020ccT> map = LIZIZ;
                C1023020ccT c1023020ccT = (C1023020ccT) ((LinkedHashMap) map).get(Integer.valueOf(fragment.hashCode()));
                if (c1023020ccT != null) {
                    C1023040ccV c1023040ccV = new C1023040ccV(c1023020ccT.LIZ);
                    c1023040ccV.LJFF = c1023020ccT;
                    c1023020ccT.LIZIZ = c1023040ccV;
                    c1023040ccV.LIZIZ();
                } else {
                    C1023020ccT c1023020ccT2 = new C1023020ccT();
                    c1023020ccT2.LIZIZ.LIZIZ();
                    map.put(Integer.valueOf(fragment.hashCode()), c1023020ccT2);
                }
            }
            final String str2 = event.LIZJ;
            if (str2 != null && (str = event.LIZLLL) != null && !Intrinsics.areEqual(str2, str) && (iIntValue = ((Number) findScrollPos.invoke(str2)).intValue()) >= 0) {
                if (listView.getLayoutManager() instanceof C0M4D) {
                    C2261691DXo.LIZ.getClass();
                    if (C2261691DXo.LJIILLIIL(listView, iIntValue)) {
                        EventBusWrapper.post(new C10QY(z));
                        C0M4D c0m4d = (C0M4D) listView.getLayoutManager();
                        if (c0m4d != null) {
                            c0m4d.scrollToPositionWithOffset(iIntValue, 0);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(listView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10wq
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                C1DXR c1dxr2;
                                SmartImageView smartImageView2;
                                try {
                                    C19452410wp c19452410wp = C19452410wp.LIZ;
                                    Fragment fragment2 = fragment;
                                    c19452410wp.getClass();
                                    if (ProfileListSwipeBackMonitorSwitch.LIZ()) {
                                        C1023020ccT c1023020ccT3 = (C1023020ccT) ((LinkedHashMap) C19452410wp.LIZIZ).get(Integer.valueOf(fragment2.hashCode()));
                                        if (c1023020ccT3 != null) {
                                            c1023020ccT3.LIZIZ.LIZ(null, "on_layout_finish");
                                        }
                                    }
                                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = listView.findViewHolderForAdapterPosition(iIntValue);
                                    if ((viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) && (c1dxr2 = (C1DXR) ((ProfileAwemeHolder) viewHolderFindViewHolderForAdapterPosition).h2(C1DXR.class)) != null && (smartImageView2 = c1dxr2.LJIIIIZZ) != null) {
                                        C0WV2 c0wv2 = new C0WV2(smartImageView2);
                                        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                                        SlidesStaggerScaleAnimStore.LJII(str, str2, smartImageView2, false, false, c0wv2);
                                    }
                                } finally {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(listView.getViewTreeObserver(), this);
                                }
                            }
                        });
                        return;
                    }
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = listView.findViewHolderForAdapterPosition(iIntValue);
                if (!(viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) || (c1dxr = (C1DXR) ((AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition).h2(C1DXR.class)) == null || (smartImageView = c1dxr.LJIIIIZZ) == null) {
                    return;
                }
                SlidesStaggerScaleAnimStore.LJII(str, str2, smartImageView, false, false, new C0WV2(smartImageView));
                return;
            }
            return;
        }
        if (i != ISwipeBackListener.SwipeState.DRAGGING.ordinal() || !ProfileListSwipeBackMonitorSwitch.LIZ()) {
            return;
        }
        C1023020ccT c1023020ccT3 = (C1023020ccT) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(fragment.hashCode()));
        if (c1023020ccT3 == null) {
            return;
        }
        c1023020ccT3.LIZIZ.LIZJ();
    }
}
