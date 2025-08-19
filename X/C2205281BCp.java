package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;

/* renamed from: X.1BCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205281BCp implements InterfaceC1572420qub {
    public final C2Model LIZ;
    public final C2ItemViewHolder LIZIZ;

    @Override // X.InterfaceC1572420qub
    public final ViewGroup LIZ() {
        C2ItemViewHolder c2ItemViewHolder = this.LIZIZ;
        if (c2ItemViewHolder != null) {
            return (ViewGroup) c2ItemViewHolder.getView(R.id.cv3);
        }
        return null;
    }

    @Override // X.InterfaceC1572420qub
    public final ViewGroup LIZIZ() {
        C2ItemViewHolder c2ItemViewHolder = this.LIZIZ;
        if (c2ItemViewHolder != null) {
            return (ViewGroup) c2ItemViewHolder.getView(R.id.cv1);
        }
        return null;
    }

    @Override // X.InterfaceC1572420qub
    public final View LIZJ() {
        C2ItemViewHolder c2ItemViewHolder = this.LIZIZ;
        if (c2ItemViewHolder != null) {
            return c2ItemViewHolder.getView(R.id.cwt);
        }
        return null;
    }

    @Override // X.InterfaceC1572420qub
    public final Aweme getAweme() {
        C1B9D c1b9d;
        C2Model c2Model = this.LIZ;
        if (!(c2Model instanceof C1B9D) || (c1b9d = (C1B9D) c2Model) == null) {
            return null;
        }
        return c1b9d.b;
    }

    @Override // X.InterfaceC1572420qub
    public final View getView() {
        C2ItemViewHolder c2ItemViewHolder = this.LIZIZ;
        if (c2ItemViewHolder != null) {
            return c2ItemViewHolder.getView(R.id.cxk);
        }
        return null;
    }

    public C2205281BCp(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        this.LIZ = c2Model;
        this.LIZIZ = c2ItemViewHolder;
    }
}
