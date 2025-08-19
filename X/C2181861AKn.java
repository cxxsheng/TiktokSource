package X;

import Y.ACListenerS39S0100000_1;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.RelativeLayout;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1AKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2181861AKn extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC677580QbB {
    public List<C1AKN> a;
    public int b;
    public C1AKL c;
    public boolean d;
    public final VideoEditViewModel e;
    public final CutMultiVideoViewModel f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<C1AKN> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size() + 1;
    }

    public final long LLLLLILLIL() {
        long j = 0;
        if (C676810QZw.LIZ(this.a)) {
            return 0L;
        }
        for (C1AKN c1akn : this.a) {
            if (c1akn != null) {
                VideoSegment videoSegment = c1akn.LIZIZ;
                if (!videoSegment.j) {
                    j += videoSegment.c;
                }
            }
        }
        return j;
    }

    public final ArrayList<String> LLLLLJIL() {
        ArrayList<String> arrayList = new ArrayList<>();
        if (C676810QZw.LIZ(this.a)) {
            return arrayList;
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            C1AKN c1akn = (C1AKN) it.next();
            if (c1akn != null) {
                VideoSegment videoSegment = c1akn.LIZIZ;
                if (!videoSegment.j) {
                    C429380Glp c429380Glp = C429380Glp.LIZ;
                    String strLJI = videoSegment.LJI(false);
                    c429380Glp.getClass();
                    if (FileAdapterUtils.LJIJ(strLJI, false)) {
                        arrayList.add(c1akn.LIZIZ.i);
                    } else {
                        arrayList.add(c1akn.LIZIZ.LJI(false));
                    }
                }
            }
        }
        return arrayList;
    }

    public void LLLLJI(View view) {
        C1AKL c1akl = this.c;
        if (c1akl != null) {
            c1akl.LIZ(10003, null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i < this.a.size()) {
            return BuildConfig.VERSION_CODE;
        }
        return 10003;
    }

    @Override // X.InterfaceC677580QbB
    public final ViewPropertyAnimator LLI(RecyclerView.ViewHolder viewHolder) {
        return viewHolder.itemView.animate().scaleX(1.0f).scaleY(1.0f);
    }

    public C1AKN LLLLLIL(int i) {
        if (getItemViewType(i) != 10002) {
            return null;
        }
        return (C1AKN) ((ArrayList) this.a).get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (getItemViewType(i) == 10003) {
            return 10003L;
        }
        return ((C1AKN) ((ArrayList) this.a).get(i)).LIZ;
    }

    @Override // X.InterfaceC677580QbB
    public final void LLIIIJ(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof C2181911AKs) {
            C2181911AKs c2181911AKs = (C2181911AKs) viewHolder;
            RelativeLayout relativeLayout = c2181911AKs.c;
            if (relativeLayout != null) {
                relativeLayout.setScaleX(1.25f);
                c2181911AKs.c.setScaleY(1.25f);
            }
            int i = c2181911AKs.b.a;
            CutMultiVideoViewModel cutMultiVideoViewModel = this.f;
            cutMultiVideoViewModel.k.setValue(new C2181871AKo(0, i, -1));
        }
    }

    public final void LLLLIL(List<VideoSegment> list) {
        if (C676810QZw.LIZ(list)) {
            return;
        }
        if (this.a == null) {
            this.a = new ArrayList();
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            VideoSegment videoSegment = (VideoSegment) it.next();
            ((ArrayList) this.a).add(new C1AKN(videoSegment.a, videoSegment));
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 10003) {
            return new C10888047n(this, viewGroup);
        }
        return new C2181911AKs(this, viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C2181911AKs) {
            C2181911AKs c2181911AKs = (C2181911AKs) viewHolder;
            c2181911AKs.h2(LLLLLIL(i), c2181911AKs);
        } else {
            if (!(viewHolder instanceof C10888047n)) {
                return;
            }
            C10888047n c10888047n = (C10888047n) viewHolder;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10888047n.itemView, new ACListenerS39S0100000_1(c10888047n, 0));
        }
    }

    @Override // X.InterfaceC677580QbB
    public final void LLLIIIIL(RecyclerView.ViewHolder viewHolder, boolean z) {
        if (viewHolder instanceof C2181911AKs) {
            C2181911AKs c2181911AKs = (C2181911AKs) viewHolder;
            RelativeLayout relativeLayout = c2181911AKs.c;
            if (relativeLayout != null) {
                relativeLayout.setScaleY(1.0f);
                c2181911AKs.c.setScaleX(1.0f);
            }
            C2181871AKo c2181871AKo = new C2181871AKo(2, -1, c2181911AKs.b.a);
            c2181871AKo.LIZLLL = z;
            this.f.k.setValue(c2181871AKo);
        }
    }

    public int LLLLL(RecyclerView recyclerView, int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Pair<Integer, Integer> pairLIZ = C0MF6.LIZ(recyclerView);
        if (i < pairLIZ.first.intValue() || i > pairLIZ.second.intValue() || i >= getItemCount() || i < 0 || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) == null) {
            return -1;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewHolderFindViewHolderForAdapterPosition.itemView, iArr);
        return iArr[0] + C423810Gcq.LIZ(23.5d);
    }

    public final void LLLLLJLJLL(int i, int i2) {
        this.e.bl1().add(i2, this.e.bl1().remove(i));
        Iterator<VideoSegment> it = this.e.bl1().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            it.next().a = i3;
            i3++;
        }
    }

    public void LJJLIIIJJI(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        if (adapterPosition < ((ArrayList) this.a).size() && adapterPosition2 < ((ArrayList) this.a).size()) {
            int i = ((C2181911AKs) viewHolder).b.a;
            int i2 = ((C2181911AKs) viewHolder2).b.a;
            ((ArrayList) this.a).add(adapterPosition2, ((ArrayList) this.a).remove(adapterPosition));
            LLLLLJLJLL(i, i2);
            notifyItemMoved(adapterPosition, adapterPosition2);
            CutMultiVideoViewModel cutMultiVideoViewModel = this.f;
            cutMultiVideoViewModel.k.setValue(new C2181871AKo(1, i, i2));
        }
    }

    public C2181861AKn(VideoEditViewModel videoEditViewModel, CutMultiVideoViewModel cutMultiVideoViewModel, List<VideoSegment> list) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = 0;
        this.d = true;
        this.e = videoEditViewModel;
        this.f = cutMultiVideoViewModel;
        arrayList.clear();
        for (VideoSegment videoSegment : list) {
            ((ArrayList) this.a).add(new C1AKN(videoSegment.a, videoSegment));
        }
        setHasStableIds(true);
    }
}
