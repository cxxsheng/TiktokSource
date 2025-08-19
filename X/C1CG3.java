package X;

import android.content.Intent;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat;

/* renamed from: X.1CG3, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CG3 extends C2231641CFz implements C1CG5 {
    public final /* synthetic */ MediaSessionCompat.Callback LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CG3(final MediaSessionCompat.Callback callback) {
        new InterfaceC2401101IsL() { // from class: X.1CFz
            @Override // X.InterfaceC2401101IsL
            public final void LIZ() {
                callback.onSkipToNext();
            }

            @Override // X.InterfaceC2401101IsL
            public final void LIZIZ() {
                callback.onSkipToPrevious();
            }

            @Override // X.InterfaceC2401101IsL
            public final void LJ() {
                callback.onFastForward();
            }

            @Override // X.InterfaceC2401101IsL
            public final void LJIIIZ() {
                callback.onRewind();
            }

            @Override // X.InterfaceC2401101IsL
            public final void onPause() {
                callback.onPause();
            }

            @Override // X.InterfaceC2401101IsL
            public final void onPlay() {
                callback.onPlay();
            }

            @Override // X.InterfaceC2401101IsL
            public final void onStop() {
                callback.onStop();
            }

            @Override // X.InterfaceC2401101IsL
            public final boolean LIZJ(Intent intent) {
                return callback.onMediaButtonEvent(intent);
            }

            @Override // X.InterfaceC2401101IsL
            public final void LJFF(long j) {
                callback.onSeekTo(j);
            }

            @Override // X.InterfaceC2401101IsL
            public final void LJIILL(long j) {
                callback.onSkipToQueueItem(j);
            }

            @Override // X.InterfaceC2401101IsL
            public final void LJII(Object obj) {
                callback.onSetRating(RatingCompat.LIZ(obj));
            }

            @Override // X.InterfaceC2401101IsL
            public final void LJIIIIZZ(String str, Bundle bundle) {
                callback.onPlayFromSearch(str, bundle);
            }

            @Override // X.InterfaceC2401101IsL
            public final void LJIIJ(String str, Bundle bundle) {
                callback.onPlayFromMediaId(str, bundle);
            }

            @Override // X.InterfaceC2401101IsL
            public final void LJI(String str, Bundle bundle) {
                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                MediaSessionCompat.LIZ(bundle2);
                if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                    callback.onPlayFromUri((Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), bundle2);
                    return;
                }
                if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                    callback.onPrepare();
                    return;
                }
                if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                    callback.onPrepareFromMediaId(bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), bundle2);
                    return;
                }
                if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                    callback.onPrepareFromSearch(bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), bundle2);
                    return;
                }
                if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                    callback.onPrepareFromUri((Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), bundle2);
                    return;
                }
                if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                    callback.onSetCaptioningEnabled(bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED"));
                    return;
                }
                if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                    callback.onSetRepeatMode(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                    callback.onSetShuffleMode(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                    callback.onSetRating((RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), bundle2);
                } else {
                    callback.onCustomAction(str, bundle);
                }
            }

            @Override // X.InterfaceC2401101IsL
            public final void LJIIL(String str, Bundle bundle, ResultReceiver resultReceiver) {
                IBinder iBinderAsBinder;
                try {
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        C2231521CFn c2231521CFn = (C2231521CFn) callback.LIZIZ.get();
                        if (c2231521CFn != null) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat.Token token = c2231521CFn.LIZIZ;
                            InterfaceC2231631CFy interfaceC2231631CFy = token.b;
                            if (interfaceC2231631CFy == null) {
                                iBinderAsBinder = null;
                            } else {
                                iBinderAsBinder = interfaceC2231631CFy.asBinder();
                            }
                            C445490HSe.LIZIZ(bundle2, "android.support.v4.media.session.EXTRA_BINDER", iBinderAsBinder);
                            bundle2.putBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE", token.c);
                            resultReceiver.send(0, bundle2);
                            return;
                        }
                        return;
                    }
                    if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        callback.onAddQueueItem((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"));
                        return;
                    }
                    if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        callback.onAddQueueItem((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                        return;
                    }
                    if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        callback.onRemoveQueueItem((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"));
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        callback.LIZIZ.get();
                    } else {
                        callback.onCommand(str, bundle, resultReceiver);
                    }
                } catch (BadParcelableException unused) {
                }
            }
        };
        this.LIZIZ = callback;
    }

    @Override // X.C1CG5
    public final void LJIIJJI(Uri uri, Bundle bundle) {
        this.LIZIZ.onPlayFromUri(uri, bundle);
    }
}
