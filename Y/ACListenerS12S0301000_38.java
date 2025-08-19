package Y;

import X.AnonymousClass1042;
import X.C0XNL;
import X.C1006900cCT;
import X.C19257110Fi;
import X.C19294010Tn;
import X.C2180481AFf;
import X.C996940bwP;
import X.InterfaceC19294610Tt;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.book.book.base.LearningScene;
import com.bytedance.ies.ugc.aweme.book.book.detail.BookMobExtension;
import com.bytedance.ies.ugc.aweme.book.book.detail.LearningComponentExtension;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.vh.BookDetailFeedItemHolder;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.FluentManagerImpl;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.FluentDataExtension;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes33.dex */
public class ACListenerS12S0301000_38 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS12S0301000_38 aCListenerS12S0301000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS12S0301000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0301000_38.class.getName());
            LIZ$0(aCListenerS12S0301000_38, view);
        }
    }

    public static final void onClick$1(ACListenerS12S0301000_38 aCListenerS12S0301000_38, View view) {
        EnterpriseTransformLayout enterpriseTransformLayout = (EnterpriseTransformLayout) aCListenerS12S0301000_38.l0;
        InterfaceC19294610Tt interfaceC19294610Tt = (InterfaceC19294610Tt) aCListenerS12S0301000_38.l1;
        int i = aCListenerS12S0301000_38.i3;
        OfflineInfo offlineInfo = (OfflineInfo) aCListenerS12S0301000_38.l2;
        enterpriseTransformLayout.getClass();
        if (interfaceC19294610Tt != null) {
            ((C19294010Tn) interfaceC19294610Tt).LIZ(i, offlineInfo.isDisableEnterEditPage());
        }
        enterpriseTransformLayout.LJIIL(i, "contact_information", null, null, offlineInfo.getMobParams());
    }

    public static void LIZ$0(ACListenerS12S0301000_38 aCListenerS12S0301000_38, View view) {
        BookDetailParams bookDetailParamsZk1;
        String str;
        String enterFrom;
        String fromGroupId;
        String fromAuthorId;
        String enterMethod;
        String enterMethod2;
        Map<String, String> logExtraMap;
        List<AnonymousClass1042> value;
        int i;
        String str2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS12S0301000_38.l0)) {
            BookDetailFeedItemHolder bookDetailFeedItemHolder = (BookDetailFeedItemHolder) aCListenerS12S0301000_38.l1;
            Aweme aweme = (Aweme) aCListenerS12S0301000_38.l2;
            if (aweme == null) {
                bookDetailFeedItemHolder.getClass();
            } else {
                LearningBookDetailViewModel learningBookDetailViewModelI2 = bookDetailFeedItemHolder.i2();
                if (learningBookDetailViewModelI2 != null) {
                    bookDetailParamsZk1 = learningBookDetailViewModelI2.Zk1();
                } else {
                    bookDetailParamsZk1 = null;
                }
                C19257110Fi c19257110Fi = new C19257110Fi(LearningScene.ID.BOOK_DETAIL);
                c19257110Fi.LIZLLL = 0;
                c19257110Fi.LIZIZ = "book_detail";
                LearningBookDetailViewModel learningBookDetailViewModelI22 = bookDetailFeedItemHolder.i2();
                String str3 = "";
                if (learningBookDetailViewModelI22 == null || (str = learningBookDetailViewModelI22.d) == null) {
                    str = "";
                }
                c19257110Fi.LIZ("book_id", str);
                if (bookDetailParamsZk1 == null || (enterFrom = bookDetailParamsZk1.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                c19257110Fi.LIZ("previous_enter_from", enterFrom);
                if (bookDetailParamsZk1 == null || (fromGroupId = bookDetailParamsZk1.getFromGroupId()) == null) {
                    fromGroupId = "";
                }
                c19257110Fi.LIZ("from_group_id", fromGroupId);
                if (bookDetailParamsZk1 == null || (fromAuthorId = bookDetailParamsZk1.getFromAuthorId()) == null) {
                    fromAuthorId = "";
                }
                c19257110Fi.LIZ("from_author_id", fromAuthorId);
                if (bookDetailParamsZk1 == null || (enterMethod = bookDetailParamsZk1.getEnterMethod()) == null) {
                    enterMethod = "";
                }
                c19257110Fi.LIZ("enter_method", enterMethod);
                if (bookDetailParamsZk1 == null || (enterMethod2 = bookDetailParamsZk1.getEnterMethod()) == null) {
                    enterMethod2 = "";
                }
                c19257110Fi.LIZ("previous_enter_method", enterMethod2);
                LearningBookDetailViewModel learningBookDetailViewModelI23 = bookDetailFeedItemHolder.i2();
                if (learningBookDetailViewModelI23 != null && (value = learningBookDetailViewModelI23.f7601m.getValue()) != null && (i = learningBookDetailViewModelI23.p) < value.size() && (str2 = value.get(i).LIZJ) != null) {
                    str3 = str2;
                }
                c19257110Fi.LIZ("tab_name", str3);
                if (bookDetailParamsZk1 != null && (logExtraMap = bookDetailParamsZk1.getLogExtraMap()) != null) {
                    for (Map.Entry<String, String> entry : logExtraMap.entrySet()) {
                        c19257110Fi.LIZ(entry.getKey(), entry.getValue());
                    }
                }
                String str4 = c19257110Fi.LIZIZ;
                String str5 = c19257110Fi.LIZJ;
                int i2 = c19257110Fi.LIZLLL;
                HashMap<String, String> map = c19257110Fi.LIZ;
                new LearningScene(str4, str5, i2, map);
                Context context = bookDetailFeedItemHolder.a.context();
                C2180481AFf<Aweme, ?, ?> manager = bookDetailFeedItemHolder.b;
                IDetailFeedListener feedListener = bookDetailFeedItemHolder.c;
                LifecycleOwner lifecycleOwner = bookDetailFeedItemHolder.a.lifecycleOwner();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(manager, "manager");
                Intrinsics.checkNotNullParameter(feedListener, "feedListener");
                DetailFeedParam detailFeedParam = new DetailFeedParam();
                detailFeedParam.setEnterFrom(str4);
                detailFeedParam.setPageType(i2);
                detailFeedParam.setAid(aweme.getAid());
                detailFeedParam.setExtra(map);
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                detailFeedRouterBuildRoute.dataExtension(FluentDataExtension.class, new FluentManagerImpl(manager));
                detailFeedRouterBuildRoute.listener(feedListener, lifecycleOwner);
                detailFeedRouterBuildRoute.mobExtension(BookMobExtension.class);
                detailFeedRouterBuildRoute.componentExtension(LearningComponentExtension.class);
                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                C1006900cCT c1006900cCTLIZIZ = C996940bwP.LIZIZ(aweme);
                detailFeedRouterBuildRoute.withParam("override_transition", true);
                detailFeedRouterBuildRoute.withParam("override_enter_transition", R.anim.slide_in_right);
                detailFeedRouterBuildRoute.withParam("override_exit_transition", 0);
                detailFeedRouterBuildRoute.withParam("override_close_enter_transition", 0);
                detailFeedRouterBuildRoute.withParam("override_close_exit_transition", R.anim.slide_out_right);
                detailFeedRouterBuildRoute.withParam("override_silent_transition", R.anim.__res_0x7f0101c8);
                detailFeedRouterBuildRoute.withParam("fake_cover_transition", true);
                detailFeedRouterBuildRoute.withParam(" outside_click_time_stamp", System.currentTimeMillis());
                detailFeedRouterBuildRoute.withParam("cover_model_url", (Serializable) c1006900cCTLIZIZ.LIZ);
                detailFeedRouterBuildRoute.withParam("cover_model_url_width", c1006900cCTLIZIZ.LIZIZ);
                detailFeedRouterBuildRoute.withParam("cover_model_url_height", c1006900cCTLIZIZ.LIZJ);
                detailFeedRouterBuildRoute.open();
            }
            ((BookDetailFeedItemHolder) aCListenerS12S0301000_38.l1).onClickEvent(aCListenerS12S0301000_38.i3, (Aweme) aCListenerS12S0301000_38.l2);
            LearningBookDetailViewModel learningBookDetailViewModelI24 = ((BookDetailFeedItemHolder) aCListenerS12S0301000_38.l1).i2();
            if (learningBookDetailViewModelI24 != null) {
                learningBookDetailViewModelI24.f7602t = true;
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0301000_38.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.vh.BookDetailFeedItemHolder$bindCover$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_book_book_vh_BookDetailFeedItemHolder$bindCover$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8 A[Catch: JSONException -> 0x01cf, TryCatch #5 {JSONException -> 0x01cf, blocks: (B:30:0x00bf, B:32:0x00c8, B:33:0x00cc), top: B:91:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$2(Y.ACListenerS12S0301000_38 r32, android.view.View r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS12S0301000_38.onClick$2(Y.ACListenerS12S0301000_38, android.view.View):void");
    }

    public ACListenerS12S0301000_38(SmartImageView smartImageView, BookDetailFeedItemHolder bookDetailFeedItemHolder, Aweme aweme, int i, int i2) {
        this.$t = i2;
        this.l0 = smartImageView;
        this.l1 = bookDetailFeedItemHolder;
        this.l2 = aweme;
        this.i3 = i;
    }

    public ACListenerS12S0301000_38(int i, OfflineInfo offlineInfo, C19294010Tn c19294010Tn, EnterpriseTransformLayout enterpriseTransformLayout, int i2) {
        this.$t = i2;
        if (1 - i2 != 0) {
            this.l0 = enterpriseTransformLayout;
            this.l1 = offlineInfo;
            this.i3 = i;
            this.l2 = c19294010Tn;
            return;
        }
        this.l0 = enterpriseTransformLayout;
        this.l1 = c19294010Tn;
        this.i3 = i;
        this.l2 = offlineInfo;
    }
}
