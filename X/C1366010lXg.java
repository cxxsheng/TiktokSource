package X;

import Y.ASListenerS19S0100000_29;
import android.animation.ArgbEvaluator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.oseekbar.model.ChapterConfig;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.o.oseekbar.view.chapter.ChapterNameSwitcher;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0lXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366010lXg extends RecyclerView.Adapter<C1366000lXf> {
    public boolean a;
    public final ArgbEvaluator b = new ArgbEvaluator();
    public LinearLayoutManager c;
    public final int d;
    public final int e;
    public final Function1<? super TextView, Unit> f;
    public final float g;
    public final float h;
    public final float i;
    public final /* synthetic */ ChapterNameSwitcher j;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends ChapterInfo> list = this.j.LIZJ;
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
            recyclerView.addOnScrollListener(new ASListenerS19S0100000_29(this, 13));
        }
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
                    AhaUtil.Companion.getClass();
                    float f2 = 1;
                    float fLIZ = (((C1865690yXc.LIZ(this.h) / C1865690yXc.LIZ(this.g)) - f2) * (f2 - fMin)) + f2;
                    textView.setScaleX(fLIZ);
                    textView.setScaleY(fLIZ);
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
        List<? extends ChapterInfo> list;
        C1366000lXf holder = (C1366000lXf) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == 0 && (list = this.j.LIZJ) != null) {
            holder.h2(list.get(i - 1));
        }
    }

    public C1366010lXg(ChapterNameSwitcher chapterNameSwitcher, ChapterConfig chapterConfig) {
        float fApplyDimension;
        int iLIZ;
        int iLIZ2;
        float fApplyDimension2;
        float fApplyDimension3;
        Function1<? super TextView, Unit> function1;
        this.j = chapterNameSwitcher;
        ExtKt.LIZ(R.color.ConstTextInverse);
        ExtKt.LIZ(R.color.__res_0x7f060097);
        this.d = ExtKt.LIZ(R.color.ConstTextInverse);
        this.e = ExtKt.LIZ(R.color.__res_0x7f060097);
        this.g = TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.h = TypedValue.applyDimension(1, 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        int i = C2172508Wi.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    fApplyDimension = TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                fApplyDimension = TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
        } else {
            fApplyDimension = TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        this.i = fApplyDimension;
        if (chapterConfig != null) {
            iLIZ = chapterConfig.d;
        } else {
            iLIZ = ExtKt.LIZ(R.color.ConstTextInverse);
        }
        this.d = iLIZ;
        if (chapterConfig != null) {
            iLIZ2 = chapterConfig.c;
        } else {
            iLIZ2 = ExtKt.LIZ(R.color.__res_0x7f060097);
        }
        this.e = iLIZ2;
        if (chapterConfig != null) {
            fApplyDimension2 = chapterConfig.a;
        } else {
            fApplyDimension2 = TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        this.g = fApplyDimension2;
        if (chapterConfig != null) {
            fApplyDimension3 = chapterConfig.b;
        } else {
            fApplyDimension3 = TypedValue.applyDimension(1, 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        this.h = fApplyDimension3;
        if (chapterConfig != null) {
            function1 = chapterConfig.f;
        } else {
            function1 = null;
        }
        this.f = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.j.LIZ.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, new RecyclerView.LayoutParams(-2, -1));
            float f = 16;
            appCompatTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            appCompatTextView.setTextSize(0, this.i);
            appCompatTextView.setTextColor(this.e);
            appCompatTextView.setTextColor(ExtKt.LIZ(R.color.__res_0x7f06008e));
            Function1<? super TextView, Unit> function1 = this.f;
            if (function1 != null) {
                function1.invoke(appCompatTextView);
            }
            appCompatTextView.setGravity(17);
            return new C1366000lXf(appCompatTextView);
        }
        final View view = new View(this.j.LIZ.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RecyclerView.LayoutParams(-1, -1));
        return new C1366000lXf(view) { // from class: X.0lXe
            @Override // X.C1366000lXf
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
