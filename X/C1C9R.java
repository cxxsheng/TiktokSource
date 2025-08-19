package X;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.app.RemoteInput;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1C9R, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C9R implements InterfaceC460120HuJ {
    public final Context LIZ;
    public final Notification.Builder LIZIZ;
    public final NotificationCompat.Builder LIZJ;
    public final RemoteViews LIZLLL;
    public final RemoteViews LJ;
    public final List<Bundle> LJFF = new ArrayList();
    public final Bundle LJI = new Bundle();
    public final int LJII;
    public final RemoteViews LJIIIIZZ;

    public final Notification LIZIZ() {
        RemoteViews remoteViewsLJIIIZ;
        Notification notificationLIZ;
        NotificationCompat.Style style = this.LIZJ.mStyle;
        if (style != null) {
            style.LIZIZ(this);
            remoteViewsLJIIIZ = style.LJIIIZ();
        } else {
            remoteViewsLJIIIZ = null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            notificationLIZ = C1C9I.LIZ(this.LIZIZ);
        } else if (i >= 24) {
            notificationLIZ = C1C9I.LIZ(this.LIZIZ);
            if (this.LJII != 0) {
                if (C1C9N.LJFF(notificationLIZ) != null && (notificationLIZ.flags & 512) != 0 && this.LJII == 2) {
                    LIZJ(notificationLIZ);
                }
                if (C1C9N.LJFF(notificationLIZ) != null && (notificationLIZ.flags & 512) == 0 && this.LJII == 1) {
                    LIZJ(notificationLIZ);
                }
            }
        } else {
            C1C9K.LIZ(this.LIZIZ, this.LJI);
            notificationLIZ = C1C9I.LIZ(this.LIZIZ);
            RemoteViews remoteViews = this.LIZLLL;
            if (remoteViews != null) {
                notificationLIZ.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.LJ;
            if (remoteViews2 != null) {
                notificationLIZ.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.LJIIIIZZ;
            if (remoteViews3 != null) {
                notificationLIZ.headsUpContentView = remoteViews3;
            }
            if (this.LJII != 0) {
                if (C1C9N.LJFF(notificationLIZ) != null && (notificationLIZ.flags & 512) != 0 && this.LJII == 2) {
                    LIZJ(notificationLIZ);
                }
                if (C1C9N.LJFF(notificationLIZ) != null && (notificationLIZ.flags & 512) == 0 && this.LJII == 1) {
                    LIZJ(notificationLIZ);
                }
            }
        }
        if (remoteViewsLJIIIZ != null) {
            notificationLIZ.contentView = remoteViewsLJIIIZ;
        } else {
            RemoteViews remoteViews4 = this.LIZJ.mContentView;
            if (remoteViews4 != null) {
                notificationLIZ.contentView = remoteViews4;
            }
        }
        if (style != null) {
            RemoteViews remoteViewsLJIIIIZZ = style.LJIIIIZZ();
            if (remoteViewsLJIIIIZZ != null) {
                notificationLIZ.bigContentView = remoteViewsLJIIIIZZ;
            }
            RemoteViews remoteViewsLJIIJ = this.LIZJ.mStyle.LJIIJ();
            if (remoteViewsLJIIJ != null) {
                notificationLIZ.headsUpContentView = remoteViewsLJIIJ;
            }
            Bundle extras = NotificationCompat.getExtras(notificationLIZ);
            if (extras != null) {
                style.LIZ(extras);
            }
        }
        return notificationLIZ;
    }

    public static void LIZJ(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults = notification.defaults & (-2) & (-3);
    }

    public final void LIZ(NotificationCompat.Action action) {
        Bundle bundle;
        IconCompat iconCompatLIZ = action.LIZ();
        Icon icon = null;
        if (iconCompatLIZ != null) {
            icon = iconCompatLIZ.toIcon();
        }
        Notification.Action.Builder builderLIZ = C1C9O.LIZ(icon, action.LJIIIIZZ, action.LJIIIZ);
        RemoteInput[] remoteInputArr = action.LIZJ;
        if (remoteInputArr != null) {
            android.app.RemoteInput[] remoteInputArr2 = new android.app.RemoteInput[remoteInputArr.length];
            for (int i = 0; i < remoteInputArr.length; i++) {
                remoteInputArr2[i] = RemoteInput.LIZ(remoteInputArr[i]);
            }
            for (android.app.RemoteInput remoteInput : remoteInputArr2) {
                C1C9N.LIZJ(builderLIZ, remoteInput);
            }
        }
        if (action.LIZ != null) {
            bundle = new Bundle(action.LIZ);
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", action.LIZLLL);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            C1C9J.LIZ(builderLIZ, action.LIZLLL);
        }
        bundle.putInt("android.support.action.semanticAction", action.LJFF);
        if (i2 >= 28) {
            C2229931C9k.LIZIZ(builderLIZ, action.LJFF);
            if (i2 >= 29) {
                C1C9M.LIZJ(builderLIZ, action.LJI);
                if (i2 >= 31) {
                    C2229961C9n.LIZ(builderLIZ, action.LJIIJ);
                }
            }
        }
        bundle.putBoolean("android.support.action.showsUserInterface", action.LJ);
        C1C9N.LIZIZ(builderLIZ, bundle);
        C1C9N.LIZ(this.LIZIZ, C1C9N.LIZLLL(builderLIZ));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1C9R(androidx.core.app.NotificationCompat.Builder r20) {
        /*
            Method dump skipped, instructions count: 1259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1C9R.<init>(androidx.core.app.NotificationCompat$Builder):void");
    }
}
