package X;

import Y.ACListenerS16S0200000_2;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.property.NoteOpenResizeOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771830U9i extends RecyclerView.Adapter<C771850U9k> {
    public final Function1<C0U87, Unit> a;
    public List<C0U87> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C0U87> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C771830U9i(Function1<? super C0U87, Unit> itemClick) {
        Intrinsics.checkNotNullParameter(itemClick, "itemClick");
        this.a = itemClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (CameraUIUnifyV1.LIZ()) {
            i2 = R.layout.__res_0x7f0d1d35;
        } else {
            i2 = R.layout.__res_0x7f0d1d34;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C771850U9k(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        C0U87 c0u87;
        String draftDirFilePath;
        GradientDrawable gradientDrawable;
        C771850U9k holder = (C771850U9k) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C0U87> list = this.b;
        if (list != null && (c0u87 = list.get(i)) != null) {
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) c0u87.LIZ.getData().getOriginDataList());
            if (infiniClipOriginalData == null || (draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath()) == null) {
                draftDirFilePath = "";
            }
            Uri uriFromFile = Uri.fromFile(new File(draftDirFilePath));
            if (!Intrinsics.areEqual(holder.a.getTag(), uriFromFile)) {
                if (((Boolean) NoteOpenResizeOpt.LIZ.getValue()).booleanValue()) {
                    if (CameraUIUnifyV1.LIZ()) {
                        AVFrescoHelper.bindImage(holder.a, uriFromFile, C0SOF.LIZ(39), C0SOF.LIZ(39));
                    } else {
                        AVFrescoHelper.bindImage(holder.a, uriFromFile, C0SOF.LIZ(49), C0SOF.LIZ(49));
                    }
                } else {
                    AVFrescoHelper.bindImage(holder.a, uriFromFile, -1, -1);
                }
                holder.a.setTag(uriFromFile);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(c0u87, this, 1152));
            if (c0u87.LIZIZ) {
                holder.b.setVisibility(8);
                return;
            }
            holder.b.setVisibility(0);
            Drawable drawable = holder.itemView.getResources().getDrawable(R.drawable.__res_0x7f085ebc);
            if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
                if (CameraUIUnifyV1.LIZ()) {
                    gradientDrawable.setCornerRadius(UIUtils.dip2Px(4.0f));
                }
                holder.b.setBackground(gradientDrawable);
                return;
            }
            holder.b.setBackgroundResource(R.drawable.__res_0x7f085ebc);
        }
    }
}
