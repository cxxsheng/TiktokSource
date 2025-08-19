package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1770, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1770 implements InterfaceC20885016hJ {
    public final Context LIZIZ;
    public final HashMap<Class<? extends View>, View> LIZJ;
    public final Deque<View> LIZLLL;
    public final AsyncLayoutInflater LJ;
    public final AnonymousClass1771 LJFF;
    public final C210190176z LJI;

    @Override // X.InterfaceC20885016hJ
    public final int LIZIZ() {
        return ((LinkedList) this.LIZLLL).size();
    }

    @Override // X.InterfaceC20885016hJ
    public final void LIZLLL() {
        C21223317um.LJ("link_preload", "start asyncInflatePkLayouts", null);
        FrameLayout frameLayout = new FrameLayout(this.LIZIZ);
        for (Object obj : C11HS.LIZ) {
            HashMap<Class<? extends View>, View> map = this.LIZJ;
            obj.getClass();
            if (map.get(null) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("already loaded layout ");
                sb.append(obj);
                C21223317um.LIZJ(4, "link_preload", StringBuilderCache.release(sb), null);
            } else {
                this.LJ.inflate(0, frameLayout, this.LJFF);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1771] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.176z] */
    public AnonymousClass1770(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = context;
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new LinkedList();
        this.LJ = new AsyncLayoutInflater(context);
        this.LJFF = new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.1771
            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final /* synthetic */ void onCancel(int i) {
                AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
            }

            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                Object next;
                AnonymousClass1770 anonymousClass1770 = this.LIZ;
                Intrinsics.checkNotNullParameter(view, "view");
                Iterator<T> it = C11HS.LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        next.getClass();
                        if (i == 0) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (Intrinsics.areEqual((Object) null, C1055003xh.class)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("async inflate done for ");
                    next.getClass();
                    sb.append((Object) null);
                    C21223317um.LJ("MultiLinkPreloadWidget", StringBuilderCache.release(sb), null);
                } else if (next == null) {
                    return;
                }
                anonymousClass1770.LIZJ.put(null, view);
            }
        };
        this.LJI = new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.176z
            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final /* synthetic */ void onCancel(int i) {
                AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
            }

            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                AnonymousClass1770 anonymousClass1770 = this.LIZ;
                Intrinsics.checkNotNullParameter(view, "view");
                ((LinkedList) anonymousClass1770.LIZLLL).add(view);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("async done for ");
                sb.append(((LinkedList) anonymousClass1770.LIZLLL).size());
                C21223317um.LJ("link_preload", StringBuilderCache.release(sb), null);
            }
        };
    }

    @Override // X.InterfaceC20885016hJ
    public final void LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start asyncInflateMultiAnchorLayout windowCnt=");
        sb.append(i);
        C21223317um.LJ("link_preload", StringBuilderCache.release(sb), null);
        if (i > 0) {
            com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater asyncLayoutInflater = new com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater(this.LIZIZ);
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i - ((LinkedList) this.LIZLLL).size(), 0);
            for (int i2 = 0; i2 < iCoerceAtLeast; i2++) {
                asyncLayoutInflater.inflate(R.layout.__res_0x7f0d3c73, null, this.LJI);
            }
        }
    }

    @Override // X.InterfaceC20885016hJ
    public final void LIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear by ");
        sb.append(reason);
        sb.append(" , layoutMap:");
        sb.append(this.LIZJ.size());
        sb.append(" asyncViews:");
        sb.append(((LinkedList) this.LIZLLL).size());
        C21223317um.LIZJ(4, "link_preload", StringBuilderCache.release(sb), null);
        this.LIZJ.clear();
        ((LinkedList) this.LIZLLL).clear();
    }
}
