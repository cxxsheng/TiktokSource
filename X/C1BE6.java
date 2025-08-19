package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.api.C2NitaViewTag;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2NitaPreloadContextOpt;
import com.ss.android.ugc.aweme.o.c2feed.core.nita.NitaHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BE6, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BE6 {
    public static final List<C2205791BEo> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add(new C2205791BEo(new C1BEE() { // from class: X.1BAH
            public final C2204271B8s a;

            @Override // X.C1BEE
            public final InterfaceC1688400tvf LIZ() {
                return this.a;
            }

            {
                C1688470tvm c1688470tvm = InterfaceC1688460tvl.LIZ;
                String tag = C2NitaViewTag.CARD_ITEM_NITA_VIEW.getTag();
                c1688470tvm.getClass();
                this.a = new C2204271B8s(R.layout.__res_0x7f0d1119, tag);
            }
        }, C2NitaViewTag.CARD_ITEM_NITA_VIEW.getTag(), 6));
        arrayList.add(new C2205791BEo(new C1BEE() { // from class: X.1BE9
            public final C2204231B8o a;

            @Override // X.C1BEE
            public final InterfaceC1688400tvf LIZ() {
                return this.a;
            }

            {
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.COVER_NITA_VIEW.getTag();
                c1688390tve.getClass();
                this.a = new C2204231B8o(R.layout.__res_0x7f0d1105, tag);
            }
        }, C2NitaViewTag.COVER_NITA_VIEW.getTag(), 6));
        arrayList.add(new C2205791BEo(new C1BEE() { // from class: X.1BE8
            public final C2204231B8o a;

            @Override // X.C1BEE
            public final InterfaceC1688400tvf LIZ() {
                return this.a;
            }

            {
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.ANCHOR_NITA_VIEW.getTag();
                c1688390tve.getClass();
                this.a = new C2204231B8o(R.layout.__res_0x7f0d1112, tag);
            }
        }, C2NitaViewTag.ANCHOR_NITA_VIEW.getTag(), 6));
        arrayList.add(new C2205791BEo(new C1BEE() { // from class: X.1BEB
            public final C2204231B8o a;

            @Override // X.C1BEE
            public final InterfaceC1688400tvf LIZ() {
                return this.a;
            }

            {
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.REASON_NITA_VIEW.getTag();
                c1688390tve.getClass();
                this.a = new C2204231B8o(R.layout.__res_0x7f0d1122, tag);
            }
        }, C2NitaViewTag.REASON_NITA_VIEW.getTag(), 6));
        arrayList.add(new C2205791BEo(new C1BEE() { // from class: X.1BEC
            public final C2204231B8o a;

            @Override // X.C1BEE
            public final InterfaceC1688400tvf LIZ() {
                return this.a;
            }

            {
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.TITLE_NITA_VIEW.getTag();
                c1688390tve.getClass();
                this.a = new C2204231B8o(R.layout.__res_0x7f0d112b, tag);
            }
        }, C2NitaViewTag.TITLE_NITA_VIEW.getTag(), 6));
        arrayList.add(new C2205791BEo(new C1BEE() { // from class: X.1BEA
            public final C2204231B8o a;

            @Override // X.C1BEE
            public final InterfaceC1688400tvf LIZ() {
                return this.a;
            }

            {
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.INTERACTIVE_NITA_VIEW.getTag();
                c1688390tve.getClass();
                this.a = new C2204231B8o(R.layout.__res_0x7f0d1114, tag);
            }
        }, C2NitaViewTag.INTERACTIVE_NITA_VIEW.getTag(), 6));
        arrayList.add(new C2205791BEo(new C1BEE() { // from class: X.1BE7
            public final C2204231B8o a;

            @Override // X.C1BEE
            public final InterfaceC1688400tvf LIZ() {
                return this.a;
            }

            {
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.USER_INFO_NITA_VIEW.getTag();
                c1688390tve.getClass();
                this.a = new C2204231B8o(R.layout.__res_0x7f0d1115, tag);
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final ViewGroup parent(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LinearLayout(context);
            }
        }, C2NitaViewTag.USER_INFO_NITA_VIEW.getTag(), 6));
        arrayList.add(new C2205791BEo(new C1BEE() { // from class: X.1BE5
            public final C2204231B8o a;

            @Override // X.C1BEE
            public final InterfaceC1688400tvf LIZ() {
                return this.a;
            }

            {
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.DIGG_NITA_VIEW.getTag();
                c1688390tve.getClass();
                this.a = new C2204231B8o(R.layout.__res_0x7f0d1113, tag);
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final ViewGroup parent(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LinearLayout(context);
            }
        }, C2NitaViewTag.DIGG_NITA_VIEW.getTag(), 6));
        arrayList.add(new C2205791BEo(new C1BEE() { // from class: X.1BED
            public final C2204231B8o a;

            @Override // X.C1BEE
            public final InterfaceC1688400tvf LIZ() {
                return this.a;
            }

            {
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.TOP_RIGHT_NITA_VIEW.getTag();
                c1688390tve.getClass();
                this.a = new C2204231B8o(R.layout.__res_0x7f0d1125, tag);
            }
        }, C2NitaViewTag.TOP_RIGHT_NITA_VIEW.getTag(), 4));
    }

    public static final void LIZ(ArrayList<C2205791BEo> arrayList) {
        if (C2NitaPreloadContextOpt.LIZ()) {
            arrayList.add(new C2205791BEo(new C1BEG() { // from class: X.1BEI
                public final C1759160vln a;

                @Override // X.C1BEG
                public final C1759160vln LIZ() {
                    return this.a;
                }

                {
                    C1759160vln c2FeedNita = (C1759160vln) NitaHelper.LIZIZ.getValue();
                    Intrinsics.checkNotNullParameter(c2FeedNita, "c2FeedNita");
                    this.a = c2FeedNita;
                }
            }, ((C1759160vln) NitaHelper.LIZIZ.getValue()).LIZIZ, 1));
            arrayList.add(new C2205791BEo(new C1BEG() { // from class: X.1BEJ
                public final C1759160vln a;

                @Override // X.C1BEG
                public final C1759160vln LIZ() {
                    return this.a;
                }

                {
                    C1759160vln c2FeedNita = (C1759160vln) NitaHelper.LIZJ.getValue();
                    Intrinsics.checkNotNullParameter(c2FeedNita, "c2FeedNita");
                    this.a = c2FeedNita;
                }
            }, ((C1759160vln) NitaHelper.LIZJ.getValue()).LIZIZ, 1));
            arrayList.add(new C2205791BEo(new C1BEG() { // from class: X.1BEK
                public final C1759160vln a;

                @Override // X.C1BEG
                public final C1759160vln LIZ() {
                    return this.a;
                }

                {
                    C1759160vln c2FeedNita = (C1759160vln) NitaHelper.LIZLLL.getValue();
                    Intrinsics.checkNotNullParameter(c2FeedNita, "c2FeedNita");
                    this.a = c2FeedNita;
                }
            }, ((C1759160vln) NitaHelper.LIZLLL.getValue()).LIZIZ, 1));
        }
    }
}
