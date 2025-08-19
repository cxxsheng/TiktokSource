package X;

import android.media.AudioAttributes;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1CFV, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CFV implements IBinder.DeathRecipient {
    public final C1CFX a;
    public C1CFW b;
    public C1CFZ c;

    public void LIZ(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void LIZIZ(PlaybackStateCompat playbackStateCompat) {
    }

    public void onSessionEvent(String str, Bundle bundle) {
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        LIZJ(null, 8, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CFX] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1CFU] */
    public C1CFV() {
        final ?? r1 = new InterfaceC2231441CFf(this) { // from class: X.1CFU
            public final WeakReference<C1CFV> LIZ;

            @Override // X.InterfaceC2231441CFf
            public final void LIZIZ() {
                this.LIZ.get();
            }

            @Override // X.InterfaceC2231441CFf
            public final void LIZJ() {
                this.LIZ.get();
            }

            @Override // X.InterfaceC2231441CFf
            public final void LJ() {
                this.LIZ.get();
            }

            @Override // X.InterfaceC2231441CFf
            public final void LJIILJJIL() {
                this.LIZ.get();
            }

            {
                this.LIZ = new WeakReference<>(this);
            }

            @Override // X.InterfaceC2231441CFf
            public final void LIZ(Object obj) {
                C1CFV c1cfv = this.LIZ.get();
                if (c1cfv != null) {
                    c1cfv.LIZ(MediaMetadataCompat.LIZ(obj));
                }
            }

            @Override // X.InterfaceC2231441CFf
            public final void LIZLLL(Object obj) {
                C1CFV c1cfv = this.LIZ.get();
                if (c1cfv != null && c1cfv.c == null) {
                    c1cfv.LIZIZ(PlaybackStateCompat.LIZ(obj));
                }
            }

            @Override // X.InterfaceC2231441CFf
            public final void LJIILIIL(List<?> list) {
                MediaSessionCompat.QueueItem queueItem;
                if (this.LIZ.get() != null && list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj != null) {
                            MediaSession.QueueItem queueItem2 = (MediaSession.QueueItem) obj;
                            queueItem = new MediaSessionCompat.QueueItem(obj, MediaDescriptionCompat.LIZ(queueItem2.getDescription()), queueItem2.getQueueId());
                        } else {
                            queueItem = null;
                        }
                        arrayList.add(queueItem);
                    }
                }
            }

            @Override // X.InterfaceC2231441CFf
            public void onSessionEvent(String str, Bundle bundle) {
                C1CFV c1cfv = this.LIZ.get();
                if (c1cfv != null) {
                    c1cfv.onSessionEvent(str, bundle);
                }
            }
        };
        this.a = new MediaController.Callback(r1) { // from class: X.1CFX
            public final T LIZ;

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                this.LIZ.LJIILJJIL();
            }

            {
                this.LIZ = r1;
            }

            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                this.LIZ.LIZ(mediaMetadata);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                this.LIZ.LIZLLL(playbackState);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueChanged(List<MediaSession.QueueItem> list) {
                this.LIZ.LJIILIIL(list);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueTitleChanged(CharSequence charSequence) {
                this.LIZ.LJ();
            }

            @Override // android.media.session.MediaController.Callback
            public final void onExtrasChanged(Bundle bundle) {
                MediaSessionCompat.LIZ(bundle);
                this.LIZ.LIZIZ();
            }

            @Override // android.media.session.MediaController.Callback
            public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                T t2 = this.LIZ;
                playbackInfo.getPlaybackType();
                AudioAttributes audioAttributes = playbackInfo.getAudioAttributes();
                if ((audioAttributes.getFlags() & 1) != 1 && (audioAttributes.getFlags() & 4) != 4) {
                    audioAttributes.getUsage();
                }
                playbackInfo.getVolumeControl();
                playbackInfo.getMaxVolume();
                playbackInfo.getCurrentVolume();
                t2.LIZJ();
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionEvent(String str, Bundle bundle) {
                MediaSessionCompat.LIZ(bundle);
                this.LIZ.onSessionEvent(str, bundle);
            }
        };
    }

    public final void LIZLLL(Handler handler) {
        if (handler == null) {
            C1CFW c1cfw = this.b;
            if (c1cfw != null) {
                c1cfw.r = false;
                QmiHandler.removeCallbacksAndMessages2(c1cfw, null);
                this.b = null;
                return;
            }
            return;
        }
        C1CFW c1cfw2 = new C1CFW(this, handler.getLooper());
        QmiHandler.setName2(c1cfw2, "MediaControllerCompat$Callback_setHandler_mHandler");
        C1CFW c1cfw3 = c1cfw2;
        this.b = c1cfw3;
        c1cfw3.r = true;
    }

    public final void LIZJ(Object obj, int i, Bundle bundle) {
        C1CFW c1cfw = this.b;
        if (c1cfw != null) {
            Message messageObtainMessage = c1cfw.obtainMessage(i, obj);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    }
}
