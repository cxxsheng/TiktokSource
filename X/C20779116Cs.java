package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20779116Cs extends LazyFragmentPagerAdapter {
    public final List<TabInfo> a;
    public final PoiBundle b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        String tabName = this.a.get(i).getTabName();
        if (tabName == null) {
            return "";
        }
        return tabName;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        String tabId = this.a.get(i).getTabId();
        String str = "";
        if (tabId == null) {
            tabId = "";
        }
        int iHashCode = tabId.hashCode();
        if (iHashCode != 3493088) {
            if (iHashCode != 106642994) {
                if (iHashCode == 112202875 && tabId.equals(UGCMonitor.TYPE_VIDEO)) {
                    C166Y c166y = new C166Y();
                    c166y.setArguments(new Bundle());
                    return c166y;
                }
            } else if (tabId.equals(UGCMonitor.TYPE_PHOTO)) {
                C16H2 c16h2 = new C16H2();
                c16h2.setArguments(new Bundle());
                return c16h2;
            }
        } else if (tabId.equals("rate")) {
            C1297030jkQ c1297030jkQ = LifeServiceRateListLynxFragment.Companion;
            Bundle bundle = new Bundle();
            bundle.putLong("activity_create_timestamp", SystemClock.elapsedRealtime());
            String contentSchema = this.a.get(i).getContentSchema();
            if (contentSchema != null) {
                str = contentSchema;
            }
            bundle.putString("life_service_rate_list_router_url", str);
            bundle.putSerializable("poi_bundle", this.b);
            c1297030jkQ.getClass();
            LifeServiceRateListLynxFragment lifeServiceRateListLynxFragment = new LifeServiceRateListLynxFragment();
            lifeServiceRateListLynxFragment.setArguments(bundle);
            return lifeServiceRateListLynxFragment;
        }
        String contentSchema2 = this.a.get(i).getContentSchema();
        Intrinsics.checkNotNull(contentSchema2);
        Intrinsics.checkNotNullParameter(contentSchema2, "contentSchema");
        AmeBaseFragment ameBaseFragment = new AmeBaseFragment() { // from class: X.0XUB
            public static final /* synthetic */ int f = 0;
            public Map<Integer, View> c = new LinkedHashMap();
            public String d;
            public C16H1 e;

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/poi/photopage/fragment/PoiAlbumLynxContainerFragment";
            }

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "PoiAlbumLynxContainerFragment";
            }

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onDestroyView() {
                super.onDestroyView();
                this.c.clear();
            }

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onCreate(Bundle bundle2) {
                String string;
                super.onCreate(bundle2);
                Bundle arguments = getArguments();
                if (arguments != null) {
                    string = arguments.getString("content_schema");
                } else {
                    string = null;
                }
                this.d = string;
            }

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onViewCreated(View view, Bundle bundle2) {
                String str2;
                PoiAlbumParams poiAlbumParams;
                PoiBundle poiBundle;
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle2);
                this.e = (C16H1) C0XUD.LIZ(getActivity(), C16H1.class);
                if (!TextUtils.isEmpty(this.d)) {
                    int iPx2dip = UIUtils.px2dip(getContext(), C1220130hkO.LIZIZ(getContext())) + 44;
                    Uri.Builder builderBuildUpon = Uri.parse(this.d).buildUpon();
                    C16H1 c16h1 = this.e;
                    if (c16h1 == null || (poiAlbumParams = c16h1.j) == null || (poiBundle = poiAlbumParams.getPoiBundle()) == null || (str2 = poiBundle.enterId) == null) {
                        str2 = "";
                    }
                    Uri uriBuild = builderBuildUpon.appendQueryParameter("trace_session_id", str2).build();
                    BulletContextManager companion = BulletContextManager.Companion.getInstance();
                    Intrinsics.checkNotNull(uriBuild);
                    BulletContext orCreateContext = companion.getOrCreateContext("default_bid", uriBuild, null, false, null);
                    orCreateContext.getContainerContext().setGlobalProps(MapsKt__MapsJVMKt.mapOf(new Pair("tab_height", Integer.valueOf(iPx2dip))));
                    if (this.c == null) {
                        this.c = new LinkedHashMap();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.agb));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                        View view2 = getView();
                        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.agb)) != null) {
                            this.c.put(Integer.valueOf(R.id.agb), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                    }
                    BulletCardView bulletCardView = (BulletCardView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (bulletCardView != null) {
                        Uri uri = Uri.parse(uriBuild.toString());
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        bulletCardView.loadUri(uri, null, orCreateContext, null, null);
                    }
                }
            }

            @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup2, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                super.onCreateView(inflater, viewGroup2, bundle2);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d28fa, viewGroup2, false);
            }
        };
        Bundle bundle2 = new Bundle();
        bundle2.putString("content_schema", contentSchema2);
        ameBaseFragment.setArguments(bundle2);
        return ameBaseFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20779116Cs(List tabList, FragmentManager fragmentManager, Context context, PoiBundle poiBundle) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = tabList;
        this.b = poiBundle;
    }
}
