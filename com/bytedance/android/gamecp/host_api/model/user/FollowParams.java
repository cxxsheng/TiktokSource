package com.bytedance.android.gamecp.host_api.model.user;

import X.AbstractC19641911mI;
import X.AbstractC19642011mJ;
import X.C19642311mM;

/* loaded from: classes35.dex */
public final class FollowParams extends C19642311mM {
    public final long LIZIZ;

    public static final class Builder<T extends AbstractC19641911mI<T>> extends AbstractC19641911mI<T> {
        @Override // X.AbstractC19641911mI, X.AbstractC19642011mJ
        public final AbstractC19642011mJ LIZ() {
            return this;
        }

        @Override // X.AbstractC19641911mI
        /* renamed from: LIZJ */
        public final Builder LIZ() {
            return this;
        }

        @Override // X.AbstractC19641911mI
        public final FollowParams LIZIZ() {
            return new FollowParams(this);
        }
    }

    public FollowParams(AbstractC19641911mI abstractC19641911mI) {
        super(abstractC19641911mI);
        this.LIZIZ = abstractC19641911mI.LIZIZ;
    }
}
