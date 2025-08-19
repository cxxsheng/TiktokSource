package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.fastscroll.ImFastScrollRecyclerView;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6O, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M6O extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements C0QZK {
    public static final /* synthetic */ int h = 0;
    public final Context a;
    public final MediaChooseViewModel2 b;
    public Mode c;
    public final int d;
    public final List<MediaModel> e;
    public FragmentManager f;
    public InterfaceC560750LsE g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return ((MediaModel) ((ArrayList) this.e).get(i)).getId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        MediaModel mediaModel = (MediaModel) ((ArrayList) this.e).get(i);
        if (mediaModel.isPartPermissionHeader()) {
            return 3;
        }
        if (mediaModel.isVideo()) {
            return 1;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof MediaChooseViewHolder2) {
            ((MediaChooseViewHolder2) holder).onAttachedToWindow();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof MediaChooseViewHolder2) {
            MediaChooseViewHolder2 mediaChooseViewHolder2 = (MediaChooseViewHolder2) holder;
            mediaChooseViewHolder2.a.ul1().removeObserver(mediaChooseViewHolder2.o);
        }
    }

    @Override // X.C0QZK
    public final CharSequence LJIIL(int i) {
        try {
            MediaModel mediaModel = (MediaModel) ((ArrayList) this.e).get(i);
            if (!mediaModel.isPartPermissionHeader()) {
                return C0QXT.LIZ(mediaModel.getDate() * 1000, C1740710vI2.LIZJ());
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.AlbumMediaToolsListAdapter", "gsec3te", "java/lang/Exception", ProfileManager.VERSION);
            MediaChooseHelper.LIZIZ("getSectionText error " + e);
            return "";
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        MediaChooseViewHolder2 mediaChooseViewHolder2LIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 3) {
            int i2 = C1388105Oq.b;
            return C1388205Or.LIZ(parent, this.b);
        }
        if (i == 1) {
            int i3 = C560480Lrn.q;
            mediaChooseViewHolder2LIZ = C560500Lrp.LIZ(parent, this.b);
        } else {
            int i4 = C560470Lrm.r;
            mediaChooseViewHolder2LIZ = C560490Lro.LIZ(parent, this.b, this.f);
        }
        mediaChooseViewHolder2LIZ.j = this.g;
        return mediaChooseViewHolder2LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < ((ArrayList) this.e).size() && i >= 0) {
            MediaModel mediaModel = (MediaModel) ((ArrayList) this.e).get(i);
            if (mediaModel.isPartPermissionHeader()) {
                if (holder instanceof C1388105Oq) {
                    C1388105Oq c1388105Oq = (C1388105Oq) holder;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1388105Oq.itemView, new ACListenerS40S0100000_2(c1388105Oq, 2));
                    return;
                }
                return;
            }
            if (!(holder instanceof MediaChooseViewHolder2)) {
                return;
            }
            int i2 = this.d;
            ((MediaChooseViewHolder2) holder).l2(mediaModel, i2, i2, null, i);
        }
    }

    public C0M6O(Context context, MediaChooseViewModel2 viewModel, ImFastScrollRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = context;
        this.b = viewModel;
        this.c = Mode.ALL;
        this.d = C0M6N.LIZIZ();
        this.e = new ArrayList();
    }
}
