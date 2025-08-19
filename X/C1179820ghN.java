package X;

import Y.ASListenerS16S0100000_26;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GuideSearchDataBindConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ghN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179820ghN extends C1179810ghM implements InterfaceC1179700ghB {
    public final C1179880ghT A;
    public final CachalotContext z;

    public final CachalotContext getCachalotContext() {
        return this.z;
    }

    @Override // X.C1179810ghM, com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.goo.car.GoodGuideSearchHeadView", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_goods_card_GoodGuideSearchHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1179820ghN(CachalotContext cachalotContext) {
        super(cachalotContext.LIZJ, null, true);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.z = cachalotContext;
        Object objLIZLLL = cachalotContext.LIZLLL(Fragment.class);
        Intrinsics.checkNotNull(objLIZLLL);
        C1179880ghT c1179880ghTLIZ = C1179890ghU.LIZ((Fragment) objLIZLLL);
        WeakReference weakReference = new WeakReference(this.z);
        c1179880ghTLIZ.getClass();
        CachalotContext cachalotContext2 = (CachalotContext) weakReference.get();
        if (cachalotContext2 != null) {
            C0ZEB.LIZ(cachalotContext2, c1179880ghTLIZ);
        }
        this.A = c1179880ghTLIZ;
        ASListenerS16S0100000_26 aSListenerS16S0100000_26 = new ASListenerS16S0100000_26(this, 20);
        setItemClickListener(this);
        getListView().removeOnScrollListener(aSListenerS16S0100000_26);
        getListView().addOnScrollListener(aSListenerS16S0100000_26);
    }

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LJIILJJIL(int i, int i2) {
        super.LJIILJJIL(i, 0);
        Object objLIZLLL = this.z.LIZLLL(Fragment.class);
        Intrinsics.checkNotNull(objLIZLLL);
        C1179890ghU.LIZ((Fragment) objLIZLLL).b = i;
    }

    @Override // X.InterfaceC1179700ghB
    public final void Cl(GuideSearchWord guideSearchWord, GuideSearchWordsExtra guideSearchWordsExtra, FilterOption filterOption) {
        Intrinsics.checkNotNullParameter(guideSearchWord, "guideSearchWord");
        Object objLIZLLL = this.z.LIZLLL(Fragment.class);
        Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        C1187770guC.LIZIZ((Fragment) objLIZLLL).Zk1(false);
        getGuideSearchItemClickListener().Cl(guideSearchWord, guideSearchWordsExtra, filterOption);
    }

    @Override // X.C1179810ghM, com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView
    public final void LIZLLL(List<GuideSearchWord> wordList, GuideSearchWordsExtra guideSearchWordsExtra, GuideSearchDataBindConfig guideSearchDataBindConfig, String originalKeyword, String str, boolean z, boolean z2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(wordList, "wordList");
        Intrinsics.checkNotNullParameter(originalKeyword, "originalKeyword");
        if (!this.A.d) {
            return;
        }
        if (wordList.size() < 5) {
            wordList = CollectionsKt__CollectionsKt.emptyList();
        }
        super.LIZLLL(wordList, guideSearchWordsExtra, guideSearchDataBindConfig, originalKeyword, str, z, z2);
        SearchBackgroundConfig searchBackgroundConfig = (SearchBackgroundConfig) this.z.LJFF("searchBackgroundConfig");
        if ((searchBackgroundConfig == null || searchBackgroundConfig.getSearchResultBackgroundConfig() == null) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.container)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f08549e);
        }
        Object objLIZLLL = this.z.LIZLLL(Fragment.class);
        Intrinsics.checkNotNull(objLIZLLL);
        getListView().scrollBy(C1179890ghU.LIZ((Fragment) objLIZLLL).b, 0);
        this.A.d = false;
    }
}
