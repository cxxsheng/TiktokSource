package X;

import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191731AjQ extends RecyclerView.ViewHolder implements InterfaceC2192971AlQ {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final RemoteImageView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final TextView f;
    public final LottieAnimationView g;
    public final ImageView h;
    public final ImageView i;
    public InterfaceC2191751AjS j;
    public C2194521Anv k;

    public final void h2() {
        String coverUrl;
        this.c.setVisibility(0);
        C2194521Anv c2194521Anv = this.k;
        String coverUrl2 = null;
        if (c2194521Anv != null) {
            coverUrl = c2194521Anv.getCoverUrl();
        } else {
            coverUrl = null;
        }
        if (!TextUtils.isEmpty(coverUrl)) {
            RemoteImageView remoteImageView = this.c;
            C2194521Anv c2194521Anv2 = this.k;
            if (c2194521Anv2 != null) {
                coverUrl2 = c2194521Anv2.getCoverUrl();
            }
            FrescoHelper.bindImage(remoteImageView, coverUrl2);
            return;
        }
        FrescoHelper.bindDrawableResource(this.c, R.drawable.__res_0x7f084514);
    }

    public final void l2() {
        String string;
        C2194521Anv c2194521Anv = this.k;
        if (c2194521Anv != null) {
            string = c2194521Anv.LJIIL;
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            string = this.itemView.getResources().getString(R.string.__res_0x7f1160b0);
        }
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            dmtTextView.setText(string);
        }
    }

    public final void j2() {
        String string;
        this.a.setAlpha(0.34f);
        this.b.setAlpha(0.34f);
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        this.d.setText("");
        this.c.setVisibility(0);
        FrescoHelper.bindDrawableResource(this.c, R.drawable.__res_0x7f084514);
        this.e.setText(applicationContext.getString(R.string.__res_0x7f116085));
        this.f.setText("");
        this.g.setVisibility(8);
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f08456d);
        }
        ImageView imageView2 = this.h;
        if (imageView2 != null) {
            Context context = imageView2.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f115744);
            } else {
                string = null;
            }
            imageView2.setContentDescription(string);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS53S0100000_16(this, 51));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS53S0100000_16(this, 52));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2191731AjQ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp8);
        this.a = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p_u_res_0x7f0a6c52);
        this.b = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p_v_res_0x7f0a6c53);
        this.c = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp0);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp__res_0x7f0a81a7);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp9);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp2);
        this.g = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpu);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp6);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp7);
    }

    public final void i2(int i, int i2, boolean z) {
        this.g.setAnimation("soundwave_black.json");
        LottieAnimationView lottieAnimationView = this.g;
        if (i == i2) {
            lottieAnimationView.setVisibility(0);
            if (z) {
                lottieAnimationView.resumeAnimation();
                return;
            } else {
                lottieAnimationView.pauseAnimation();
                return;
            }
        }
        lottieAnimationView.setVisibility(8);
    }

    public final void k2(int i, int i2, boolean z) {
        ImageView imageView = this.h;
        if (imageView != null) {
            String string = null;
            if (i == i2) {
                if (z) {
                    imageView.setImageResource(R.drawable.__res_0x7f08456c);
                    Context context = imageView.getContext();
                    if (context != null) {
                        string = context.getString(R.string.__res_0x7f115742);
                    }
                    imageView.setContentDescription(string);
                    return;
                }
                imageView.setImageResource(R.drawable.__res_0x7f08456d);
                Context context2 = imageView.getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.__res_0x7f115744);
                }
                imageView.setContentDescription(string);
                return;
            }
            imageView.setImageResource(R.drawable.__res_0x7f08456d);
            Context context3 = imageView.getContext();
            if (context3 != null) {
                string = context3.getString(R.string.__res_0x7f115744);
            }
            imageView.setContentDescription(string);
        }
    }

    @Override // X.InterfaceC2192971AlQ
    public final void LJJLIIIJJIZ(int i, int i2, int i3) {
        C2191701AjN feedPlaylistAnchorReportData;
        boolean isFirstScreen;
        String str;
        int i4;
        if (i2 == 0 && i3 != 0) {
            InterfaceC2191751AjS interfaceC2191751AjS = this.j;
            String lunaSongId = null;
            if (interfaceC2191751AjS != null) {
                feedPlaylistAnchorReportData = interfaceC2191751AjS.getFeedPlaylistAnchorReportData();
            } else {
                feedPlaylistAnchorReportData = null;
            }
            C2194521Anv c2194521Anv = this.k;
            Integer numValueOf = Integer.valueOf(i);
            InterfaceC2191751AjS interfaceC2191751AjS2 = this.j;
            if (interfaceC2191751AjS2 != null) {
                isFirstScreen = interfaceC2191751AjS2.getIsFirstScreen();
            } else {
                isFirstScreen = true;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (feedPlaylistAnchorReportData != null) {
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) feedPlaylistAnchorReportData.LIZ());
            }
            if (c2194521Anv != null) {
                MusicDiversion musicDiversion = c2194521Anv.getMusicDiversion();
                if (musicDiversion != null) {
                    lunaSongId = musicDiversion.getLunaSongId();
                }
                eventMapBuilderNewBuilder.appendParam("meta_song_id", lunaSongId);
                eventMapBuilderNewBuilder.appendParam("music_id", c2194521Anv.getOriginMusicId());
                CopyrightStatus copyrightStatus = c2194521Anv.LJIJ;
                if (copyrightStatus != null && copyrightStatus.canPlay()) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                eventMapBuilderNewBuilder.appendParam("is_gray", i4 ^ 1);
            }
            if (numValueOf != null) {
                eventMapBuilderNewBuilder.appendParam("rank", numValueOf.intValue());
            }
            if (isFirstScreen) {
                str = "first_screen";
            } else {
                str = "slide";
            }
            eventMapBuilderNewBuilder.appendParam("show_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_song_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistDetailSongShow", "(Lcom/ss/android/ugc/aweme/external/FeedPlaylistAnchorReportData;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;Ljava/lang/Integer;Z)V", "0");
        }
    }
}
