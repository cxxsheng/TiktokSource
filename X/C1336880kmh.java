package X;

import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.musicdsp.MusicDetailHeaderPageData;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0kmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336880kmh extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 62, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final MusicDetailFragmentData a;
    public final MusicDetailHeaderPageData b;
    public final LifecycleOwner c;
    public final ViewModelProvider d;
    public final List<MusicDetail> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof MusicDetailHeaderViewHolder) {
            ((AbstractC1336940kmn) holder).i2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof MusicDetailHeaderViewHolder) {
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            int itemCount = getItemCount();
            if (itemCount > 1) {
                int i3 = f;
                int i4 = itemCount - 1;
                int i5 = g;
                if (i >= i4) {
                    i5 += h;
                }
                itemView.setPadding(i3, itemView.getPaddingTop(), i5, itemView.getPaddingBottom());
                int screenWidth = ScreenUtils.INSTANCE.getScreenWidth(itemView.getContext());
                if (i < i4) {
                    i2 = h;
                } else {
                    i2 = 0;
                }
                ViewExtensionFunctionsKt.updateLayoutSize(screenWidth - i2, -1, itemView);
            }
            MusicDetailHeaderViewHolder musicDetailHeaderViewHolder = (MusicDetailHeaderViewHolder) holder;
            musicDetailHeaderViewHolder.j2((MusicDetail) ((ArrayList) this.e).get(i));
            musicDetailHeaderViewHolder.h2();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r11, int r12) {
        /*
            r10 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r0 = r10.a
            java.lang.Integer r2 = r0.getMusicCardType()
            if (r2 == 0) goto L14
            int r1 = r2.intValue()
            r0 = 3
            if (r1 == r0) goto L1e
        L14:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.music.ab.MusicMultiCardStyle.LIZ
            if (r2 == 0) goto L3e
            int r0 = r2.intValue()
            if (r0 != 0) goto L3e
        L1e:
            r3 = 2131568203(0x7f0d264b, float:1.8761998E38)
        L21:
            com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderViewHolder r4 = new com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderViewHolder
            android.content.Context r2 = r11.getContext()
            r1 = -1
            r0 = 0
            android.view.View r5 = X.C2234501CQz.LIZIZ(r2, r3, r11, r0, r1)
            java.lang.String r0 = "getView(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r6 = r10.a
            com.ss.android.ugc.aweme.musicdsp.MusicDetailHeaderPageData r7 = r10.b
            androidx.lifecycle.LifecycleOwner r8 = r10.c
            androidx.lifecycle.ViewModelProvider r9 = r10.d
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
        L3e:
            r3 = 2131568197(0x7f0d2645, float:1.8761985E38)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1336880kmh.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    public C1336880kmh(MusicDetailFragmentData pageData, MusicDetailHeaderPageData headerPageData, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(headerPageData, "headerPageData");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.a = pageData;
        this.b = headerPageData;
        this.c = lifecycleOwner;
        this.d = viewModelProvider;
        this.e = new ArrayList();
    }
}
