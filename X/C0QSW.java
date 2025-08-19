package X;

import Y.ACListenerS9S0201000_16;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.SlotPlayingAnimationView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QSW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QSW extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final boolean a;
    public final Function2<C769110TzW, Integer, Unit> b;
    public final List<C769110TzW> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLJI() {
        if (!this.a) {
            return;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C769110TzW c769110TzW = (C769110TzW) next;
            if (c769110TzW.LJI) {
                c769110TzW.LJI = false;
                notifyItemChanged(i, new C0QSL(false));
            }
            i = i2;
        }
    }

    public C0QSW(Function2 onClickItemAction) {
        Intrinsics.checkNotNullParameter(onClickItemAction, "onClickItemAction");
        this.a = true;
        this.b = onClickItemAction;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        C0QSX c0qsx;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof C0QSX) && (c0qsx = (C0QSX) holder) != null) {
            c0qsx.g.LIZ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLIL(holder, i, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e88, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0QSX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        for (Object obj : payloads) {
            if (obj instanceof C0QSL) {
                LLLLIL(holder, i, ((C0QSL) obj).LIZ);
            }
        }
    }

    public final void LLLLIL(RecyclerView.ViewHolder viewHolder, int i, boolean z) {
        C0QSX c0qsx;
        C769110TzW c769110TzW = (C769110TzW) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (c769110TzW != null) {
            if ((viewHolder instanceof C0QSX) && (c0qsx = (C0QSX) viewHolder) != null) {
                TextView textView = c0qsx.d;
                StringBuilder sb = StringBuilderCache.get();
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c769110TzW.LIZIZ / 1000)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append((char) 31186);
                textView.setText(StringBuilderCache.release(sb));
                if (c769110TzW.LJFF) {
                    c0qsx.e.setVisibility(0);
                    c0qsx.d.setVisibility(0);
                    c0qsx.g.setVisibility(8);
                    c0qsx.g.LIZ();
                    c0qsx.h.setVisibility(4);
                    c0qsx.i.setVisibility(0);
                } else {
                    c0qsx.e.setVisibility(8);
                    if (c769110TzW.LJI) {
                        c0qsx.d.setVisibility(8);
                        c0qsx.g.setVisibility(0);
                        SlotPlayingAnimationView slotPlayingAnimationView = c0qsx.g;
                        slotPlayingAnimationView.i.start();
                        slotPlayingAnimationView.j.start();
                        slotPlayingAnimationView.k.start();
                        c0qsx.h.setVisibility(0);
                        c0qsx.i.setVisibility(4);
                    } else {
                        c0qsx.d.setVisibility(0);
                        c0qsx.g.setVisibility(8);
                        c0qsx.g.LIZ();
                        c0qsx.h.setVisibility(4);
                        c0qsx.i.setVisibility(0);
                    }
                }
                if (z) {
                    String string = FileAdapterUtils.LJII(c769110TzW.LJ).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    AVFrescoHelper.bindImage(c0qsx.f, string, c0qsx.b, c0qsx.c, Bitmap.Config.RGB_565);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new ACListenerS9S0201000_16(c769110TzW, i, this, 11));
        }
    }
}
