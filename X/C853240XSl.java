package X;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ai.ab.SearchAiSideBarAnimExperiment;
import com.ss.android.ugc.aweme.search.ai.ab.SearchAiSideBarConfig;
import com.ss.android.ugc.aweme.search.entrance.sidebar.SearchAiSideBarAnim;
import com.ss.android.ugc.aweme.search.entrance.sidebar.SearchAiSideBarVoiceGuide;
import com.ss.android.ugc.aweme.search.entrance.sidebar.model.SearchAiSideBarModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853240XSl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C849860XFl context, InterfaceC849650XEq interfaceC849650XEq, String schema, SearchAiSideBarModel searchAiSideBarModel) {
        String strCurrentShowTab;
        String aid;
        boolean z;
        String strCurrentShowTab2;
        final LinearLayout linearLayout;
        Aweme selectedAwemeInCurTab;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(searchAiSideBarModel, "searchAiSideBarModel");
        boolean zAreEqual = Intrinsics.areEqual(Uri.parse(schema).getQueryParameter("voice_guide"), "flash");
        Bundle bundle = new Bundle();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "homepage_home";
        }
        bundle.putString("enter_from", strCurrentShowTab);
        bundle.putString("enter_from_second", "sidebar");
        InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
        if (mainPageAbility == null || (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab.getAid()) == null) {
            aid = "";
        }
        bundle.putString("group_id", aid);
        if (zAreEqual) {
            int iLIZIZ = SearchAiSideBarVoiceGuide.LIZIZ();
            int i = SearchAiSideBarVoiceGuide.LIZJ().getInt("voice_guide_shown_total_number", 0);
            Lazy lazy = SearchAiSideBarConfig.LIZIZ;
            int iLIZJ = ((C853250XSm) lazy.getValue()).LIZJ();
            int iLIZIZ2 = ((C853250XSm) lazy.getValue()).LIZIZ();
            if ((iLIZIZ2 <= 0 || i <= iLIZIZ2) && (iLIZJ <= 0 || iLIZIZ <= iLIZJ)) {
                bundle.putInt("voice_guide_flash_time", ((C853250XSm) lazy.getValue()).LIZLLL());
            }
        }
        if (!((Boolean) searchAiSideBarModel.h.getValue()).booleanValue() && interfaceC849650XEq != null) {
            interfaceC849650XEq.LJJLIIIJJIZ(bundle, schema);
        } else {
            try {
                AsyncService.Companion.from(ISearchService.class).ensureReady();
                z = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.si.SearchAiSideBarRoute", "op", "java/lang/Exception", ProfileManager.VERSION);
                z = false;
            }
            final SearchAiSideBarAnim searchAiSideBarAnim = null;
            if (((Boolean) searchAiSideBarModel.h.getValue()).booleanValue() && ((Boolean) SearchAiSideBarAnimExperiment.LIZ.getValue()).booleanValue() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    strCurrentShowTab2 = bottomTabAbility2.currentShowTab();
                } else {
                    strCurrentShowTab2 = null;
                }
                if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_home") && z && AccountProxyService.userService().isLogin()) {
                    searchAiSideBarAnim = new SearchAiSideBarAnim(context);
                    if (searchAiSideBarAnim.LJI.getValue() != null && (linearLayout = (LinearLayout) searchAiSideBarAnim.LJFF.getValue()) != null) {
                        ViewGroup viewGroup = (ViewGroup) searchAiSideBarAnim.LJI.getValue();
                        if (viewGroup != null) {
                            viewGroup.addView(linearLayout);
                        }
                        searchAiSideBarAnim.LIZ.LIZ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0M1L
                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                if (event == Lifecycle.Event.ON_STOP) {
                                    onStop();
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                            public final void onStop() {
                                ViewGroup viewGroup2 = (ViewGroup) searchAiSideBarAnim.LJI.getValue();
                                if (viewGroup2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, linearLayout);
                                }
                            }
                        });
                        ObjectAnimator objectAnimator = (ObjectAnimator) searchAiSideBarAnim.LJ.getValue();
                        if (objectAnimator != null) {
                            objectAnimator.start();
                        }
                    }
                }
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context.LIZ.getContext(), schema);
            smartRouteBuildRoute.withParam("transition_type", (Integer) searchAiSideBarModel.i.getValue());
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0M1K
                @Override // com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onIntercept(String str) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMatched(String str) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMissed(String str) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onFail(String str, String str2) {
                    SearchAiSideBarAnim searchAiSideBarAnim2 = searchAiSideBarAnim;
                    if (searchAiSideBarAnim2 != null) {
                        ViewGroup viewGroup2 = (ViewGroup) searchAiSideBarAnim2.LJI.getValue();
                        if (viewGroup2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, (View) searchAiSideBarAnim2.LJFF.getValue());
                        }
                        ValueAnimator valueAnimator = (ValueAnimator) searchAiSideBarAnim2.LJ.getValue();
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                    }
                }
            });
            smartRouteBuildRoute.open();
        }
        if (zAreEqual) {
            int i2 = SearchAiSideBarVoiceGuide.LIZJ().getInt("voice_guide_shown_total_number", 0);
            int iLIZIZ3 = SearchAiSideBarVoiceGuide.LIZIZ();
            SearchAiSideBarVoiceGuide.LIZJ().storeInt("voice_guide_shown_total_number", i2 + 1);
            SearchAiSideBarVoiceGuide.LIZJ().storeInt("voice_guide_shown_day_number", iLIZIZ3 + 1);
        }
    }
}
