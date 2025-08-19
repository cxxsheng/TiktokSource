package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mzf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C590840Mzf implements InterfaceC590870Mzi, InterfaceC582820Mmj {
    public final Context a;
    public final ECMallFeed b;
    public final String c;
    public final String d;
    public String e;
    public boolean f;
    public final List<InterfaceC590870Mzi> g;
    public boolean h;
    public boolean i;

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJIIJZLJL() {
        Iterator<InterfaceC590870Mzi> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().LJJIIJZLJL();
        }
    }

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJLIL() {
        Iterator<InterfaceC590870Mzi> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().LJJLIL();
        }
    }

    @Override // X.InterfaceC590870Mzi
    public void onRelease() {
        C582400Mm3 c582400Mm3Fh = this.b.LIZIZ.Fh();
        if (c582400Mm3Fh != null) {
            c582400Mm3Fh.a.remove(this);
        }
        Iterator<InterfaceC590870Mzi> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onRelease();
        }
        ((ArrayList) this.g).clear();
    }

    public final void LIZ(InterfaceC590870Mzi observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!((ArrayList) this.g).contains(observer)) {
            ((ArrayList) this.g).add(observer);
        }
    }

    @Override // X.InterfaceC590870Mzi
    public void G1(View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        C582400Mm3 c582400Mm3Fh = this.b.LIZIZ.Fh();
        if (c582400Mm3Fh != null) {
            c582400Mm3Fh.a.add(this);
        }
        Iterator<InterfaceC590870Mzi> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().G1(cardView);
        }
    }

    @Override // X.InterfaceC590870Mzi
    public final void P0(Boolean bool, boolean z, boolean z2) {
        this.i = z;
        Iterator<InterfaceC590870Mzi> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().P0(bool, z, z2);
        }
    }

    public C590840Mzf(Context context, ECMallFeed mallFeed, String sceneID) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mallFeed, "mallFeed");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        this.a = context;
        this.b = mallFeed;
        this.c = sceneID;
        Object obj = mallFeed.LIZIZ.getGlobalProps().get("page_name");
        String string = (obj == null || (string = obj.toString()) == null) ? "" : string;
        this.d = string;
        if (Intrinsics.areEqual(string, "order_homepage")) {
            str = "1098,1031";
        } else {
            str = "1099,1031";
        }
        this.e = str;
        this.f = Intrinsics.areEqual(mallFeed.LIZIZ.getGlobalProps().get("theme"), "dark");
        this.g = new ArrayList();
    }
}
