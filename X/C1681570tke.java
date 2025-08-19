package X;

import Y.AObjectS170S0100000_33;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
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
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0tke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681570tke extends VideoSeekBarControlV1 {
    public static final HashSet<String> k4;
    public boolean C3;
    public boolean G3;
    public boolean H3;
    public final HashMap<Aweme, Boolean> P3;
    public AObjectS170S0100000_33 V3;
    public AbstractC21647719h2 b4;

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public final boolean LJIJJLI() {
        if ((!this.C3 || !this.H3 || !this.G3) && !this.C1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        LJJIIJ(null);
        AObjectS170S0100000_33 aObjectS170S0100000_33 = this.V3;
        if (aObjectS170S0100000_33 != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.removeObserver(aObjectS170S0100000_33);
        }
        this.V3 = null;
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public final Pair<Boolean, Boolean> LJIL() {
        boolean z;
        Aweme aweme = this.E;
        if (aweme != null && Intrinsics.areEqual(this.P3.get(aweme), Boolean.TRUE)) {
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
        k4 = hashSetHashSetOf;
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public final void LJJJI(boolean z) {
        if (LJIJJLI()) {
            super.LJJJI(z);
        } else {
            this.a.LJIILIIL(8, "main update");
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
            this.P3.put(event.LIZIZ, Boolean.TRUE);
        } else {
            this.P3.remove(event.LIZIZ);
        }
        if (Intrinsics.areEqual(event.LIZIZ, this.E)) {
            LJJJI(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1681570tke(C1671620tUb p) {
        FragmentActivity fragmentActivityAsFragmentActivity;
        MutableLiveData<C1008700cFN> mutableLiveData;
        super(p);
        Intrinsics.checkNotNullParameter(p, "p");
        this.C3 = true;
        this.G3 = true;
        this.H3 = true;
        this.P3 = new HashMap<>();
        Context context = this.a.getContext();
        if (context != null && (fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context)) != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityAsFragmentActivity);
            this.b4 = abstractC21647719h2LIZ;
            if (abstractC21647719h2LIZ != null) {
                abstractC21647719h2LIZ.f4537m.observe(fragmentActivityAsFragmentActivity, new AObjectS170S0100000_33(this, 236));
            }
            AbstractC21647719h2 abstractC21647719h2 = this.b4;
            if (abstractC21647719h2 != null && (mutableLiveData = abstractC21647719h2.o) != null) {
                mutableLiveData.observe(fragmentActivityAsFragmentActivity, new C509270JrO(new ALambdaS917S0100000_33(this, 305)));
            }
        }
        EventBusWrapper.register(this);
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0tgx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1681570tke c1681570tke = this.a;
                if (c1681570tke.V3 == null) {
                    c1681570tke.V3 = new AObjectS170S0100000_33(c1681570tke, 235);
                }
                AObjectS170S0100000_33 aObjectS170S0100000_33 = c1681570tke.V3;
                if (aObjectS170S0100000_33 != null) {
                    Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                    C03HC.LIZ().LIZIZ.observeForever(aObjectS170S0100000_33);
                }
            }
        });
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
        if (LJJJJ(event.LIZLLL, event.LIZJ) && LJIJJLI()) {
            LJJJ(event.LIZIZ, event.LIZ, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public void onFullFeedVideoChangeEvent(C1681480tkV event) {
        String aid;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MAIN/video change,et:");
        sb.append(event.LIZIZ);
        sb.append(",aid:");
        Aweme aweme = event.LIZ;
        String aid2 = null;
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
            super.onFullFeedVideoChangeEvent(event);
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

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public void onFullFeedFragmentLifeCycleEvent(C1679660thZ event) {
        String eventType;
        String canonicalName;
        Integer numValueOf;
        String aid;
        Fragment fragmentSl1;
        MutableLiveData<C1008700cFN> mutableLiveData;
        C1008700cFN value;
        String eventType2;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MAIN/lifecycle,");
        IBaseListFragmentPanel iBaseListFragmentPanel = event.LIZJ;
        String str = null;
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
        String str2 = event.LIZLLL;
        if (str2 != null) {
            Context context = this.a.getContext();
            if (context != null) {
                string = Integer.valueOf(context.hashCode()).toString();
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(str2, string)) {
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
                this.H3 = false;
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
        this.H3 = LJJJJ(this.T, this.W);
        AbstractC21647719h2 abstractC21647719h2 = this.b4;
        if (abstractC21647719h2 != null) {
            fragmentSl1 = abstractC21647719h2.Sl1(true);
        } else {
            fragmentSl1 = null;
        }
        this.G3 = C1013600cNH.LIZIZ(fragmentSl1);
        AbstractC21647719h2 abstractC21647719h22 = this.b4;
        if (abstractC21647719h22 != null && (mutableLiveData = abstractC21647719h22.o) != null && (value = mutableLiveData.getValue()) != null) {
            str = value.LIZIZ;
        }
        this.C3 = C1013600cNH.LIZ(str);
        LJJJI(true);
        this.L = 2;
        C21625919dW.LIZIZ = true;
        C1681420tkP c1681420tkP2 = this.L1;
        if (c1681420tkP2 == null) {
            return;
        }
        c1681420tkP2.LIZIZ = true;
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
            java.util.HashSet<java.lang.String> r0 = X.C1681570tke.k4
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
        throw new UnsupportedOperationException("Method not decompiled: X.C1681570tke.LJJJJ(com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, java.lang.String):boolean");
    }
}
