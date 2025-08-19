package X;

import android.graphics.Rect;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.window.base.utils.playable.controller.WindowRestrictMarginAreaProcessor;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597000NMx implements InterfaceC597010NMy {
    public final RecyclerView LIZ;
    public final int[] LIZIZ;
    public final Rect LIZJ;

    public C597000NMx(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = recyclerView;
        this.LIZIZ = new int[]{-1, -1};
        this.LIZJ = new Rect();
    }

    public final synchronized int LIZIZ(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int iFirst = -1;
        if (layoutManager == null) {
            return -1;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            iFirst = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        } else if (layoutManager instanceof GridLayoutManager) {
            iFirst = ((GridLayoutManager) layoutManager).findFirstVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindFirstVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(this.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
            iFirst = ArraysKt___ArraysKt.first(iArrFindFirstVisibleItemPositions);
            ArraysKt___ArraysJvmKt.fill$default(this.LIZIZ, -1, 0, 0, 6, (Object) null);
        }
        return iFirst;
    }

    public final synchronized int LIZJ(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int iFirst = -1;
        if (layoutManager == null) {
            return -1;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            iFirst = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        } else if (layoutManager instanceof GridLayoutManager) {
            iFirst = ((GridLayoutManager) layoutManager).findLastVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindLastVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(this.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
            iFirst = ArraysKt___ArraysKt.first(iArrFindLastVisibleItemPositions);
            ArraysKt___ArraysJvmKt.fill$default(this.LIZIZ, -1, 0, 0, 6, (Object) null);
        }
        return iFirst;
    }

    @Override // X.InterfaceC597010NMy
    public final List<InterfaceC611420Nrl> LIZ(WindowRestrictMarginAreaProcessor windowRestrictMarginAreaProcessor) {
        synchronized (this) {
            this.LIZ.getGlobalVisibleRect(this.LIZJ);
            Rect rect = this.LIZJ;
            rect.bottom = RangesKt___RangesKt.coerceAtMost(rect.bottom, ScreenUtil.INSTANCE.getScreenHeight());
            if (windowRestrictMarginAreaProcessor != null) {
                windowRestrictMarginAreaProcessor.LIZ(this.LIZJ);
            }
            int iLIZIZ = LIZIZ(this.LIZ);
            int iLIZJ = LIZJ(this.LIZ);
            if (iLIZIZ != -1 && iLIZJ != -1 && iLIZJ >= iLIZIZ) {
                ArrayList arrayList = new ArrayList();
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("测试播放范围");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("可播放的item范围:");
                sb.append(iLIZIZ);
                sb.append(" to ");
                sb.append(iLIZJ);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                if (iLIZIZ <= iLIZJ) {
                    while (true) {
                        Object objFindViewHolderForAdapterPosition = this.LIZ.findViewHolderForAdapterPosition(iLIZIZ);
                        if (objFindViewHolderForAdapterPosition instanceof InterfaceC611420Nrl) {
                            arrayList.addAll(((InterfaceC611420Nrl) objFindViewHolderForAdapterPosition).LJJJJIZL(this.LIZJ));
                        }
                        if (iLIZIZ == iLIZJ) {
                            break;
                        }
                        iLIZIZ++;
                    }
                }
                ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("测试播放范围");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("可播放的item个数:");
                sb2.append(arrayList.size());
                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
