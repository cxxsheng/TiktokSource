package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13kZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20140813kZ implements QModel, InterfaceC2178808Yt {
    public final Aweme a;
    public int b;
    public final int c;
    public final Aweme d;
    public final C20203613uh e;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 0;
    }

    public int LIZ() {
        return this.c;
    }

    @Override // X.InterfaceC2178808Yt
    public final InterfaceC2178708Ys LIZLLL() {
        return this.e;
    }

    public Aweme getAweme() {
        return this.d;
    }

    public int hashCode() {
        String aid = getAweme().getAid();
        if (aid != null) {
            return aid.hashCode();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20140813kZ)) {
            return false;
        }
        return Intrinsics.areEqual(getAweme().getAid(), ((C20140813kZ) obj).getAweme().getAid());
    }

    public C20140813kZ(int i, int i2, Aweme initialAweme) {
        Intrinsics.checkNotNullParameter(initialAweme, "initialAweme");
        this.a = initialAweme;
        this.b = i;
        this.c = i2;
        this.d = initialAweme;
        this.e = new C20203613uh(this);
    }
}
