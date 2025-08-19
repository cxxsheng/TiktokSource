package X;

import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansReceiveRecommendNoticeExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansRecommendTabNameExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeCountUseDotCountManagerExp;
import com.ss.android.ugc.aweme.socialnotice.monitor.NoticeLatencyMonitor;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1595, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1595 implements C159A, C159P {
    public final C205168159v LIZ;
    public AnonymousClass1599 LIZIZ = new AnonymousClass1599();
    public final LifecycleOwner LIZJ;
    public C159T LIZLLL;

    @Override // X.C159P
    public final void notifyDataSetChanged() {
        C205168159v c205168159v = this.LIZ;
        if (c205168159v != null) {
            c205168159v.notifyDataSetChanged();
        }
    }

    @Override // X.C159P
    public final void LIZLLL() {
        AnonymousClass1599 anonymousClass1599 = this.LIZIZ;
        if (anonymousClass1599 != null) {
            anonymousClass1599.LIZ = null;
        }
        EventBusWrapper.unregister(this);
        this.LIZIZ = null;
    }

    @Override // X.C159P
    public final void LJ() {
        C205168159v c205168159v = this.LIZ;
        if (c205168159v != null && !C410370FwG.LIZ(c205168159v.a)) {
            for (AnonymousClass1596 anonymousClass1596 : this.LIZ.a) {
                anonymousClass1596.LIZIZ();
                IExternalMiscService miscService = IMProxy.get().getMiscService();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Aggregated_");
                sb.append(anonymousClass1596.LIZIZ);
                miscService.putSessionUnreadCountCheck(StringBuilderCache.release(sb), anonymousClass1596.LIZ(), false, anonymousClass1596.LJ);
            }
            notifyDataSetChanged();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onAggregatedUpdateEvent(C159B c159b) {
        LJ();
    }

    public static void LIZ(int i) {
        int[] iArr = {i};
        Lazy lazy = NoticeManager.LIZ;
        if (NoticeManager.LJI(iArr) != 0) {
            NoticeManager.LIZ("AggregatedPresenter_checkAndCleanUnreadIfNotNeed", i);
            IMLog2.INSTANCE.getDelegate().logPostUnread(i, 0, "social AggregatedPresenter checkAndClean");
            EventBusWrapper.post(new NotificationIndicator("AggregatedPresenter_checkAndCleanUnreadIfNotNeed", i, 0));
        }
    }

    @Override // X.C159P
    public final void LIZIZ(int i) {
        C205168159v c205168159v = this.LIZ;
        if (c205168159v != null && !C410370FwG.LIZ(c205168159v.a)) {
            for (AnonymousClass1596 anonymousClass1596 : this.LIZ.a) {
                if (anonymousClass1596.LJ.contains(Integer.valueOf(i))) {
                    int iLIZ = anonymousClass1596.LIZ();
                    int iLIZIZ = anonymousClass1596.LIZIZ();
                    if (iLIZ != iLIZIZ) {
                        this.LIZ.notifyItemChanged(anonymousClass1596.LIZ);
                        IExternalMiscService miscService = IMProxy.get().getMiscService();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Aggregated_");
                        sb.append(anonymousClass1596.LIZIZ);
                        miscService.putSessionUnreadCountCheck(StringBuilderCache.release(sb), anonymousClass1596.LIZ(), false, anonymousClass1596.LJ);
                        C157Y.LIZ(iLIZIZ, i, NoticeManager.LIZJ().getInteractiveShowType(i));
                        NoticeLatencyMonitor noticeLatencyMonitor = NoticeLatencyMonitor.LIZ;
                        Integer numValueOf = Integer.valueOf(i);
                        noticeLatencyMonitor.getClass();
                        NoticeLatencyMonitor.LIZJ(numValueOf);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // X.C159P
    public final void LJIIIIZZ(RecyclerView recyclerView) {
        C159T c159t;
        if (recyclerView != null && (c159t = this.LIZLLL) != null) {
            int iFindFirstVisibleItemPosition = c159t.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = this.LIZLLL.findLastVisibleItemPosition();
            int iMax = Math.max(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
            for (int iMin = Math.min(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition); iMin <= iMax; iMin++) {
                if (recyclerView.findViewHolderForLayoutPosition(iMin) instanceof C205169159w) {
                    List<AnonymousClass1596> list = this.LIZ.a;
                    if (iMin >= 0 && iMin < list.size()) {
                        AnonymousClass1596 anonymousClass1596 = list.get(iMin);
                        AnonymousClass1597.LIZ(anonymousClass1596.LIZIZ, anonymousClass1596.LIZ(), "show");
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onAggregatedEvent(C205088156t c205088156t) {
        C205168159v c205168159v;
        AnonymousClass1599 anonymousClass1599;
        if (c205088156t.LIZJ && (c205168159v = this.LIZ) != null && (anonymousClass1599 = c205168159v.c) != null) {
            int i = c205088156t.LIZ;
            C159A c159a = anonymousClass1599.LIZ;
            if (c159a != null) {
                AnonymousClass1595 anonymousClass1595 = (AnonymousClass1595) c159a;
                for (AnonymousClass1596 anonymousClass1596 : anonymousClass1595.LIZ.a) {
                    if (anonymousClass1596.LJ.contains(Integer.valueOf(i))) {
                        if (anonymousClass1596.LIZ() != anonymousClass1596.LIZIZ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("resetUnreadCountState detailType");
                            sb.append(i);
                            sb.append(", entranceType");
                            sb.append(anonymousClass1596.LIZIZ);
                            sb.append(", count");
                            sb.append(anonymousClass1596.LIZ());
                            String msg = StringBuilderCache.release(sb);
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            CrashlyticsWrapper.log(4, "aggregated_unread", msg);
                            IExternalMiscService miscService = IMProxy.get().getMiscService();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Aggregated_");
                            sb2.append(anonymousClass1596.LIZIZ);
                            miscService.putSessionUnreadCountCheck(StringBuilderCache.release(sb2), anonymousClass1596.LIZ(), false, anonymousClass1596.LJ);
                            anonymousClass1595.LIZ.notifyItemChanged(anonymousClass1596.LIZ);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public static void LIZJ(View view, boolean z) {
        float f;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        float f2 = 1.2f;
        if (z) {
            f = 1.2f;
        } else {
            f = 1.0f;
        }
        ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(f);
        if (!z) {
            f2 = 1.0f;
        }
        viewPropertyAnimatorScaleX.scaleY(f2).setDuration(100L).start();
    }

    @Override // X.C159P
    public final void LJFF(Context context, RecyclerView recyclerView) {
        int i;
        if (NoticeConstantsHelper.LJIIJJI() != -1 || NoticeConstantsHelper.LIZIZ() != -1 || (NoticeConstantsHelper.LJIIJ() != -1 && C205160159n.LIZLLL())) {
            i = 5;
        } else {
            i = 4;
        }
        C159T c159t = new C159T(context, i);
        this.LIZLLL = c159t;
        c159t.a = false;
        recyclerView.setLayoutManager(c159t);
        this.LIZIZ.LIZ = this;
        recyclerView.setAdapter(this.LIZ);
        if (this.LIZJ != null && NoticeCountUseDotCountManagerExp.LIZ()) {
            C158L.LIZJ.observe(this.LIZJ, new Observer() { // from class: X.1598
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    AnonymousClass1595 anonymousClass1595 = this.a;
                    List list = (List) obj;
                    anonymousClass1595.getClass();
                    if (list != null && !list.isEmpty()) {
                        List<AnonymousClass1596> list2 = anonymousClass1595.LIZ.a;
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            int iIntValue = ((Integer) list.get(i2)).intValue();
                            Iterator<AnonymousClass1596> it = list2.iterator();
                            while (it.hasNext()) {
                                if (it.next().LJ.contains(Integer.valueOf(iIntValue))) {
                                    anonymousClass1595.LJ();
                                    return;
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    public AnonymousClass1595(Context context, LifecycleOwner lifecycleOwner) {
        FragmentActivity fragmentActivity;
        ArrayList arrayList = new ArrayList();
        this.LIZJ = lifecycleOwner;
        String string = AnonymousClass0187.LIZ != 0 ? context.getString(R.string.__res_0x7f110b2f) : context.getString(R.string.__res_0x7f113e68);
        arrayList.add(new AnonymousClass1596(0, 0, context.getString(R.string.__res_0x7f1132a4), R.drawable.__res_0x7f080972));
        arrayList.add(new AnonymousClass1596(1, 1, string, R.drawable.__res_0x7f080974));
        arrayList.add(new AnonymousClass1596(2, 2, context.getString(R.string.__res_0x7f110baf), R.drawable.__res_0x7f080976));
        arrayList.add(new AnonymousClass1596(3, 3, context.getString(R.string.__res_0x7f113d47), R.drawable.__res_0x7f080971));
        if (HighFansReceiveRecommendNoticeExp.LIZ()) {
            arrayList.add(new AnonymousClass1596(4, 8, (String) HighFansRecommendTabNameExp.LIZ.getValue(), R.drawable.__res_0x7f080975));
        } else if (NoticeConstantsHelper.LJIIJJI() != -1) {
            arrayList.add(new AnonymousClass1596(4, 5, context.getString(R.string.__res_0x7f1148a7), R.drawable.__res_0x7f080977));
        } else {
            LIZ(485);
            if (NoticeConstantsHelper.LIZIZ() != -1) {
                arrayList.add(new AnonymousClass1596(4, 7, context.getString(R.string.__res_0x7f11427b), R.drawable.__res_0x7f080973));
            }
        }
        if (NoticeConstantsHelper.LJIIJ() == -1 || !C205160159n.LIZLLL()) {
            LIZ(488);
        }
        this.LIZ = new C205168159v(context, arrayList, this.LIZIZ);
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            ViewModelProviders.of(fragmentActivity).get(C0UGZ.class);
        }
        EventBusWrapper.register(this);
    }
}
