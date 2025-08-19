package X;

import Y.AObserverS401S0200000_44;
import android.os.Bundle;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.uicomponent.FlavorUtils;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19bR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21613019bR extends C1348700l5l {
    public String u = "";

    public final C19ZV LJJJIL(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
        if (videoItemParams == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) == null) {
            return null;
        }
        return (C19ZV) interfaceC1669210tQiLIZ.getAbility(C19ZV.class);
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        LifecycleOwner lifecycleOwner;
        QContext qContext = getQContext();
        Intrinsics.checkNotNull(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (FlavorUtils.Companion.isDylite() && Intrinsics.areEqual("homepage_hot", this.i)) {
            feedItemFragmentVM.u2.observe(fragment, new AbstractC1321470kNq<Float>() { // from class: X.19bS
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Float f) {
                    String str;
                    float fFloatValue = f.floatValue();
                    C21613019bR c21613019bR = this.a;
                    Aweme aweme = c21613019bR.h;
                    if (aweme != null && (str = c21613019bR.u) != null && Intrinsics.areEqual(str, aweme.getAid()) && fFloatValue > 80.0f) {
                        C1GPY c1gpy = C1GPY.LIZIZ;
                        C21613019bR c21613019bR2 = this.a;
                        c1gpy.tryShowEntrance(c21613019bR2.h, c21613019bR2.i);
                    }
                    DowngradeNativeGoldTaskManagerImpl.LIZ().feedProgressAsyncChange(this.a.h, Float.valueOf(fFloatValue));
                }
            });
            feedItemFragmentVM.r.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.16d7
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    if (bool.booleanValue()) {
                        C1GPY c1gpy = C1GPY.LIZIZ;
                        C21613019bR c21613019bR = this.a;
                        c1gpy.tryShowEntrance(c21613019bR.h, c21613019bR.i);
                    }
                }
            });
            feedItemFragmentVM.u1.observe(fragment, new AbstractC1321470kNq<ShareCompleteEvent>() { // from class: X.16d5
                @Override // X.AbstractC1321470kNq, androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    super.onChanged(obj);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1321470kNq
                public final void LIZ(ShareCompleteEvent shareCompleteEvent) {
                    SharePackage sharePackage;
                    IMContact iMContact;
                    String uidS;
                    ShareCompleteEvent event = shareCompleteEvent;
                    Intrinsics.checkNotNullParameter(event, "event");
                    C1GPY c1gpy = C1GPY.LIZIZ;
                    if (c1gpy.isTaskDoing(event.aid) && (sharePackage = event.sharePackage) != null && c1gpy.showDyliteSocialGold(sharePackage.getExtras())) {
                        this.a.getClass();
                        List<IMContact> list = event.contactList;
                        if (list != null && !list.isEmpty()) {
                            List<IMContact> list2 = event.contactList;
                            if (list2 != null) {
                                iMContact = list2.get(0);
                            } else {
                                iMContact = null;
                            }
                        } else {
                            iMContact = event.contact;
                        }
                        String conversationId = "";
                        if (iMContact == null || (uidS = iMContact.getUidS()) == null) {
                            uidS = "";
                        }
                        if (iMContact instanceof IMConversation) {
                            conversationId = ((IMConversation) iMContact).getConversationId();
                        }
                        Pair pair = new Pair(uidS, conversationId);
                        Bundle extras = event.sharePackage.getExtras();
                        String str = event.aid;
                        C21613019bR c21613019bR = this.a;
                        c1gpy.tryAwardShare(extras, str, c21613019bR.h, c21613019bR.i, (String) pair.first, (String) pair.second);
                    }
                }
            });
            if (fragment.getActivity() != null) {
                ((C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment)).o.observe(fragment, new AbstractC1321470kNq<Pair<String, Integer>>() { // from class: X.16d6
                    @Override // X.AbstractC1321470kNq
                    public final void LIZ(Pair<String, Integer> pair) {
                        Pair<String, Integer> stringIntegerPair = pair;
                        Intrinsics.checkNotNullParameter(stringIntegerPair, "stringIntegerPair");
                        Integer num = stringIntegerPair.second;
                        if (num != null && num.intValue() == 1) {
                            C1GPY c1gpy = C1GPY.LIZIZ;
                            C21613019bR c21613019bR = this.a;
                            c1gpy.tryShowEntrance(c21613019bR.h, c21613019bR.i);
                        }
                    }
                });
            }
            C1GPY.LIZIZ.taskLiveDate().observe(fragment, new AObserverS401S0200000_44(this, (C1025120cfr) fragment, 4));
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                Aweme awemeAl1 = C2002107m4.al1(activity);
                if (awemeAl1 != null) {
                    this.u = awemeAl1.getAid();
                }
                if (ViewLeakFixV3.LIZ()) {
                    VideoItemParams videoItemParams = this.g;
                    if (videoItemParams == null || (lifecycleOwner = videoItemParams.feedItemFragment) == null) {
                        return;
                    }
                } else {
                    lifecycleOwner = activity;
                }
                C2002107m4.Yk1(activity, lifecycleOwner, new InterfaceC2137908Ja() { // from class: X.19bU
                    @Override // X.InterfaceC2137908Ja
                    public final void Uj(Aweme aweme) {
                        if (aweme == null) {
                            this.a.u = "";
                        } else {
                            this.a.u = aweme.getAid();
                        }
                    }
                });
            }
        }
    }
}
