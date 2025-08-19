package X;

import android.content.Context;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ShowItemsStruct;
import com.ss.android.ugc.aweme.discover.model.SubChallenge;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330610kca implements InterfaceC1331020kdF {
    public final View LIZ;
    public final ChallengeDetailFragment LIZIZ;
    public final ViewPager LIZJ;
    public final DmtTabLayout LIZLLL;
    public final View LJ;
    public final Context LJFF;
    public Challenge LJI;
    public final C1330660kcf LJII;
    public final C1330650kce LJIIIIZZ;

    public final C1330640kcd<AmeBaseFragment> LIZ() {
        PagerAdapter adapter = this.LIZJ.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.ui.ProfileFragmentAdapter<com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment>");
        return (C1330640kcd) adapter;
    }

    public final void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Challenge challenge = this.LJI;
        if (challenge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
            challenge = null;
        }
        eventMapBuilderNewBuilder.appendParam("tag_id", challenge.getCid());
        eventMapBuilderNewBuilder.appendParam("tag_name", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_inter_tag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.CommerceDelegate", "com.ss.android.ugc.aweme.challenge.ui.CommerceDelegate", "sendChangeInterTagEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0kcf] */
    public C1330610kca(View viewRoot, ChallengeDetailFragment parent) {
        Intrinsics.checkNotNullParameter(viewRoot, "viewRoot");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = viewRoot;
        this.LIZIZ = parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRoot, R.id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRoot, R.id.wn6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRoot, R.id.rz3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Context context = viewRoot.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJFF = context;
        this.LJII = new DmtTabLayout.OnTabSelectedListener() { // from class: X.0kcf
            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabReselected(DmtTabLayout.Tab tab) {
            }

            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabUnselected(DmtTabLayout.Tab tab) {
            }

            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabSelected(DmtTabLayout.Tab tab) {
                int iIntValue;
                ShowItemsStruct showItemsStruct;
                Integer numValueOf;
                if (tab != null) {
                    int position = tab.getPosition();
                    if (position == 0) {
                        this.a.LIZIZ("output");
                        return;
                    }
                    int i = position - 1;
                    Challenge challenge = this.a.LJI;
                    String type = null;
                    if (challenge == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
                        challenge = null;
                    }
                    if (challenge.getSubChallenges() != null && (!r0.isEmpty()) && i >= 0) {
                        Challenge challenge2 = this.a.LJI;
                        if (challenge2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
                            challenge2 = null;
                        }
                        List<SubChallenge> subChallenges = challenge2.getSubChallenges();
                        Intrinsics.checkNotNull(subChallenges);
                        if (i < subChallenges.size()) {
                            return;
                        }
                    }
                    Challenge challenge3 = this.a.LJI;
                    if (challenge3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
                        challenge3 = null;
                    }
                    List<SubChallenge> subChallenges2 = challenge3.getSubChallenges();
                    if (subChallenges2 != null && (numValueOf = Integer.valueOf(subChallenges2.size())) != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int i2 = i - iIntValue;
                    Challenge challenge4 = this.a.LJI;
                    if (challenge4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
                        challenge4 = null;
                    }
                    if ((!C0G0D.LIZIZ(challenge4.showItems).isEmpty()) && i2 >= 0) {
                        Challenge challenge5 = this.a.LJI;
                        if (challenge5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
                            challenge5 = null;
                        }
                        if (i2 < C0G0D.LIZIZ(challenge5.showItems).size()) {
                            C1330610kca c1330610kca = this.a;
                            Challenge challenge6 = c1330610kca.LJI;
                            if (challenge6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
                                challenge6 = null;
                            }
                            List<ShowItemsStruct> list = challenge6.showItems;
                            if (list != null && (showItemsStruct = list.get(i2)) != null) {
                                type = showItemsStruct.getType();
                            }
                            c1330610kca.LIZIZ(type);
                        }
                    }
                }
            }
        };
        this.LJIIIIZZ = new C1330650kce(this);
    }
}
