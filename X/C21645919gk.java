package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.19gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21645919gk extends ProfilePageFragmentV2.ProfilePageDelegate {
    public static final /* synthetic */ int LJIILL = 0;
    public C1218280hhP LIZJ;
    public Aweme LIZLLL;
    public ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming LJ;
    public boolean LJFF;
    public boolean LJI;
    public Uri LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public Boolean LJIIL;
    public Boolean LJIILIIL;
    public Integer LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final boolean LJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIILIIL(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Aweme LJ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LIZ() {
        HunterContainerView hunterContainerView;
        EventBusWrapper.unregister(this);
        C1218280hhP c1218280hhP = this.LIZJ;
        if (c1218280hhP != null && (hunterContainerView = c1218280hhP.d) != null) {
            hunterContainerView.LJIJ();
        }
    }

    public C21645919gk() {
        Uri uri = Uri.parse("");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.LJII = uri;
        this.LJIIIIZZ = true;
        this.LJIIIZ = -1;
        this.LJIIJ = true;
        EventBusWrapper.register(this);
    }

    public final void LJIJ() {
        if (!this.LJFF) {
            this.LJI = true;
            return;
        }
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ != null) {
            WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(fragmentActivityLIZJ.getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivityLIZJ.getWindow()));
            windowInsetsControllerCompat.LIZ.LJFF(2);
            if (this.LJIIJJI) {
                windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.statusBars());
            } else {
                windowInsetsControllerCompat.show(WindowInsetsCompat.Type.statusBars());
                windowInsetsControllerCompat.setAppearanceLightStatusBars(!this.LJIIJ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIILLIIL() {
        HunterContainerView hunterContainerView;
        View view;
        HunterContainerView hunterContainerView2;
        C1218280hhP c1218280hhP = this.LIZJ;
        if (c1218280hhP != null && (hunterContainerView2 = c1218280hhP.d) != null) {
            Uri uri = Uri.parse("");
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            HunterContainerView.bind$default(hunterContainerView2, uri, null, null, null, 14, null);
        }
        C1218280hhP c1218280hhP2 = this.LIZJ;
        if (c1218280hhP2 != null && (view = c1218280hhP2.e) != null) {
            view.setVisibility(8);
        }
        C1218280hhP c1218280hhP3 = this.LIZJ;
        if (c1218280hhP3 != null && (hunterContainerView = c1218280hhP3.d) != null) {
            hunterContainerView.setVisibility(8);
        }
        this.LJ = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LIZLLL = null;
        this.LJFF = false;
        this.LJI = false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        if (c895903Vi == null) {
            return;
        }
        JSONObject jSONObject = c895903Vi.LIZIZ;
        jSONObject.optString("eventName");
        jSONObject.optJSONObject("data");
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIIIZZ(final Aweme aweme) {
        this.LIZLLL = aweme;
        C1218280hhP c1218280hhP = this.LIZJ;
        if (c1218280hhP != null) {
            if (c1218280hhP.isAdded()) {
                LJIIZILJ(aweme);
                return;
            }
            FragmentManager fragmentManagerLIZLLL = LIZLLL();
            if (fragmentManagerLIZLLL == null) {
                return;
            }
            fragmentManagerLIZLLL.registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.18Oz
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(fm, "fm");
                    Intrinsics.checkNotNullParameter(f, "f");
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (Intrinsics.areEqual(f, this.a.LIZJ)) {
                        this.a.LJIIZILJ(aweme);
                        fm.unregisterFragmentLifecycleCallbacks(this);
                    }
                }
            }, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIJJI(boolean z) {
        boolean zBooleanValue;
        int iIntValue;
        if (z) {
            LJIJ();
            return;
        }
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(fragmentActivityLIZJ.getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivityLIZJ.getWindow()));
        Boolean bool = this.LJIIL;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        windowInsetsControllerCompat.setAppearanceLightStatusBars(zBooleanValue);
        Integer num = this.LJIILJJIL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 2;
        }
        windowInsetsControllerCompat.LIZ.LJFF(iIntValue);
        if (Intrinsics.areEqual(this.LJIILIIL, Boolean.TRUE)) {
            windowInsetsControllerCompat.show(WindowInsetsCompat.Type.statusBars());
        } else {
            windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.statusBars());
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIL(boolean z) {
        Boolean boolValueOf;
        WindowInsetsCompat rootWindowInsets;
        Boolean boolValueOf2;
        if (z) {
            Integer numValueOf = null;
            if (this.LJIIL == null) {
                FragmentActivity fragmentActivityLIZJ = LIZJ();
                if (fragmentActivityLIZJ != null) {
                    boolValueOf2 = Boolean.valueOf(new WindowInsetsControllerCompat(fragmentActivityLIZJ.getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivityLIZJ.getWindow())).LIZ.LIZJ());
                } else {
                    boolValueOf2 = null;
                }
                this.LJIIL = boolValueOf2;
            }
            if (this.LJIILIIL == null) {
                FragmentActivity fragmentActivityLIZJ2 = LIZJ();
                if (fragmentActivityLIZJ2 != null && (rootWindowInsets = ViewCompat.getRootWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivityLIZJ2.getWindow()))) != null) {
                    boolValueOf = Boolean.valueOf(rootWindowInsets.isVisible(WindowInsetsCompat.Type.statusBars()));
                } else {
                    boolValueOf = null;
                }
                this.LJIILIIL = boolValueOf;
            }
            if (this.LJIILJJIL == null) {
                FragmentActivity fragmentActivityLIZJ3 = LIZJ();
                if (fragmentActivityLIZJ3 != null) {
                    numValueOf = Integer.valueOf(new WindowInsetsControllerCompat(fragmentActivityLIZJ3.getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivityLIZJ3.getWindow())).LIZ.LIZ());
                }
                this.LJIILJJIL = numValueOf;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b1  */
    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager r0 = com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r6 = r0.iterator()
        L11:
            boolean r0 = r6.hasNext()
            r3 = 1
            r5 = 0
            if (r0 == 0) goto L58
            java.lang.Object r4 = r6.next()
            r2 = r4
            com.ss.android.ugc.aweme.feed.alien_card.template.profilepage.IAlienCardProfileLynxDelegateFactory r2 = (com.ss.android.ugc.aweme.feed.alien_card.template.profilepage.IAlienCardProfileLynxDelegateFactory) r2
            com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel r0 = r2.getBusinessId()
            java.lang.String r1 = r0.getBusinessId()
            if (r8 == 0) goto L30
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r8.feedEventCardInfo
            if (r0 == 0) goto L30
            java.lang.String r5 = r0.businessId
        L30:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r0 == 0) goto L11
            boolean r0 = r2.isMeetCondition(r8)
            if (r0 == 0) goto L11
        L3c:
            com.ss.android.ugc.aweme.feed.alien_card.template.profilepage.IAlienCardProfileLynxDelegateFactory r4 = (com.ss.android.ugc.aweme.feed.alien_card.template.profilepage.IAlienCardProfileLynxDelegateFactory) r4
            if (r4 == 0) goto L43
            r4.getDelegate()
        L43:
            com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2$ProfilePageDelegate$LoadAwemeTiming r0 = r7.LJ
            if (r0 != 0) goto L7c
            if (r8 == 0) goto L55
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r8.feedEventCardInfo
            if (r0 == 0) goto L55
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.leftSlideSchema
            if (r0 != 0) goto L5a
        L55:
            java.lang.String r0 = ""
            goto L5a
        L58:
            r4 = r5
            goto L3c
        L5a:
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> La5
            if (r1 == 0) goto Lb1
            java.lang.String r0 = "act_load_aweme_timing"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lb1
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> La5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> La5
            if (r2 == 0) goto Lb1
            int r0 = r2.intValue()
            if (r0 != r3) goto L7d
            com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2$ProfilePageDelegate$LoadAwemeTiming r0 = com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming.OnAwemeChanged
        L7a:
            r7.LJ = r0
        L7c:
            return r0
        L7d:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L87
            com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2$ProfilePageDelegate$LoadAwemeTiming r0 = com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming.OnPageSwipStart
            goto L7a
        L87:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L91
            com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2$ProfilePageDelegate$LoadAwemeTiming r0 = com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming.OnPageSwipEnd
            goto L7a
        L91:
            int r1 = r2.intValue()
            r0 = 4
            if (r1 != r0) goto L9b
            com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2$ProfilePageDelegate$LoadAwemeTiming r0 = com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming.OnPageSwipSelected
            goto L7a
        L9b:
            int r1 = r2.intValue()
            r0 = 5
            if (r1 != r0) goto Lb1
            com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2$ProfilePageDelegate$LoadAwemeTiming r0 = com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming.OnSetUserVisibleHint
            goto L7a
        La5:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pr.pag.del.pro201"
            java.lang.String r0 = "loawtim"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lb1:
            com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2$ProfilePageDelegate$LoadAwemeTiming r0 = com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming.OnPageSwipStart
            goto L7a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21645919gk.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2$ProfilePageDelegate$LoadAwemeTiming");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21645919gk.LJIIZILJ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Fragment LJII(Bundle bundle, Aweme aweme) {
        C1218280hhP c1218280hhP = new C1218280hhP();
        this.LIZJ = c1218280hhP;
        return c1218280hhP;
    }
}
