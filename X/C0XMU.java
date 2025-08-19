package X;

import Y.ACListenerS57S0100000_20;
import Y.ASListenerS11S0100000_20;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;

/* renamed from: X.0XMU, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0XMU<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public RecyclerView a;
    public boolean b;
    public ASListenerS11S0100000_20 c;
    public boolean d;
    public C0XMV<RecyclerView.ViewHolder> e;
    public final boolean f = true;
    public final ACListenerS57S0100000_20 g = new ACListenerS57S0100000_20(this, 210);

    public void LLLLJI(RecyclerView recyclerView, int i) {
    }

    public C0XMU() {
        new View.OnLongClickListener() { // from class: X.051P
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051P.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051P c051p, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051p.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
                    }
                } catch (Exception unused) {
                }
                c051p.a.getClass();
                if (Boolean.FALSE != null) {
                    return false;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.a = recyclerView;
        LLLLL(this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        if (this.b) {
            this.b = false;
            LLLLL(false);
        }
        this.a = null;
    }

    public final void LLLLL(boolean z) {
        RecyclerView recyclerView = this.a;
        if (recyclerView == null) {
            return;
        }
        if (z) {
            ASListenerS11S0100000_20 aSListenerS11S0100000_20 = this.c;
            if (aSListenerS11S0100000_20 == null) {
                this.c = new ASListenerS11S0100000_20(this, 12);
            } else {
                recyclerView.removeOnScrollListener(aSListenerS11S0100000_20);
            }
            this.a.addOnScrollListener(this.c);
            return;
        }
        ASListenerS11S0100000_20 aSListenerS11S0100000_202 = this.c;
        if (aSListenerS11S0100000_202 == null) {
            return;
        }
        recyclerView.removeOnScrollListener(aSListenerS11S0100000_202);
    }

    public boolean LLLLIL(int i, RecyclerView.ViewHolder viewHolder) {
        C0XMV<RecyclerView.ViewHolder> c0xmv = this.e;
        if (c0xmv != null && c0xmv.onItemClick(i)) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        View view = viewHolder.itemView;
        if (view != null && this.d) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this.g);
        }
    }
}
