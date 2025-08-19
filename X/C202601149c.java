package X;

import Y.ACListenerS77S0100000_40;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.149c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202601149c extends RecyclerView.ViewHolder {
    public final C149U a;
    public final HashSet<String> b;
    public final SimpleDraweeView c;
    public final SimpleDraweeView d;
    public final TextView e;
    public final ImageView f;
    public final TextView g;
    public int h;
    public C202603149e i;
    public Boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C202601149c(View item, C149U clickListener, HashSet<String> hostShowEventSet, boolean z) {
        super(item);
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(hostShowEventSet, "hostShowEventSet");
        this.a = clickListener;
        this.b = hostShowEventSet;
        this.h = -1;
        if (!z) {
            this.c = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.bxu);
            this.d = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.bed);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.th4);
            this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.a_6_res_0x7f0a0cba);
            this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.ega);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.nh1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS77S0100000_40(this, 0));
            this.f = imageView;
            this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.149f
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    C202601149c c202601149c = this.a;
                    C202603149e c202603149e = c202601149c.i;
                    if (c202603149e != null && !CollectionsKt___CollectionsKt.contains(c202601149c.b, c202603149e.LIZ)) {
                        Context context = v.getContext();
                        int adapterPosition = c202601149c.getAdapterPosition() + 1;
                        if (context != null) {
                            C202610149l c202610149l = new C202610149l("kol_video_show");
                            c202610149l.LJ = c202603149e.LIZ;
                            c202610149l.LJFF = Integer.valueOf(c202603149e.LIZIZ);
                            c202610149l.LJII = c202603149e.LJIIIZ;
                            c202610149l.LJI = Integer.valueOf(adapterPosition);
                            c202610149l.LJIIIIZZ = c202603149e.LJIIJ;
                            c202610149l.LJIIIZ = "head_kol_video_page";
                            c202610149l.LJI();
                        }
                        String str = c202603149e.LIZ;
                        if (str != null) {
                            c202601149c.b.add(str);
                        }
                    }
                }
            });
        }
    }
}
