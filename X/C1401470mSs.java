package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.MomentPageBottomListModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.MomentPageBottomListPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root.MomentBottomBarNewStyleRootModule;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0mSs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401470mSs extends AbstractC1404100mX7<VideoItemParams> {
    public final View LIZIZ;
    public final QUIManager LIZJ;
    public Class<? extends QUIModule> LIZLLL;

    @Override // X.AbstractC1404100mX7
    public final View LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1404100mX7
    public final void LIZJ() throws JSONException {
        Class<? extends QUIModule> cls = this.LIZLLL;
        if (cls == null) {
            return;
        }
        this.LIZJ.unbind(cls);
    }

    @Override // X.AbstractC1404100mX7
    public final void LIZ(VideoItemParams videoItemParams) {
        VideoItemParams data = videoItemParams;
        Intrinsics.checkNotNullParameter(data, "data");
        Class<? extends QUIModule> cls = this.LIZLLL;
        if (cls != null) {
            this.LIZJ.bind(cls, data);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1401470mSs(InterfaceC1403230mVi unionContext, View rootView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(unionContext, "unionContext");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZIZ = rootView;
        QUIManager qUIManager = new QUIManager();
        this.LIZJ = qUIManager;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rh7);
        Intrinsics.checkNotNull(viewGroup);
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new MomentSyncPresenter() { // from class: X.0mSu
            @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void initView(View rootView2) {
                int iLIZIZ;
                FragmentActivity activity;
                Intrinsics.checkNotNullParameter(rootView2, "rootView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.rh5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    Fragment fragment = this.g;
                    if (fragment != null) {
                        activity = fragment.getActivity();
                    } else {
                        activity = null;
                    }
                    LayoutParamExtensionsKt.setLayoutMarginBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1401500mSv.LIZIZ(activity));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.b78);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && !C1401510mSw.LIZ()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().height = DimensUtilKt.LIZIZ(72);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.b48);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    if (C1401510mSw.LIZ()) {
                        iLIZIZ = DimensUtilKt.LIZIZ(16);
                    } else {
                        iLIZIZ = DimensUtilKt.LIZIZ(12);
                    }
                    LayoutParamExtensionsKt.setLayoutMarginBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, -iLIZIZ);
                }
            }
        });
        qGroupPresenter2.add(new C1401450mSq(unionContext));
        qGroupPresenter2.add(new C1402810mV2());
        qGroupPresenter2.add(new C1384090m0q());
        MomentBottomBarNewStyleRootModule momentBottomBarNewStyleRootModule = new MomentBottomBarNewStyleRootModule(viewGroup, qGroupPresenter2, CollectionsKt__CollectionsJVMKt.listOf(new MomentPageBottomListModule(new MomentPageBottomListPresenter(unionContext))));
        this.LIZLLL = MomentBottomBarNewStyleRootModule.class;
        Context contextActivity = unionContext.LIZLLL().activity();
        if (contextActivity == null && (contextActivity = ActivityStack.getTopActivity()) == null) {
            return;
        }
        qUIManager.init(momentBottomBarNewStyleRootModule, contextActivity, unionContext.LIZLLL().LJLLILLLL(), true);
    }
}
