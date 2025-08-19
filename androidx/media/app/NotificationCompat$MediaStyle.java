package androidx.media.app;

import X.C1C9R;
import X.InterfaceC460120HuJ;
import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;

/* loaded from: classes43.dex */
public class NotificationCompat$MediaStyle extends NotificationCompat.Style {
    public int[] LJ;
    public MediaSessionCompat.Token LJFF;

    @Override // androidx.core.app.NotificationCompat.Style
    public final RemoteViews LJIIIIZZ() {
        return null;
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final RemoteViews LJIIIZ() {
        return null;
    }

    public NotificationCompat$MediaStyle setCancelButtonIntent(PendingIntent pendingIntent) {
        return this;
    }

    public NotificationCompat$MediaStyle setShowCancelButton(boolean z) {
        return this;
    }

    public NotificationCompat$MediaStyle setMediaSession(MediaSessionCompat.Token token) {
        this.LJFF = token;
        return this;
    }

    public NotificationCompat$MediaStyle setShowActionsInCompactView(int... iArr) {
        this.LJ = iArr;
        return this;
    }

    @Override // androidx.core.app.NotificationCompat.Style
    public final void LIZIZ(InterfaceC460120HuJ interfaceC460120HuJ) {
        Notification.Builder builder = ((C1C9R) interfaceC460120HuJ).LIZIZ;
        Notification.MediaStyle mediaStyle = new Notification.MediaStyle();
        int[] iArr = this.LJ;
        if (iArr != null) {
            mediaStyle.setShowActionsInCompactView(iArr);
        }
        MediaSessionCompat.Token token = this.LJFF;
        if (token != null) {
            mediaStyle.setMediaSession((MediaSession.Token) token.a);
        }
        builder.setStyle(mediaStyle);
    }
}
