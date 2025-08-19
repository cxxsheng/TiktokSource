package X;

import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QVZ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QVZ extends RecyclerView.Adapter<C675550QVa> {
    public final Function1<InfiniClipOriginalData, Unit> a;
    public final List<InfiniClipOriginalData> b;
    public String c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0QVZ(Function1<? super InfiniClipOriginalData, Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.a = onClickListener;
        this.b = new ArrayList();
        this.c = "";
    }

    public final void LLLLIL(String selectedClip) {
        int i;
        Intrinsics.checkNotNullParameter(selectedClip, "selectedClip");
        Iterator it = ((ArrayList) this.b).iterator();
        int i2 = 0;
        while (true) {
            i = -1;
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((InfiniClipOriginalData) it.next()).getClipUUID(), this.c) && this.c.length() > 0) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        Iterator it2 = ((ArrayList) this.b).iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(((InfiniClipOriginalData) it2.next()).getClipUUID(), selectedClip) && selectedClip.length() > 0) {
                i = i3;
                break;
            }
            i3++;
        }
        this.c = selectedClip;
        if (i2 >= 0) {
            notifyItemChanged(i2);
        }
        if (i >= 0) {
            notifyItemChanged(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d440d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0QVa
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Uri uriLJII;
        Intrinsics.checkNotNullParameter(holder, "holder");
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) ((ArrayList) this.b).get(i);
        boolean z = false;
        if (infiniClipOriginalData.getDraftDirFilePath().length() > 0) {
            uriLJII = FileAdapterUtils.LJII(infiniClipOriginalData.getDraftDirFilePath());
        } else {
            uriLJII = FileAdapterUtils.LJII(infiniClipOriginalData.getOriginResourcePath());
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0h7_res_0x7f0aacaf);
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context, 36.0f);
        AVFrescoHelper.bindImage(simpleDraweeView, uriLJII, iDip2Px, iDip2Px);
        View view = holder.itemView;
        if (Intrinsics.areEqual(infiniClipOriginalData.getClipUUID(), this.c) && this.c.length() > 0) {
            z = true;
        }
        view.setSelected(z);
        View view2 = holder.itemView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((char) 31532);
        sb.append(i + 1);
        sb.append("个素材");
        view2.setContentDescription(StringBuilderCache.release(sb));
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS4S0300000_2(itemView, this, infiniClipOriginalData, 156));
    }
}
