package X;

import android.content.Context;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.CustomPopup;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupUIStruct;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1144440fmJ {
    public final PopupUIStruct LIZ;
    public final Context LIZIZ;
    public final InterfaceC1145050fnI LIZJ;
    public final PopupStruct LIZLLL;
    public final ArrayList<InterfaceC1144460fmL> LJ;

    public C1144440fmJ(PopupUIStruct info, Context context, CustomPopup popup, PopupStruct popupStruct) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(popupStruct, "popupStruct");
        this.LIZ = info;
        this.LIZIZ = context;
        this.LIZJ = popup;
        this.LIZLLL = popupStruct;
        this.LJ = new ArrayList<>();
    }
}
