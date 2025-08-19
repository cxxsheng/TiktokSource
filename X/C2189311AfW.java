package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189311AfW extends AbstractC1334170kiK {
    public final InterfaceC1421905ag v;
    public final boolean w;
    public ArrayList<C2189341AfZ> x = new ArrayList<>();

    public final ArrayList<C2189341AfZ> LLLLLZL() {
        ArrayList<C2189341AfZ> arrayList = new ArrayList<>();
        arrayList.addAll(this.x);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return LLLLLZL().size();
    }

    public final void LLLLLZIL(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Iterator<C2189341AfZ> it = this.x.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ.getId(), playlistId)) {
                if (i >= 0) {
                    this.x.remove(i);
                    notifyDataSetChanged();
                    return;
                }
                return;
            }
            i++;
        }
    }

    public final void LLLLZI(SongListInfo songListInfo) {
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Iterator<C2189341AfZ> it = this.x.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ.getId(), songListInfo.getId())) {
                if (i >= 0) {
                    C2189341AfZ c2189341AfZ = this.x.get(i);
                    c2189341AfZ.getClass();
                    c2189341AfZ.LIZ = songListInfo;
                    notifyDataSetChanged();
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= LLLLLZL().size()) {
            return super.getItemViewType(i);
        }
        if (LLLLLZL().get(i).LIZIZ != 2 && LLLLLZL().get(i).LIZIZ != 1) {
            return super.getItemViewType(i);
        }
        return LLLLLZL().get(i).LIZIZ;
    }

    public final void LLLLLZ(List<C2189341AfZ> mixedList) {
        Intrinsics.checkNotNullParameter(mixedList, "mixedList");
        if (!mixedList.isEmpty()) {
            this.x.addAll(mixedList);
            ArrayList<C2189341AfZ> arrayList = this.x;
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator<C2189341AfZ> it = arrayList.iterator();
            while (it.hasNext()) {
                C2189341AfZ next = it.next();
                if (hashSet.add(next.LIZ.getId())) {
                    arrayList2.add(next);
                }
            }
            this.x = new ArrayList<>(arrayList2);
        }
        notifyDataSetChanged();
    }

    public final void LLLLZ(SongListInfo data) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!LLLLLZL().isEmpty()) {
            ArrayList<C2189341AfZ> arrayList = this.x;
            ListIterator<C2189341AfZ> listIterator = arrayList.listIterator(arrayList.size());
            while (listIterator.hasPrevious()) {
                C2189341AfZ c2189341AfZPrevious = listIterator.previous();
                if (c2189341AfZPrevious.LIZIZ != 1 && C2189441Afj.LIZIZ(c2189341AfZPrevious.LIZ) && (c2189341AfZPrevious.LIZ.getCategory() == 1 || c2189341AfZPrevious.LIZ.getCategory() == 4)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            iNextIndex = -1;
            arrayList.add(iNextIndex + 1, new C2189341AfZ(data));
            notifyDataSetChanged();
        }
    }

    public C2189311AfW(InterfaceC1421905ag interfaceC1421905ag, boolean z) {
        this.v = interfaceC1421905ag;
        this.w = z;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1422705ao abstractC1422705ao;
        if ((viewHolder instanceof AbstractC1422705ao) && (abstractC1422705ao = (AbstractC1422705ao) viewHolder) != null) {
            C2189341AfZ c2189341AfZ = LLLLLZL().get(i);
            Intrinsics.checkNotNullExpressionValue(c2189341AfZ, "get(...)");
            abstractC1422705ao.h2(c2189341AfZ);
        }
    }

    public final void LLLLZIL(String str, boolean z) {
        this.x.clear();
        if (z) {
            ArrayList<C2189341AfZ> arrayList = this.x;
            C2189341AfZ c2189341AfZ = new C2189341AfZ(new SongListInfo(null, null, new PlaylistPicURLStruct(CollectionsKt__CollectionsKt.arrayListOf(""), null), 0L, null, 0, null, 0L, 0, false, null, false, false, 1, 2, null, null, null, null, null, null));
            c2189341AfZ.LIZIZ = 1;
            SongListInfo songListInfo = c2189341AfZ.LIZ;
            SongListOwnerInfo songListOwnerInfo = new SongListOwnerInfo(null, null, null, null);
            songListOwnerInfo.setNickname(str);
            songListInfo.setOwnerInfo(songListOwnerInfo);
            arrayList.add(c2189341AfZ);
        }
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i == 1) {
            final InterfaceC1421905ag interfaceC1421905ag = this.v;
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2460, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new AbstractC1422705ao(interfaceC1421905ag, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.05an
                public final DmtTextView a;

                @Override // X.AbstractC1422705ao
                public final void h2(C2189341AfZ showInfo) {
                    String nickname;
                    Intrinsics.checkNotNullParameter(showInfo, "showInfo");
                    SongListOwnerInfo ownerInfo = showInfo.LIZ.getOwnerInfo();
                    String nickname2 = null;
                    if (ownerInfo != null) {
                        nickname = ownerInfo.getNickname();
                    } else {
                        nickname = null;
                    }
                    if (!C1020003s3.LIZIZ(nickname)) {
                        DmtTextView dmtTextView = this.a;
                        if (dmtTextView != null) {
                            SongListOwnerInfo ownerInfo2 = showInfo.LIZ.getOwnerInfo();
                            if (ownerInfo2 != null) {
                                nickname2 = ownerInfo2.getNickname();
                            }
                            dmtTextView.setText(nickname2);
                        }
                        DmtTextView dmtTextView2 = this.a;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    DmtTextView dmtTextView3 = this.a;
                    if (dmtTextView3 == null) {
                        return;
                    }
                    dmtTextView3.setVisibility(8);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1kb_res_0x7f0ab360);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(interfaceC1421905ag, 1931));
                }
            };
        }
        if (i == 2) {
            InterfaceC1421905ag interfaceC1421905ag2 = this.v;
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2461, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C1422505am(interfaceC1421905ag2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.w);
        }
        InterfaceC1421905ag interfaceC1421905ag3 = this.v;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2461, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C1422505am(interfaceC1421905ag3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.w);
    }
}
