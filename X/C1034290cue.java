package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.UserVerify;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034290cue {
    public final AvatarImageWithVerify LIZ;
    public final AnonymousClass1169 LIZIZ;

    public final void LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        UrlModel avatarThumb = user.avatar168x168;
        if (avatarThumb == null) {
            avatarThumb = user.getAvatarThumb();
        }
        this.LIZ.LJI(new UserVerify(avatarThumb, user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()), new DummyImageDisplayListener() { // from class: X.0csV
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }
        }, false);
        if (!this.LIZIZ.LIZ) {
            this.LIZ.LIZJ();
        }
    }

    public C1034290cue(AvatarImageWithVerify mAvatar, AnonymousClass1169 config) {
        Intrinsics.checkNotNullParameter(mAvatar, "mAvatar");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = mAvatar;
        this.LIZIZ = config;
        mAvatar.LJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mAvatar, new ACListenerS40S0100000_2(this, 3637));
    }
}
