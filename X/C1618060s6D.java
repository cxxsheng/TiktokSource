package X;

import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.view.PreviewType;
import com.bytedance.android.livesdk.chatroom.view.SharePanelPreviewProgressBar;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618060s6D {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, ViewGroup viewGroup, boolean z, boolean z2) {
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (z) {
            layoutParams.height = (int) (i * 0.5625f);
            layoutParams.width = i;
        } else if (!z2) {
            layoutParams.height = (int) ((C1621630sBy.LJIJ() * C1621630sBy.LJIJ()) / C1621630sBy.LJIILLIIL());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        viewGroup.requestLayout();
    }

    @JvmStatic
    public static final void LIZIZ(boolean z, ViewGroup container, C1618030s6A player, int i, CollectionItem collectionItem) {
        PlayEntity playEntity;
        PlayEntity playEntity2;
        IImageModel coverImage;
        PlayEntity playEntity3;
        ViewGroup viewGroup;
        SimpleMediaView simpleMediaView;
        HSImageView hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SharePanelPreviewProgressBar sharePanelPreviewProgressBar;
        TextView textView;
        DouyinLoadingLayout douyinLoadingLayout;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(player, "player");
        if (collectionItem != null) {
            player.getClass();
            if (player.LIZIZ == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d4165, container, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.View");
                player.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    simpleMediaView = (SimpleMediaView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uj0);
                } else {
                    simpleMediaView = null;
                }
                player.LIZJ = simpleMediaView;
                View view = player.LIZIZ;
                if (view != null) {
                    hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tm__res_0x7f0a8132);
                } else {
                    hSImageView = null;
                }
                player.LIZLLL = hSImageView;
                View view2 = player.LIZIZ;
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ujz);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                player.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view3 = player.LIZIZ;
                if (view3 != null) {
                    sharePanelPreviewProgressBar = (SharePanelPreviewProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.uj8);
                } else {
                    sharePanelPreviewProgressBar = null;
                }
                player.LJFF = sharePanelPreviewProgressBar;
                View view4 = player.LIZIZ;
                if (view4 != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.uhx);
                } else {
                    textView = null;
                }
                player.LJI = textView;
                View view5 = player.LIZIZ;
                if (view5 != null) {
                    douyinLoadingLayout = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ui__res_0x7f0a86d1);
                } else {
                    douyinLoadingLayout = null;
                }
                player.LJII = douyinLoadingLayout;
                View view6 = player.LIZIZ;
                if (view6 != null) {
                    imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.lhv);
                } else {
                    imageView = null;
                }
                player.LJIIIIZZ = imageView;
                SimpleMediaView simpleMediaView2 = player.LIZJ;
                if (simpleMediaView2 != null) {
                    simpleMediaView2.setResolution(Resolution.Standard, false);
                }
                SimpleMediaView simpleMediaView3 = player.LIZJ;
                if (simpleMediaView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleMediaView3, new ACListenerS53S0100000_16(player, 12));
                }
            }
            View view7 = player.LIZIZ;
            if (view7 != null && container.indexOfChild(view7) < 0) {
                ViewParent parent = view7.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view7);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
                container.addView(view7);
            }
            SimpleMediaView simpleMediaView4 = player.LIZJ;
            if (simpleMediaView4 != null) {
                playEntity = simpleMediaView4.getPlayEntity();
            } else {
                playEntity = null;
            }
            if (playEntity == null) {
                SimpleMediaView simpleMediaView5 = player.LIZJ;
                if (simpleMediaView5 != null) {
                    PlayEntity playEntity4 = new PlayEntity();
                    PlaySettings defaultSettings = PlaySettings.getDefaultSettings();
                    defaultSettings.setTextureLayout(0);
                    defaultSettings.setKeepPosition(false);
                    playEntity4.setPlaySettings(defaultSettings);
                    playEntity4.setTag("share_panel_preview");
                    playEntity4.setSubTag("share_panel_preview");
                    simpleMediaView5.setPlayEntity(playEntity4);
                }
                SimpleMediaView simpleMediaView6 = player.LIZJ;
                if (simpleMediaView6 != null) {
                    simpleMediaView6.setVideoEngineFactory(new IVideoEngineFactory() { // from class: X.15WO
                        @Override // com.ss.android.videoshop.api.IVideoEngineFactory
                        public final TTVideoEngine newVideoEngine(Context context, int i2, PlayEntity playEntity5, IVideoContext iVideoContext) {
                            TTVideoEngine tTVideoEngine = new TTVideoEngine(context, i2);
                            tTVideoEngine.setIntOption(17, 1);
                            tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
                            return tTVideoEngine;
                        }
                    });
                }
                SimpleMediaView simpleMediaView7 = player.LIZJ;
                if (simpleMediaView7 != null) {
                    simpleMediaView7.setReleaseEngineEnabled(true);
                }
            }
            String str = "";
            if (!TextUtils.isEmpty(collectionItem.getLocalVideoPath())) {
                String localVideoPath = collectionItem.getLocalVideoPath();
                if (localVideoPath == null) {
                    localVideoPath = "";
                }
                player.LIZLLL(PreviewType.VIDEO);
                SimpleMediaView simpleMediaView8 = player.LIZJ;
                if (simpleMediaView8 != null && (playEntity3 = simpleMediaView8.getPlayEntity()) != null) {
                    playEntity3.setVideoModel(AnonymousClass0733.LIZ(null));
                    playEntity3.setVideoId("");
                    playEntity3.setLocalUrl(localVideoPath);
                }
                SimpleMediaView simpleMediaView9 = player.LIZJ;
                if (simpleMediaView9 != null) {
                    simpleMediaView9.setLoop(true);
                }
                LIZ(i, container, z, false);
                return;
            }
            if (!TextUtils.isEmpty(collectionItem.getLocalImagePath())) {
                String localImagePath = collectionItem.getLocalImagePath();
                if (localImagePath != null) {
                    str = localImagePath;
                }
                Uri uriFromFile = Uri.fromFile(new File(str));
                HSImageView hSImageView2 = player.LIZLLL;
                if (hSImageView2 != null) {
                    hSImageView2.setImageURI(uriFromFile);
                }
                PreviewType previewType = PreviewType.LOCAL_IMAGE;
                Intrinsics.checkNotNullParameter(previewType, "previewType");
                player.LIZLLL(previewType);
                SimpleMediaView simpleMediaView10 = player.LIZJ;
                if (simpleMediaView10 != null) {
                    simpleMediaView10.pause();
                }
                LIZ(i, container, z, true);
                return;
            }
            if (collectionItem.getLocalImagePreviewBitmap() != null) {
                Bitmap bitmap = collectionItem.getLocalImagePreviewBitmap();
                Intrinsics.checkNotNull(bitmap);
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                HSImageView hSImageView3 = player.LIZLLL;
                if (hSImageView3 != null) {
                    hSImageView3.setImageBitmap(bitmap);
                }
                PreviewType previewType2 = PreviewType.LOCAL_IMAGE;
                Intrinsics.checkNotNullParameter(previewType2, "previewType");
                player.LIZLLL(previewType2);
                SimpleMediaView simpleMediaView11 = player.LIZJ;
                if (simpleMediaView11 != null) {
                    simpleMediaView11.pause();
                }
                LIZ(i, container, z, true);
                return;
            }
            if (TextUtils.isEmpty(collectionItem.getOriginalVidUrl()) && TextUtils.isEmpty(collectionItem.getOriginalVid())) {
                if (collectionItem.getCoverImage() == null || (coverImage = collectionItem.getCoverImage()) == null || !(coverImage instanceof ImageModel)) {
                    return;
                }
                LiveImageUtils.LJIILL(player.LIZLLL, coverImage, ImageView.ScaleType.FIT_CENTER);
                PreviewType previewType3 = PreviewType.SERVER_IMAGE;
                Intrinsics.checkNotNullParameter(previewType3, "previewType");
                player.LIZLLL(previewType3);
                SimpleMediaView simpleMediaView12 = player.LIZJ;
                if (simpleMediaView12 != null) {
                    simpleMediaView12.pause();
                }
                LIZ(i, container, z, true);
                return;
            }
            String originalVid = collectionItem.getOriginalVid();
            if (originalVid == null) {
                originalVid = "";
            }
            String originalVidUrl = collectionItem.getOriginalVidUrl();
            if (originalVidUrl == null) {
                originalVidUrl = "";
            }
            player.LIZLLL(PreviewType.VIDEO);
            SimpleMediaView simpleMediaView13 = player.LIZJ;
            if (simpleMediaView13 != null && (playEntity2 = simpleMediaView13.getPlayEntity()) != null) {
                playEntity2.setVideoUrl(originalVidUrl);
                playEntity2.setVideoModel(AnonymousClass0733.LIZ(null));
                playEntity2.setVideoId(originalVid);
                playEntity2.setLocalUrl("");
                playEntity2.setEncodedKey("");
            }
            SimpleMediaView simpleMediaView14 = player.LIZJ;
            if (simpleMediaView14 != null) {
                simpleMediaView14.setLoop(true);
            }
            LIZ(i, container, z, false);
        }
    }
}
