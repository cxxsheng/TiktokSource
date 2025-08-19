package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.SocialStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cs2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1032670cs2 {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final C1064800dhr LIZJ;
    public final InterfaceC1032650cs0 LIZLLL;
    public SocialStatus LJ;

    public AbstractC1032670cs2(Context context, Fragment fragment, C1064800dhr uiModel, C1064940di5 callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = uiModel;
        this.LIZLLL = callBack;
        this.LJ = SocialStatus.INIT;
    }
}
