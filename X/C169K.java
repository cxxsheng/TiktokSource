package X;

import android.animation.AnimatorSet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.169K, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C169K implements AnonymousClass1689<C16A4> {
    public final BaseAnchorV2<?, ?, ?> a;
    public final C207714169t b;
    public final AnimatorSet c;
    public boolean d;
    public C16A4 e;
    public final List<Observer<C09BC>> f;

    @Override // X.AnonymousClass1689
    public final void reset() {
    }

    public final void LIZ() {
        String str;
        C1318760kJT c1318760kJT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear , id: ");
        C16A4 c16a4 = this.e;
        if (c16a4 != null) {
            str = c16a4.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        ALog.d("ExpandView", StringBuilderCache.release(sb));
        VideoItemParams videoItemParams = this.a.c;
        if (videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            Iterator it = ((ArrayList) this.f).iterator();
            while (it.hasNext()) {
                c1318760kJT.dl1((androidx.lifecycle.Observer) it.next());
            }
            this.d = false;
            this.e = null;
            this.c.cancel();
        }
    }

    public final void LIZJ(AnchorIntentionAction event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video progress ");
        sb.append(event);
        ALog.d("ExpandView", StringBuilderCache.release(sb));
    }

    @Override // X.AnonymousClass1689
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C16A4 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(this.e, state)) {
            return;
        }
        this.e = state;
    }

    public C169K(BaseAnchorV2<?, ?, ?> anchor, C207714169t vm, IEvent et) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(et, "et");
        this.a = anchor;
        this.b = vm;
        this.c = new AnimatorSet();
        this.f = new ArrayList();
    }
}
