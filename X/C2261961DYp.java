package X;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver;
import com.ss.android.ugc.aweme.profile.tab2.item_show.RecordNetworkUtils;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder.ProfileLabelRecorder;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.widget.record.ShowCountRecordManager;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CoverTopLeftCorner;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1DYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261961DYp {
    public static final /* synthetic */ int LJI = 0;
    public final PostTabFragment2 LIZ;
    public final RecyclerView LIZIZ;
    public final ItemVisibleObserver LIZJ;
    public final ConcurrentHashSet<String> LIZLLL;
    public final C1DYH LJ;
    public final Set<String> LJFF;

    public final String LIZ() {
        PostTabFragment2 postTabFragment2 = this.LIZ;
        if (postTabFragment2 != null && postTabFragment2.g) {
            return "personal_homepage";
        }
        return "others_homepage";
    }

    public final void LJ() {
        this.LIZLLL.clear();
        C1DYH c1dyh = this.LJ;
        c1dyh.LIZ.clear();
        c1dyh.LIZIZ.clear();
        c1dyh.LIZLLL = false;
        this.LIZJ.LIZIZ();
        this.LJFF.clear();
    }

    public final int LIZIZ(RecyclerView.ViewHolder viewHolder) {
        int iLLLZL;
        PostAwemeAdapter postAwemeAdapter;
        RecyclerView.Adapter adapter = this.LIZIZ.getAdapter();
        if ((adapter instanceof PostAwemeAdapter) && (postAwemeAdapter = (PostAwemeAdapter) adapter) != null) {
            iLLLZL = postAwemeAdapter.LLLZL();
        } else {
            iLLLZL = 0;
        }
        return (viewHolder.getLayoutPosition() + 1) - iLLLZL;
    }

    public final void LIZJ(ProfileAwemeHolder profileAwemeHolder, ProfileLabelRecorder.DISMISS_REASON dismiss_reason) {
        String authorUid;
        C1DYI c1dyi;
        C1DY5 c1dy5;
        String aid;
        CoverTopLeftCorner coverTopLeftCornerLIZIZ;
        String source;
        CoverTopLeftCorner coverTopLeftCornerLIZIZ2;
        Long id;
        String uniqueId;
        Aweme aweme = profileAwemeHolder.e;
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null && (c1dyi = (C1DYI) profileAwemeHolder.h2(C1DYI.class)) != null && (c1dy5 = c1dyi.LJIIIIZZ) != null && c1dy5.LJJLIIIJL() && (aid = aweme.getAid()) != null && (coverTopLeftCornerLIZIZ = ProfileAwemeExtKt.LIZIZ(aweme, true)) != null && (source = coverTopLeftCornerLIZIZ.getSource()) != null && (coverTopLeftCornerLIZIZ2 = ProfileAwemeExtKt.LIZIZ(aweme, true)) != null && (id = coverTopLeftCornerLIZIZ2.getId()) != null) {
            long jLongValue = id.longValue();
            String authorUid2 = aweme.getAuthorUid();
            if (authorUid2 == null) {
                authorUid2 = "";
            }
            CoverTopLeftCorner coverTopLeftCornerLIZIZ3 = ProfileAwemeExtKt.LIZIZ(aweme, true);
            if (coverTopLeftCornerLIZIZ3 == null || (uniqueId = coverTopLeftCornerLIZIZ3.getUniqueId()) == null) {
                uniqueId = "";
            }
            if (aid.length() != 0 && source.length() != 0 && jLongValue >= 0 && authorUid2.length() != 0) {
                String strLIZJ = ProfileLabelRecorder.LIZJ(jLongValue, aid, source, uniqueId);
                int i = C2261971DYq.LIZ[dismiss_reason.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        LIZLLL(authorUid, strLIZJ, aweme, ProfileLabelRecorder.DISMISS_REASON.CLICK);
                    }
                } else {
                    if (this.LIZLLL.contains(strLIZJ)) {
                        return;
                    }
                    int iLIZ = ShowCountRecordManager.LIZ(null, strLIZJ, "");
                    this.LIZLLL.add(strLIZJ);
                    if (iLIZ < C083200Ct.LIZ) {
                        return;
                    }
                    LIZLLL(authorUid, strLIZJ, aweme, ProfileLabelRecorder.DISMISS_REASON.SHOW);
                }
            }
        }
    }

    public C2261961DYp(PostTabFragment2 fragment, C10UV dampScrollableLayout, RecyclerView listView, PostTabFragment2 lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dampScrollableLayout, "dampScrollableLayout");
        Intrinsics.checkNotNullParameter(listView, "listView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = fragment;
        this.LIZIZ = listView;
        this.LIZLLL = new ConcurrentHashSet<>();
        this.LJ = new C1DYH();
        this.LJFF = new LinkedHashSet();
        ItemVisibleObserver itemVisibleObserver = new ItemVisibleObserver(dampScrollableLayout, listView, lifecycleOwner);
        this.LIZJ = itemVisibleObserver;
        itemVisibleObserver.LJFF = new InterfaceC986940bgH() { // from class: X.1DYr
            @Override // X.InterfaceC986940bgH
            public final int LIZ() {
                FragmentActivity activity = this.LIZ.LIZ.getActivity();
                if (activity == null) {
                    return 0;
                }
                return PandaViewUtils.LIZIZ(activity, this.LIZ.LIZ.g);
            }
        };
        InterfaceC986970bgK interfaceC986970bgK = new InterfaceC986970bgK() { // from class: X.1DYo
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
            @Override // X.InterfaceC986970bgK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, int r11, com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver.VisibleReason r12) {
                /*
                    Method dump skipped, instructions count: 411
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2261951DYo.LIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver$VisibleReason):void");
            }
        };
        if (!itemVisibleObserver.LJ.contains(interfaceC986970bgK)) {
            itemVisibleObserver.LJ.add(interfaceC986970bgK);
        }
    }

    public final void LIZLLL(final String str, final String str2, final Aweme aweme, final ProfileLabelRecorder.DISMISS_REASON dismiss_reason) {
        long jLongValue;
        String str3;
        String disableExtra;
        CoverTopLeftCorner coverTopLeftCornerLIZIZ = ProfileAwemeExtKt.LIZIZ(aweme, true);
        if (coverTopLeftCornerLIZIZ != null && coverTopLeftCornerLIZIZ.getResidentType() == 0) {
            String source = coverTopLeftCornerLIZIZ.getSource();
            String str4 = "";
            if (source == null) {
                source = "";
            }
            Long id = coverTopLeftCornerLIZIZ.getId();
            if (id != null) {
                jLongValue = id.longValue();
            } else {
                jLongValue = -1;
            }
            if (dismiss_reason == ProfileLabelRecorder.DISMISS_REASON.SHOW) {
                str3 = "show";
            } else {
                str3 = "click";
            }
            CoverTopLeftCorner coverTopLeftCornerLIZIZ2 = ProfileAwemeExtKt.LIZIZ(aweme, true);
            if (coverTopLeftCornerLIZIZ2 == null || (disableExtra = coverTopLeftCornerLIZIZ2.getDisableExtra()) == null) {
                disableExtra = "";
            }
            String authorUid = aweme.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            String aid = aweme.getAid();
            if (aid != null) {
                str4 = aid;
            }
            RecordNetworkUtils.LIZIZ(new C0GAW(jLongValue, source, "cover_left_top_corner", str3, disableExtra, str, authorUid, str4), new C0GAV() { // from class: X.1DYs
                @Override // X.C0GAV
                public final void onResult(boolean z) {
                    if (z) {
                        RecyclerView recyclerView = this.LIZ.LIZIZ;
                        final String str5 = str2;
                        final String str6 = str;
                        final Aweme aweme2 = aweme;
                        final ProfileLabelRecorder.DISMISS_REASON dismiss_reason2 = dismiss_reason;
                        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.1DYt
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Lazy lazy = ShowCountRecordManager.LIZ;
                                ShowCountRecordManager.LJ(str5);
                                String str7 = str6;
                                String aid2 = aweme2.getAid();
                                if (aid2 == null) {
                                    aid2 = "";
                                }
                                ProfileLabelRecorder.LIZ(str7, aid2, dismiss_reason2);
                            }
                        }, 500L);
                    }
                }
            });
        }
    }
}
