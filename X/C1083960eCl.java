package X;

import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.share.socialpanel.actions.DanmakuSwitchAction;
import com.ss.android.ugc.aweme.share.socialpanel.actions.MultiStateDownloadAction;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanelActionBar;
import com.ss.android.ugc.aweme.share.socialpanel.viewholder.DanmakuActionViewHolder;
import com.ss.android.ugc.aweme.share.socialpanel.viewholder.MultiStateDownloadViewHolder;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083960eCl extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC1083850eCa a;
    public final List<? extends InterfaceC549240LZf> b;
    public Function0<Unit> c;
    public RecyclerView.ViewHolder d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a.getViewModel().i).size();
    }

    public C1083960eCl(SocialActionsPanelActionBar actionBarCallback) {
        Intrinsics.checkNotNullParameter(actionBarCallback, "actionBarCallback");
        this.a = actionBarCallback;
        this.b = actionBarCallback.getViewModel().i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        InterfaceC549240LZf interfaceC549240LZf = this.b.get(i);
        if (interfaceC549240LZf instanceof DanmakuSwitchAction) {
            return 5;
        }
        if (interfaceC549240LZf instanceof MultiStateDownloadAction) {
            if (((MultiStateDownloadAction) interfaceC549240LZf).LIZJ()) {
                return 0;
            }
            return 3;
        }
        if (interfaceC549240LZf instanceof C1084290eDI) {
            return 4;
        }
        if (!(interfaceC549240LZf instanceof SheetAction) && (interfaceC549240LZf instanceof InterfaceC1094210eTI)) {
            return 2;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r9, int r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1083960eCl.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        boolean z;
        String strKey;
        int iIntValue;
        float f;
        float f2;
        String str;
        String aid;
        String authorUid;
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC549240LZf interfaceC549240LZf = this.b.get(i);
        Function0<Unit> function0LIZ = null;
        String requestId = null;
        if (holder instanceof DanmakuActionViewHolder) {
            Intrinsics.checkNotNull(interfaceC549240LZf, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.socialpanel.actions.DanmakuSwitchAction");
            DanmakuSwitchAction danmakuSwitchAction = (DanmakuSwitchAction) interfaceC549240LZf;
            SocialActionsPanelVM vm = this.a.getViewModel();
            danmakuSwitchAction.getClass();
            Intrinsics.checkNotNullParameter(vm, "vm");
            danmakuSwitchAction.c = vm;
            DanmakuActionViewHolder danmakuActionViewHolder = (DanmakuActionViewHolder) holder;
            danmakuActionViewHolder.getClass();
            danmakuActionViewHolder.h2(danmakuSwitchAction);
            danmakuActionViewHolder.g = danmakuSwitchAction;
            SocialActionsPanelVM socialActionsPanelVM = danmakuActionViewHolder.e;
            Aweme aweme = socialActionsPanelVM.b;
            C1084000eCp c1084000eCp = socialActionsPanelVM.e;
            if (c1084000eCp != null) {
                str = c1084000eCp.LJIILJJIL;
            } else {
                str = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
            String str2 = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                str2 = authorUid;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str2);
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            if (aweme != null) {
                requestId = aweme.getRequestId();
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_switch_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.socialpanel.viewholder.DanmakuActionViewHolder", "com.ss.android.ugc.aweme.share.socialpanel.viewholder.DanmakuActionViewHolder", "mobDanSwitchShow", "()V", "0");
            return;
        }
        float f3 = 0.34f;
        if (holder instanceof C560240LrP) {
            C560240LrP c560240LrP = (C560240LrP) holder;
            Intrinsics.checkNotNull(interfaceC549240LZf, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharer.ui.SheetAction");
            SheetAction sheetAction = (SheetAction) interfaceC549240LZf;
            c560240LrP.h2(sheetAction);
            boolean zEnable = sheetAction.enable();
            ImageView imageView = c560240LrP.a;
            if (zEnable) {
                f2 = 1.0f;
            } else {
                f2 = 0.34f;
            }
            imageView.setAlpha(f2);
            DmtTextView dmtTextView = c560240LrP.b;
            if (zEnable) {
                f3 = 1.0f;
            }
            dmtTextView.setAlpha(f3);
            if (!(interfaceC549240LZf instanceof C1083990eCo)) {
                return;
            }
            ((C1083990eCo) interfaceC549240LZf).a = this.a.getViewModel().e;
            return;
        }
        int iLJIIJ = 0;
        if (holder instanceof C1428505bk) {
            C1428505bk c1428505bk = (C1428505bk) holder;
            Intrinsics.checkNotNull(interfaceC549240LZf, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharer.Channel");
            InterfaceC1094210eTI cnl = (InterfaceC1094210eTI) interfaceC549240LZf;
            c1428505bk.getClass();
            Intrinsics.checkNotNullParameter(cnl, "cnl");
            String strKey2 = cnl.key();
            switch (strKey2.hashCode()) {
                case -1134307907:
                    if (strKey2.equals("toutiao")) {
                        iLJIIJ = R.drawable.__res_0x7f0859ea;
                        break;
                    }
                    break;
                case -929929834:
                    if (strKey2.equals("weixin_moments")) {
                        iLJIIJ = R.drawable.__res_0x7f0859f1;
                        break;
                    }
                    break;
                case -791575966:
                    if (strKey2.equals("weixin")) {
                        iLJIIJ = R.drawable.__res_0x7f0859ef;
                        break;
                    }
                    break;
                case 3616:
                    if (strKey2.equals("qq")) {
                        iLJIIJ = R.drawable.__res_0x7f0859e4;
                        break;
                    }
                    break;
                case 2011705408:
                    if (strKey2.equals("duoshan")) {
                        iLJIIJ = R.drawable.__res_0x7f0859cc;
                        break;
                    }
                    break;
            }
            ImageView imageView2 = c1428505bk.a;
            if (iLJIIJ == 0) {
                iLJIIJ = cnl.LJIIJ();
            }
            imageView2.setImageResource(iLJIIJ);
            c1428505bk.b.setText(cnl.label());
            c1428505bk.c = cnl;
            return;
        }
        if (holder instanceof MultiStateDownloadViewHolder) {
            Intrinsics.checkNotNull(interfaceC549240LZf, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.socialpanel.actions.MultiStateDownloadAction");
            MultiStateDownloadAction multiStateDownloadAction = (MultiStateDownloadAction) interfaceC549240LZf;
            SocialActionsPanelVM vm2 = this.a.getViewModel();
            multiStateDownloadAction.getClass();
            Intrinsics.checkNotNullParameter(vm2, "vm");
            multiStateDownloadAction.f = vm2;
            C1084050eCu c1084050eCuZk1 = vm2.Zk1();
            if (c1084050eCuZk1 != null && c1084050eCuZk1.LIZ != null && multiStateDownloadAction.d == null) {
                multiStateDownloadAction.d = new DownloadAction(C1280360jJX.LIZIZ(multiStateDownloadAction.a), c1084050eCuZk1.LIZ, c1084050eCuZk1.LIZIZ, false, false, multiStateDownloadAction.LJ(c1084050eCuZk1), 0, null, null, false, 984);
            }
            if (multiStateDownloadAction.LIZJ()) {
                this.d = holder;
            }
            if (multiStateDownloadAction.b == 1) {
                z = this.a.getViewModel().Zk1().LIZLLL;
            } else {
                z = true;
            }
            MultiStateDownloadViewHolder multiStateDownloadViewHolder = (MultiStateDownloadViewHolder) holder;
            boolean z2 = this.a.getViewModel().Zk1().LJFF;
            ImageView imageView3 = multiStateDownloadViewHolder.b;
            if (imageView3 != null) {
                if (z && z2) {
                    f = 1.0f;
                } else {
                    f = 0.34f;
                }
                imageView3.setAlpha(f);
            }
            DmtTextView dmtTextView2 = multiStateDownloadViewHolder.e;
            if (dmtTextView2 != null) {
                if (z && z2) {
                    f3 = 1.0f;
                }
                dmtTextView2.setAlpha(f3);
            }
            multiStateDownloadViewHolder.i = multiStateDownloadAction;
            C1083890eCe c1083890eCeAl1 = multiStateDownloadViewHolder.a.al1();
            MultiStateDownloadAction multiStateDownloadAction2 = multiStateDownloadViewHolder.i;
            if (multiStateDownloadAction2 != null) {
                strKey = multiStateDownloadAction2.key();
            } else {
                strKey = null;
            }
            Integer num = (Integer) ((LinkedHashMap) c1083890eCeAl1.LIZ).get(strKey);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i2 = multiStateDownloadViewHolder.h;
            if (i2 != iIntValue) {
                multiStateDownloadViewHolder.j2(i2, iIntValue, false);
            }
            multiStateDownloadViewHolder.h = iIntValue;
            ImageView imageView4 = multiStateDownloadViewHolder.b;
            if (imageView4 != null) {
                imageView4.setImageResource(multiStateDownloadAction.iconId());
            }
            DmtTextView dmtTextView3 = multiStateDownloadViewHolder.e;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(multiStateDownloadAction.labelId());
            }
            MultiStateDownloadAction multiStateDownloadAction3 = multiStateDownloadViewHolder.i;
            if (multiStateDownloadAction3 != null && !multiStateDownloadAction3.LIZJ()) {
                ImageView imageView5 = multiStateDownloadViewHolder.d;
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.__res_0x7f0859ca);
                }
                DmtTextView dmtTextView4 = multiStateDownloadViewHolder.g;
                if (dmtTextView4 != null) {
                    dmtTextView4.setText(multiStateDownloadViewHolder.itemView.getContext().getString(R.string.__res_0x7f118093));
                }
            } else {
                ImageView imageView6 = multiStateDownloadViewHolder.d;
                if (imageView6 != null) {
                    imageView6.setImageResource(R.drawable.__res_0x7f0859e9);
                }
                DmtTextView dmtTextView5 = multiStateDownloadViewHolder.g;
                if (dmtTextView5 != null) {
                    dmtTextView5.setText(multiStateDownloadViewHolder.itemView.getContext().getString(R.string.__res_0x7f1181aa));
                }
            }
            MultiStateDownloadAction multiStateDownloadAction4 = multiStateDownloadViewHolder.i;
            if (multiStateDownloadAction4 != null) {
                function0LIZ = multiStateDownloadAction4.LIZ();
            }
            this.c = function0LIZ;
            return;
        }
        if (!(holder instanceof C549250LZg)) {
            return;
        }
        Intrinsics.checkNotNull(interfaceC549240LZf, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharer.ui.SheetAction");
        ((C560240LrP) holder).h2((SheetAction) interfaceC549240LZf);
    }
}
