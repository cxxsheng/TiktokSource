package X;

import Y.AConsumerS94S0100000_6;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.overscroll.IOverScrollDecor;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.ICommonTouchListener;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ao2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277870Ao2 implements InterfaceC279340AqP {
    public LiveVerticalViewPager LIZ;
    public AbstractC272200Aet LIZIZ;
    public Fragment LIZJ;
    public FragmentActivity LIZLLL;
    public IOverScrollDecor LJ;
    public InterfaceC277210Amy LJFF;
    public C04KJ LJI;
    public String LJII;
    public String LJIIIIZZ;
    public InterfaceC273880Ahb LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final C277860Ao1 LJIILJJIL = new C277860Ao1();

    public final InterfaceC275220Ajl LIZLLL() {
        LiveVerticalViewPager liveVerticalViewPager;
        Object obj = this.LJFF;
        if (obj != null && ((PagerAdapter) obj).getCount() != 0 && (liveVerticalViewPager = this.LIZ) != null) {
            return ((C277150Ams) this.LJFF).LJJII(liveVerticalViewPager.getCurrentItem());
        }
        return null;
    }

    public final void LJIIJ() {
        if (C277830Any.LJFF()) {
            this.LIZ.setDampingFactor(1.0f, true);
            LJIIIIZZ("resetViewPageFactor is called");
        }
    }

    @Override // X.InterfaceC279340AqP
    public final String LIZ() {
        C277860Ao1 c277860Ao1 = this.LJIILJJIL;
        c277860Ao1.getClass();
        String strLIZJ = C277860Ao1.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c277860Ao1.LIZLLL(strLIZJ));
        sb.append('-');
        sb.append(c277860Ao1.LJ(strLIZJ));
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC279340AqP
    public final boolean LIZIZ() {
        C277860Ao1 c277860Ao1 = this.LJIILJJIL;
        c277860Ao1.getClass();
        if (C277830Any.LIZJ()) {
            String strLIZJ = C277860Ao1.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c277860Ao1.LIZIZ);
            sb.append('-');
            sb.append(c277860Ao1.LIZJ);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canLoadMoreWhenEmpty.enterSource = ");
            sb2.append(strLIZJ);
            sb2.append(", followEnterSource:");
            sb2.append(strRelease);
            C277830Any.LJII(StringBuilderCache.release(sb2));
            if (C277830Any.LIZLLL(strLIZJ) || C277830Any.LIZLLL(strRelease)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String LJ() {
        C277860Ao1 c277860Ao1 = this.LJIILJJIL;
        c277860Ao1.getClass();
        String strLIZJ = C277860Ao1.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c277860Ao1.LIZLLL(strLIZJ));
        sb.append('_');
        sb.append(c277860Ao1.LJ(strLIZJ));
        String strRelease = StringBuilderCache.release(sb);
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(c277860Ao1.LJFF)) {
            Uri uri = Uri.parse(c277860Ao1.LJFF);
            C1440650nU4 c1440650nU4 = new C1440650nU4("/webcast/feed/");
            if (uri != null) {
                TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(queryParameterNames, 10));
                for (String str : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    arrayList.add(TuplesKt.to(str, queryParameter));
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (!c277860Ao1.LIZ.contains(pair.getFirst())) {
                        c1440650nU4.LIZLLL((String) pair.getFirst(), (String) pair.getSecond());
                    }
                }
            }
            c1440650nU4.LIZLLL("source_key", strRelease);
            c1440650nU4.LIZIZ("need_map", 1);
            c1440650nU4.LIZIZ("show_type", 2);
            String strLJ = c1440650nU4.LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
            return strLJ;
        }
        C1440650nU4 c1440650nU42 = new C1440650nU4("/webcast/feed/");
        c1440650nU42.LIZLLL("source_key", strRelease);
        c1440650nU42.LIZIZ("need_map", 1);
        c1440650nU42.LIZIZ("show_type", 2);
        String strLJ2 = c1440650nU42.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ2, "build(...)");
        return strLJ2;
    }

    public static void LJIIIIZZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomFeedEmptyController,");
        sb.append(str);
        StringBuilderCache.release(sb);
        C277840Anz c277840Anz = C277830Any.LIZ;
    }

    public static void LJIIIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomFeedEmptyController,");
        sb.append(str);
        C277830Any.LJII(StringBuilderCache.release(sb));
    }

    public final void LJIIJJI(MotionEvent motionEvent) {
        if (!this.LJIILIIL) {
            return;
        }
        InterfaceC275220Ajl interfaceC275220AjlLIZLLL = LIZLLL();
        if (interfaceC275220AjlLIZLLL != null && (interfaceC275220AjlLIZLLL.getRealAction() instanceof C04KJ)) {
            C04KJ c04kj = (C04KJ) interfaceC275220AjlLIZLLL.getRealAction();
            if (motionEvent != null) {
                if (motionEvent.getAction() == 1) {
                    C04KJ c04kj2 = this.LJI;
                    if (c04kj2 != null) {
                        c04kj2.resetRecommendSwipeState(false);
                    }
                    c04kj.setUpPositionOffset(Math.abs(motionEvent.getY() - this.LJIIJ) / C1621630sBy.LJIIZILJ(this.LIZLLL));
                    c04kj.checkSwipe();
                    this.LJIILIIL = false;
                    return;
                }
                return;
            }
            C04KJ c04kj3 = this.LJI;
            if (c04kj3 != null) {
                c04kj3.resetRecommendSwipeState(false);
            }
            this.LIZ.setDampingFactor(1.0f, true);
            c04kj.checkSwipe();
            c04kj.resetRecommendSwipeState(false);
            this.LJIILIIL = false;
            return;
        }
        LJIIJ();
    }

    public final void LJII(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadmoreRecommendLive curIndex = ");
        sb.append(i);
        LJIIIZ(StringBuilderCache.release(sb));
        C277860Ao1 c277860Ao1 = this.LJIILJJIL;
        c277860Ao1.getClass();
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(c277860Ao1.LIZIZ) && loaderUtil.isNotNullOrEmpty(c277860Ao1.LIZJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c277860Ao1.LIZIZ);
            sb2.append('-');
            sb2.append(c277860Ao1.LIZJ);
            String enterSource = StringBuilderCache.release(sb2);
            C277840Anz c277840Anz = C277830Any.LIZ;
            Intrinsics.checkNotNullParameter(enterSource, "enterSource");
            C1414905Yy c1414905Yy = C277830Any.LIZ.LIZIZ().get(enterSource);
            if (c1414905Yy != null && c1414905Yy.LIZIZ()) {
                return;
            }
        }
        if (LIZIZ()) {
            InterfaceC272740Afl interfaceC272740Afl = this.LIZIZ;
            if (interfaceC272740Afl instanceof InterfaceC277890Ao4) {
                InterfaceC277890Ao4 interfaceC277890Ao4 = (InterfaceC277890Ao4) interfaceC272740Afl;
                String followReqFrom = interfaceC277890Ao4.getRequestFrom();
                String url = interfaceC277890Ao4.getCurUrl();
                C277860Ao1 c277860Ao12 = this.LJIILJJIL;
                c277860Ao12.getClass();
                Intrinsics.checkNotNullParameter(followReqFrom, "followReqFrom");
                Intrinsics.checkNotNullParameter(url, "url");
                if (loaderUtil.isNotNullOrEmpty(c277860Ao12.LIZIZ) && loaderUtil.isNotNullOrEmpty(c277860Ao12.LIZJ)) {
                    C277830Any.LJII("setRequestParam has called, so skiped.");
                } else {
                    c277860Ao12.LJFF = url;
                    c277860Ao12.LIZIZ = C277860Ao1.LIZ();
                    c277860Ao12.LIZJ = C277860Ao1.LIZIZ();
                    c277860Ao12.LIZLLL = c277860Ao12.LIZLLL(C277860Ao1.LIZJ());
                    c277860Ao12.LJ = c277860Ao12.LJ(C277860Ao1.LIZJ());
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ILiveRoomListDataEmpty loadmoreRecommendLive curIndex = ");
                sb3.append(i);
                LJIIIZ(StringBuilderCache.release(sb3));
                interfaceC277890Ao4.LJIIIIZZ(LJ());
                interfaceC277890Ao4.LJFF(i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJFF(int i, AbstractC272200Aet abstractC272200Aet) {
        boolean zLJIILIIL;
        this.LJIILJJIL.getClass();
        if (abstractC272200Aet instanceof InterfaceC277890Ao4) {
            zLJIILIIL = ((InterfaceC277890Ao4) abstractC272200Aet).LJIILIIL();
        } else {
            zLJIILIIL = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFeedSourceEmpty curIndex = ");
        sb.append(i);
        sb.append(", isEmpty = ");
        sb.append(zLJIILIIL);
        StringBuilderCache.release(sb);
        C277840Anz c277840Anz = C277830Any.LIZ;
        return zLJIILIIL;
    }

    public final void LJIILJJIL(Bundle bundle, Bundle bundle2) {
        if (LIZIZ()) {
            if (bundle2 != null) {
                bundle2.putString("enter_from_merge", this.LJIIIIZZ);
                bundle2.putString("enter_method", this.LJII);
            }
            if (bundle != null) {
                bundle.putString("enter_from_merge", this.LJIIIIZZ);
                bundle.putString("enter_method", this.LJII);
            }
        }
    }

    public final boolean LIZJ(int i, int i2) {
        AbstractC272200Aet abstractC272200Aet;
        Bundle bundleLJIIJJI;
        Bundle bundleLJIIJJI2;
        if (!LIZIZ() || (abstractC272200Aet = this.LIZIZ) == null || i < 0 || i >= abstractC272200Aet.size() || i2 < 0 || i2 >= this.LIZIZ.size()) {
            return false;
        }
        FeedItem feedItemLJIJI = this.LIZIZ.LJIJI(i);
        FeedItem feedItemLJIJI2 = this.LIZIZ.LJIJI(i2);
        if (C277830Any.LIZ.LIZJ() && feedItemLJIJI != null && feedItemLJIJI2 != null && (C277160Amt.LIZIZ(feedItemLJIJI) || C277160Amt.LIZIZ(feedItemLJIJI2) || feedItemLJIJI.type == 22 || feedItemLJIJI2.type == 22)) {
            return false;
        }
        AbstractC272200Aet abstractC272200Aet2 = this.LIZIZ;
        if (abstractC272200Aet2 != null) {
            bundleLJIIJJI = abstractC272200Aet2.LJIIJJI(i);
        } else {
            bundleLJIIJJI = null;
        }
        AbstractC272200Aet abstractC272200Aet3 = this.LIZIZ;
        if (abstractC272200Aet3 != null) {
            bundleLJIIJJI2 = abstractC272200Aet3.LJIIJJI(i2);
        } else {
            bundleLJIIJJI2 = null;
        }
        String unreadExtraF = bundleLJIIJJI.getString("live.intent.extra.LIVE_FOLLOW_RECOMMEND_UNREAD_EXTRA", "");
        String unreadExtraR = bundleLJIIJJI2.getString("live.intent.extra.LIVE_FOLLOW_RECOMMEND_UNREAD_EXTRA", "");
        Intrinsics.checkNotNullParameter(unreadExtraF, "unreadExtraF");
        Intrinsics.checkNotNullParameter(unreadExtraR, "unreadExtraR");
        if (C277830Any.LJIIL()) {
            boolean z = false;
            boolean z2 = false;
            for (String str : C277830Any.LIZLLL) {
                if (StringsKt__StringsKt.contains$default((CharSequence) unreadExtraF, (CharSequence) str, false, 2, (Object) null)) {
                    z = true;
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) unreadExtraR, (CharSequence) str, false, 2, (Object) null)) {
                    z2 = true;
                }
            }
            if (z || !z2) {
                return false;
            }
        } else if (StringsKt__StringsKt.contains$default((CharSequence) unreadExtraF, (CharSequence) "follow_recommend_", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) unreadExtraR, (CharSequence) "follow_recommend_", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final boolean LJI(int i, int i2, boolean z) {
        boolean z2;
        boolean z3;
        C277840Anz c277840Anz = C277830Any.LIZ;
        if (c277840Anz.LJI() != 4) {
            return false;
        }
        String str = this.LJIIIIZZ;
        String str2 = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        C1414905Yy c1414905Yy = c277840Anz.LIZIZ().get(StringBuilderCache.release(sb));
        if (c1414905Yy != null && c1414905Yy.LIZLLL() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        loop0: while (true) {
            z3 = true;
            for (Map.Entry<String, C1414905Yy> entry : c277840Anz.LIZIZ().entrySet()) {
                if (entry.getValue().LJFF().equals(str) && entry.getValue().LJI().equals(str2)) {
                    if (entry.getValue().LIZLLL() != 0) {
                        z3 = false;
                    }
                }
            }
        }
        if ((!z2 && !z3) || z) {
            return false;
        }
        return LIZJ(i, i2);
    }

    public final void LJIILL(int i, int i2, boolean z) {
        Bundle bundleLJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateEnterParam is called is isSlideUp = ");
        sb.append(z);
        sb.append(", position = ");
        sb.append(i);
        sb.append(", recState = ");
        sb.append(i2);
        LJIIIIZZ(StringBuilderCache.release(sb));
        if (z) {
            C277860Ao1 c277860Ao1 = this.LJIILJJIL;
            String str = c277860Ao1.LJ;
            this.LJII = str;
            String str2 = c277860Ao1.LIZLLL;
            this.LJIIIIZZ = str2;
            InterfaceC273880Ahb interfaceC273880Ahb = this.LJIIIZ;
            if (interfaceC273880Ahb != null) {
                interfaceC273880Ahb.LIZ(str2, str);
            }
            InterfaceC272740Afl interfaceC272740Afl = this.LIZIZ;
            if (interfaceC272740Afl instanceof InterfaceC277890Ao4) {
                ((InterfaceC277890Ao4) interfaceC272740Afl).LJIIIIZZ(LJ());
            }
        } else {
            C277860Ao1 c277860Ao12 = this.LJIILJJIL;
            String str3 = c277860Ao12.LIZJ;
            this.LJII = str3;
            String str4 = c277860Ao12.LIZIZ;
            this.LJIIIIZZ = str4;
            InterfaceC273880Ahb interfaceC273880Ahb2 = this.LJIIIZ;
            if (interfaceC273880Ahb2 != null) {
                interfaceC273880Ahb2.LIZ(str4, str3);
            }
            InterfaceC272740Afl interfaceC272740Afl2 = this.LIZIZ;
            if (interfaceC272740Afl2 instanceof InterfaceC277890Ao4) {
                ((InterfaceC277890Ao4) interfaceC272740Afl2).LJIIIIZZ(this.LJIILJJIL.LJFF);
            }
        }
        Object obj = this.LJFF;
        if (obj != null && i <= ((PagerAdapter) obj).getCount()) {
            AbstractC272200Aet abstractC272200Aet = this.LIZIZ;
            if (abstractC272200Aet != null) {
                bundleLJIIJJI = abstractC272200Aet.LJIIJJI(i);
            } else {
                bundleLJIIJJI = null;
            }
            LJIILJJIL(bundleLJIIJJI, RoomBundleUtilsKt.getEnterLiveExtra(bundleLJIIJJI));
        }
    }

    public final void LJIILIIL(C04KJ c04kj, float f, boolean z, boolean z2, float f2) {
        String str;
        c04kj.showRecommendSwipe(f, Math.max(0.9f, Math.abs((1.0f - f) - 1.0E-4f)), z, this.LJIIJJI, z2, f2, this.LIZ, this.LJIIIIZZ, this.LJII);
        IOverScrollDecor iOverScrollDecor = this.LJ;
        if (iOverScrollDecor != null) {
            View headerView = iOverScrollDecor.getHeaderView();
            UIUtils.setViewVisibility(this.LJ.getFooterView(), 8);
            UIUtils.setViewVisibility(headerView, 8);
        }
        if (!this.LJIIL) {
            LJIIIZ("isReportRecommendData is called");
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (z) {
                str = "down";
            } else {
                str = "up";
            }
            linkedHashMap.put("draw_action", str);
            iLiveLoggerLIZLLL.sendLog("livesdk_end_to_recommend_draw_show", linkedHashMap, new C274780Aj3(), Room.class);
            this.LJIIL = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL(LiveVerticalViewPager liveVerticalViewPager, AbstractC272200Aet abstractC272200Aet, Fragment fragment, IOverScrollDecor iOverScrollDecor, C277150Ams c277150Ams, String str, String str2, InterfaceC273880Ahb interfaceC273880Ahb) {
        LJIIIZ("setup is set");
        this.LIZ = liveVerticalViewPager;
        this.LIZIZ = abstractC272200Aet;
        if (abstractC272200Aet instanceof InterfaceC277890Ao4) {
            ((InterfaceC277890Ao4) abstractC272200Aet).LIZIZ(this);
        }
        this.LIZJ = fragment;
        if (fragment != null) {
            this.LIZLLL = fragment.getActivity();
        }
        this.LJ = iOverScrollDecor;
        this.LJFF = c277150Ams;
        this.LJIIIIZZ = str;
        this.LJII = str2;
        this.LJIIIZ = interfaceC273880Ahb;
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1414805Yx.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this.LIZJ))).LIZ(new AConsumerS94S0100000_6(this, 416));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySetFollowEmptyRecListener is Call isLoad:");
        sb.append(LIZIZ());
        LJIIIZ(StringBuilderCache.release(sb));
        if (LIZIZ()) {
            LJIIIZ("trySetFollowEmptyRecListener commonListener is set");
            this.LIZ.setCommonTouchListener(new ICommonTouchListener() { // from class: X.0Ao3
                @Override // com.bytedance.android.livesdk.widget.ICommonTouchListener
                public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                    LiveVerticalViewPager liveVerticalViewPager2;
                    boolean z;
                    if (!C277830Any.LJFF() || C279790Ar8.gl1() || (liveVerticalViewPager2 = this.LIZ.LIZ) == null) {
                        return false;
                    }
                    int currentItem = liveVerticalViewPager2.getCurrentItem();
                    if (motionEvent.getY() <= this.LIZ.LIZ.getInitialMotionY()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C277870Ao2 c277870Ao2 = this.LIZ;
                    int i = currentItem + 1;
                    c277870Ao2.getClass();
                    if ((C277830Any.LJFF() && z && c277870Ao2.LIZJ(currentItem, i)) || this.LIZ.LJI(currentItem - 1, currentItem, z)) {
                        this.LIZ.getClass();
                        C277870Ao2.LJIIIZ("onInterceptTouchEvent is called. mIsBeingDragged is true");
                        this.LIZ.LIZ.setDampingFactor(0.99f, false);
                    }
                    return false;
                }

                @Override // com.bytedance.android.livesdk.widget.ICommonTouchListener
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    boolean z;
                    LiveVerticalViewPager liveVerticalViewPager2;
                    int currentItem;
                    InterfaceC275220Ajl interfaceC275220AjlLJJII;
                    LiveVerticalViewPager liveVerticalViewPager3;
                    int currentItem2;
                    InterfaceC275220Ajl interfaceC275220AjlLJJII2;
                    if (!C277830Any.LIZJ() || C279790Ar8.gl1()) {
                        return false;
                    }
                    C277870Ao2 c277870Ao2 = this.LIZ;
                    if (c277870Ao2.LJIIJ <= 0.0f) {
                        c277870Ao2.LJIIJ = c277870Ao2.LIZ.getInitialMotionY();
                        C277870Ao2 c277870Ao22 = this.LIZ;
                        c277870Ao22.LJIIJJI = c277870Ao22.LIZ.getCurrentItem();
                        this.LIZ.LJIIL = false;
                    }
                    C277870Ao2 c277870Ao23 = this.LIZ;
                    c277870Ao23.getClass();
                    float fAbs = Math.abs(motionEvent.getY() - c277870Ao23.LJIIJ);
                    if (fAbs >= 0.001d) {
                        if (motionEvent.getY() - c277870Ao23.LJIIJ < 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (C277830Any.LJFF()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("transformFollowingLiveScene swipe event.getY() = ");
                            sb2.append(motionEvent.getY());
                            sb2.append(", mStartY = ");
                            sb2.append(c277870Ao23.LJIIJ);
                            sb2.append("， event.action = ");
                            sb2.append(motionEvent.getAction());
                            C277870Ao2.LJIIIIZZ(StringBuilderCache.release(sb2));
                            float fLJIIZILJ = fAbs / C1621630sBy.LJIIZILJ(c277870Ao23.LIZLLL);
                            int currentItem3 = c277870Ao23.LIZ.getCurrentItem();
                            int i = currentItem3 + 1;
                            if ((C277830Any.LJFF() && z && c277870Ao23.LIZJ(currentItem3, i)) || c277870Ao23.LJI(currentItem3 - 1, currentItem3, z)) {
                                C277870Ao2.LJIIIIZZ("tryVideoContainerScale is called");
                                c277870Ao23.LJIILIIL = true;
                                float y = motionEvent.getY() - c277870Ao23.LJIIJ;
                                InterfaceC275220Ajl interfaceC275220AjlLIZLLL = c277870Ao23.LIZLLL();
                                if (interfaceC275220AjlLIZLLL != null && (interfaceC275220AjlLIZLLL.getRealAction() instanceof C04KJ)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("tryVideoContainerScale is called currentFragment  hashcode = ");
                                    sb3.append(interfaceC275220AjlLIZLLL.hashCode());
                                    sb3.append(",  is try vidoe scale");
                                    C277870Ao2.LJIIIIZZ(StringBuilderCache.release(sb3));
                                    c277870Ao23.LJIILIIL((C04KJ) interfaceC275220AjlLIZLLL.getRealAction(), fLJIIZILJ, z, true, y);
                                } else {
                                    c277870Ao23.LJIIJ();
                                }
                                if (z) {
                                    Object obj = c277870Ao23.LJFF;
                                    if (obj != null && ((PagerAdapter) obj).getCount() != 0 && (liveVerticalViewPager3 = c277870Ao23.LIZ) != null && (currentItem2 = liveVerticalViewPager3.getCurrentItem() + 1) >= 0 && currentItem2 < ((PagerAdapter) c277870Ao23.LJFF).getCount() && (interfaceC275220AjlLJJII2 = ((C277150Ams) c277870Ao23.LJFF).LJJII(currentItem2)) != null && (interfaceC275220AjlLJJII2.getRealAction() instanceof C04KJ)) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("tryVideoContainerScale is called nextFragment  hashcode = ");
                                        sb4.append(interfaceC275220AjlLJJII2.hashCode());
                                        sb4.append(",  is try vidoe scale");
                                        C277870Ao2.LJIIIIZZ(StringBuilderCache.release(sb4));
                                        C04KJ c04kj = (C04KJ) interfaceC275220AjlLJJII2.getRealAction();
                                        c277870Ao23.LJI = c04kj;
                                        c277870Ao23.LJIILIIL(c04kj, fLJIIZILJ, true, false, y);
                                    } else {
                                        c277870Ao23.LJIIJ();
                                    }
                                } else {
                                    Object obj2 = c277870Ao23.LJFF;
                                    if (obj2 != null && ((PagerAdapter) obj2).getCount() != 0 && (liveVerticalViewPager2 = c277870Ao23.LIZ) != null && liveVerticalViewPager2.getCurrentItem() - 1 >= 0 && currentItem < ((PagerAdapter) c277870Ao23.LJFF).getCount() && (interfaceC275220AjlLJJII = ((C277150Ams) c277870Ao23.LJFF).LJJII(currentItem)) != null && (interfaceC275220AjlLJJII.getRealAction() instanceof C04KJ)) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("tryVideoContainerScale is called preFragment  hashcode = ");
                                        sb5.append(interfaceC275220AjlLJJII.hashCode());
                                        sb5.append(",  is try vidoe scale");
                                        C277870Ao2.LJIIIIZZ(StringBuilderCache.release(sb5));
                                        C04KJ c04kj2 = (C04KJ) interfaceC275220AjlLJJII.getRealAction();
                                        c277870Ao23.LJI = c04kj2;
                                        c277870Ao23.LJIILIIL(c04kj2, fLJIIZILJ, false, false, y);
                                    } else {
                                        c277870Ao23.LJIIJ();
                                    }
                                }
                                c277870Ao23.LJIIJJI(motionEvent);
                            } else {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("tryVideoContainerScale is skiped, isNeedResetScale = ");
                                sb6.append(c277870Ao23.LJIILIIL);
                                C277870Ao2.LJIIIIZZ(StringBuilderCache.release(sb6));
                                c277870Ao23.LJIIJJI(motionEvent);
                            }
                        }
                    }
                    if (1 == motionEvent.getAction()) {
                        this.LIZ.LJIIJ = 0.0f;
                    }
                    return false;
                }
            });
        }
    }
}
