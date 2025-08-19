package X;

import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262501DaH {
    public final PostTabFragment2 LIZ;

    public final C2262381Da5 LIZIZ() {
        return this.LIZ.r.LIZLLL;
    }

    public final PostAwemeAdapter LIZ() {
        InterfaceC2262771Dai interfaceC2262771DaiA60;
        InterfaceC2262521DaJ interfaceC2262521DaJ = (InterfaceC2262521DaJ) this.LIZ.uV(InterfaceC2262521DaJ.class);
        if (interfaceC2262521DaJ != null && (interfaceC2262771DaiA60 = interfaceC2262521DaJ.a60()) != null) {
            return interfaceC2262771DaiA60.getAwemeAdapter();
        }
        return null;
    }

    public C2262501DaH(PostTabFragment2 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    public final void LIZJ(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        C2262751Dag c2262751Dag = new C2262751Dag();
        int i4 = 0;
        c2262751Dag.LIZ = 0;
        c2262751Dag.LIZIZ = 1;
        c2262751Dag.LJ = i;
        c2262751Dag.LJIILJJIL = z2;
        PostTabFragment2 postTabFragment2 = this.LIZ;
        PostAwemeModel postAwemeModel = postTabFragment2.v.a;
        if (postAwemeModel != null) {
            i2 = postAwemeModel.r;
        } else {
            i2 = 0;
        }
        c2262751Dag.LJIIIZ = i2;
        if (postAwemeModel != null) {
            i4 = postAwemeModel.s;
        }
        c2262751Dag.LJIIJ = i4;
        if (!z) {
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(postTabFragment2);
            int i5 = -1;
            if (c19290610SfLIZ != null) {
                i3 = c19290610SfLIZ.LJIJ;
            } else {
                i3 = -1;
            }
            c2262751Dag.LJIILLIIL = i3;
            C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(this.LIZ);
            if (c19290610SfLIZ2 != null) {
                i5 = c19290610SfLIZ2.LJIIZILJ;
            }
            c2262751Dag.LJIILL = i5;
        }
        C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
        C19293210Tf.LIZ(this.LIZ, z).LJII(c19361310i8LIZ);
        C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(z);
        if (c19361010i5LIZ != null) {
            c19361010i5LIZ.LIZLLL(c19361310i8LIZ);
        }
    }
}
