package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchMixInnerRecyclerView;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.08lG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2251908lG {
    public FrameLayout LIZ;
    public LinearLayout LIZIZ;
    public SmartImageView LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public View LJFF;
    public View LJI;
    public View LJII;
    public LinearLayout LJIIIIZZ;
    public TextView LJIIIZ;
    public AnimatorSet LJIIJ;
    public boolean LJIIJJI;
    public Function0<Unit> LJIIL;
    public SearchMixInnerRecyclerView LJIILIIL;
    public List<VideoAbstractSections> LJIILJJIL;
    public C2252208lJ LJIILL;
    public final NextLiveData<Integer> LJIILLIIL;
    public Function1<? super Long, Unit> LJIIZILJ;

    public C2251908lG() {
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        this.LJIILLIIL = nextLiveData;
        nextLiveData.setValue(-1);
    }

    public final void LIZ() {
        Integer numValueOf;
        this.LJIILLIIL.setValue(-1);
        SmartImageView smartImageView = this.LIZJ;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        TextView textView = this.LIZLLL;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.LJ;
        if (textView2 != null) {
            Context context = textView2.getContext();
            Object[] objArr = new Object[1];
            List<VideoAbstractSections> list = this.LJIILJJIL;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            objArr[0] = String.valueOf(numValueOf);
            textView2.setText(context.getString(R.string.__res_0x7f1179e1, objArr));
        }
    }

    public final void LIZIZ(int i) {
        VideoAbstractSections videoAbstractSections;
        String strRelease;
        boolean z;
        String strReplace$default;
        SmartImageView smartImageView = this.LIZJ;
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
        }
        List<VideoAbstractSections> list = this.LJIILJJIL;
        if (list != null && (videoAbstractSections = (VideoAbstractSections) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            if (AnonymousClass0182.LIZ != 1) {
                TextView textView = this.LIZLLL;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.LIZLLL;
                if (textView2 != null) {
                    textView2.setText(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) videoAbstractSections.getJumpTime()), false));
                }
            }
            String title = videoAbstractSections.getTitle();
            if (title == null || (strRelease = StringsKt__StringsJVMKt.replace$default(title, "\n", " ", false, 4, (Object) null)) == null) {
                strRelease = "";
            }
            String contentText = videoAbstractSections.getContentText();
            if (contentText != null && contentText.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            RecyclerView.LayoutManager layoutManager = null;
            if (!z) {
                if (strRelease.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append((char) 65292);
                    strRelease = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                String contentText2 = videoAbstractSections.getContentText();
                if (contentText2 != null) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(contentText2, "\n", " ", false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
                sb2.append(strReplace$default);
                strRelease = StringBuilderCache.release(sb2);
            }
            TextView textView3 = this.LJ;
            if (textView3 != null) {
                textView3.setText(strRelease);
            }
            SearchMixInnerRecyclerView searchMixInnerRecyclerView = this.LJIILIIL;
            if (searchMixInnerRecyclerView == null) {
                return;
            }
            RecyclerView.LayoutManager layoutManager2 = searchMixInnerRecyclerView.getLayoutManager();
            if (layoutManager2 instanceof LinearLayoutManager) {
                layoutManager = layoutManager2;
            }
            final Context context = searchMixInnerRecyclerView.getContext();
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.08lH
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int getVerticalSnapPreference() {
                    return 0;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                    return ((i4 + i5) / 2) - ((i2 + i3) / 2);
                }
            };
            linearSmoothScroller.setTargetPosition(i);
            if (layoutManager != null) {
                layoutManager.startSmoothScroll(linearSmoothScroller);
            }
        }
    }
}
