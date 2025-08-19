package android.support.v4.media.session;

import X.C1CF6;
import X.C1CG1;
import X.C1CG2;
import X.C1CG3;
import X.C2231521CFn;
import X.HandlerC1757220vif;
import X.InterfaceC2231431CFe;
import X.InterfaceC2231561CFr;
import X.InterfaceC2231591CFu;
import X.InterfaceC2231631CFy;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes43.dex */
public class MediaSessionCompat {
    public static int LIZLLL;
    public final C2231521CFn LIZ;
    public final MediaControllerCompat LIZIZ;
    public final ArrayList<InterfaceC2231561CFr> LIZJ;

    public MediaControllerCompat getController() {
        return this.LIZIZ;
    }

    public Token getSessionToken() {
        return this.LIZ.LIZIZ;
    }

    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new Parcelable.Creator<Token>() { // from class: X.1CAL
            @Override // android.os.Parcelable.Creator
            public final MediaSessionCompat.Token[] newArray(int i) {
                return new MediaSessionCompat.Token[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MediaSessionCompat.Token createFromParcel(Parcel parcel) {
                return new MediaSessionCompat.Token(parcel.readParcelable(null), null);
            }
        };
        public final Object a;
        public InterfaceC2231631CFy b;
        public Bundle c;

        public Token() {
            throw null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final int hashCode() {
            Object obj = this.a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.a;
            if (obj2 == null) {
                if (token.a == null) {
                    return true;
                }
                return false;
            }
            Object obj3 = token.a;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable((Parcelable) this.a, i);
        }

        public Token(Object obj, InterfaceC2231631CFy interfaceC2231631CFy) {
            this.a = obj;
            this.b = interfaceC2231631CFy;
            this.c = null;
        }
    }

    public boolean isActive() {
        return ((MediaSession) this.LIZ.LIZ).isActive();
    }

    public void release() {
        C2231521CFn c2231521CFn = this.LIZ;
        c2231521CFn.LIZJ = true;
        ((MediaSession) c2231521CFn.LIZ).release();
    }

    public static abstract class Callback {
        public final C1CG2 LIZ;
        public WeakReference<InterfaceC2231591CFu> LIZIZ;
        public HandlerC1757220vif LIZJ;
        public boolean LIZLLL;

        public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
        }

        public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat, int i) {
        }

        public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        }

        public void onCustomAction(String str, Bundle bundle) {
        }

        public void onFastForward() {
        }

        public void onPause() {
        }

        public void onPlay() {
        }

        public void onPlayFromMediaId(String str, Bundle bundle) {
        }

        public void onPlayFromSearch(String str, Bundle bundle) {
        }

        public void onPlayFromUri(Uri uri, Bundle bundle) {
        }

        public void onPrepare() {
        }

        public void onPrepareFromMediaId(String str, Bundle bundle) {
        }

        public void onPrepareFromSearch(String str, Bundle bundle) {
        }

        public void onPrepareFromUri(Uri uri, Bundle bundle) {
        }

