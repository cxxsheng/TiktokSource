package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090860eNt {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final Fragment LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final InterfaceC2238708j8<C21629419e5> LJI;
    public final Bundle LJII;
    public LongPressDialogMobBean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1090860eNt)) {
            return false;
        }
        C1090860eNt c1090860eNt = (C1090860eNt) obj;
        return Intrinsics.areEqual(this.LIZ, c1090860eNt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1090860eNt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1090860eNt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1090860eNt.LIZLLL) && Intrinsics.areEqual(this.LJ, c1090860eNt.LJ) && this.LJFF == c1090860eNt.LJFF && Intrinsics.areEqual(this.LJI, c1090860eNt.LJI) && Intrinsics.areEqual(this.LJII, c1090860eNt.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.LJI;
        int iHashCode2 = (iHashCode + (interfaceC2238708j8 == null ? 0 : interfaceC2238708j8.hashCode())) * 31;
        Bundle bundle = this.LJII;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialActionsPanelScene(context=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", fragment=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", enterMethod=");
        sb.append(this.LJ);
        sb.append(", pageType=");
        sb.append(this.LJFF);
        sb.append(", listener=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LongPressDialogConfig LIZ() {
        String string;
        int i;
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LIZJ(this.LIZIZ);
        builder.LJII(this.LIZLLL);
        builder.LJIIIIZZ(this.LJ);
        Bundle bundle = this.LJII;
        if (bundle != null) {
            string = bundle.getString("action_page");
        } else {
            string = null;
        }
        builder.LIZ(string);
        Bundle bundle2 = this.LJII;
        if (bundle2 != null && (i = bundle2.getInt("dialog_style")) > 0) {
            builder.LIZLLL(i);
        }
        LongPressDialogMobBean longPressDialogMobBean = this.LJIIIIZZ;
        if (longPressDialogMobBean != null) {
            builder.LJJJLIIL(longPressDialogMobBean);
        }
        Bundle bundle3 = this.LJII;
        if (bundle3 != null) {
            builder.LJIIJ(bundle3);
        }
        return new LongPressDialogConfig(builder);
    }

    public /* synthetic */ C1090860eNt(Context context, Aweme aweme, Fragment fragment, String str) {
        this(context, aweme, fragment, str, "long_press", 0, null, new Bundle());
    }

    public C1090860eNt(Context context, Aweme aweme, Fragment fragment, String enterFrom, String enterMethod, int i, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = fragment;
        this.LIZLLL = enterFrom;
        this.LJ = enterMethod;
        this.LJFF = i;
        this.LJI = interfaceC2238708j8;
        this.LJII = bundle;
    }
}
