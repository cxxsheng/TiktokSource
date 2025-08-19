package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.bar.skin.SkinManagerType;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabBarConfigSettings;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14HN, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14HN implements InterfaceC20281814Hl {
    public LayerDrawable LIZ;
    public LayerDrawable LIZIZ;
    public HashMap<String, Bitmap> LIZJ;
    public HashMap<String, Bitmap> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final CopyOnWriteArrayList<C14FI> LJI = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC20281814Hl
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LIZJ(boolean z, boolean z2) {
        return false;
    }

    @Override // X.InterfaceC20281814Hl
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC20281814Hl
    public final Drawable LJFF(int i, HashMap<String, Bitmap> map) {
        return null;
    }

    @Override // X.InterfaceC20281814Hl
    public final void LJII() {
    }

    @Override // X.InterfaceC20281814Hl
    public final SkinManagerType getType() {
        return SkinManagerType.NEW;
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LIZIZ() {
        return LJIIIIZZ(false);
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LJI() {
        String strCurrentShowTab;
        boolean z;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        String strCurrentSelectTab = null;
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(strCurrentShowTab, "homepage_home");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentBottomTab:");
        sb.append(strCurrentShowTab);
        sb.append(", isCurrentInMainTab:");
        sb.append(zAreEqual);
        ALog.d("HomepageBottomSkinNew", StringBuilderCache.release(sb));
        if (HomepageTabBarConfigSettings.LJ() && !zAreEqual) {
            return true;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
        }
        if (zAreEqual && (Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot") || Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot_container"))) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("currentTopTab:");
        sb2.append(strCurrentSelectTab);
        sb2.append(", isCurrentInRecommendTab:");
        sb2.append(z);
        ALog.d("HomepageBottomSkinNew", StringBuilderCache.release(sb2));
        if (HomepageTabBarConfigSettings.LJFF() && !z) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LJIIIIZZ(boolean z) {
        if (HomepageTabBarConfigSettings.LIZJ() && HomepageTabBarConfigSettings.LIZIZ().LJII()) {
            return true;
        }
        return false;
    }

    public final void LJIIJ(boolean z) {
        String str;
        if (this.LJ) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("status", str);
        linkedHashMap.put("is_from_hamb", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_skin_switch_new", linkedHashMap, "com.ss.android.ugc.aweme.homepage.skin.HomepageBottomSkinManagerNew", "com.ss.android.ugc.aweme.homepage.skin.HomepageBottomSkinManagerNew", "monitor", "(Z)V", "0");
        this.LJ = true;
    }

    @Override // X.InterfaceC20281814Hl
    public final void LJ(C14FI listener) {
        String strLIZLLL;
        String strLJ;
        boolean z;
        String strLIZLLL2;
        String strLJ2;
        LayerDrawable layerDrawable;
        HashMap<String, Bitmap> map;
        HashMap<String, Bitmap> map2;
        Intrinsics.checkNotNullParameter(listener, "listener");
        LayerDrawable layerDrawable2 = this.LIZ;
        if (layerDrawable2 != null && (layerDrawable = this.LIZIZ) != null && (map = this.LIZJ) != null && (map2 = this.LIZLLL) != null) {
            listener.LIZ(layerDrawable2, layerDrawable, map, map2);
            return;
        }
        this.LJI.add(listener);
        if (!HomepageTabBarConfigSettings.LIZJ()) {
            return;
        }
        if (!HomepageTabBarConfigSettings.LIZIZ().LJII()) {
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append("HomepageBottomSkinNew");
            sb.append("]loadDrawables >>> config is not valid.");
            c2207811BMi.LIZLLL("BottomSkin", StringBuilderCache.release(sb));
            new Throwable("config is not valid.");
            listener.onFailed();
            this.LJI.clear();
            return;
        }
        String channel = HomepageTabBarConfigSettings.LIZ();
        String str = "";
        if (!HomepageTabBarConfigSettings.LIZIZ().LIZIZ() || (strLIZLLL = HomepageTabBarConfigSettings.LIZIZ().LIZLLL()) == null) {
            strLIZLLL = "";
        }
        if (!HomepageTabBarConfigSettings.LIZIZ().LIZIZ() || (strLJ = HomepageTabBarConfigSettings.LIZIZ().LJ()) == null) {
            strLJ = "";
        }
        Intrinsics.checkNotNullParameter(channel, "channel");
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C14HO.LIZ(strLIZLLL, "bg.png"), C14HO.LIZ(strLIZLLL, "left.png"), C14HO.LIZ(strLIZLLL, "right.png"), C14HO.LIZ(strLJ, "bg.png"), C14HO.LIZ(strLJ, "left.png"), C14HO.LIZ(strLJ, "right.png")});
        boolean zCheckIsExists = GeckoUtils.checkIsExists(channel);
        C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[HomepageBottomSkinRes]channel(");
        sb2.append(channel);
        sb2.append(") exist: ");
        sb2.append(zCheckIsExists);
        c2207811BMi2.LIZLLL("BottomSkin", StringBuilderCache.release(sb2));
        if (!zCheckIsExists) {
            z = false;
        } else {
            Iterator it = listListOf.iterator();
            z = true;
            while (it.hasNext()) {
                String strLIZLLL3 = C14HO.LIZLLL(channel, (String) it.next());
                if (!FileUtils.LIZ(strLIZLLL3)) {
                    C2207811BMi c2207811BMi3 = C2207811BMi.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[HomepageBottomSkinRes] ");
                    sb3.append(strLIZLLL3);
                    sb3.append(" not exist");
                    c2207811BMi3.LIZ("BottomSkin", StringBuilderCache.release(sb3));
                    z = false;
                }
            }
            C2207811BMi c2207811BMi4 = C2207811BMi.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[HomepageBottomSkinRes]channel(");
            sb4.append(channel);
            sb4.append(") all file exist:");
            sb4.append(z);
            c2207811BMi4.LIZLLL("BottomSkin", StringBuilderCache.release(sb4));
        }
        C2207811BMi c2207811BMi5 = C2207811BMi.LIZIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[HomepageBottomSkinRes]isResExist >>> ");
        sb5.append(z);
        c2207811BMi5.LIZLLL("BottomSkin", StringBuilderCache.release(sb5));
        if (!z) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append('[');
            sb6.append("HomepageBottomSkinNew");
            sb6.append("]res not exit.");
            c2207811BMi5.LIZLLL("BottomSkin", StringBuilderCache.release(sb6));
            return;
        }
        String strLIZ = HomepageTabBarConfigSettings.LIZ();
        if (!HomepageTabBarConfigSettings.LIZIZ().LIZIZ() || (strLIZLLL2 = HomepageTabBarConfigSettings.LIZIZ().LIZLLL()) == null) {
            strLIZLLL2 = "";
        }
        Map<String, String> mapLIZIZ = C14HO.LIZIZ(strLIZ, strLIZLLL2);
        String strLIZ2 = HomepageTabBarConfigSettings.LIZ();
        if (HomepageTabBarConfigSettings.LIZIZ().LIZIZ() && (strLJ2 = HomepageTabBarConfigSettings.LIZIZ().LJ()) != null) {
            str = strLJ2;
        }
        Map<String, String> mapLIZIZ2 = C14HO.LIZIZ(strLIZ2, str);
        if (mapLIZIZ != null && mapLIZIZ.size() >= 3 && mapLIZIZ2 != null && mapLIZIZ2.size() >= 3) {
            if (this.LJFF) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append('[');
                sb7.append("HomepageBottomSkinNew");
                sb7.append("]isLoading");
                c2207811BMi5.LIZLLL("BottomSkin", StringBuilderCache.release(sb7));
                return;
            }
            this.LJFF = true;
            LJIIIZ(mapLIZIZ, false);
            LJIIIZ(mapLIZIZ2, true);
            return;
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append('[');
        sb8.append("HomepageBottomSkinNew");
        sb8.append("]images is null");
        c2207811BMi5.LIZLLL("BottomSkin", StringBuilderCache.release(sb8));
    }

    public final void LJIIIZ(Map<String, String> map, final boolean z) {
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append("HomepageBottomSkinNew");
        sb.append("]loadDrawables >>> isLight:");
        sb.append(z);
        sb.append(", url : ");
        sb.append(map);
        c2207811BMi.LIZLLL("BottomSkin", StringBuilderCache.release(sb));
        final HashMap map2 = new HashMap();
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            final String str = (String) entry.getKey();
            final String str2 = (String) entry.getValue();
            Lighten.load(new File(str2)).loadBitmap(new DummyImageLoadListener() { // from class: X.14HL
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append("HomepageBottomSkinNew");
                    sb2.append("]url load failed:");
                    sb2.append(str2);
                    sb2.append(", isLight: ");
                    sb2.append(z);
                    sb2.append(", msg: ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb2.append(message);
                    c2207811BMi2.LIZ("BottomSkin", StringBuilderCache.release(sb2));
                    this.LJI.clear();
                    this.LJIIJ(false);
                    C14HN c14hn = this;
                    c14hn.LIZ = null;
                    c14hn.LIZIZ = null;
                    c14hn.LIZJ = null;
                    c14hn.LIZLLL = null;
                    c14hn.LJFF = false;
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    float f;
                    float f2;
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append("HomepageBottomSkinNew");
                    sb2.append("]onComplete:");
                    sb2.append(str2);
                    sb2.append(", key:");
                    sb2.append(str);
                    sb2.append(", isLight: ");
                    sb2.append(z);
                    c2207811BMi2.LIZLLL("BottomSkin", StringBuilderCache.release(sb2));
                    if (bitmap != null) {
                        map2.put(str, bitmap);
                        C14HN c14hn = this;
                        HashMap<String, Bitmap> map3 = map2;
                        boolean z2 = z;
                        c14hn.getClass();
                        if (map3.size() != 3) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append('[');
                            sb3.append("HomepageBottomSkinNew");
                            sb3.append("]checkDrawables return, currentSize:");
                            sb3.append(map3.size());
                            sb3.append(", targetSize:3, isLight: ");
                            sb3.append(z2);
                            c2207811BMi2.LIZLLL("BottomSkin", StringBuilderCache.release(sb3));
                            return;
                        }
                        Bitmap bitmap2 = map3.get("bg");
                        if (bitmap2 == null) {
                            return;
                        }
                        C1675120taF c1675120taF = new C1675120taF(bitmap2);
                        Bitmap bitmap3 = map3.get("left");
                        if (bitmap3 == null) {
                            return;
                        }
                        C1675120taF c1675120taF2 = new C1675120taF(bitmap3);
                        Bitmap bitmap4 = map3.get("right");
                        if (bitmap4 == null) {
                            return;
                        }
                        LayerDrawable layerDrawable = new LayerDrawable(new C1675120taF[]{c1675120taF, c1675120taF2, new C1675120taF(bitmap4)});
                        int i = C14HE.LJIIL;
                        C14HE c14he = C920003bv.LIZ;
                        Boolean bool = Boolean.TRUE;
                        c14he.getClass();
                        int iDp2px = UnitUtils.dp2px(C14HE.LJIIIIZZ(bool));
                        layerDrawable.setLayerGravity(1, 8388611);
                        int width = bitmap3.getWidth();
                        int height = bitmap3.getHeight();
                        if (height <= 0) {
                            f = 0.0f;
                        } else {
                            f = width * (iDp2px / height);
                        }
                        int i2 = (int) f;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append('[');
                        sb4.append("HomepageBottomSkinNew");
                        sb4.append("]left width: ");
                        sb4.append(i2);
                        sb4.append(", height: ");
                        sb4.append(iDp2px);
                        String strRelease = StringBuilderCache.release(sb4);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            PLog.LJFF("BottomSkin", strRelease);
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append('[');
                        sb5.append("HomepageBottomSkinNew");
                        sb5.append("]left width: ");
                        sb5.append(bitmap3.getHeight());
                        sb5.append(", height: ");
                        sb5.append(bitmap3.getWidth());
                        String strRelease2 = StringBuilderCache.release(sb5);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            PLog.LJFF("BottomSkin", strRelease2);
                        }
                        layerDrawable.setLayerHeight(1, iDp2px);
                        layerDrawable.setLayerWidth(1, i2);
                        layerDrawable.setLayerGravity(2, 8388613);
                        int width2 = bitmap4.getWidth();
                        int height2 = bitmap4.getHeight();
                        if (height2 <= 0) {
                            f2 = 0.0f;
                        } else {
                            f2 = width2 * (iDp2px / height2);
                        }
                        int i3 = (int) f2;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append('[');
                        sb6.append("HomepageBottomSkinNew");
                        sb6.append("]right width: ");
                        sb6.append(i3);
                        sb6.append(", height: ");
                        sb6.append(iDp2px);
                        String strRelease3 = StringBuilderCache.release(sb6);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            PLog.LJFF("BottomSkin", strRelease3);
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append('[');
                        sb7.append("HomepageBottomSkinNew");
                        sb7.append("]right width: ");
                        sb7.append(bitmap4.getHeight());
                        sb7.append(", height: ");
                        sb7.append(bitmap4.getWidth());
                        String strRelease4 = StringBuilderCache.release(sb7);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            PLog.LJFF("BottomSkin", strRelease4);
                        }
                        layerDrawable.setLayerHeight(2, iDp2px);
                        layerDrawable.setLayerWidth(2, i3);
                        if (z2) {
                            c14hn.LIZJ = map3;
                            c14hn.LIZ = layerDrawable;
                        } else {
                            c14hn.LIZLLL = map3;
                            c14hn.LIZIZ = layerDrawable;
                        }
                        if (c14hn.LIZJ == null || c14hn.LIZLLL == null) {
                            return;
                        }
                        Iterator<C14FI> it2 = c14hn.LJI.iterator();
                        while (it2.hasNext()) {
                            C14FI next = it2.next();
                            if (next != null) {
                                next.LIZ(c14hn.LIZ, c14hn.LIZIZ, c14hn.LIZJ, c14hn.LIZLLL);
                            } else {
                                C2207811BMi c2207811BMi3 = C2207811BMi.LIZIZ;
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append('[');
                                sb8.append("HomepageBottomSkinNew");
                                sb8.append("]listener is null");
                                c2207811BMi3.LIZLLL("BottomSkin", StringBuilderCache.release(sb8));
                            }
                        }
                        c14hn.LIZ = null;
                        c14hn.LIZIZ = null;
                        c14hn.LIZJ = null;
                        c14hn.LIZLLL = null;
                        c14hn.LJIIJ(true);
                        c14hn.LJI.clear();
                        C2207811BMi c2207811BMi4 = C2207811BMi.LIZIZ;
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append('[');
                        sb9.append("HomepageBottomSkinNew");
                        sb9.append("]clear");
                        c2207811BMi4.LIZLLL("BottomSkin", StringBuilderCache.release(sb9));
                        c14hn.LJFF = false;
                        return;
                    }
                    this.LJI.clear();
                }
            });
        }
    }
}
