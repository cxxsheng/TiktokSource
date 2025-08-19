package X;

import Y.ASListenerS19S0100000_29;
import android.animation.ArgbEvaluator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.settings.FeedVideoSeekBarLargeModeExp;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lXU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365890lXU extends RecyclerView.Adapter<C1365900lXV> {
    public boolean a;
    public LinearLayoutManager c;
    public final float f;
    public final /* synthetic */ C1365930lXY g;
    public final ArgbEvaluator b = new ArgbEvaluator();
    public final int d = C555070Lj4.LIZ(R.color.ConstTextInverse);
    public final int e = C555070Lj4.LIZ(R.color.__res_0x7f060097);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<ChapterInfo> list = this.g.LIZLLL;
        if (list != null) {
            return list.size() + 2;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i != 0 && i != getItemCount() - 1) {
            return 0;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        if (!this.a) {
            this.a = true;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            } else {
                linearLayoutManager = null;
            }
            this.c = linearLayoutManager;
            recyclerView.addOnScrollListener(new ASListenerS19S0100000_29(this, 3));
        }
    }

    public C1365890lXU(C1365930lXY c1365930lXY) {
        float f;
        this.g = c1365930lXY;
        int i = C2172408Wh.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    f = 16.0f;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                f = 14.0f;
            }
        } else {
            f = 12.0f;
        }
        this.f = f;
    }

    public final void LLLLIL(RecyclerView recyclerView) {
        int childCount;
        TextView textView;
        int width;
        LinearLayoutManager linearLayoutManager = this.c;
        if (linearLayoutManager == null) {
            return;
        }
        float width2 = recyclerView.getWidth() / 2.0f;
        if (width2 >= 0.0f && (childCount = linearLayoutManager.getChildCount()) >= 0) {
            int i = 0;
            while (true) {
                View childAt = linearLayoutManager.getChildAt(i);
                if ((childAt instanceof AppCompatTextView) && (textView = (TextView) childAt) != null && (width = textView.getWidth()) > 0) {
                    float fMin = 1.0f;
                    if (textView.getRight() > width2 && textView.getLeft() < width2) {
                        float f = width / 2.0f;
                        fMin = Math.min(Math.abs(Math.abs(textView.getLeft() - width2) - f) / f, 1.0f);
                    }
                    Object objEvaluate = this.b.evaluate(fMin, Integer.valueOf(this.d), Integer.valueOf(this.e));
                    Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                    textView.setTextColor(((Integer) objEvaluate).intValue());
                    float f2 = 1;
                    float f3 = ((f2 - fMin) * 0.25f) + f2;
                    textView.setScaleX(f3);
                    textView.setScaleY(f3);
                }
                if (i != childCount) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<ChapterInfo> list;
        C1365900lXV holder = (C1365900lXV) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == 0 && (list = this.g.LIZLLL) != null) {
            holder.h2(list.get(i - 1));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.g.LIZ.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, new RecyclerView.LayoutParams(-2, -1));
            appCompatTextView.setPadding(C23573095k.LIZLLL(16), 0, C23573095k.LIZLLL(16), 0);
            if (FeedVideoSeekBarLargeModeExp.LIZ()) {
                C1111104Gc.LIZJ(appCompatTextView, 12.0f);
            } else {
                appCompatTextView.setTextSize(1, this.f);
            }
            appCompatTextView.setTextColor(C555070Lj4.LIZ(R.color.__res_0x7f06008e));
            appCompatTextView.setGravity(17);
            return new C1365900lXV(appCompatTextView);
        }
        final View view = new View(this.g.LIZ.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RecyclerView.LayoutParams(-1, -1));
        return new C1365900lXV(view) { // from class: X.0lXW
            @Override // X.C1365900lXV
            public final void h2(ChapterInfo chapter) {
                Intrinsics.checkNotNullParameter(chapter, "chapter");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view);
                Intrinsics.checkNotNullParameter(view, "root");
            }
        };
    }
}
