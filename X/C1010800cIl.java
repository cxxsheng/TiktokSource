package X;

import android.content.Context;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardDislikeDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010800cIl {
    public final Context LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final InterfaceC1010840cIp LIZLLL;
    public final LongPressDialogConfig LJ;
    public final PoiMallCardDislikeDialog LJFF;
    public final ArrayList<InterfaceC1010880cIt> LJI;

    public final void LIZ(int i, String itemText, String str) {
        Intrinsics.checkNotNullParameter(itemText, "itemText");
        this.LJI.add(new C1010860cIr(this.LIZJ, i, itemText, this.LIZIZ, this.LIZ, this.LJ, str, this.LIZLLL));
    }

    public C1010800cIl(Context context, Aweme aweme, String str, InterfaceC1010840cIp interfaceC1010840cIp) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = 2;
        this.LIZLLL = interfaceC1010840cIp;
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LIZJ(aweme);
        builder.LJII("homepage_hot");
        LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
        this.LJ = longPressDialogConfig;
        PoiMallCardDislikeDialog.Companion.getClass();
        this.LJFF = C836110WkI.LIZ(context, longPressDialogConfig);
        this.LJI = new ArrayList<>();
    }
}
