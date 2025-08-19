package X;

import Y.ACListenerS41S0100000_3;
import Y.ACListenerS57S0200000_46;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181851AKm extends C2181861AKn {
    public InterfaceC2181891AKq g;
    public boolean h;

    public final boolean LLLLLL() {
        if (C1900810zSG.LIZ() && this.h) {
            return true;
        }
        return false;
    }

    @Override // X.C2181861AKn, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (LLLLLL()) {
            return super.getItemCount() + 1;
        }
        return super.getItemCount();
    }

    @Override // X.C2181861AKn
    public final void LLLLJI(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        InterfaceC2181891AKq interfaceC2181891AKq = this.g;
        if (interfaceC2181891AKq != null) {
            interfaceC2181891AKq.LIZLLL(itemView);
        }
    }

    public final int getRealPosition(int i) {
        if (LLLLLL()) {
            return i - 1;
        }
        return i;
    }

    @Override // X.C2181861AKn
    public final C1AKN LLLLLIL(int i) {
        if (!LLLLLL()) {
            return super.LLLLLIL(i);
        }
        if (getItemViewType(i) != 10002) {
            return null;
        }
        return (C1AKN) ((ArrayList) this.a).get(getRealPosition(i));
    }

    @Override // X.C2181861AKn, androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        if (!LLLLLL()) {
            return super.getItemId(i);
        }
        if (getItemViewType(i) == 10001) {
            return 10001L;
        }
        if (getItemViewType(i) == 10003) {
            return 10003L;
        }
        return ((C1AKN) ((ArrayList) this.a).get(getRealPosition(i))).LIZ;
    }

    @Override // X.C2181861AKn, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (!LLLLLL()) {
            return super.getItemViewType(i);
        }
        if (i == 0) {
            return 10001;
        }
        if (getRealPosition(i) < ((ArrayList) this.a).size()) {
            return BuildConfig.VERSION_CODE;
        }
        return 10003;
    }

    @Override // X.C2181861AKn
    public final int LLLLL(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (LLLLLL()) {
            i++;
        }
        return super.LLLLL(recyclerView, i);
    }

    @Override // X.C2181861AKn, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C677590QbC) {
            C677590QbC c677590QbC = (C677590QbC) holder;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c677590QbC.itemView, new ACListenerS41S0100000_3(c677590QbC.a, 0));
        } else if (holder instanceof C1AKK) {
            ((C2181911AKs) holder).h2(LLLLLIL(i), (C2181911AKs) holder);
        }
        super.onBindViewHolder(holder, i);
    }

    @Override // X.C2181861AKn, androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 10001) {
            if (i != 10002) {
                RecyclerView.ViewHolder viewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, i);
                Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
                return viewHolderOnCreateViewHolder;
            }
            return new C2181911AKs(this, parent) { // from class: X.1AKK
                public final /* synthetic */ C2181851AKm f;

                @Override // X.C2181911AKs
                public final void i2(C2181911AKs holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS57S0200000_46(this.f, holder, 0));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, parent);
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.f = this;
                }
            };
        }
        return new C677590QbC(this, parent);
    }

    @Override // X.C2181861AKn, X.InterfaceC677580QbB
    public final void LJJLIIIJJI(RecyclerView.ViewHolder sourceHolder, RecyclerView.ViewHolder targetHolder) {
        Intrinsics.checkNotNullParameter(sourceHolder, "sourceHolder");
        Intrinsics.checkNotNullParameter(targetHolder, "targetHolder");
        if (!LLLLLL()) {
            super.LJJLIIIJJI(sourceHolder, targetHolder);
            return;
        }
        int realPosition = getRealPosition(sourceHolder.getAdapterPosition());
        int realPosition2 = getRealPosition(targetHolder.getAdapterPosition());
        if (realPosition < ((ArrayList) this.a).size() && realPosition2 < ((ArrayList) this.a).size()) {
            int i = ((C2181911AKs) sourceHolder).b.a;
            int i2 = ((C2181911AKs) targetHolder).b.a;
            LLLLLJLJLL(i, i2);
            ((ArrayList) this.a).add(realPosition2, ((ArrayList) this.a).remove(realPosition));
            notifyItemMoved(sourceHolder.getAdapterPosition(), targetHolder.getAdapterPosition());
            CutMultiVideoViewModel cutMultiVideoViewModel = this.f;
            cutMultiVideoViewModel.k.setValue(new C2181871AKo(1, i, i2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2181851AKm(VideoEditViewModel videoEditViewModel, CutMultiVideoViewModel cutMultiVideoViewModel, List<? extends VideoSegment> videoSegments) {
        super(videoEditViewModel, cutMultiVideoViewModel, videoSegments);
        Intrinsics.checkNotNullParameter(videoEditViewModel, "videoEditViewModel");
        Intrinsics.checkNotNullParameter(cutMultiVideoViewModel, "cutMultiVideoViewModel");
        Intrinsics.checkNotNullParameter(videoSegments, "videoSegments");
    }
}
