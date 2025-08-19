package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.RedDotHelper;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.TreeSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Bj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1863207Bj extends RecyclerView.Adapter<C1864407Bv> implements C07CT {
    public final /* synthetic */ C07CT a;
    public final Context b;
    public List<? extends ExtendedToolbarButton> c;
    public final int d;
    public final Function1<ExtendedToolbarButton, Unit> e;
    public boolean f;
    public final TreeSet<RedDotDelegate> g;
    public final C078V h;
    public int i;
    public int j;
    public boolean k;

    @Override // X.C07CT
    public final void addDisposable(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.a.addDisposable(d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = this.d;
        if (i2 == 0) {
            i2 = R.layout.__res_0x7f0d4278;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.b), i2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C1864407Bv c1864407Bv = new C1864407Bv(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this);
        if (this.k) {
            int i3 = this.i;
            int i4 = this.j;
            ViewGroup.LayoutParams layoutParams2 = c1864407Bv.e.getLayoutParams();
            layoutParams2.width = UtilityKotlinExtentionsKt.LJIIJ(i3);
            layoutParams2.height = UtilityKotlinExtentionsKt.LJIIJ(i4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1864407Bv.e, layoutParams2);
            TextView textView = c1864407Bv.f;
            if (textView != null && (layoutParams = textView.getLayoutParams()) != null) {
                layoutParams.width = UtilityKotlinExtentionsKt.LJIIJ(i3);
            }
        }
        return c1864407Bv;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0172  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, int r11) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1863207Bj.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public /* synthetic */ C1863207Bj(Context context, List list, int i, int i2, Function1 function1) {
        this(context, list, i, i2, new C07CT() { // from class: X.07CL
            @Override // X.C07CT
            public final void addDisposable(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }
        }, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1863207Bj(Context context, List<? extends ExtendedToolbarButton> buttonList, int i, int i2, C07CT disposer, Function1<? super ExtendedToolbarButton, Unit> onClickListener) {
        C06RT c06rtLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonList, "buttonList");
        Intrinsics.checkNotNullParameter(disposer, "disposer");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.a = disposer;
        this.b = context;
        this.c = buttonList;
        this.d = i2;
        this.e = onClickListener;
        this.f = true;
        TreeSet<RedDotDelegate> treeSet = new TreeSet<>();
        this.g = treeSet;
        if (i == 1) {
            c06rtLIZLLL = C1673506aA.LIZJ();
            Intrinsics.checkNotNull(c06rtLIZLLL, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        } else {
            c06rtLIZLLL = C1673506aA.LIZLLL();
            Intrinsics.checkNotNull(c06rtLIZLLL, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        }
        this.h = c06rtLIZLLL;
        this.i = 38;
        this.j = 38;
        if (C07C6.LIZ(this.f)) {
            treeSet.clear();
            RedDotHelper.LIZIZ(this.c, this.h, this.g);
        }
    }
}
