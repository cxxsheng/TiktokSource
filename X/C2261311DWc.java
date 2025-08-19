package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261311DWc extends RecyclerView.ViewHolder {
    public final Function1<Aweme, Unit> a;
    public final Function0<Unit> b;
    public final Function2<Aweme, Boolean, Unit> c;
    public CheckBox d;
    public ImageView e;
    public TextView f;
    public SmartImageView g;
    public int h;
    public Aweme i;
    public View j;
    public final C2261321DWd k;

    public final void h2() {
        if (this.h == RecentDeleteManagementMode.MANAGE.getMode()) {
            CheckBox checkBox = this.d;
            if (checkBox != null) {
                checkBox.setVisibility(0);
            }
            CheckBox checkBox2 = this.d;
            if (checkBox2 != null) {
                checkBox2.setChecked(false);
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = this.f;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view = this.j;
            if (view != null) {
                view.setVisibility(8);
            }
            SmartImageView smartImageView = this.g;
            if (smartImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 4217));
                return;
            }
            return;
        }
        CheckBox checkBox3 = this.d;
        if (checkBox3 != null) {
            checkBox3.setVisibility(8);
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        View view2 = this.j;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        CheckBox checkBox4 = this.d;
        if (checkBox4 != null) {
            checkBox4.setChecked(false);
        }
        SmartImageView smartImageView2 = this.g;
        if (smartImageView2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS40S0100000_2(this, 4218));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1DWd] */
    public C2261311DWc(View itemView, Function1<? super Aweme, Unit> awemePreviewListener, Function0<Unit> onImageLoadCompleteListener, Function2<? super Aweme, ? super Boolean, Unit> onAwemeSelectedListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(awemePreviewListener, "awemePreviewListener");
        Intrinsics.checkNotNullParameter(onImageLoadCompleteListener, "onImageLoadCompleteListener");
        Intrinsics.checkNotNullParameter(onAwemeSelectedListener, "onAwemeSelectedListener");
        this.a = awemePreviewListener;
        this.b = onImageLoadCompleteListener;
        this.c = onAwemeSelectedListener;
        this.h = RecentDeleteManagementMode.PREVIEW.getMode();
        this.k = new ImageDisplayListener() { // from class: X.1DWd
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                this.LIZIZ.b.invoke();
            }
        };
        this.d = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vjd);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ne6);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._23v_res_0x7f0abcbf);
        this.g = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vjf);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vjk);
    }
}
