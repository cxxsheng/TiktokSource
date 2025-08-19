package X;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPageInstance;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.FragmentPageInstance;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.result.instant.ECSearchInstantStoreGroupModule;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* renamed from: X.0gZQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174890gZQ {
    public static final C1174890gZQ LIZ;
    public static boolean LIZIZ;

    static {
        C1174890gZQ c1174890gZQ = new C1174890gZQ();
        LIZ = c1174890gZQ;
        c1174890gZQ.LIZ();
    }

    public final synchronized void LIZ() {
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0gZR
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 8;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new ECSearchResultFragment();
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0gZS
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 13;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new ECSearchResultFragment() { // from class: X.0gZh
                    public final String T = "shop";
                    public final String U = "ecommerce_shop";
                    public final String V = "ecommerce_shop";
                    public final int W = R.color.__res_0x7f06188d;

                    /* renamed from: X, reason: collision with root package name */
                    public final Integer f2979X = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String JV() {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void NV() {
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void OV() {
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/search/common/ECShopSearchResultFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "ECShopSearchResultFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final int xV() {
                        return R.drawable.__res_0x7f081b87;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String BV() {
                        return this.U;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final Integer CV() {
                        return this.f2979X;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final int EV() {
                        return this.W;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, X.InterfaceC1175140gZp
                    public final String getTabType() {
                        return this.T;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String o2() {
                        return this.V;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void registerBtm() {
                        String strLJ;
                        String enterFrom = AV().getEnterFrom();
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        C1175110gZm c1175110gZmLIZ = C1166130gLI.LIZ(enterFrom);
                        if (c1175110gZmLIZ != null && (strLJ = c1175110gZmLIZ.LJ()) != null && strLJ.length() != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("setBtm shop tab is ");
                            sb.append(strLJ);
                            CrashlyticsWrapper.log("ECShopSearchResultFragment", StringBuilderCache.release(sb));
                            BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(this), strLJ, true, false, false, null));
                            return;
                        }
                        BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(this), "a1128.b2308", true, false, false, null));
                    }
                };
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0gZT
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 17;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new ECSearchResultFragment() { // from class: X.0gZg
                    public final String T = "ecom_live";
                    public final String U = "ecommerce_live";
                    public final String V = "ecommerce_live";
                    public final String W = "ecom_live_tab";

                    /* renamed from: X, reason: collision with root package name */
                    public final int f2978X = R.color.__res_0x7f06188d;

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void OV() {
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/search/common/ECLiveSearchResultFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "ECLiveSearchResultFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final int xV() {
                        return R.drawable.__res_0x7f081b83;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String BV() {
                        return this.U;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final int EV() {
                        return this.f2978X;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String JV() {
                        return this.W;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, X.InterfaceC1175140gZp
                    public final String getTabType() {
                        return this.T;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String o2() {
                        return this.V;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void NV() {
                        ICommodityBusinessService.LIZ.getClass();
                        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                        if (iCommodityBusinessServiceLIZ != null) {
                            iCommodityBusinessServiceLIZ.LJJIFFI();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void registerBtm() {
                        String strLIZJ;
                        String enterFrom = AV().getEnterFrom();
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        C1175110gZm c1175110gZmLIZ = C1166130gLI.LIZ(enterFrom);
                        if (c1175110gZmLIZ != null && (strLIZJ = c1175110gZmLIZ.LIZJ()) != null && strLIZJ.length() != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("setBtm live tab is ");
                            sb.append(strLIZJ);
                            CrashlyticsWrapper.log("ECLiveSearchResultFragment", StringBuilderCache.release(sb));
                            BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(this), strLIZJ, true, false, false, null));
                            return;
                        }
                        BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(this), "a1128.b94620", true, true, false, null));
                    }
                };
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0gZU
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 19;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new ECSearchResultFragment() { // from class: X.0gZi
                    public final String T = "ecom_on_sale";
                    public final String U = "ecommerce_on_sale";
                    public final String V = "ecommerce_on_sale";
                    public final String W = "ecom_on_sale";

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void OV() {
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/search/common/ECOnSaleSearchResultFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "ECOnSaleSearchResultFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final int xV() {
                        return R.drawable.__res_0x7f081b84;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String BV() {
                        return this.U;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String JV() {
                        return this.W;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, X.InterfaceC1175140gZp
                    public final String getTabType() {
                        return this.T;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String o2() {
                        return this.V;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void NV() {
                        ICommodityBusinessService.LIZ.getClass();
                        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                        if (iCommodityBusinessServiceLIZ != null) {
                            iCommodityBusinessServiceLIZ.LJJIFFI();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void registerBtm() {
                        String strLIZLLL;
                        String enterFrom = AV().getEnterFrom();
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        C1175110gZm c1175110gZmLIZ = C1166130gLI.LIZ(enterFrom);
                        if (c1175110gZmLIZ != null && (strLIZLLL = c1175110gZmLIZ.LIZLLL()) != null && strLIZLLL.length() != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("setBtm sale tab is ");
                            sb.append(strLIZLLL);
                            CrashlyticsWrapper.log("ECOnSaleSearchResultFragment", StringBuilderCache.release(sb));
                            BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(this), strLIZLLL, true, false, false, null));
                            return;
                        }
                        BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(this), "a1128.b795629", true, true, false, null));
                    }
                };
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0gZV
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 21;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new ECSearchResultFragment() { // from class: X.0gaQ
                    public final String T = "ecom_content";
                    public final String U = "ecom_content";
                    public final String V = "ecom_content";
                    public final String W = "ecom_content_tab";

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void OV() {
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/search/common/ECContentSearchResultFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "ECContentSearchResultFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final int xV() {
                        return R.drawable.__res_0x7f081b7d;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String BV() {
                        return this.U;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String JV() {
                        return this.W;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, X.InterfaceC1175140gZp
                    public final String getTabType() {
                        return this.T;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String o2() {
                        return this.V;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void NV() {
                        ICommodityBusinessService.LIZ.getClass();
                        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                        if (iCommodityBusinessServiceLIZ != null) {
                            iCommodityBusinessServiceLIZ.LJJIFFI();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void registerBtm() {
                        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(new FragmentPageInstance(this, "a1128.b14892", true, true, true, null));
                    }
                };
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0gZW
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 23;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new ECSearchResultFragment() { // from class: X.0gZj
                    public final String T = "ecom_instant";
                    public final String U = "ecom_instant";
                    public final String V = "ecom_instant";
                    public final String W = "ecom_instant_tab";

                    /* renamed from: X, reason: collision with root package name */
                    public final int f2980X = R.color.__res_0x7f06114f;

                    /* renamed from: Y, reason: collision with root package name */
                    public final Integer f2981Y = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void OV() {
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/search/common/result/instant/ECInstantStoreFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "ECInstantStoreFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final int xV() {
                        return R.drawable.__res_0x7f081b82;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String BV() {
                        return this.U;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final Integer CV() {
                        return this.f2981Y;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final int EV() {
                        return this.f2980X;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String JV() {
                        return this.W;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, X.InterfaceC1175140gZp
                    public final String getTabType() {
                        return this.T;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final String o2() {
                        return this.V;
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
                    public final ViewModelProvider.Factory getFactory() {
                        return new ViewModelProvider.Factory() { // from class: X.0ggq
                            public C1182070gl0 a;

                            @Override // androidx.lifecycle.ViewModelProvider.Factory
                            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                            }

                            @Override // androidx.lifecycle.ViewModelProvider.Factory
                            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                            }

                            @Override // androidx.lifecycle.ViewModelProvider.Factory
                            public final <T extends ViewModel> T create(Class<T> modelClass) {
                                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                                if (this.a == null) {
                                    this.a = new C1182070gl0();
                                }
                                C1182070gl0 c1182070gl0 = this.a;
                                Intrinsics.checkNotNull(c1182070gl0, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.common.result.instant.ECInstantStoreFragment.<get-factory>.<no name provided>.create");
                                return c1182070gl0;
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void NV() {
                        ICommodityBusinessService.LIZ.getClass();
                        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                        if (iCommodityBusinessServiceLIZ != null) {
                            iCommodityBusinessServiceLIZ.LJJIFFI();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment
                    public final void registerBtm() {
                        String strLIZIZ;
                        String enterFrom = AV().getEnterFrom();
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        C1175110gZm c1175110gZmLIZ = C1166130gLI.LIZ(enterFrom);
                        if (c1175110gZmLIZ != null && (strLIZIZ = c1175110gZmLIZ.LIZIZ()) != null && strLIZIZ.length() != 0) {
                            new BtmPageInstance(new WeakReference(this), strLIZIZ, true, false, false, null);
                        } else {
                            new BtmPageInstance(new WeakReference(this), "a1128.b97426", true, false, false, null);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment
                    public final QUIModule createRootModule(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fbe, viewGroup, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        ECSearchInstantStoreGroupModule eCSearchInstantStoreGroupModule = new ECSearchInstantStoreGroupModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
                        this.f12036J = eCSearchInstantStoreGroupModule;
                        Intrinsics.checkNotNull(eCSearchInstantStoreGroupModule);
                        return eCSearchInstantStoreGroupModule;
                    }
                };
            }
        });
    }

    public static void LIZIZ(InterfaceC1170300gS1 tabFeedProvider) {
        Intrinsics.checkNotNullParameter(tabFeedProvider, "tabFeedProvider");
        ((ConcurrentHashMap) C966190b8o.LIZ).put(Integer.valueOf(tabFeedProvider.getFeedType()), tabFeedProvider);
    }
}
