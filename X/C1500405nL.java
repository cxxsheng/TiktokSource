package X;

import Y.ACListenerS21S0200000_8;
import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05nL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1500405nL extends C1500505nM {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1500405nL(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void bind(Aweme aweme) {
        UrlModel cover;
        String nickname;
        String nickname2;
        String strRelease;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new C05ZK(this));
        if (aweme == null) {
            return;
        }
        View view = this.c;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        AppCompatTextView appCompatTextView = this.i;
        if (appCompatTextView != null) {
            ViewExtensionsKt.LJIIIIZZ(appCompatTextView);
        }
        AppCompatImageView appCompatImageView = this.f;
        if (appCompatImageView != null) {
            ViewExtensionsKt.makeGone(appCompatImageView);
        }
        AppCompatTextView appCompatTextView2 = this.e;
        int duration = 0;
        UrlModel avatarThumb = null;
        if (appCompatTextView2 != null) {
            String desc = aweme.getDesc();
            if (desc != null && desc.length() != 0) {
                strRelease = aweme.getDesc();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                User author = aweme.getAuthor();
                if (author != null) {
                    nickname2 = author.getNickname();
                } else {
                    nickname2 = null;
                }
                sb.append(nickname2);
                sb.append("的视频");
                strRelease = StringBuilderCache.release(sb);
            }
            appCompatTextView2.setText(strRelease);
        }
        AppCompatTextView appCompatTextView3 = this.h;
        if (appCompatTextView3 != null) {
            User author2 = aweme.getAuthor();
            if (author2 == null || (nickname = author2.getNickname()) == null) {
                nickname = "";
            }
            appCompatTextView3.setText(nickname);
        }
        Video video = aweme.getVideo();
        if (video != null) {
            duration = video.getDuration();
        }
        AppCompatTextView appCompatTextView4 = this.i;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setText(C568660MBx.LIZ(C568660MBx.LJ(duration)));
        }
        AppCompatTextView appCompatTextView5 = this.k;
        if (appCompatTextView5 != null) {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            appCompatTextView5.setText(C1500005nH.LIZ(OfflineActiveDownloadManager.LJIILIIL(aweme)));
        }
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            smartImageView.setCircleOptions(builderNewBuilder.build());
        }
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            cover = video2.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
        lightenImageRequestBuilderLoad.display();
        SmartAvatarBorderView smartAvatarBorderView = this.g;
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setBorderColor(R.color.__res_0x7f0600f2);
            smartAvatarBorderView.setBorderWidth(1);
            User author3 = aweme.getAuthor();
            if (author3 != null) {
                avatarThumb = author3.getAvatarThumb();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(avatarThumb));
            lightenImageRequestBuilderLoad2.into(this.g);
            lightenImageRequestBuilderLoad2.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
            lightenImageRequestBuilderLoad2.display();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS21S0200000_8(this, aweme, 8));
        AppCompatTextView appCompatTextView6 = this.j;
        if (appCompatTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView6, new ACListenerS40S0100000_2(this, 2051));
        }
    }
}
