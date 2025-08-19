package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tuc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687750tuc extends C2Section {
    public final int i;
    public final InterfaceC1687770tue j;

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        final InterfaceC1687770tue interfaceC1687770tue = this.j;
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i(interfaceC1687770tue) { // from class: X.0tud
            public final InterfaceC1687770tue a;

            {
                Intrinsics.checkNotNullParameter(interfaceC1687770tue, "config");
                this.a = interfaceC1687770tue;
            }

            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                TextView textView;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                super.onBindData(aweme);
                View rootView = getRootView();
                if ((rootView instanceof TextView) && (textView = (TextView) rootView) != null) {
                    this.a.LIZIZ(aweme, textView);
                }
            }

            @Override // X.AbstractC2204171B8i
            public final void onCardViewCreated(View itemView) {
                TextView textView;
                Float fLIZ;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                super.onCardViewCreated(itemView);
                View rootView = getRootView();
                if ((rootView instanceof TextView) && (textView = (TextView) rootView) != null && (fLIZ = this.a.LIZ()) != null) {
                    textView.setTextSize(fLIZ.floatValue());
                }
            }
        });
    }

    public C1687750tuc(C1687740tub config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.i = R.id._1qd_res_0x7f0ab456;
        this.j = config;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        int i = this.i;
        c1688390tve.getClass();
        return new C1687450tu8(i);
    }
}
