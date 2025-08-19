package X;

import Y.AObjectS135S0000000_44;
import Y.AObjectS333S0100000_44;
import Y.AObjectS346S0200000_44;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.19Xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21597019Xh extends FeedKtAsyncPresenter {
    public final QUIModuleBusinessScene q;
    public String r;
    public JSONObject s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC21596919Xg f4517t;
    public final C21597819Xp u = new AbstractC1321470kNq<Boolean>() { // from class: X.19Xp
        @Override // X.AbstractC1321470kNq
        public final void LIZ(Boolean bool) {
            FeedAnchorLayout feedAnchorLayout;
            if (bool.booleanValue()) {
                C21597019Xh c21597019Xh = this.a;
                if (c21597019Xh.LJJIJLIJ() != null && (feedAnchorLayout = (FeedAnchorLayout) c21597019Xh.b.LJIIJ(R.id.ikx).LJJIJIL()) != null && c21597019Xh.getView().getVisibility() == 0) {
                    c21597019Xh.b.LJJ(new AObjectS346S0200000_44(c21597019Xh, feedAnchorLayout, 10));
                    return;
                }
                return;
            }
            C21597019Xh c21597019Xh2 = this.a;
            if (c21597019Xh2.LJJIJLIJ() == null) {
                return;
            }
            c21597019Xh2.b.LJIL(R.id.ikx, new AObjectS135S0000000_44(8));
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        this.b.LJIL(R.id.ikx, new AObjectS135S0000000_44(12));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.19Xp] */
    public C21597019Xh(QUIModuleBusinessScene qUIModuleBusinessScene) {
        this.q = qUIModuleBusinessScene;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJIZL(int i) {
        if (LJJIJLIJ() == null) {
            return;
        }
        this.b.LJIL(R.id.ikx, new AObjectS135S0000000_44(9));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.LJJJLL() && videoItemParams.getAweme() != null && videoItemParams.getAweme().getAnchorInfo() == null) {
                this.b.LJIIJ(R.id.ikx).LJJIJLIJ(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        boolean z;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.a.asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        C1655810t56 c1655810t56 = (C1655810t56) this.a.asyncVmOfFragment(C1655810t56.class, fragment);
        if (feedItemFragmentVM == null) {
            return;
        }
        if (feedItemFragmentVM.b.getValue() != null && this.f != null) {
            z = true;
        } else {
            z = false;
        }
        feedItemFragmentVM.b.observe(fragment, this.u, z);
        feedItemFragmentVM.p.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.19Xm
            @Override // X.AbstractC1321470kNq
            public final void LIZ(String str) {
                C21597019Xh c21597019Xh = this.a;
                if (c21597019Xh.LJJIJLIJ() != null) {
                    c21597019Xh.b.LJIL(R.id.ikx, new AObjectS135S0000000_44(11));
                }
            }
        });
        feedItemFragmentVM.P3.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.19Xn
            @Override // X.AbstractC1321470kNq
            public final void LIZ(String str) {
                C21597019Xh c21597019Xh = this.a;
                if (c21597019Xh.LJJIJLIJ() != null) {
                    c21597019Xh.b.LJIL(R.id.ikx, new AObjectS135S0000000_44(10));
                }
            }
        });
        if (c1655810t56 != null) {
            c1655810t56.z.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.19Xl
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Integer num) {
                    Integer num2 = num;
                    C21597019Xh c21597019Xh = this.a;
                    if (c21597019Xh.LJJIJLIJ() != null) {
                        c21597019Xh.b.LJIL(R.id.ikx, new AObjectS333S0100000_44(num2, 9));
                    }
                }
            });
        }
        feedItemFragmentVM.i.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.19Xo
            @Override // X.AbstractC1321470kNq
            public final void LIZ(String str) {
                final String str2 = str;
                C21597019Xh c21597019Xh = this.a;
                if (c21597019Xh.LJJIJLIJ() != null) {
                    c21597019Xh.b.LJIL(R.id.ikx, new Function1() { // from class: X.19Xu
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            InterfaceC21598119Xs interfaceC21598119Xs;
                            String str3 = str2;
                            View view = (View) obj;
                            if (view != null && (interfaceC21598119Xs = ((FeedAnchorLayout) view).r) != null) {
                                interfaceC21598119Xs.LJFF(str3);
                                return null;
                            }
                            return null;
                        }
                    });
                }
            }
        });
        feedItemFragmentVM.h.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.19Xq
            @Override // X.AbstractC1321470kNq
            public final void LIZ(String str) {
                String str2 = str;
                C21597019Xh c21597019Xh = this.a;
                if (c21597019Xh.LJJIJLIJ() != null) {
                    c21597019Xh.b.LJIL(R.id.ikx, new AObjectS135S0000000_44(str2, 13));
                }
            }
        });
        feedItemFragmentVM.q.observe(fragment, new C21597319Xk(this));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        if (qModel == null) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        this.k = videoItemParams;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.a.asyncVmOfFragment(FeedItemFragmentVM.class, videoItemParams.feedItemFragment);
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.L6.LIZ(C21598619Xx.c);
        }
        FeedAnchorLayout feedAnchorLayout = (FeedAnchorLayout) this.b.LJIIJ(R.id.ikx).LJJIJIL();
        feedAnchorLayout.setDataCenter(this.j);
        feedAnchorLayout.setQUIModuleBusinessScene(this.q);
        this.r = this.k.getEventType();
        this.s = this.k.LJJIJIIJIL();
        Aweme aweme = this.k.getAweme();
        String str = this.r;
        JSONObject jSONObject = this.s;
        feedAnchorLayout.d = aweme;
        feedAnchorLayout.e = str;
        feedAnchorLayout.g = jSONObject;
        feedAnchorLayout.setVideoItemParams(this.k);
        feedAnchorLayout.setPageType(this.k.getPageType());
        feedAnchorLayout.setOnIntervalEventListener(new InterfaceC2238708j8() { // from class: X.19Xt
            @Override // X.InterfaceC2238708j8
            public final void onInternalEvent(Object obj) {
                C1318760kJT c1318760kJT = this.a.j;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(obj, "feed_internal_event");
                }
            }
        });
        if (this.r == null) {
            EnsureManager.ensureNotReachHere("widget event type null ");
            CrashlyticsWrapper.log(6, "FeedAnchorPresenter", "mEventType null");
        }
        this.f4517t = C21596819Xf.LIZ(this.a.activity(), this.k.getAweme(), this.r, this.k.getPageType());
        C1027220cjF.LIZIZ().logCommerceAnchorShowEvent(this.k.getAweme());
        this.k.getAweme().setAnchorType(this.f4517t.a);
        if (this.f4517t == C21598619Xx.c) {
            this.b.LJJ(new AObjectS346S0200000_44(this, feedAnchorLayout, 5));
            return;
        }
        Aweme aweme2 = this.k.getAweme();
        if (aweme2 != null) {
            aweme2.getAnchorType();
            aweme2.getAnchorInfo();
        }
        if (this.f4517t == C19YK.c && C09EF.LIZIZ(this.r) && this.k.getAweme().getAnchorInfo() != null) {
            AnchorInfo anchorInfo = this.k.getAweme().getAnchorInfo();
            if (anchorInfo.getOpenUrl() != null && !anchorInfo.getOpenUrl().isEmpty()) {
                SchemaInfo.Builder builder = new SchemaInfo.Builder(anchorInfo.getOpenUrl());
                if (this.k.LJJ().getImChatType() != null) {
                    builder.bdpLogField("chat_type", this.k.LJJ().getImChatType());
                }
                if (this.k.LJJ().getImFromUserId() != null) {
                    builder.bdpLogField("from_user_id", this.k.LJJ().getImFromUserId());
                }
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null) {
                    anchorInfo.setOpenUrl(schemaInfoBuild.toSchema());
                }
            }
        }
        this.b.LJJ(new AObjectS346S0200000_44(this, feedAnchorLayout, 7));
    }
}
