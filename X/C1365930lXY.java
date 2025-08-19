package X;

import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.experiment.FeedChapterOptimizeBackupExperiment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.experiment.ChapterListFilterExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.seekbar.util.ChapterLinearLayoutManager;
import com.ss.ugc.aweme.ChapterInfo;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lXY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365930lXY {
    public final RecyclerView LIZ;
    public final C1679780thl LIZIZ;
    public Aweme LIZJ;
    public List<ChapterInfo> LIZLLL;

    public final void LIZ(List<ChapterInfo> list) {
        String from;
        MutableLiveData<Integer> mutableLiveData;
        int i;
        FeedParam feedParam;
        Disposable disposable = ChapterUtil.LIZ;
        Aweme aweme = this.LIZJ;
        C1679780thl c1679780thl = this.LIZIZ;
        if (c1679780thl != null && (feedParam = c1679780thl.j) != null) {
            from = feedParam.getFrom();
        } else {
            from = null;
        }
        if (C1365950lXa.LIZ(from)) {
            ChapterUtil.LIZIZ(aweme, list);
        }
        if (list != null && list.size() > 0 && list.get(0).timestamp != 0) {
            ChapterInfo chapterInfo = new ChapterInfo();
            if (!((Boolean) FeedChapterOptimizeBackupExperiment.LIZ.getValue()).booleanValue() && (!ChapterListFilterExperiment.LIZ() || aweme == null || !aweme.removedIntroduction)) {
                AhaUtil.Companion.getClass();
                chapterInfo.desc = C817760Vvn.LJFF(R.string.__res_0x7f1119fb);
            }
            chapterInfo.timestamp = 0;
            chapterInfo.addByClient = true;
            list.add(0, chapterInfo);
        }
        this.LIZLLL = list;
        RecyclerView.Adapter adapter = this.LIZ.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        C1679780thl c1679780thl2 = this.LIZIZ;
        if (c1679780thl2 != null && (mutableLiveData = c1679780thl2.b) != null) {
            if (this.LIZLLL != null && (!r0.isEmpty())) {
                i = 0;
            } else {
                i = -1;
            }
            mutableLiveData.setValue(i);
        }
    }

    public C1365930lXY(FragmentActivity a, RecyclerView r) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(a, "a");
        this.LIZ = r;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r, new View.OnTouchListener() { // from class: X.0lXZ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        Context context = r.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        r.setLayoutManager(new ChapterLinearLayoutManager(context));
        r.setAdapter(new C1365890lXU(this));
        C1679780thl c1679780thl = (C1679780thl) ViewModelProviders.of(a).get(C1679780thl.class);
        this.LIZIZ = c1679780thl;
        if (c1679780thl != null) {
            MutableLiveData<Integer> mutableLiveData = c1679780thl.b;
            if (mutableLiveData != null) {
                mutableLiveData.observe(a, new C509280JrP(new ALambdaS913S0100000_29(this, 338)));
            }
            NextLiveData<Boolean> nextLiveData = c1679780thl.c;
            if (nextLiveData != null) {
                nextLiveData.observe(a, new AObjectS166S0100000_29(this, 140));
            }
        }
    }
}