        public void onRemoveQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
        }

        public void onRemoveQueueItemAt(int i) {
        }

        public void onRewind() {
        }

        public void onSeekTo(long j) {
        }

        public void onSetCaptioningEnabled(boolean z) {
        }

        public void onSetRating(RatingCompat ratingCompat) {
        }

        public void onSetRating(RatingCompat ratingCompat, Bundle bundle) {
        }

        public void onSetRepeatMode(int i) {
        }

        public void onSetShuffleMode(int i) {
        }

        public void onSkipToNext() {
        }

        public void onSkipToPrevious() {
        }

        public void onSkipToQueueItem(long j) {
        }

        public void onStop() {
        }

        public Callback() {
            if (Build.VERSION.SDK_INT >= 24) {
                final C1CG1 c1cg1 = new C1CG1(this);
                this.LIZ = new C1CG2<T>(c1cg1) { // from class: X.1CG0
                    @Override // android.media.session.MediaSession.Callback
                    public final void onPrepare() {
                        ((C1CG4) this.LIZ).onPrepare();
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public final void onPrepareFromMediaId(String str, Bundle bundle) {
                        MediaSessionCompat.LIZ(bundle);
                        ((C1CG4) this.LIZ).LJIILIIL(str, bundle);
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public final void onPrepareFromSearch(String str, Bundle bundle) {
                        MediaSessionCompat.LIZ(bundle);
                        ((C1CG4) this.LIZ).LIZLLL(str, bundle);
                    }

                    @Override // android.media.session.MediaSession.Callback
                    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
                        MediaSessionCompat.LIZ(bundle);
                        ((C1CG4) this.LIZ).LJIILJJIL(uri, bundle);
                    }
                };
            } else {
                this.LIZ = new C1CG2(new C1CG3(this));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void handleMediaPlayPauseKeySingleTapIfPending(X.C1CF6 r11) {
            /*
                r10 = this;
                boolean r0 = r10.LIZLLL
                if (r0 != 0) goto L5
                return
            L5:
                r7 = 0
                r10.LIZLLL = r7
                X.0vif r1 = r10.LIZJ
                r0 = 1
                com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r1, r0)
                java.lang.ref.WeakReference<X.1CFu> r0 = r10.LIZIZ
                java.lang.Object r6 = r0.get()
                X.1CFu r6 = (X.InterfaceC2231591CFu) r6
                if (r6 != 0) goto L19
                return
            L19:
                android.support.v4.media.session.PlaybackStateCompat r0 = r6.getPlaybackState()
                r8 = 0
                if (r0 != 0) goto L4b
                r4 = 0
            L23:
                r3 = 0
            L24:
                r1 = 516(0x204, double:2.55E-321)
                long r1 = r1 & r4
                int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
                if (r0 == 0) goto L49
                r2 = 1
            L2c:
                r0 = 514(0x202, double:2.54E-321)
                long r4 = r4 & r0
                int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r0 == 0) goto L34
                r7 = 1
            L34:
                r6.LIZ(r11)
                if (r3 == 0) goto L43
                if (r7 == 0) goto L3e
                r10.onPause()
            L3e:
                r0 = 0
                r6.LIZ(r0)
                return
            L43:
                if (r2 == 0) goto L3e
                r10.onPlay()
                goto L3e
            L49:
                r2 = 0
                goto L2c
            L4b:
                long r4 = r0.getActions()
                int r1 = r0.getState()
                r0 = 3
                if (r1 != r0) goto L23
                r3 = 1
                goto L24
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat.Callback.handleMediaPlayPauseKeySingleTapIfPending(X.1CF6):void");
        }

        public boolean onMediaButtonEvent(Intent intent) {
            InterfaceC2231591CFu interfaceC2231591CFu;
            KeyEvent keyEvent;
            if (Build.VERSION.SDK_INT >= 27 || (interfaceC2231591CFu = this.LIZIZ.get()) == null || this.LIZJ == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                return false;
            }
            C1CF6 c1cf6LIZIZ = interfaceC2231591CFu.LIZIZ();
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 79 && keyCode != 85) {
                handleMediaPlayPauseKeySingleTapIfPending(c1cf6LIZIZ);
                return false;
            }
            if (keyEvent.getRepeatCount() > 0) {
                handleMediaPlayPauseKeySingleTapIfPending(c1cf6LIZIZ);
            } else if (this.LIZLLL) {
                QmiHandler.removeMessages2(this.LIZJ, 1);
                this.LIZLLL = false;
                PlaybackStateCompat playbackState = interfaceC2231591CFu.getPlaybackState();
                if (playbackState != null && (playbackState.getActions() & 32) != 0) {
                    onSkipToNext();
                    return true;
                }
            } else {
                this.LIZLLL = true;
                HandlerC1757220vif handlerC1757220vif = this.LIZJ;
                handlerC1757220vif.sendMessageDelayed(handlerC1757220vif.obtainMessage(1, c1cf6LIZIZ), ViewConfiguration.getDoubleTapTimeout());
                return true;
            }
            return true;
        }

        public void setSessionImpl(InterfaceC2231591CFu interfaceC2231591CFu, Handler handler) {
            this.LIZIZ = new WeakReference<>(interfaceC2231591CFu);
            HandlerC1757220vif handlerC1757220vif = this.LIZJ;
            if (handlerC1757220vif != null) {
                QmiHandler.removeCallbacksAndMessages2(handlerC1757220vif, null);
            }
            final Looper looper = handler.getLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0vif
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        if (message.what == 1) {
                            this.r.handleMediaPlayPauseKeySingleTapIfPending((C1CF6) message.obj);
                        }
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "MediaSessionCompat$Callback_setSessionImpl_mCallbackHandler");
            this.LIZJ = (HandlerC1757220vif) transmitHandler;
        }
    }

    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new Parcelable.Creator<QueueItem>() { // from class: X.1CFD
            @Override // android.os.Parcelable.Creator
            public final MediaSessionCompat.QueueItem[] newArray(int i) {
                return new MediaSessionCompat.QueueItem[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MediaSessionCompat.QueueItem createFromParcel(Parcel parcel) {
                return new MediaSessionCompat.QueueItem(parcel);
            }
        };
        public final MediaDescriptionCompat a;
        public final long b;
        public final Object c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MediaSession.QueueItem {Description=");
            sb.append(this.a);
            sb.append(", Id=");
            sb.append(this.b);
            sb.append(" }");
            return StringBuilderCache.release(sb);
        }

        public QueueItem(Parcel parcel) {
            this.a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.b = parcel.readLong();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            this.a.writeToParcel(parcel, i);
            parcel.writeLong(this.b);
        }

        public QueueItem(Object obj, MediaDescriptionCompat mediaDescriptionCompat, long j) {
            if (mediaDescriptionCompat != null) {
                if (j != -1) {
                    this.a = mediaDescriptionCompat;
                    this.b = j;
                    this.c = obj;
                    return;
                }
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            throw new IllegalArgumentException("Description cannot be null.");
        }
    }

    public void setCallback(Callback callback) {
        setCallback(callback, null);
    }

    /* loaded from: classes36.dex */
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new Parcelable.Creator<ResultReceiverWrapper>() { // from class: X.13wD
            @Override // android.os.Parcelable.Creator
            public final MediaSessionCompat.ResultReceiverWrapper[] newArray(int i) {
                return new MediaSessionCompat.ResultReceiverWrapper[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MediaSessionCompat.ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new MediaSessionCompat.ResultReceiverWrapper(parcel);
            }
        };
        public final ResultReceiver a;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public ResultReceiverWrapper(Parcel parcel) {
            this.a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            this.a.writeToParcel(parcel, i);
        }
    }

    public static void LIZ(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    public void setFlags(int i) {
        ((MediaSession) this.LIZ.LIZ).setFlags(i);
    }

    public void setMediaButtonReceiver(PendingIntent pendingIntent) {
        ((MediaSession) this.LIZ.LIZ).setMediaButtonReceiver(pendingIntent);
    }

    public void setActive(boolean z) {
        ((MediaSession) this.LIZ.LIZ).setActive(z);
        Iterator<InterfaceC2231561CFr> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    public void setMetadata(MediaMetadataCompat mediaMetadataCompat) {
        Object obj;
        C2231521CFn c2231521CFn = this.LIZ;
        c2231521CFn.LJFF = mediaMetadataCompat;
        Object obj2 = c2231521CFn.LIZ;
        if (mediaMetadataCompat == null) {
            obj = null;
        } else {
            if (mediaMetadataCompat.b == null) {
                Parcel parcelObtain = Parcel.obtain();
                mediaMetadataCompat.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                mediaMetadataCompat.b = MediaMetadata.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
            }
            obj = mediaMetadataCompat.b;
        }
        ((MediaSession) obj2).setMetadata((MediaMetadata) obj);
    }

    public void setPlaybackState(PlaybackStateCompat playbackStateCompat) {
        C2231521CFn c2231521CFn = this.LIZ;
        c2231521CFn.LJ = playbackStateCompat;
        int iBeginBroadcast = c2231521CFn.LIZLLL.beginBroadcast();
        while (true) {
            iBeginBroadcast--;
            if (iBeginBroadcast < 0) {
                break;
            } else {
                try {
                    ((InterfaceC2231431CFe) c2231521CFn.LIZLLL.getBroadcastItem(iBeginBroadcast)).LLILLIZIL(playbackStateCompat);
                } catch (RemoteException unused) {
                }
            }
        }
        c2231521CFn.LIZLLL.finishBroadcast();
        Object obj = c2231521CFn.LIZ;
        Object obj2 = null;
        ArrayList arrayList = null;
        if (playbackStateCompat != null) {
            if (playbackStateCompat.l == null) {
                if (playbackStateCompat.i != null) {
                    arrayList = new ArrayList(playbackStateCompat.i.size());
                    for (PlaybackStateCompat.CustomAction customAction : playbackStateCompat.i) {
                        Object objBuild = customAction.e;
                        if (objBuild == null) {
                            String str = customAction.a;
                            CharSequence charSequence = customAction.b;
                            int i = customAction.c;
                            Bundle bundle = customAction.d;
                            PlaybackState.CustomAction.Builder builder = new PlaybackState.CustomAction.Builder(str, charSequence, i);
                            builder.setExtras(bundle);
                            objBuild = builder.build();
                            customAction.e = objBuild;
                        }
                        arrayList.add(objBuild);
                    }
                }
                int i2 = playbackStateCompat.a;
                long j = playbackStateCompat.b;
                long j2 = playbackStateCompat.c;
                float f = playbackStateCompat.d;
                long j3 = playbackStateCompat.e;
                CharSequence charSequence2 = playbackStateCompat.g;
                long j4 = playbackStateCompat.h;
                long j5 = playbackStateCompat.j;
                Bundle bundle2 = playbackStateCompat.k;
                PlaybackState.Builder builder2 = new PlaybackState.Builder();
                builder2.setState(i2, j, f, j4);
                builder2.setBufferedPosition(j2);
                builder2.setActions(j3);
                builder2.setErrorMessage(charSequence2);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    builder2.addCustomAction((PlaybackState.CustomAction) it.next());
                }
                builder2.setActiveQueueItemId(j5);
                builder2.setExtras(bundle2);
                playbackStateCompat.l = builder2.build();
            }
            obj2 = playbackStateCompat.l;
        }
        ((MediaSession) obj).setPlaybackState((PlaybackState) obj2);
    }

    public MediaSessionCompat(Context context, String str) {
        this(context, str, null, null);
    }

    public void setCallback(Callback callback, Handler handler) {
        if (callback == null) {
            ((MediaSession) this.LIZ.LIZ).setCallback(null, null);
            return;
        }
        C2231521CFn c2231521CFn = this.LIZ;
        if (handler == null) {
            handler = new TransmitHandler();
            QmiHandler.setName2(handler, "MediaSessionCompat_setCallback");
        }
        ((MediaSession) c2231521CFn.LIZ).setCallback(callback.LIZ, handler);
        callback.setSessionImpl(c2231521CFn, handler);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.support.v4.media.session.PlaybackStateCompat LIZIZ(android.support.v4.media.session.PlaybackStateCompat r10, android.support.v4.media.MediaMetadataCompat r11) {
        /*
            if (r10 == 0) goto L69
            long r3 = r10.getPosition()
            r1 = -1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L69
            int r1 = r10.getState()
            r0 = 3
            if (r1 == r0) goto L21
            int r1 = r10.getState()
            r0 = 4
            if (r1 == r0) goto L21
            int r1 = r10.getState()
            r0 = 5
            if (r1 != r0) goto L69
        L21:
            long r5 = r10.h
            r0 = 0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 <= 0) goto L69
            long r8 = android.os.SystemClock.elapsedRealtime()
            float r7 = r10.getPlaybackSpeed()
            long r3 = r8 - r5
            float r2 = (float) r3
            float r7 = r7 * r2
            long r2 = (long) r7
            long r4 = r10.getPosition()
            long r2 = r2 + r4
            if (r11 == 0) goto L6a
            android.os.Bundle r4 = r11.a
            java.lang.String r5 = "android.media.metadata.DURATION"
            boolean r4 = r4.containsKey(r5)
            if (r4 == 0) goto L6a
            android.os.Bundle r4 = r11.a
            long r5 = r4.getLong(r5, r0)
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 < 0) goto L6a
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 <= 0) goto L6a
        L55:
            android.support.v4.media.session.PlaybackStateCompat$Builder r3 = new android.support.v4.media.session.PlaybackStateCompat$Builder
            r3.<init>(r10)
            int r4 = r10.getState()
            float r7 = r10.getPlaybackSpeed()
            r3.setState(r4, r5, r7, r8)
            android.support.v4.media.session.PlaybackStateCompat r10 = r3.build()
        L69:
            return r10
        L6a:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto L71
            r5 = 0
            goto L55
        L71:
            r5 = r2
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat.LIZIZ(android.support.v4.media.session.PlaybackStateCompat, android.support.v4.media.MediaMetadataCompat):android.support.v4.media.session.PlaybackStateCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MediaSessionCompat(final android.content.Context r6, final java.lang.String r7, android.content.ComponentName r8, android.app.PendingIntent r9) {
        /*
            r5 = this;
            r5.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.LIZJ = r0
            if (r6 == 0) goto Lb0
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto La8
            r2 = 1
            java.lang.String r4 = "android.intent.action.MEDIA_BUTTON"
            r3 = 0
            if (r8 != 0) goto L43
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r4)
            java.lang.String r0 = r6.getPackageName()
            r1.setPackage(r0)
            android.content.pm.PackageManager r0 = r6.getPackageManager()
            java.util.List r1 = r0.queryBroadcastReceivers(r1, r3)
            int r0 = r1.size()
            if (r0 != r2) goto La4
            java.lang.Object r0 = r1.get(r3)
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0
            android.content.ComponentName r8 = new android.content.ComponentName
            android.content.pm.ActivityInfo r0 = r0.activityInfo
            java.lang.String r1 = r0.packageName
            java.lang.String r0 = r0.name
            r8.<init>(r1, r0)
        L43:
            if (r9 != 0) goto L51
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r4)
            r0.setComponent(r8)
            android.app.PendingIntent r9 = android.app.PendingIntent.getBroadcast(r6, r3, r0, r3)
        L51:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L8d
            X.1CFo r1 = new X.1CFo
            r1.<init>(r6, r7)
            r5.LIZ = r1
            X.1CFs r0 = new X.1CFs
            r0.<init>()
            r5.setCallback(r0)
            java.lang.Object r0 = r1.LIZ
            android.media.session.MediaSession r0 = (android.media.session.MediaSession) r0
            r0.setMediaButtonReceiver(r9)
        L6d:
            android.support.v4.media.session.MediaControllerCompat r0 = new android.support.v4.media.session.MediaControllerCompat
            r0.<init>(r6, r5)
            r5.LIZIZ = r0
            int r0 = android.support.v4.media.session.MediaSessionCompat.LIZLLL
            if (r0 != 0) goto L8c
            android.content.res.Resources r0 = r6.getResources()
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            r0 = 1134559232(0x43a00000, float:320.0)
            float r1 = android.util.TypedValue.applyDimension(r2, r0, r1)
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r0
            int r0 = (int) r1
            android.support.v4.media.session.MediaSessionCompat.LIZLLL = r0
        L8c:
            return
        L8d:
            X.1CFn r1 = new X.1CFn
            r1.<init>(r6, r7)
            r5.LIZ = r1
            X.1CFt r0 = new X.1CFt
            r0.<init>()
            r5.setCallback(r0)
            java.lang.Object r0 = r1.LIZ
            android.media.session.MediaSession r0 = (android.media.session.MediaSession) r0
            r0.setMediaButtonReceiver(r9)
            goto L6d
        La4:
            r1.size()
            goto L51
        La8:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "tag must not be null or empty"
            r1.<init>(r0)
            throw r1
        Lb0:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "context must not be null"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat.<init>(android.content.Context, java.lang.String, android.content.ComponentName, android.app.PendingIntent):void");
    }
}
