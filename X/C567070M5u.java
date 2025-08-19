package X;

import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567070M5u extends C574150MXa<MediaAlbum2> {
    public final int a;
    public RemoteImageView b;
    public TextView c;
    public TextView d;
    public MediaAlbum2 e;

    @Override // X.C574150MXa
    public final void k2() {
        Object objH2 = h2(R.id.l_7_res_0x7f0a530a);
        Intrinsics.checkNotNullExpressionValue(objH2, "findViewById(...)");
        this.b = (RemoteImageView) objH2;
        Object objH22 = h2(R.id.mfm);
        Intrinsics.checkNotNullExpressionValue(objH22, "findViewById(...)");
        TextView textView = (TextView) objH22;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.c = textView;
        Object objH23 = h2(R.id._11e_res_0x7f0ab611);
        Intrinsics.checkNotNullExpressionValue(objH23, "findViewById(...)");
        TextView textView2 = (TextView) objH23;
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.d = textView2;
    }

    public final void l2(MediaAlbum2 album) {
        String string;
        Intrinsics.checkNotNullParameter(album, "album");
        TextView textView = this.c;
        RemoteImageView remoteImageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView = null;
        }
        if (album.LIZIZ()) {
            string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f113b2c);
        } else {
            Locale locale = Locale.ENGLISH;
            Object[] objArr = new Object[1];
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView2 = null;
            }
            Context context = textView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            objArr[0] = album.LIZ(context);
            string = String.format(locale, "%1$s", Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
        }
        textView.setText(string);
        TextView textView3 = this.d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countView");
            textView3 = null;
        }
        String str = String.format(Locale.ENGLISH, "%1$d", Arrays.copyOf(new Object[]{Long.valueOf(album.f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView3.setText(str);
        RemoteImageView remoteImageView2 = this.b;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
        } else {
            remoteImageView = remoteImageView2;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
        String strValueOf = String.valueOf(album.c);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = strValueOf;
        int i = this.a;
        frescoLoadParams.LJFF = i;
        frescoLoadParams.LJI = i;
        c555440Ljf.LIZ("cause_MenuHolder2");
        c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        this.e = album;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C567070M5u(View itemView, Function1<? super MediaAlbum2, Unit> openAlbum) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(openAlbum, "openAlbum");
        AhaUtil.Companion.getClass();
        this.a = C1865690yXc.LIZ(72.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS17S0200000_3(this, openAlbum, 102));
    }
}
