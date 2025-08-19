package X;

import Y.ACListenerS50S0100000_13;
import Y.ACListenerS50S0200000_38;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodsCollectFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10Pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19284310Pu {
    public static final C19284310Pu LIZ = new C19284310Pu();
    public static final C549740LaT LIZIZ = new C549740LaT();

    public static void LIZ(C19284410Pv c19284410Pv, GoodsCollectFragment fragment) {
        RecyclerView.Adapter adapter;
        C0DXG c0dxg;
        C041A c041a;
        C19284610Px c19284610PxLIZ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        CrashlyticsWrapper.log(3, "GuideBarManager", "showIfNeed...");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            CrashlyticsWrapper.log(4, "GuideBarManager", "showIfNeed...return while activity is null");
            return;
        }
        if (c19284410Pv == null) {
            CrashlyticsWrapper.log(4, "GuideBarManager", "showIfNeed...return while guideBarData is null");
            return;
        }
        int iLIZIZ = c19284410Pv.LIZIZ();
        if (iLIZIZ != 1) {
            if (iLIZIZ == 2 && (c19284610PxLIZ = c19284410Pv.LIZ()) != null) {
                CrashlyticsWrapper.log(3, "GuideBarManager", "showBottomBar...");
                if (C19284710Py.LIZIZ) {
                    CrashlyticsWrapper.log(4, "GuideBarManager", "showBottomBar...return while hasShowed = true");
                    return;
                }
                InterfaceC19284810Pz interfaceC19284810PzCollectionFolderService = ProfileServiceImpl.LIZ().collectionFolderService();
                if (interfaceC19284810PzCollectionFolderService != null) {
                    C19269910Kg c19269910Kg = CollectionType.Companion;
                    int iLIZIZ2 = c19284610PxLIZ.LIZIZ();
                    c19269910Kg.getClass();
                    if (interfaceC19284810PzCollectionFolderService.LJ(C19269910Kg.LIZIZ(iLIZIZ2), fragment)) {
                        C19284710Py c19284710Py = new C19284710Py();
                        CrashlyticsWrapper.log(3, "BottomFloatBar", "showIfNeed...");
                        LIZ.getClass();
                        C549740LaT c549740LaT = LIZIZ;
                        if (!c549740LaT.LIZ.getBoolean("has_clicked_bottom_bar", false) && !c549740LaT.LIZ.getBoolean("has_closed_bottom_bar", false)) {
                            if (c19284610PxLIZ.LJ() > 0 && c549740LaT.LIZ.getInt("bottom_bar_expose_cnt", 0) >= c19284610PxLIZ.LJ()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("showIfNeed...return while reached maxExposeCnt = ");
                                sb.append(c19284610PxLIZ.LJ());
                                CrashlyticsWrapper.log(4, "BottomFloatBar", StringBuilderCache.release(sb));
                                return;
                            }
                            if (C19284710Py.LIZJ) {
                                CrashlyticsWrapper.log(3, "BottomFloatBar", "showIfNeed...return while isShowing = true");
                                return;
                            }
                            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.10Q0
                            });
                            builder.setAutoSwitchDayNight(true);
                            builder.setEnableAutoDismiss(true);
                            builder.setDuration(5000L);
                            builder.setOutsideTouchable(true);
                            SmartImageView smartImageView = new SmartImageView(activity);
                            float f = 40;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                            builderNewBuilder.cornersRadius(DuxUnitExtensionKt.dp2px(4.0f));
                            smartImageView.setCircleOptions(builderNewBuilder.build());
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c19284610PxLIZ.LIZ()));
                            lightenImageRequestBuilderLoad.callerId("collection_group_buy_bottom_bar");
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                            builder.setLeftView(smartImageView);
                            builder.setLeftTextAttrs(new ALambdaS922S0100000_38(c19284610PxLIZ, 229));
                            builder.setLeftSubTitleAttrs(new ALambdaS922S0100000_38(c19284610PxLIZ, 230));
                            builder.setUseButtonStyleAtEnd(true);
                            builder.setRightTextAttrs(new ALambdaS511S0200000_38(c19284610PxLIZ, c19284710Py, 17));
                            builder.setRightIconAttrs(new ALambdaS897S0100000_13(c19284710Py, 106));
                            DuxPopupNotice duxPopupNoticeBuild = builder.build();
                            duxPopupNoticeBuild.show();
                            c19284710Py.LIZ = duxPopupNoticeBuild;
                            CrashlyticsWrapper.log(3, "BottomFloatBar", "showIfNeed...show");
                            C10ON.LIZIZ(2, "snackbar");
                            Keva keva = c549740LaT.LIZ;
                            keva.storeInt("bottom_bar_expose_cnt", keva.getInt("bottom_bar_expose_cnt", 0) + 1);
                            C19284710Py.LIZIZ = true;
                            C19284710Py.LIZJ = true;
                            return;
                        }
                        CrashlyticsWrapper.log(4, "BottomFloatBar", "showIfNeed...return while hasOperatedBottomBar() = true");
                        return;
                    }
                }
                CrashlyticsWrapper.log(4, "GuideBarManager", "showBottomBar...return while hasCollectionSubTab = false");
                return;
            }
            return;
        }
        C19284510Pw c19284510PwLIZJ = c19284410Pv.LIZJ();
        if (c19284510PwLIZJ == null) {
            return;
        }
        CrashlyticsWrapper.log(3, "GuideBarManager", "showTopTip...");
        if (C041A.b) {
            CrashlyticsWrapper.log(4, "GuideBarManager", "showTopTip...return while hasShowed = true");
            return;
        }
        InterfaceC19284810Pz interfaceC19284810PzCollectionFolderService2 = ProfileServiceImpl.LIZ().collectionFolderService();
        if (interfaceC19284810PzCollectionFolderService2 != null) {
            C19269910Kg c19269910Kg2 = CollectionType.Companion;
            int iLIZ = c19284510PwLIZJ.LIZ();
            c19269910Kg2.getClass();
            if (interfaceC19284810PzCollectionFolderService2.LJ(C19269910Kg.LIZIZ(iLIZ), fragment)) {
                RecyclerView recyclerView = (RecyclerView) activity.findViewById(R.id.d6f);
                ViewGroup.LayoutParams layoutParams = null;
                if (recyclerView != null) {
                    adapter = recyclerView.getAdapter();
                } else {
                    adapter = null;
                }
                if (!(adapter instanceof C20627715gu) || (c0dxg = (C0DXG) adapter) == null) {
                    return;
                }
                if (c0dxg.v == null) {
                    C041A c041a2 = new C041A(activity);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c041a2, new ViewGroup.LayoutParams(-1, 0));
                    c041a2.setPadding(0, DuxUnitExtensionKt.dp2px(12), 0, 0);
                    c0dxg.v = c041a2;
                    c0dxg.notifyItemInserted(0);
                }
                View view = c0dxg.v;
                if (!(view instanceof C041A) || (c041a = (C041A) view) == null) {
                    return;
                }
                CrashlyticsWrapper.log(3, "TopEmbeddedTip", "showIfNeed...");
                LIZ.getClass();
                C549740LaT c549740LaT2 = LIZIZ;
                if (!c549740LaT2.LIZ.getBoolean("has_clicked_top_tip", false) && !c549740LaT2.LIZ.getBoolean("has_closed_top_tip", false)) {
                    ViewGroup.LayoutParams layoutParams2 = c041a.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = -2;
                        layoutParams = layoutParams2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c041a, layoutParams);
                    TextView textView = (TextView) c041a.LIZ(R.id.tv_title);
                    if (textView != null) {
                        textView.setText(c19284510PwLIZJ.LIZJ());
                    }
                    TextView textView2 = (TextView) c041a.LIZ(R.id.ir);
                    if (textView2 != null) {
                        textView2.setText(c19284510PwLIZJ.LIZIZ());
                    }
                    View viewLIZ = c041a.LIZ(R.id.bex);
                    if (viewLIZ != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS50S0100000_13(c041a, activity, 52));
                    }
                    View viewLIZ2 = c041a.LIZ(R.id.ir);
                    if (viewLIZ2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ2, new ACListenerS50S0200000_38(c19284510PwLIZJ, c041a, activity, 3));
                    }
                    CrashlyticsWrapper.log(3, "TopEmbeddedTip", "showIfNeed...show");
                    C10ON.LIZIZ(1, "upper_banner");
                    C041A.b = true;
                    return;
                }
                CrashlyticsWrapper.log(4, "TopEmbeddedTip", "showIfNeed...return while hasOperatedTopTip = true");
                return;
            }
        }
        CrashlyticsWrapper.log(4, "GuideBarManager", "showTopTip...return while hasCollectionSubTab = false");
    }
}
