package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310130k5Y extends AbstractC1334170kiK {
    public final C1310150k5a v;
    public final C1310450k64 w;
    public final List<InterfaceC1310030k5O> x;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.x).size();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        InterfaceC1310030k5O interfaceC1310030k5O = (InterfaceC1310030k5O) CollectionsKt___CollectionsKt.getOrNull(this.x, i);
        if (interfaceC1310030k5O != null) {
            return interfaceC1310030k5O.getViewType();
        }
        return 0;
    }

    public C1310130k5Y(C1310150k5a factory, C1310450k64 c1310450k64) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.v = factory;
        this.w = c1310450k64;
        this.x = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1310140k5Z abstractC1310140k5Z;
        if ((viewHolder instanceof AbstractC1310140k5Z) && (abstractC1310140k5Z = (AbstractC1310140k5Z) viewHolder) != null) {
            abstractC1310140k5Z.h2((InterfaceC1310030k5O) ((ArrayList) this.x).get(i), i);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1310150k5a c1310150k5a = this.v;
        C1310450k64 c1310450k64 = this.w;
        c1310150k5a.getClass();
        final AbstractC1310120k5X abstractC1310120k5X = (AbstractC1310120k5X) ((LinkedHashMap) c1310150k5a.LIZ).get(Integer.valueOf(i));
        final AbstractC1309930k5E abstractC1309930k5E = null;
        if (abstractC1310120k5X != null) {
            final View viewLIZJ = abstractC1310120k5X.LIZJ(parent);
            AbstractC1309930k5E abstractC1309930k5ELIZIZ = abstractC1310120k5X.LIZIZ(viewLIZJ);
            if (abstractC1309930k5ELIZIZ != null) {
                abstractC1309930k5ELIZIZ.b = c1310450k64;
                abstractC1309930k5ELIZIZ.LJFF();
                abstractC1309930k5E = abstractC1309930k5ELIZIZ;
            }
            return new AbstractC1310140k5Z(abstractC1309930k5E, viewLIZJ, abstractC1310120k5X) { // from class: X.0k5W
                public final /* synthetic */ AbstractC1309930k5E<Object> c;
                public final /* synthetic */ AbstractC1310120k5X<Object> d;

                @Override // X.AbstractC1310140k5Z
                public final void h2(InterfaceC1310030k5O data, int i2) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    AbstractC1309930k5E<Object> abstractC1309930k5E2 = this.c;
                    if (abstractC1309930k5E2 != null) {
                        abstractC1309930k5E2.LIZIZ(i2, this.d.LIZ(data));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewLIZJ, abstractC1309930k5E);
                    this.c = abstractC1309930k5E;
                    this.d = abstractC1310120k5X;
                    if (abstractC1309930k5E != null) {
                        abstractC1309930k5E.LIZLLL();
                    }
                    viewLIZJ.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0k5V
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            AbstractC1309930k5E<Object> abstractC1309930k5E2 = abstractC1309930k5E;
                            if (abstractC1309930k5E2 != null) {
                                abstractC1309930k5E2.LIZ();
                            }
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            AbstractC1309930k5E<Object> abstractC1309930k5E2 = abstractC1309930k5E;
                            if (abstractC1309930k5E2 != null) {
                                abstractC1309930k5E2.LIZJ();
                            }
                        }
                    });
                }
            };
        }
        final C1310160k5b c1310160k5b = c1310150k5a.LIZIZ;
        c1310160k5b.getClass();
        final View viewLIZJ2 = c1310160k5b.LIZJ(parent);
        c1310160k5b.LIZIZ(viewLIZJ2);
        return new AbstractC1310140k5Z(abstractC1309930k5E, viewLIZJ2, c1310160k5b) { // from class: X.0k5W
            public final /* synthetic */ AbstractC1309930k5E<Object> c;
            public final /* synthetic */ AbstractC1310120k5X<Object> d;

            @Override // X.AbstractC1310140k5Z
            public final void h2(InterfaceC1310030k5O data, int i2) {
                Intrinsics.checkNotNullParameter(data, "data");
                AbstractC1309930k5E<Object> abstractC1309930k5E2 = this.c;
                if (abstractC1309930k5E2 != null) {
                    abstractC1309930k5E2.LIZIZ(i2, this.d.LIZ(data));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewLIZJ2, abstractC1309930k5E);
                this.c = abstractC1309930k5E;
                this.d = c1310160k5b;
                if (abstractC1309930k5E != null) {
                    abstractC1309930k5E.LIZLLL();
                }
                viewLIZJ2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0k5V
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        AbstractC1309930k5E<Object> abstractC1309930k5E2 = abstractC1309930k5E;
                        if (abstractC1309930k5E2 != null) {
                            abstractC1309930k5E2.LIZ();
                        }
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        AbstractC1309930k5E<Object> abstractC1309930k5E2 = abstractC1309930k5E;
                        if (abstractC1309930k5E2 != null) {
                            abstractC1309930k5E2.LIZJ();
                        }
                    }
                });
            }
        };
    }
}
