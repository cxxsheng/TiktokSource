package X;

import Y.ACListenerS65S0100000_28;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.TeenBlockItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306380jzV extends RecyclerView.Adapter<AbstractC1306360jzT> implements InterfaceC1304240jw3 {
    public final InterfaceC1306350jzS a;
    public TeenBlockItem b;
    public final ArrayList<AbstractC1306360jzT> c;
    public final ArrayList<Object> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    public C1306380jzV(InterfaceC1306350jzS fragmentContext) {
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        this.a = fragmentContext;
        this.c = new ArrayList<>();
        this.d = new ArrayList<>();
    }

    @Override // X.InterfaceC1304240jw3
    public final void LJIILJJIL(boolean z) {
        Iterator<AbstractC1306360jzT> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJIILJJIL(z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC1306360jzT holder = (AbstractC1306360jzT) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!this.c.contains(holder)) {
            this.c.add(holder);
        }
        holder.LLJILJIL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC1306360jzT holder = (AbstractC1306360jzT) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (this.c.contains(holder)) {
            this.c.remove(holder);
        }
        holder.onDetached();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3610, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1306340jzR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3611, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1306390jzW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TeenAlbumInfo teenAlbumInfo;
        TeenAlbumStatus status;
        Long recordProgress;
        AbstractC1306360jzT holder = (AbstractC1306360jzT) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1306340jzR) {
            Object obj = this.d.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            if (obj instanceof TeenAlbumInfo) {
                teenAlbumInfo = (TeenAlbumInfo) obj;
            } else {
                teenAlbumInfo = null;
            }
            C1306340jzR c1306340jzR = (C1306340jzR) holder;
            TeenBlockItem teenBlockItem = this.b;
            c1306340jzR.f = teenAlbumInfo;
            c1306340jzR.i = teenBlockItem;
            if (teenAlbumInfo != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(teenAlbumInfo.getClipCover()));
                Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
                int[] iArrLIZ = C10K4.LIZ(201);
                if (iArrLIZ != null) {
                    lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
                }
                lightenImageRequestBuilderLoad.into(c1306340jzR.e);
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(UnitUtils.dp2px(8));
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.callerId("LastSaw");
                lightenImageRequestBuilderLoad.display(new C555670Lk2("teen_recent_history"));
            }
            TeenAlbumInfo teenAlbumInfo2 = c1306340jzR.f;
            if (teenAlbumInfo2 != null && (status = teenAlbumInfo2.getStatus()) != null) {
                Integer recordEpisode = status.getRecordEpisode();
                if (recordEpisode != null && recordEpisode.intValue() == 0 && (recordProgress = status.getRecordProgress()) != null && ((int) recordProgress.longValue()) == 0) {
                    c1306340jzR.h.setText(c1306340jzR.d.getContext().getString(R.string.__res_0x7f118840));
                    c1306340jzR.g.setProgress(100);
                } else {
                    Integer totalEpisode = status.getTotalEpisode();
                    if (totalEpisode != null) {
                        totalEpisode.intValue();
                        Integer recordEpisode2 = status.getRecordEpisode();
                        if (recordEpisode2 != null) {
                            recordEpisode2.intValue();
                            TextView textView = c1306340jzR.h;
                            String string = c1306340jzR.d.getContext().getString(R.string.__res_0x7f118845);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String str = String.format(string, Arrays.copyOf(new Object[]{status.getRecordEpisode(), status.getTotalEpisode()}, 2));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            textView.setText(str);
                            Integer recordEpisode3 = status.getRecordEpisode();
                            Intrinsics.checkNotNull(recordEpisode3);
                            int iIntValue = recordEpisode3.intValue();
                            if (iIntValue >= 2) {
                                iIntValue--;
                            }
                            ProgressBar progressBar = c1306340jzR.g;
                            float f = iIntValue;
                            Intrinsics.checkNotNull(status.getTotalEpisode());
                            progressBar.setProgress((int) ((f / r0.intValue()) * 100));
                        }
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1306340jzR.d, new ACListenerS65S0100000_28(c1306340jzR, 84));
            return;
        }
        if (!(holder instanceof C1306390jzW)) {
            return;
        }
        C1306390jzW c1306390jzW = (C1306390jzW) holder;
        c1306390jzW.e.setText(c1306390jzW.d.getContext().getString(R.string.__res_0x7f118842));
    }
}
