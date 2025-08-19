package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.144n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202482144n extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ByteXGenericLifecycleObserver {
    public final C202522146b a;
    public final List<Aweme> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((Aweme) ((ArrayList) this.b).get(i)).getAwemeType();
    }

    public C202482144n(C202522146b videoViewManager) {
        Intrinsics.checkNotNullParameter(videoViewManager, "videoViewManager");
        this.a = videoViewManager;
        this.b = new ArrayList();
    }

    public final synchronized Aweme LLLLJI(int i) {
        if (i < ((ArrayList) this.b).size()) {
            return (Aweme) ((ArrayList) this.b).get(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        String aid;
        String aid2;
        String aid3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C202476144h) {
            if (SettingsManager.getInstance().getBooleanValue("feed_share_long_video_fix", true)) {
                C202522146b c202522146b = this.a;
                if (!c202522146b.D && !c202522146b.G && c202522146b.LJII().getVisibility() != 0) {
                    ((C202476144h) holder).m2(this.a.C);
                    return;
                }
                return;
            }
            ((C202476144h) holder).m2(this.a.C);
            return;
        }
        if (!(holder instanceof C202480144l)) {
            return;
        }
        C202480144l c202480144l = (C202480144l) holder;
        Aweme aweme = this.a.C;
        c202480144l.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStop, aweme.aid=");
        String aid4 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", mAweme?.aid=");
        Aweme aweme2 = c202480144l.b;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        C147P.LIZ("FeedLiveViewHolder", StringBuilderCache.release(sb));
        if (aweme != null) {
            aid3 = aweme.getAid();
        } else {
            aid3 = null;
        }
        Aweme aweme3 = c202480144l.b;
        if (aweme3 != null) {
            aid4 = aweme3.getAid();
        }
        if (!Intrinsics.areEqual(aid3, aid4)) {
            return;
        }
        c202480144l.stop();
        c202480144l.i.stop();
        C20167913ow.LIZ.c = "";
    }

    public static List LLLLIL(List list, Function1 function1) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            Object objInvoke = function1.invoke(aweme);
            if (objInvoke != null) {
                if (hashSet.add(objInvoke)) {
                    arrayList.add(aweme);
                } else if (aweme.getAwemeType() != 6000) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            Aweme aweme2 = (Aweme) next;
                            if (Intrinsics.areEqual(aweme2.getAid(), objInvoke) && aweme2.getAwemeType() == 6000) {
                                if (next != null) {
                                    Collections.replaceAll(arrayList, next, aweme);
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, X.144l] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 101) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11c4, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                callResult.value = new C202480144l(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a.P);
            }
            return (RecyclerView.ViewHolder) callScope.getCallResult().value;
        }
        if (i != 2 && i != 68) {
            if (C8300035z.LIZ.contains(Integer.valueOf(i))) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11c6, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                C202522146b c202522146b = this.a;
                return new C202476144h(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, c202522146b.P, c202522146b);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11c6, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C202484144p(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11c5, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        return new C146H(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, this.a.P);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0134  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r13, int r14) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C202482144n.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
