package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eSs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093950eSs {
    public final Context LIZ;
    public final Dialog LIZIZ;
    public final ViewGroup LIZJ;
    public final ViewGroup LIZLLL;
    public final View LJ;
    public SharePackage LJFF;
    public InterfaceC1087550eIY LJI;
    public final InterfaceC1093650eSO LJII;
    public final InterfaceC1084240eDD LJIIIIZZ;

    public C1093950eSs(Context context, Dialog dialog, ViewGroup channelLayout, ViewGroup actionLayout, View cancelView, SharePackage sharePackage, InterfaceC1087550eIY interfaceC1087550eIY, InterfaceC1093650eSO interfaceC1093650eSO, InterfaceC1084240eDD interfaceC1084240eDD) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(channelLayout, "channelLayout");
        Intrinsics.checkNotNullParameter(actionLayout, "actionLayout");
        Intrinsics.checkNotNullParameter(cancelView, "cancelView");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.LIZ = context;
        this.LIZIZ = dialog;
        this.LIZJ = channelLayout;
        this.LIZLLL = actionLayout;
        this.LJ = cancelView;
        this.LJFF = sharePackage;
        this.LJI = interfaceC1087550eIY;
        this.LJII = interfaceC1093650eSO;
        this.LJIIIIZZ = interfaceC1084240eDD;
    }
}
