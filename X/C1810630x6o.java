package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.OpenSchemaMiddleActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810630x6o extends LayoutInflater {
    public final LayoutInflater LIZ;
    public final /* synthetic */ OpenSchemaMiddleActivity LIZIZ;

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context context) {
        return new C1810630x6o(this.LIZIZ, this.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1810630x6o(OpenSchemaMiddleActivity openSchemaMiddleActivity, LayoutInflater original) {
        super(original, original.getContext());
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZIZ = openSchemaMiddleActivity;
        this.LIZ = original;
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i, ViewGroup viewGroup) {
        View viewInflate = this.LIZ.inflate(i, viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        viewInflate.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1810640x6p(this.LIZIZ));
        return viewInflate;
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZ, i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1810640x6p(this.LIZIZ));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
