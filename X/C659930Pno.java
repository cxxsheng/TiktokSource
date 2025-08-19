package X;

import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.view.PreviewProgressView;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.view.SoloKtvTemplatePreviewView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import com.ss.bytedance.ies.videoclip.api.timeline.ITimeLine;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659930Pno extends RecyclerView.ViewHolder {
    public final SoloKtvTemplatePreviewView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C659930Pno(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (SoloKtvTemplatePreviewView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uhr);
    }

    public final void h2(boolean z) {
        IPlayer.PlayerStatus playerStatus;
        Long l;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        if (z) {
            C659950Pnq.e.getClass();
            C659950Pnq c659950PnqLIZ = C660030Pny.LIZ();
            if (c659950PnqLIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c659950PnqLIZ.b.LIZ(c659950PnqLIZ, C659950Pnq.f[0])) != null) {
                playerStatus = (IPlayer.PlayerStatus) interfaceC1162304Zu2.getValue();
            } else {
                playerStatus = null;
            }
            C659950Pnq c659950PnqLIZ2 = C660030Pny.LIZ();
            if (c659950PnqLIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c659950PnqLIZ2.c.LIZ(c659950PnqLIZ2, C659950Pnq.f[1])) != null) {
                l = (Long) interfaceC1162304Zu.getValue();
            } else {
                l = null;
            }
            final SoloKtvTemplatePreviewView soloKtvTemplatePreviewView = this.a;
            if (soloKtvTemplatePreviewView != null) {
                soloKtvTemplatePreviewView.g = true;
                soloKtvTemplatePreviewView.u = null;
                TextureView textureView = soloKtvTemplatePreviewView.b;
                if (textureView != null) {
                    textureView.setVisibility(0);
                }
                SoloKtvTimelineManager soloKtvTimelineManager = new SoloKtvTimelineManager(soloKtvTemplatePreviewView.r, null, 1.0f, 1.0f, null, 0, soloKtvTemplatePreviewView.q, SoloKtvTimelineManager.LJJIJL, 0, true, 258);
                soloKtvTemplatePreviewView.s = soloKtvTimelineManager;
                soloKtvTimelineManager.LJIIJJI = new IPlayer.PlayerListener() { // from class: X.0Pnp
                    @Override // com.ss.bytedance.ies.videoclip.api.player.IPlayer.PlayerListener
                    public final void onPositionChanged(CMTime cMTime) {
                        if (soloKtvTemplatePreviewView.u != null && cMTime != null && Math.abs(r0.longValue() - (cMTime.getTimeSeconds() * soloKtvTemplatePreviewView.a)) > ((Number) C668970Q5s.LJIIL.getValue(null, C668970Q5s.LIZ[11])).longValue()) {
                            return;
                        }
                        SoloKtvTemplatePreviewView soloKtvTemplatePreviewView2 = soloKtvTemplatePreviewView;
                        soloKtvTemplatePreviewView2.u = null;
                        long currentSingDuration = soloKtvTemplatePreviewView2.getCurrentSingDuration();
                        if (currentSingDuration > 0 && cMTime != null) {
                            float timeSeconds = ((long) (cMTime.getTimeSeconds() * 1000.0f)) / currentSingDuration;
                            PreviewProgressView previewProgressView = soloKtvTemplatePreviewView.c;
                            if (previewProgressView != null) {
                                previewProgressView.setProgress(timeSeconds);
                            }
                        }
                    }

                    @Override // com.ss.bytedance.ies.videoclip.api.player.IPlayer.PlayerListener
                    public final void onStatusChanged(IPlayer.PlayerStatus playerStatus2) {
                        ImageView imageView;
                        ImageView imageView2;
                        if (playerStatus2 != null) {
                            int i = C659980Pnt.LIZ[playerStatus2.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3 && (imageView2 = soloKtvTemplatePreviewView.e) != null) {
                                        imageView2.setVisibility(0);
                                        return;
                                    }
                                    return;
                                }
                                ImageView imageView3 = soloKtvTemplatePreviewView.e;
                                if (imageView3 == null) {
                                    return;
                                }
                                imageView3.setVisibility(0);
                                return;
                            }
                            SoloKtvTemplatePreviewView soloKtvTemplatePreviewView2 = soloKtvTemplatePreviewView;
                            UIUtils.setViewVisibility(soloKtvTemplatePreviewView2.j, 8);
                            UIUtils.setViewVisibility(soloKtvTemplatePreviewView2.p, 8);
                            ImageView imageView4 = soloKtvTemplatePreviewView.e;
                            if ((imageView4 != null && imageView4.getVisibility() == 8) || (imageView = soloKtvTemplatePreviewView.e) == null) {
                                return;
                            }
                            imageView.setVisibility(8);
                        }
                    }
                };
                soloKtvTemplatePreviewView.LIZ();
                soloKtvTemplatePreviewView.n = playerStatus;
                soloKtvTemplatePreviewView.f6200m = l;
                if (playerStatus == IPlayer.PlayerStatus.PLAYING) {
                    ImageView imageView = soloKtvTemplatePreviewView.e;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                } else {
                    ImageView imageView2 = soloKtvTemplatePreviewView.e;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                }
                if (soloKtvTemplatePreviewView.k) {
                    soloKtvTemplatePreviewView.LIZIZ();
                    return;
                } else {
                    soloKtvTemplatePreviewView.l = true;
                    return;
                }
            }
            return;
        }
        SoloKtvTemplatePreviewView soloKtvTemplatePreviewView2 = this.a;
        if (soloKtvTemplatePreviewView2 == null) {
            return;
        }
        UIUtils.setViewVisibility(soloKtvTemplatePreviewView2.j, 0);
        UIUtils.setViewVisibility(soloKtvTemplatePreviewView2.p, 0);
        TextureView textureView2 = soloKtvTemplatePreviewView2.b;
        if (textureView2 != null) {
            textureView2.setVisibility(8);
        }
        ImageView imageView3 = soloKtvTemplatePreviewView2.e;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        soloKtvTemplatePreviewView2.g = false;
        soloKtvTemplatePreviewView2.k = false;
        SoloKtvTimelineManager soloKtvTimelineManager2 = soloKtvTemplatePreviewView2.s;
        if (soloKtvTimelineManager2 != null) {
            soloKtvTimelineManager2.LJIL = true;
            ITimeLine iTimeLine = soloKtvTimelineManager2.LJIIIIZZ;
            if (iTimeLine != null) {
                iTimeLine.release();
            }
        }
        soloKtvTemplatePreviewView2.s = null;
    }
}
