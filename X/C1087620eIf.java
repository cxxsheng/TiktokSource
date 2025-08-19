package X;

import android.app.Dialog;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087620eIf {
    public final Dialog LIZ;
    public final ViewGroup LIZIZ;
    public final ViewGroup LIZJ;
    public final ViewGroup LIZLLL;
    public final InterfaceC1087550eIY LJ;

    public C1087620eIf(Context context, Dialog dialog, ViewGroup rootContainer, ViewGroup channelLayout, ViewGroup actionLayout, SharePackage sharePackage, C1087600eId c1087600eId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(channelLayout, "channelLayout");
        Intrinsics.checkNotNullParameter(actionLayout, "actionLayout");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.LIZ = dialog;
        this.LIZIZ = rootContainer;
        this.LIZJ = channelLayout;
        this.LIZLLL = actionLayout;
        this.LJ = c1087600eId;
    }
}
