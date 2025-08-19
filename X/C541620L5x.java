package X;

import Y.ACListenerS25S0200000_12;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541620L5x extends RecyclerView.Adapter<C541630L5y> {
    public final ArrayList<C099G> a;
    public final LayoutInflater b;
    public final InterfaceC540200L0l c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, android.view.View] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d1e5f, parent, false);
        }
        View view = (View) callScope.getCallResult().value;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS25S0200000_12(view, this, 0));
        Intrinsics.checkNotNull(view);
        return new C541630L5y(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MediaModel mediaModel;
        int i2;
        C541630L5y holder = (C541630L5y) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C099G c099g = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(c099g, "get(...)");
        C099G folder = c099g;
        holder.getClass();
        Intrinsics.checkNotNullParameter(folder, "folder");
        holder.itemView.setTag(folder);
        holder.b.setText(folder.LIZ);
        holder.c.setText(String.valueOf(folder.LIZ()));
        if (Lists.isEmpty(folder.LIZJ) && Lists.notEmpty(folder.LIZLLL)) {
            mediaModel = (MediaModel) ((ArrayList) folder.LIZLLL).get(0);
        } else if (!Lists.notEmpty(folder.LIZJ)) {
            return;
        } else {
            mediaModel = (MediaModel) ((ArrayList) folder.LIZJ).get(0);
        }
        if (mediaModel != null) {
            if (holder.a.getLayoutParams().width > 0) {
                i2 = holder.a.getLayoutParams().width;
            } else {
                i2 = -1;
            }
            AVFrescoHelper.bindImage(holder.a, FileAdapterUtils.LJII(mediaModel.getFileLocalUriPath()).toString(), i2, i2, Bitmap.Config.RGB_565);
        }
    }

    public C541620L5x(FragmentActivity mContext, int i, C541640L5z c541640L5z, int i2) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = new ArrayList<>();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mContext);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.b = layoutInflaterFrom;
        this.c = c541640L5z;
        if (i2 != 4 && i2 != 8) {
            Intrinsics.checkNotNull(mContext.getResources().getString(R.string.__res_0x7f110594));
        } else {
            Intrinsics.checkNotNull(mContext.getResources().getString(R.string.__res_0x7f1105b2));
        }
    }
}
