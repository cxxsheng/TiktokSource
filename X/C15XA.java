package X;

import O.O;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.player.api.IPlayerLayerFactoryService;
import com.ss.android.ugc.aweme.poi.player.entity.PoiMediaScene;
import com.ss.android.ugc.aweme.poi.player.entity.PoiMediaStyle;
import com.ss.android.ugc.aweme.poi.player.entity.PoiPlayActionType;
import com.ss.android.ugc.aweme.poi.player.impl.PlayerLayerFactoryServiceImpl;
import com.ss.android.ugc.aweme.poi.player.ui.PoiDetailPlayerActivity;
import com.ss.android.ugc.aweme.poi.player.ui.VerticalOverScrollLayout;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.PoiVerticalPagerIndicator;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.15XA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15XA extends Fragment implements SceneInterface {
    public static final /* synthetic */ int D = 0;
    public View A;
    public int c;
    public int d;
    public C15XE e;
    public RelativeLayout f;
    public SmartImageView g;
    public VerticalOverScrollLayout h;
    public DmtTextView j;
    public ViewPager2 k;
    public PoiVerticalPagerIndicator l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f4193m;
    public RecyclerView n;
    public C15XB o;
    public int p;
    public C15XN q;
    public C15XH r;
    public C15XH s;

    /* renamed from: t, reason: collision with root package name */
    public C15XH f4194t;
    public boolean u;
    public String w;
    public ViewStub x;
    public View y;
    public ViewStub z;
    public final Map<String, String> v = new LinkedHashMap();
    public boolean B = true;
    public final C15X7 C = new ViewPager2.OnPageChangeCallback() { // from class: X.15X7
        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageScrollStateChanged(int i) {
            int size;
            String strLIZIZ;
            String strLIZLLL;
            String strLIZJ;
            C15XF c15xfLIZLLL;
            List<C15X9> listLIZLLL;
            C15X9 c15x9;
            JsonObject jsonObjectLJ;
            C15XF c15xfLIZLLL2;
            List<C15X9> listLIZLLL2;
            C15X9 c15x92;
            C20577015Wz c20577015WzLIZLLL;
            String strLJFF;
            C15XF c15xfLIZLLL3;
            List<C15X9> listLIZLLL3;
            C15X9 c15x93;
            C20577015Wz c20577015WzLIZLLL2;
            C15XF c15xfLIZLLL4;
            List<C15X9> listLIZLLL4;
            C15X9 c15x94;
            C20577015Wz c20577015WzLIZLLL3;
            C15XF c15xfLIZLLL5;
            List<C15X9> listLIZLLL5;
            C15X9 c15x95;
            C20577015Wz c20577015WzLIZLLL4;
            C15XF c15xfLIZLLL6;
            List<C15X9> listLIZLLL6;
            if (i != 0) {
                if (i == 2) {
                    C15XA c15xa = this.a;
                    c15xa.c = c15xa.d;
                    return;
                }
                return;
            }
            C15XA c15xa2 = this.a;
            int i2 = c15xa2.c;
            int i3 = c15xa2.d;
            C15XE c15xe = c15xa2.e;
            if (c15xe != null && (c15xfLIZLLL6 = c15xe.LIZLLL()) != null && (listLIZLLL6 = c15xfLIZLLL6.LIZLLL()) != null) {
                size = listLIZLLL6.size();
            } else {
                size = 0;
            }
            if (i2 < 0 || i2 >= size || i3 < 0 || i3 >= size) {
                return;
            }
            c15xa2.wV();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(c15xa2.v);
            C15XE c15xe2 = c15xa2.e;
            String str = "";
            if (c15xe2 == null || (c15xfLIZLLL5 = c15xe2.LIZLLL()) == null || (listLIZLLL5 = c15xfLIZLLL5.LIZLLL()) == null || (c15x95 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL5, i3)) == null || (c20577015WzLIZLLL4 = c15x95.LIZLLL()) == null || (strLIZIZ = c20577015WzLIZLLL4.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            linkedHashMap.put("author_id", strLIZIZ);
            C15XE c15xe3 = c15xa2.e;
            if (c15xe3 == null || (c15xfLIZLLL4 = c15xe3.LIZLLL()) == null || (listLIZLLL4 = c15xfLIZLLL4.LIZLLL()) == null || (c15x94 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL4, i3)) == null || (c20577015WzLIZLLL3 = c15x94.LIZLLL()) == null || (strLIZLLL = c20577015WzLIZLLL3.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            linkedHashMap.put("group_id", strLIZLLL);
            linkedHashMap.put("from_type", c15xa2.vV(i2));
            linkedHashMap.put("from_index", String.valueOf(i2 + 1));
            linkedHashMap.put("to_type", c15xa2.vV(i3));
            linkedHashMap.put("to_index", String.valueOf(i3 + 1));
            C15XE c15xe4 = c15xa2.e;
            if (c15xe4 == null || (c15xfLIZLLL3 = c15xe4.LIZLLL()) == null || (listLIZLLL3 = c15xfLIZLLL3.LIZLLL()) == null || (c15x93 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL3, i3)) == null || (c20577015WzLIZLLL2 = c15x93.LIZLLL()) == null || (strLIZJ = c20577015WzLIZLLL2.LIZJ()) == null) {
                strLIZJ = "";
            }
            linkedHashMap.put("create_source", strLIZJ);
            C15XE c15xe5 = c15xa2.e;
            if (c15xe5 != null && (c15xfLIZLLL2 = c15xe5.LIZLLL()) != null && (listLIZLLL2 = c15xfLIZLLL2.LIZLLL()) != null && (c15x92 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL2, i3)) != null && (c20577015WzLIZLLL = c15x92.LIZLLL()) != null && (strLJFF = c20577015WzLIZLLL.LJFF()) != null) {
                str = strLJFF;
            }
            linkedHashMap.put("update_source", str);
            C15XE c15xe6 = c15xa2.e;
            if (c15xe6 != null && (c15xfLIZLLL = c15xe6.LIZLLL()) != null && (listLIZLLL = c15xfLIZLLL.LIZLLL()) != null && (c15x9 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL, i3)) != null && (jsonObjectLJ = c15x9.LJ()) != null) {
                C15X5.LIZ.getClass();
                C15X5.LIZ(jsonObjectLJ, linkedHashMap, null);
            }
            C15XE c15xe7 = c15xa2.e;
            if (c15xe7 != null && c15xe7.LJ() == PoiMediaScene.SCENE_REC_FOOD.getScene()) {
                C1002310c54.LIZJ("slide_recommend_dish_detail", linkedHashMap);
            }
            C1002310c54.LIZJ("slide_inner_poi_detail", linkedHashMap);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i) {
            C15XE c15xe;
            C15XF c15xfLIZLLL;
            List<C15X9> listLIZLLL;
            C20577015Wz c20577015WzLIZLLL;
            String strLIZIZ;
            String strLIZLLL;
            String str;
            String strLIZJ;
            C15XF c15xfLIZLLL2;
            List<C15X9> listLIZLLL2;
            C15X9 c15x9;
            JsonObject jsonObjectLJ;
            C15XF c15xfLIZLLL3;
            List<C15X9> listLIZLLL3;
            C15X9 c15x92;
            C20577015Wz c20577015WzLIZLLL2;
            String strLJFF;
            C15XF c15xfLIZLLL4;
            List<C15X9> listLIZLLL4;
            C15X9 c15x93;
            C20577015Wz c20577015WzLIZLLL3;
            C15XF c15xfLIZLLL5;
            List<C15X9> listLIZLLL5;
            C15X9 c15x94;
            C15XF c15xfLIZLLL6;
            List<C15X9> listLIZLLL6;
            C15X9 c15x95;
            C0G00 c0g00LIZIZ;
            C15XF c15xfLIZLLL7;
            String strLIZ;
            C0G00 c0g00LIZJ;
            C15XF c15xfLIZLLL8;
            String strLIZIZ2;
            boolean z;
            PoiDetailPlayerActivity poiDetailPlayerActivity;
            FragmentActivity activity = this.a.getActivity();
            if ((activity instanceof PoiDetailPlayerActivity) && (poiDetailPlayerActivity = (PoiDetailPlayerActivity) activity) != null) {
                poiDetailPlayerActivity.d.add(Integer.valueOf(i));
            }
            C15XA c15xa = this.a;
            if (c15xa.d != i) {
                View view = c15xa.y;
                if (view != null && view.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    View view2 = this.a.y;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    Keva repo = Keva.getRepo("poi_repo");
                    if (repo != null) {
                        repo.storeBoolean("keva_key_poi_player_guide", true);
                    }
                }
                View view3 = this.a.A;
                if (view3 != null && view3.getVisibility() == 0) {
                    View view4 = this.a.A;
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                    Keva repo2 = Keva.getRepo("poi_repo");
                    if (repo2 != null) {
                        repo2.storeBoolean("keva_key_poi_vr_model_guide", true);
                    }
                }
            }
            C15XA c15xa2 = this.a;
            c15xa2.d = i;
            c15xa2.xV(i);
            C15XA c15xa3 = this.a;
            if (c15xa3.B) {
                c15xa3.zV(c15xa3.d, PoiPlayActionType.AUTO_PLAY);
                this.a.B = false;
            } else {
                c15xa3.zV(c15xa3.d, PoiPlayActionType.SLIDE);
            }
            C15XE c15xe2 = this.a.e;
            if (c15xe2 != null && (c15xfLIZLLL6 = c15xe2.LIZLLL()) != null && (listLIZLLL6 = c15xfLIZLLL6.LIZLLL()) != null && (c15x95 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL6, i)) != null) {
                C15XA c15xa4 = this.a;
                C15XH c15xh = c15xa4.r;
                if (c15xh != null) {
                    c15xh.LIZIZ(c15x95);
                }
                C15XH c15xh2 = c15xa4.f4194t;
                if (c15xh2 != null) {
                    c15xh2.LIZIZ(c15x95);
                    C15XE c15xe3 = c15xa4.e;
                    if (c15xe3 != null && (c15xfLIZLLL8 = c15xe3.LIZLLL()) != null && (c0g00LIZJ = c15xfLIZLLL8.LIZJ()) != null) {
                        C14QA c14qaLIZJ = c15x95.LIZJ();
                        if (c14qaLIZJ != null && (strLIZIZ2 = c14qaLIZJ.LIZIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZIZ2)) {
                            JsonObject jsonObjectLIZ = c0g00LIZJ.LIZ();
                            if (jsonObjectLIZ != null) {
                                jsonObjectLIZ.remove("raw_data");
                            }
                            JsonObject jsonObjectLIZ2 = c0g00LIZJ.LIZ();
                            if (jsonObjectLIZ2 != null) {
                                jsonObjectLIZ2.addProperty("raw_data", strLIZIZ2);
                            }
                        }
                    } else {
                        c0g00LIZJ = null;
                    }
                    c15xh2.LIZ(c0g00LIZJ);
                }
                C15XH c15xh3 = c15xa4.s;
                if (c15xh3 != null) {
                    c15xh3.LIZIZ(c15x95);
                    C15XE c15xe4 = c15xa4.e;
                    if (c15xe4 != null && (c15xfLIZLLL7 = c15xe4.LIZLLL()) != null && (c0g00LIZIZ = c15xfLIZLLL7.LIZIZ()) != null) {
                        C14QA c14qaLIZJ2 = c15x95.LIZJ();
                        if (c14qaLIZJ2 != null && (strLIZ = c14qaLIZJ2.LIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                            JsonObject jsonObjectLIZ3 = c0g00LIZIZ.LIZ();
                            if (jsonObjectLIZ3 != null) {
                                jsonObjectLIZ3.remove("raw_data");
                            }
                            JsonObject jsonObjectLIZ4 = c0g00LIZIZ.LIZ();
                            if (jsonObjectLIZ4 != null) {
                                jsonObjectLIZ4.addProperty("raw_data", strLIZ);
                            }
                        }
                    } else {
                        c0g00LIZIZ = null;
                    }
                    c15xh3.LIZ(c0g00LIZIZ);
                }
            }
            C15XA c15xa5 = this.a;
            if (i >= 0 && (c15xe = c15xa5.e) != null && (c15xfLIZLLL = c15xe.LIZLLL()) != null && (listLIZLLL = c15xfLIZLLL.LIZLLL()) != null && i < listLIZLLL.size()) {
                c15xa5.wV();
                C15XE c15xe5 = c15xa5.e;
                if (c15xe5 != null && (c15xfLIZLLL5 = c15xe5.LIZLLL()) != null && (listLIZLLL5 = c15xfLIZLLL5.LIZLLL()) != null && (c15x94 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL5, i)) != null) {
                    c20577015WzLIZLLL = c15x94.LIZLLL();
                } else {
                    c20577015WzLIZLLL = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str2 = "";
                if (c20577015WzLIZLLL == null || (strLIZIZ = c20577015WzLIZLLL.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                linkedHashMap.put("author_id", strLIZIZ);
                if (c20577015WzLIZLLL == null || (strLIZLLL = c20577015WzLIZLLL.LIZLLL()) == null) {
                    strLIZLLL = "";
                }
                linkedHashMap.put("group_id", strLIZLLL);
                linkedHashMap.putAll(c15xa5.v);
                linkedHashMap.put("type", c15xa5.vV(i));
                int i2 = i + 1;
                linkedHashMap.put("index", String.valueOf(i2));
                C15X5.LIZ.getClass();
                if (C15X5.LIZIZ(c20577015WzLIZLLL)) {
                    str = "pictures";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                linkedHashMap.put("content_type", str);
                linkedHashMap.put("rank_index", String.valueOf(i2));
                C15XE c15xe6 = c15xa5.e;
                if (c15xe6 == null || (c15xfLIZLLL4 = c15xe6.LIZLLL()) == null || (listLIZLLL4 = c15xfLIZLLL4.LIZLLL()) == null || (c15x93 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL4, i)) == null || (c20577015WzLIZLLL3 = c15x93.LIZLLL()) == null || (strLIZJ = c20577015WzLIZLLL3.LIZJ()) == null) {
                    strLIZJ = "";
                }
                linkedHashMap.put("create_source", strLIZJ);
                C15XE c15xe7 = c15xa5.e;
                if (c15xe7 != null && (c15xfLIZLLL3 = c15xe7.LIZLLL()) != null && (listLIZLLL3 = c15xfLIZLLL3.LIZLLL()) != null && (c15x92 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL3, i)) != null && (c20577015WzLIZLLL2 = c15x92.LIZLLL()) != null && (strLJFF = c20577015WzLIZLLL2.LJFF()) != null) {
                    str2 = strLJFF;
                }
                linkedHashMap.put("update_source", str2);
                C15XE c15xe8 = c15xa5.e;
                if (c15xe8 != null && (c15xfLIZLLL2 = c15xe8.LIZLLL()) != null && (listLIZLLL2 = c15xfLIZLLL2.LIZLLL()) != null && (c15x9 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL2, i)) != null && (jsonObjectLJ = c15x9.LJ()) != null) {
                    C15X5.LIZ(jsonObjectLJ, linkedHashMap, null);
                }
                C15XE c15xe9 = c15xa5.e;
                if (c15xe9 != null && c15xe9.LJ() == PoiMediaScene.SCENE_REC_FOOD.getScene()) {
                    C1002310c54.LIZJ("recommend_dish_detail_show", linkedHashMap);
                }
                C1002310c54.LIZJ("show_inner_poi_detail", linkedHashMap);
                return;
            }
            c15xa5.getClass();
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/player/ui/PoiDetailPlayerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiDetailPlayerFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        xV(-1);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        zV(this.d, PoiPlayActionType.MANUAL_PLAY);
    }

    public final void wV() {
        JsonObject jsonObjectLJII;
        if (this.u) {
            return;
        }
        this.u = true;
        C15XE c15xe = this.e;
        if (c15xe != null && (jsonObjectLJII = c15xe.LJII()) != null) {
            C15X5 c15x5 = C15X5.LIZ;
            Map<String, String> map = this.v;
            c15x5.getClass();
            C15X5.LIZ(jsonObjectLJII, map, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C15XB c15xb = this.o;
        if (c15xb != null) {
            Iterator it = ((ArrayList) c15xb.c).iterator();
            while (it.hasNext()) {
                ((C15XK) it.next()).i2();
            }
            ((ArrayList) c15xb.c).clear();
        }
        C15XH c15xh = this.f4194t;
        if (c15xh != null) {
            c15xh.release();
        }
        C15XH c15xh2 = this.s;
        if (c15xh2 != null) {
            c15xh2.release();
        }
        ViewPager2 viewPager2 = this.k;
        if (viewPager2 != null) {
            viewPager2.unregisterOnPageChangeCallback(this.C);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1015870cQw.LJI(this, "a2552.b0966");
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onPoiFeedSyncDataEvent(C0LR8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        this.w = str;
        C15XH c15xh = this.f4194t;
        if (c15xh != null) {
            c15xh.LJIIIIZZ(str);
        }
        C15XH c15xh2 = this.s;
        if (c15xh2 != null) {
            c15xh2.LJIIIIZZ(this.w);
        }
        C15XB c15xb = this.o;
        if (c15xb != null) {
            c15xb.d = this.w;
            Iterator it = ((ArrayList) c15xb.c).iterator();
            while (it.hasNext()) {
                C15XK c15xk = (C15XK) it.next();
                String str2 = c15xb.d;
                C15XH c15xh3 = c15xk.a;
                if (c15xh3 != null) {
                    c15xh3.LJIIIIZZ(str2);
                }
            }
        }
    }

    public final void xV(int i) {
        RecyclerView.LayoutManager layoutManager;
        C15XC c15xc;
        RecyclerView recyclerView = this.n;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        int childCount = layoutManager.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            if (childAt != null) {
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(childAt);
                if ((childViewHolder instanceof C15XC) && (c15xc = (C15XC) childViewHolder) != null && c15xc.getAdapterPosition() != i) {
                    c15xc.d.LJIIJJI();
                    c15xc.d.getMControllerImg().setVisibility(8);
                }
            }
        }
    }

    public final String vV(int i) {
        C15XF c15xfLIZLLL;
        List<C15X9> listLIZLLL;
        C15X9 c15x9;
        C20577015Wz c20577015WzLIZLLL;
        C15XE c15xe = this.e;
        if (c15xe == null || (c15xfLIZLLL = c15xe.LIZLLL()) == null || (listLIZLLL = c15xfLIZLLL.LIZLLL()) == null || (c15x9 = (C15X9) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL, i)) == null || (c20577015WzLIZLLL = c15x9.LIZLLL()) == null) {
            return "other";
        }
        int iLJ = c20577015WzLIZLLL.LJ();
        C15X5.LIZ.getClass();
        if (iLJ == PoiMediaStyle.POI_MEDIA_STYLE_VIDEO.getStyle()) {
            return UGCMonitor.TYPE_VIDEO;
        }
        if (iLJ == PoiMediaStyle.POI_MEDIA_STYLE_PHOTOS.getStyle()) {
            return "pic";
        }
        if (iLJ != PoiMediaStyle.POI_MEDIA_VR_MODEL.getStyle()) {
            return "other";
        }
        return "model";
    }

    public static void uV(View view, final String str) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t7q);
        lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.0fs5
            @Override // com.airbnb.lottie.ImageAssetDelegate
            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                if (lottieImageAsset != null) {
                    try {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() == lottieImageAsset.getWidth() && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight() == lottieImageAsset.getHeight()) {
                                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                            }
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, lottieImageAsset.getWidth(), lottieImageAsset.getHeight(), false);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.res28.loc81", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log("PoiResLoadError", O.C("fetch bitmap fail: ", e.getMessage()));
                    }
                }
                return null;
            }
        });
        lottieAnimationView.setAnimation("poi_lottie_new_guide_swipe_up.json");
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.playAnimation();
    }

    public final void zV(int i, PoiPlayActionType actionType) {
        C15XC c15xc;
        RecyclerView recyclerView = this.n;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        if ((viewHolderFindViewHolderForAdapterPosition instanceof C15XC) && (c15xc = (C15XC) viewHolderFindViewHolderForAdapterPosition) != null) {
            if (c15xc.d != null) {
                C15XH c15xh = this.f4194t;
                if (c15xh != null) {
                    c15xh.LJI();
                }
                C15XH c15xh2 = this.s;
                if (c15xh2 != null) {
                    c15xh2.LJI();
                }
            }
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            c15xc.d.LJIIL(actionType);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        C15XQ c15xqLIZIZ;
        C0G00 c0g00LIZIZ;
        C15XG c15xgLIZJ;
        VerticalOverScrollLayout verticalOverScrollLayout;
        List<C15X9> listEmptyList;
        boolean z;
        Keva repo;
        Keva repo2;
        C20577015Wz c20577015WzLIZLLL;
        JsonObject jsonObjectLIZ;
        UrlModel urlModelLIZ;
        ViewPager2 viewPager2;
        List<C15X9> listLIZLLL;
        PoiDetailPlayerActivity poiDetailPlayerActivity;
        String strLIZLLL;
        C15XO c15xoLIZ;
        JsonObject jsonObjectLJII;
        JsonObject jsonObjectLIZ2;
        View viewCreateView;
        C15XF c15xfLIZLLL;
        JsonObject jsonObjectLJII2;
        JsonObject jsonObjectLIZ3;
        View viewCreateView2;
        IPlayerLayerFactoryService iPlayerLayerFactoryServiceLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewPager2 viewPager22 = this.k;
        if (viewPager22 != null) {
            viewPager22.setNestedScrollingEnabled(true);
        }
        VerticalOverScrollLayout verticalOverScrollLayout2 = this.h;
        if (verticalOverScrollLayout2 != null) {
            verticalOverScrollLayout2.setNestedScrollingEnabled(true);
        }
        VerticalOverScrollLayout verticalOverScrollLayout3 = this.h;
        if (verticalOverScrollLayout3 != null) {
            verticalOverScrollLayout3.setBottomOverScroll(true);
        }
        VerticalOverScrollLayout verticalOverScrollLayout4 = this.h;
        if (verticalOverScrollLayout4 != null) {
            verticalOverScrollLayout4.setListener(new InterfaceC1228440hxn() { // from class: X.15XP
                @Override // X.InterfaceC1228440hxn
                public final void LIZ() {
                }

                @Override // X.InterfaceC1228440hxn
                public final void LIZIZ(int i) {
                    DmtTextView dmtTextView;
                    if (i == 0) {
                        DmtTextView dmtTextView2 = this.LIZ.j;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(4);
                        }
                    } else {
                        DmtTextView dmtTextView3 = this.LIZ.j;
                        if ((dmtTextView3 == null || dmtTextView3.getVisibility() != 0) && (dmtTextView = this.LIZ.j) != null) {
                            dmtTextView.setVisibility(0);
                        }
                    }
                    C15XA c15xa = this.LIZ;
                    int i2 = c15xa.p - i;
                    c15xa.p = i;
                    DmtTextView dmtTextView4 = c15xa.j;
                    if (dmtTextView4 != null) {
                        dmtTextView4.offsetTopAndBottom(i2);
                    }
                }
            });
        }
        C15XE c15xe = this.e;
        if (c15xe != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayerLayerFactoryService.class, false);
                if (serviceFromMap != null) {
                    iPlayerLayerFactoryServiceLIZIZ = (IPlayerLayerFactoryService) serviceFromMap;
                } else {
                    iPlayerLayerFactoryServiceLIZIZ = PlayerLayerFactoryServiceImpl.LIZIZ();
                }
                this.q = iPlayerLayerFactoryServiceLIZIZ.LIZ(activity, c15xe.LJIIIIZZ());
            }
            C15XN c15xn = this.q;
            if (c15xn != null) {
                c15xqLIZIZ = c15xn.LIZIZ();
            } else {
                c15xqLIZIZ = null;
            }
            this.f4194t = c15xqLIZIZ;
            if (c15xqLIZIZ != null) {
                RelativeLayout relativeLayout = this.f;
                if (relativeLayout != null && (viewCreateView2 = c15xqLIZIZ.createView(relativeLayout)) != null) {
                    relativeLayout.addView(viewCreateView2);
                }
                C15XE c15xe2 = this.e;
                if (c15xe2 != null) {
                    c15xe2.LIZLLL();
                }
                C15XE c15xe3 = this.e;
                if (c15xe3 != null) {
                    jsonObjectLJII2 = c15xe3.LJII();
                } else {
                    jsonObjectLJII2 = null;
                }
                c15xqLIZIZ.LIZLLL(jsonObjectLJII2);
                C15XE c15xe4 = this.e;
                if (c15xe4 != null) {
                    jsonObjectLIZ3 = c15xe4.LIZ();
                } else {
                    jsonObjectLIZ3 = null;
                }
                c15xqLIZIZ.LJII(jsonObjectLIZ3);
            }
            C15XE c15xe5 = this.e;
            if (c15xe5 != null && (c15xfLIZLLL = c15xe5.LIZLLL()) != null) {
                c0g00LIZIZ = c15xfLIZLLL.LIZIZ();
            } else {
                c0g00LIZIZ = null;
            }
            if (c0g00LIZIZ != null) {
                C15XN c15xn2 = this.q;
                if (c15xn2 != null) {
                    c15xoLIZ = c15xn2.LIZ();
                } else {
                    c15xoLIZ = null;
                }
                this.s = c15xoLIZ;
                if (c15xoLIZ != null) {
                    FrameLayout frameLayout = this.f4193m;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(0);
                    }
                    FrameLayout frameLayout2 = this.f4193m;
                    if (frameLayout2 != null && (viewCreateView = c15xoLIZ.createView(frameLayout2)) != null) {
                        frameLayout2.addView(viewCreateView);
                    }
                    C15XE c15xe6 = this.e;
                    if (c15xe6 != null) {
                        c15xe6.LIZLLL();
                    }
                    C15XE c15xe7 = this.e;
                    if (c15xe7 != null) {
                        jsonObjectLJII = c15xe7.LJII();
                    } else {
                        jsonObjectLJII = null;
                    }
                    c15xoLIZ.LIZLLL(jsonObjectLJII);
                    C15XE c15xe8 = this.e;
                    if (c15xe8 != null) {
                        jsonObjectLIZ2 = c15xe8.LIZ();
                    } else {
                        jsonObjectLIZ2 = null;
                    }
                    c15xoLIZ.LJII(jsonObjectLIZ2);
                }
            } else {
                FrameLayout frameLayout3 = this.f4193m;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                }
            }
            C15XN c15xn3 = this.q;
            if (c15xn3 != null) {
                c15xgLIZJ = c15xn3.LIZJ();
            } else {
                c15xgLIZJ = null;
            }
            this.r = c15xgLIZJ;
            RelativeLayout relativeLayout2 = this.f;
            if (relativeLayout2 != null && c15xgLIZJ != null) {
                View viewCreateView3 = c15xgLIZJ.createView(relativeLayout2);
                if (viewCreateView3 != null) {
                    viewCreateView3.setFitsSystemWindows(true);
                    relativeLayout2.addView(viewCreateView3);
                }
                C15XE c15xe9 = this.e;
                if (c15xe9 != null) {
                    c15xe9.LIZLLL();
                }
            }
            this.o = new C15XB(c15xe, this.q);
            ViewPager2 viewPager23 = this.k;
            if (viewPager23 != null) {
                viewPager23.setOrientation(1);
            }
            ViewPager2 viewPager24 = this.k;
            if (viewPager24 != null) {
                viewPager24.setAdapter(this.o);
            }
            ViewPager2 viewPager25 = this.k;
            if (viewPager25 != null) {
                viewPager25.registerOnPageChangeCallback(this.C);
            }
            C15XE c15xe10 = this.e;
            if (c15xe10 != null) {
                this.d = c15xe10.LIZIZ();
                String strLIZJ = c15xe10.LIZJ();
                C15XF c15xfLIZLLL2 = c15xe10.LIZLLL();
                if (c15xfLIZLLL2 != null) {
                    listLIZLLL = c15xfLIZLLL2.LIZLLL();
                } else {
                    listLIZLLL = null;
                }
                if (!TextUtils.isEmpty(strLIZJ) && listLIZLLL != null) {
                    int size = listLIZLLL.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        C20577015Wz c20577015WzLIZLLL2 = listLIZLLL.get(i).LIZLLL();
                        if (c20577015WzLIZLLL2 != null) {
                            strLIZLLL = c20577015WzLIZLLL2.LIZLLL();
                        } else {
                            strLIZLLL = null;
                        }
                        if (TextUtils.equals(strLIZJ, strLIZLLL)) {
                            this.d = i;
                            break;
                        }
                        i++;
                    }
                }
                FragmentActivity activity2 = getActivity();
                if ((activity2 instanceof PoiDetailPlayerActivity) && (poiDetailPlayerActivity = (PoiDetailPlayerActivity) activity2) != null) {
                    poiDetailPlayerActivity.e = this.d;
                }
            }
            ViewPager2 viewPager26 = this.k;
            if (viewPager26 != null) {
                viewPager26.setCurrentItem(this.d, false);
            }
            if (this.d != 0 && (viewPager2 = this.k) != null) {
                TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: X.15X8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C15XA c15xa = this.a;
                        c15xa.zV(c15xa.d, PoiPlayActionType.AUTO_PLAY);
                    }
                });
            }
            if (c15xe.LJFF()) {
                PoiVerticalPagerIndicator poiVerticalPagerIndicator = this.l;
                if (poiVerticalPagerIndicator != null) {
                    poiVerticalPagerIndicator.setVisibility(0);
                }
                PoiVerticalPagerIndicator poiVerticalPagerIndicator2 = this.l;
                if (poiVerticalPagerIndicator2 != null) {
                    ViewPager2 viewPager27 = this.k;
                    Intrinsics.checkNotNull(viewPager27);
                    poiVerticalPagerIndicator2.LIZ(viewPager27);
                }
            } else {
                PoiVerticalPagerIndicator poiVerticalPagerIndicator3 = this.l;
                if (poiVerticalPagerIndicator3 != null) {
                    poiVerticalPagerIndicator3.setVisibility(8);
                }
            }
            C15XE c15xe11 = this.e;
            if (c15xe11 != null && (jsonObjectLIZ = c15xe11.LIZ()) != null) {
                C15X5.LIZ.getClass();
                try {
                    C03U5 c03u5 = (C03U5) GsonUtil.fromJson(jsonObjectLIZ.get("poi_skin_style").getAsString(), C03U5.class);
                    if (c03u5 != null && (urlModelLIZ = c03u5.LIZ()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZ));
                        lightenImageRequestBuilderLoad.with(getContext());
                        lightenImageRequestBuilderLoad.into(this.g);
                        lightenImageRequestBuilderLoad.display();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pl.poi49", "ginnpagskisty", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C15X5.LIZ.getClass();
                        C15X5.LIZLLL(thM1869exceptionOrNullimpl);
                    }
                }
            }
            if (c15xe.LJI()) {
                C15XF c15xfLIZLLL3 = c15xe.LIZLLL();
                if (((c15xfLIZLLL3 != null && (listEmptyList = c15xfLIZLLL3.LIZLLL()) != null) || (listEmptyList = CollectionsKt__CollectionsKt.emptyList()) != null) && !listEmptyList.isEmpty() && listEmptyList.size() > c15xe.LIZIZ() && (c20577015WzLIZLLL = listEmptyList.get(c15xe.LIZIZ()).LIZLLL()) != null && c20577015WzLIZLLL.LJ() == PoiMediaStyle.POI_MEDIA_VR_MODEL.getStyle()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (this.A == null && ((repo2 = Keva.getRepo("poi_repo")) == null || (!repo2.getBoolean("keva_key_poi_vr_model_guide", false)))) {
                        if (AnonymousClass0198.LIZ()) {
                            C1532100prZ.LIZ.LIZ("lottie_swipe_up/img_0.png").LIZJ(new ALambdaS926S0100000_42(this, 428), true);
                        } else {
                            ViewStub viewStub = this.z;
                            if (viewStub != null) {
                                viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.15XI
                                    @Override // android.view.ViewStub.OnInflateListener
                                    public final void onInflate(ViewStub viewStub2, View view2) {
                                        C15XA c15xa = this.LIZ;
                                        Intrinsics.checkNotNull(view2);
                                        c15xa.getClass();
                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t7q);
                                        lottieAnimationView.setImageAssetsFolder("lottie_swipe_up/");
                                        lottieAnimationView.setAnimation("poi_lottie_new_guide_swipe_up.json");
                                        lottieAnimationView.setRepeatCount(-1);
                                        lottieAnimationView.playAnimation();
                                        c15xa.A = view2;
                                    }
                                });
                            }
                            ViewStub viewStub2 = this.z;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                        }
                    }
                } else if (this.y == null && ((repo = Keva.getRepo("poi_repo")) == null || (!repo.getBoolean("keva_key_poi_player_guide", false)))) {
                    if (AnonymousClass0198.LIZ()) {
                        C1532100prZ.LIZ.LIZ("lottie_swipe_up/img_0.png").LIZJ(new ALambdaS926S0100000_42(this, 429), true);
                    } else {
                        ViewStub viewStub3 = this.x;
                        if (viewStub3 != null) {
                            viewStub3.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.15XJ
                                @Override // android.view.ViewStub.OnInflateListener
                                public final void onInflate(ViewStub viewStub4, View view2) {
                                    C15XA c15xa = this.LIZ;
                                    Intrinsics.checkNotNull(view2);
                                    c15xa.getClass();
                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t7q);
                                    lottieAnimationView.setImageAssetsFolder("lottie_swipe_up/");
                                    lottieAnimationView.setAnimation("poi_lottie_new_guide_swipe_up.json");
                                    lottieAnimationView.setRepeatCount(-1);
                                    lottieAnimationView.playAnimation();
                                    c15xa.y = view2;
                                }
                            });
                        }
                        ViewStub viewStub4 = this.x;
                        if (viewStub4 != null) {
                            viewStub4.inflate();
                        }
                    }
                }
            }
            if (!c15xe.LJI() && (verticalOverScrollLayout = this.h) != null) {
                verticalOverScrollLayout.setBottomOverScroll(false);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d28f6, viewGroup, false);
        this.f = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t7v);
        this.g = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t7h);
        this.f4193m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t7w);
        this.h = (VerticalOverScrollLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t7r);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t7j);
        this.k = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tyg);
        this.l = (PoiVerticalPagerIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t7s);
        ViewPager2 viewPager2 = this.k;
        RecyclerView recyclerView = null;
        if (viewPager2 != null) {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager2, 0);
        } else {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) {
            recyclerView = (RecyclerView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        }
        this.n = recyclerView;
        this.x = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t7m);
        this.z = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t___res_0x7f0a8566);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
