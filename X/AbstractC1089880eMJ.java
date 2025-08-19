package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eMJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1089880eMJ {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public InterfaceC1088000eJH LJ;
    public C1088100eJR LIZ = new C1088100eJR();
    public final int LJFF = R.color.__res_0x7f06028a;
    public final int LJI = R.color.__res_0x7f060289;

    public boolean LIZ() {
        return !(this instanceof C1087160eHv);
    }

    public boolean LIZIZ() {
        return false;
    }

    public boolean LIZJ() {
        return true;
    }

    public Integer LIZLLL() {
        return null;
    }

    public Integer LJ() {
        return null;
    }

    public abstract Integer LJFF();

    public abstract String LJI();

    public abstract String LJII();

    public Integer LJIIIZ() {
        return null;
    }

    public abstract Integer LJIIJ();

    public boolean LJIIJJI() {
        return true;
    }

    public void LJIILIIL() {
    }

    public String LJIIIIZZ() {
        return LJII();
    }

    public static void LJIIL(InterfaceC1094210eTI channel, SharePackage sharePackage, Context context) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        if (sharePackage.intercept(channel, context)) {
            return;
        }
        channel.LJI(context, sharePackage.selectContent(channel));
    }
}
