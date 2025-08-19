package X;

import Y.AObjectS170S0100000_33;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0tkd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681560tkd extends VideoSeekBarControlV1 {
    public static final HashSet<String> V3;
    public boolean C3;
    public boolean G3;
    public final HashMap<Aweme, Boolean> H3;
    public AObjectS170S0100000_33 P3;

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public final boolean LJIJJLI() {
        if (this.C3 && this.G3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        LJJIIJ(null);
        AObjectS170S0100000_33 aObjectS170S0100000_33 = this.P3;
        if (aObjectS170S0100000_33 != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.removeObserver(aObjectS170S0100000_33);
        }
        this.P3 = null;
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public final Pair<Boolean, Boolean> LJIL() {
        boolean z;
        Aweme aweme = this.E;
        if (aweme != null && Intrinsics.areEqual(this.H3.get(aweme), Boolean.TRUE)) {
            Boolean bool = Boolean.FALSE;
            if (this.a.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            return TuplesKt.to(bool, Boolean.valueOf(z));
        }
        return null;
    }

    static {
        HashSet<String> hashSetHashSetOf = SetsKt__SetsKt.hashSetOf("homepage_hot", "homepage_follow", "homepage_fresh", "homepage_familiar", "friends_watching", "homepage_learn", "homepage_pad_game", "homepage_pad_kids", "homepage_mediumvideo_feed", "homepage_discovery");
        FullFeedExtensionsFactory.w0.getClass();
        Map<String, FullFeedExtensionsFactory> map = FullFeedExtensionsFactory.Companion.LIZIZ;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((FullFeedExtensionsFactory) ((Map.Entry) it.next()).getValue()).LJIJI().getEventType());
        }
        hashSetHashSetOf.addAll(arrayList);
        V3 = hashSetHashSetOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1681560tkd(C1671620tUb p) {
        super(p);
        Intrinsics.checkNotNullParameter(p, "p");
        this.C3 = true;
        this.G3 = true;
        this.H3 = new HashMap<>();
        EventBusWrapper.register(this);
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0tgv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1681560tkd c1681560tkd = this.a;
                if (c1681560tkd.P3 == null) {
                    c1681560tkd.P3 = new AObjectS170S0100000_33(c1681560tkd, 234);
                }
                AObjectS170S0100000_33 aObjectS170S0100000_33 = c1681560tkd.P3;
                if (aObjectS170S0100000_33 != null) {
                    Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                    C03HC.LIZ().LIZIZ.observeForever(aObjectS170S0100000_33);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public final void LJJJI(boolean z) {
        if ((!this.C3 || !this.G3) && !this.C1) {
            this.a.LJIILIIL(8, "main update");
        } else {
            super.LJJJI(z);
        }
    }

    @Subscribe
    public final void onChapterRepeat(C2299408sv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.setChapterRepeat(event.LIZ);
        this.a.LJIILL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onExitBasicModeEvent(C18QP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a.getVisibility() == 4) {
            LJJJI(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    @Subscribe
    public void onPlayerControllerRenderFirstFrameEvent(C1681590tkg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJJJJ(event.LIZLLL, event.LIZIZ)) {
            super.onPlayerControllerRenderFirstFrameEvent(event);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateSeekBar(C1681610tki event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ) {
            this.a.LJIILIIL(8, "main NeedVisibleEvent 1");
        }
    }

    @Subscribe
    public final void onAwemeRevocableDislikeEvent(C948703gY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            this.H3.put(event.LIZIZ, Boolean.TRUE);
        } else {
            this.H3.remove(event.LIZIZ);
        }
        if (Intrinsics.areEqual(event.LIZIZ, this.E)) {
            LJJJI(true);
        }
    }

    @Subscribe
    public final void onFullFeedFragmentPageStateChangeEvent(C1681550tkc event) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MAIN/page state change, ");
        sb.append(event.LIZJ);
        sb.append(", ");
        sb.append(event.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",eT: ");
        sb2.append(this.W);
        sb2.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
        String aid = null;
        if (iBaseListFragmentPanel != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(",id:");
        Aweme aweme = this.E;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb2.append(aid);
        sb2.append(",pl:");
        sb2.append(this.T);
        sb2.append(",hs:");
        sb2.append(hashCode());
        sb2.append(",tc:");
        sb2.append(this.f11120J);
        sb2.append(",st:");
        sb2.append(this.a.getState());
        sb2.append(",v:");
        sb2.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        if (LJJJJ(event.LIZLLL, event.LIZJ)) {
            LJJJ(event.LIZIZ, event.LIZ, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    @Subscribe
    public void onPlayerControllerVideoStatusEvent(PlayerControllerVideoStatusEvent event) {
        String aid;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MAIN/video status,");
        sb.append(event.LIZIZ);
        sb.append(',');
        Aweme aweme = event.LIZ;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(',');
        sb.append(event.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",eT: ");
        sb2.append(this.W);
        sb2.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
        if (iBaseListFragmentPanel != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(",id:");
        Aweme aweme2 = this.E;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        sb2.append(aid2);
        sb2.append(",pl:");
        sb2.append(this.T);
        sb2.append(",hs:");
        sb2.append(hashCode());
        sb2.append(",tc:");
        sb2.append(this.f11120J);
        sb2.append(",st:");
        sb2.append(this.a.getState());
        sb2.append(",v:");
        sb2.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        if (LJJJJ(event.LIZLLL, event.LIZIZ)) {
            super.onPlayerControllerVideoStatusEvent(event);
        }
    }

    @Subscribe
    public final void onTabChange(C1008700cFN event) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MAIN/tab change, ");
        sb.append(event.LIZ);
        sb.append(" to ");
        sb.append(event.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",eT: ");
        sb2.append(this.W);
        sb2.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
        String aid = null;
        if (iBaseListFragmentPanel != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(",id:");
        Aweme aweme = this.E;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb2.append(aid);
        sb2.append(",pl:");
        sb2.append(this.T);
        sb2.append(",hs:");
        sb2.append(hashCode());
        sb2.append(",tc:");
        sb2.append(this.f11120J);
        sb2.append(",st:");
        sb2.append(this.a.getState());
        sb2.append(",v:");
        sb2.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        if (!Intrinsics.areEqual("NOTIFICATION", event.LIZIZ) && !Intrinsics.areEqual("USER", event.LIZIZ) && !Intrinsics.areEqual("THEATER", event.LIZIZ)) {
            this.C3 = true;
        } else {
            this.a.LJIILIIL(8, "main tab change");
            this.C3 = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    @Subscribe
    public void onFullFeedFragmentLifeCycleEvent(C1679660thZ event) {
        String eventType;
        String canonicalName;
        Integer numValueOf;
        String aid;
        String eventType2;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MAIN/lifecycle,");
        IBaseListFragmentPanel iBaseListFragmentPanel = event.LIZJ;
        String string = null;
        if (iBaseListFragmentPanel != null) {
            eventType = iBaseListFragmentPanel.getEventType();
        } else {
            eventType = null;
        }
        sb.append(eventType);
        sb.append(',');
        sb.append(event.LIZ);
        sb.append(',');
        IBaseListFragmentPanel iBaseListFragmentPanel2 = event.LIZJ;
        if (iBaseListFragmentPanel2 != null) {
            canonicalName = iBaseListFragmentPanel2.getClass().getCanonicalName();
        } else {
            canonicalName = null;
        }
        sb.append(canonicalName);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",eT: ");
        sb2.append(this.W);
        sb2.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel3 = this.T;
        if (iBaseListFragmentPanel3 != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel3.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(",id:");
        Aweme aweme = this.E;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append(",pl:");
        sb2.append(this.T);
        sb2.append(",hs:");
        sb2.append(hashCode());
        sb2.append(",tc:");
        sb2.append(this.f11120J);
        sb2.append(",st:");
        sb2.append(this.a.getState());
        sb2.append(",v:");
        sb2.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        String str = event.LIZLLL;
        if (str != null) {
            Context context = this.a.getContext();
            if (context != null) {
                string = Integer.valueOf(context.hashCode()).toString();
            }
            if (!Intrinsics.areEqual(str, string)) {
                return;
            }
        }
        LJJIII(event.LIZIZ);
        LJJIIJ(event.LIZJ);
        IBaseListFragmentPanel iBaseListFragmentPanel4 = this.T;
        if (iBaseListFragmentPanel4 != null && (eventType2 = iBaseListFragmentPanel4.getEventType()) != null) {
            LJJIIJZLJL(eventType2);
        }
        int i = event.LIZ;
        if (i != 1) {
            if (i == 2) {
                this.G3 = false;
                this.a.LJIILIIL(8, "main fragment pause");
                this.b.setVisibility(8);
                C21625919dW.LIZIZ = false;
                C1681420tkP c1681420tkP = this.L1;
                if (c1681420tkP != null) {
                    c1681420tkP.LIZIZ = false;
                    return;
                }
                return;
            }
            return;
        }
        this.G3 = LJJJJ(this.T, this.W);
        LJJJI(true);
        this.L = 2;
        C21625919dW.LIZIZ = true;
        C1681420tkP c1681420tkP2 = this.L1;
        if (c1681420tkP2 == null) {
            return;
        }
        c1681420tkP2.LIZIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    @Subscribe(sticky = true)
    public void onFullFeedVideoChangeEvent(C1681480tkV event) {
        String aid;
        Integer numValueOf;
        String aid2;
        FragmentActivity fragmentActivityAsFragmentActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MAIN/video change,et:");
        sb.append(event.LIZIZ);
        sb.append(",aid:");
        Aweme aweme = event.LIZ;
        Fragment fragmentSl1 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",panel:");
        sb.append(event.LIZLLL.getClass().getCanonicalName());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",eT: ");
        sb2.append(this.W);
        sb2.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
        if (iBaseListFragmentPanel != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(",id:");
        Aweme aweme2 = this.E;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        sb2.append(aid2);
        sb2.append(",pl:");
        sb2.append(this.T);
        sb2.append(",hs:");
        sb2.append(hashCode());
        sb2.append(",tc:");
        sb2.append(this.f11120J);
        sb2.append(",st:");
        sb2.append(this.a.getState());
        sb2.append(",v:");
        sb2.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        if (this.T == null) {
            Context context = this.a.getContext();
            if (context != null && (fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context)) != null) {
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityAsFragmentActivity);
                if (abstractC21647719h2LIZ != null) {
                    fragmentSl1 = abstractC21647719h2LIZ.Sl1(true);
                }
            }
            if (fragmentSl1 instanceof InterfaceC1681770tky) {
                IBaseListFragmentPanel iBaseListFragmentPanelLl = ((InterfaceC1681770tky) fragmentSl1).Ll();
                if (iBaseListFragmentPanelLl != null && !Intrinsics.areEqual(event.LIZLLL, iBaseListFragmentPanelLl)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("MAIN/video change from different feed page current: ");
                    sb3.append(fragmentSl1);
                    sb3.append(", ");
                    sb3.append(iBaseListFragmentPanelLl);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease2);
                    sb4.append(",eT: ");
                    sb4.append(this.W);
                    CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb4));
                    return;
                }
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("MAIN/video change from different page, " + fragmentSl1);
                sb5.append(",eT: ");
                sb5.append(this.W);
                CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb5));
                return;
            }
        }
        if (LJJJJ(event.LIZLLL, event.LIZIZ)) {
            super.onFullFeedVideoChangeEvent(event);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJ(com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel r4, java.lang.String r5) {
        /*
            r3 = this;
            r2 = 0
            if (r4 == 0) goto Le
            com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel r0 = r3.T
            if (r0 == 0) goto Le
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto Le
            return r2
        Le:
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 != 0) goto L39
            if (r4 == 0) goto L37
            androidx.fragment.app.Fragment r0 = r4.getFragment()
            if (r0 == 0) goto L37
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
        L22:
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 != 0) goto L39
            r1 = 0
        L27:
            boolean r0 = r3.C1
            if (r0 != 0) goto L35
            if (r1 == 0) goto L36
            java.util.HashSet<java.lang.String> r0 = X.C1681560tkd.V3
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r5)
            if (r0 == 0) goto L36
        L35:
            r2 = 1
        L36:
            return r2
        L37:
            r0 = 0
            goto L22
        L39:
            r1 = 1
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1681560tkd.LJJJJ(com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, java.lang.String):boolean");
    }
}
