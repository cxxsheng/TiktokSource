package androidx.core.app;

import X.C1C9P;
import X.C1C9Q;
import X.C1C9R;
import X.C1C9S;
import X.C1C9T;
import X.C1C9U;
import X.C1C9X;
import X.C1C9Y;
import X.C1C9Z;
import X.C1CA4;
import X.C1CA6;
import X.C2215221BgD;
import X.C2229851C9c;
import X.C2229871C9e;
import X.C2229881C9f;
import X.C2229901C9h;
import X.C2229981C9p;
import X.C2229991C9q;
import X.C2230001C9r;
import X.C2230051C9w;
import X.C2401271Isc;
import X.C2401281Isd;
import X.C2401291Ise;
import X.C443310HJu;
import X.C460030HuA;
import X.InterfaceC460120HuJ;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.LocusId;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.RemoteViews;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.Preconditions;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public class NotificationCompat {
    public static final String EXTRA_PEOPLE = "android.people";
    public static final int FLAG_HIGH_PRIORITY = 128;

    public static class Builder {
        public ArrayList<Action> mActions;
        public boolean mAllowSystemGeneratedContextualActions;
        public int mBadgeIcon;
        public RemoteViews mBigContentView;
        public C2401271Isc mBubbleMetadata;
        public String mCategory;
        public String mChannelId;
        public boolean mChronometerCountDown;
        public int mColor;
        public boolean mColorized;
        public boolean mColorizedSet;
        public CharSequence mContentInfo;
        public PendingIntent mContentIntent;
        public CharSequence mContentText;
        public CharSequence mContentTitle;
        public RemoteViews mContentView;
        public Context mContext;
        public Bundle mExtras;
        public int mFgsDeferBehavior;
        public PendingIntent mFullScreenIntent;
        public int mGroupAlertBehavior;
        public String mGroupKey;
        public boolean mGroupSummary;
        public RemoteViews mHeadsUpContentView;
        public ArrayList<Action> mInvisibleActions;
        public IconCompat mLargeIcon;
        public boolean mLocalOnly;
        public C443310HJu mLocusId;
        public Notification mNotification;
        public int mNumber;
        public ArrayList<String> mPeople;
        public ArrayList<C2229851C9c> mPersonList;
        public int mPriority;
        public int mProgress;
        public boolean mProgressIndeterminate;
        public int mProgressMax;
        public Notification mPublicVersion;
        public CharSequence[] mRemoteInputHistory;
        public CharSequence mSettingsText;
        public String mShortcutId;
        public boolean mShowWhen;
        public boolean mSilent;
        public Object mSmallIcon;
        public String mSortKey;
        public Style mStyle;
        public CharSequence mSubText;
        public RemoteViews mTickerView;
        public long mTimeout;
        public boolean mUseChronometer;
        public int mVisibility;

        public Builder setNotificationSilent() {
            this.mSilent = true;
            return this;
        }

        public RemoteViews getBigContentView() {
            return this.mBigContentView;
        }

        public C2401271Isc getBubbleMetadata() {
            return this.mBubbleMetadata;
        }

        public int getColor() {
            return this.mColor;
        }

        public RemoteViews getContentView() {
            return this.mContentView;
        }

        public int getForegroundServiceBehavior() {
            return this.mFgsDeferBehavior;
        }

        public RemoteViews getHeadsUpContentView() {
            return this.mHeadsUpContentView;
        }

        public int getPriority() {
            return this.mPriority;
        }

        public Builder clearActions() {
            this.mActions.clear();
            return this;
        }

        public Notification getNotification() {
            return build();
        }

        private boolean useExistingRemoteView() {
            Style style = this.mStyle;
            if (style != null && style.LJI()) {
                return false;
            }
            return true;
        }

        public Notification build() {
            return new C1C9R(this).LIZIZ();
        }

        public Builder clearPeople() {
            this.mPersonList.clear();
            this.mPeople.clear();
            return this;
        }

        public Bundle getExtras() {
            if (this.mExtras == null) {
                this.mExtras = new Bundle();
            }
            return this.mExtras;
        }

        public long getWhenIfShowing() {
            if (this.mShowWhen) {
                return this.mNotification.when;
            }
            return 0L;
        }

        public Builder clearInvisibleActions() {
            this.mInvisibleActions.clear();
            Bundle bundle = this.mExtras.getBundle("android.car.EXTENSIONS");
            if (bundle != null) {
                Bundle bundle2 = new Bundle(bundle);
                bundle2.remove("invisible_actions");
                this.mExtras.putBundle("android.car.EXTENSIONS", bundle2);
            }
            return this;
        }

        public RemoteViews createBigContentView() {
            RemoteViews remoteViewsLJIIIIZZ;
            int i = Build.VERSION.SDK_INT;
            if (this.mBigContentView != null && useExistingRemoteView()) {
                return this.mBigContentView;
            }
            C1C9R c1c9r = new C1C9R(this);
            Style style = this.mStyle;
            if (style != null && (remoteViewsLJIIIIZZ = style.LJIIIIZZ()) != null) {
                return remoteViewsLJIIIIZZ;
            }
            Notification notificationLIZIZ = c1c9r.LIZIZ();
            if (i >= 24) {
                return C460030HuA.LIZ(C460030HuA.LIZLLL(this.mContext, notificationLIZIZ));
            }
            return notificationLIZIZ.bigContentView;
        }

        public RemoteViews createContentView() {
            RemoteViews remoteViewsLJIIIZ;
            if (this.mContentView != null && useExistingRemoteView()) {
                return this.mContentView;
            }
            C1C9R c1c9r = new C1C9R(this);
            Style style = this.mStyle;
            if (style != null && (remoteViewsLJIIIZ = style.LJIIIZ()) != null) {
                return remoteViewsLJIIIZ;
            }
            Notification notificationLIZIZ = c1c9r.LIZIZ();
            if (Build.VERSION.SDK_INT >= 24) {
                return C460030HuA.LIZIZ(C460030HuA.LIZLLL(this.mContext, notificationLIZIZ));
            }
            return notificationLIZIZ.contentView;
        }

        public RemoteViews createHeadsUpContentView() {
            RemoteViews remoteViewsLJIIJ;
            int i = Build.VERSION.SDK_INT;
            if (this.mHeadsUpContentView != null && useExistingRemoteView()) {
                return this.mHeadsUpContentView;
            }
            C1C9R c1c9r = new C1C9R(this);
            Style style = this.mStyle;
            if (style != null && (remoteViewsLJIIJ = style.LJIIJ()) != null) {
                return remoteViewsLJIIJ;
            }
            Notification notificationLIZIZ = c1c9r.LIZIZ();
            if (i >= 24) {
                return C460030HuA.LIZJ(C460030HuA.LIZLLL(this.mContext, notificationLIZIZ));
            }
            return notificationLIZIZ.headsUpContentView;
        }

        public Builder extend(C1CA6 c1ca6) {
            c1ca6.LIZ();
            return this;
        }

        public Builder setAllowSystemGeneratedContextualActions(boolean z) {
            this.mAllowSystemGeneratedContextualActions = z;
            return this;
        }

        public Builder setBadgeIconType(int i) {
            this.mBadgeIcon = i;
            return this;
        }

        public Builder setBubbleMetadata(C2401271Isc c2401271Isc) {
            this.mBubbleMetadata = c2401271Isc;
            return this;
        }

        public Builder setCategory(String str) {
            this.mCategory = str;
            return this;
        }

        public Builder setChannelId(String str) {
            this.mChannelId = str;
            return this;
        }

        public Builder setColor(int i) {
            this.mColor = i;
            return this;
        }

        public Builder setContentIntent(PendingIntent pendingIntent) {
            this.mContentIntent = pendingIntent;
            return this;
        }

        public Builder setCustomBigContentView(RemoteViews remoteViews) {
            this.mBigContentView = remoteViews;
            return this;
        }

        public Builder setCustomContentView(RemoteViews remoteViews) {
            this.mContentView = remoteViews;
            return this;
        }

        public Builder setCustomHeadsUpContentView(RemoteViews remoteViews) {
            this.mHeadsUpContentView = remoteViews;
            return this;
        }

        public Builder setExtras(Bundle bundle) {
            this.mExtras = bundle;
            return this;
        }

        public Builder setForegroundServiceBehavior(int i) {
            this.mFgsDeferBehavior = i;
            return this;
        }

        public Builder setGroup(String str) {
            this.mGroupKey = str;
            return this;
        }

        public Builder setGroupAlertBehavior(int i) {
            this.mGroupAlertBehavior = i;
            return this;
        }

        public Builder setGroupSummary(boolean z) {
            this.mGroupSummary = z;
            return this;
        }

        public Builder setLocalOnly(boolean z) {
            this.mLocalOnly = z;
            return this;
        }

        public Builder setLocusId(C443310HJu c443310HJu) {
            this.mLocusId = c443310HJu;
            return this;
        }

        public Builder setNumber(int i) {
            this.mNumber = i;
            return this;
        }

        public Builder setPriority(int i) {
            this.mPriority = i;
            return this;
        }

        public Builder setPublicVersion(Notification notification) {
            this.mPublicVersion = notification;
            return this;
        }

        public Builder setRemoteInputHistory(CharSequence[] charSequenceArr) {
            this.mRemoteInputHistory = charSequenceArr;
            return this;
        }

        public Builder setShortcutId(String str) {
            this.mShortcutId = str;
            return this;
        }

        public Builder setShowWhen(boolean z) {
            this.mShowWhen = z;
            return this;
        }

        public Builder setSilent(boolean z) {
            this.mSilent = z;
            return this;
        }

        public Builder setSortKey(String str) {
            this.mSortKey = str;
            return this;
        }

        public Builder setTimeoutAfter(long j) {
            this.mTimeout = j;
            return this;
        }

        public Builder setUsesChronometer(boolean z) {
            this.mUseChronometer = z;
            return this;
        }

        public Builder setVisibility(int i) {
            this.mVisibility = i;
            return this;
        }

        public Builder(Context context) {
            this(context, (String) null);
        }

        public Builder addAction(Action action) {
            if (action != null) {
                this.mActions.add(action);
            }
            return this;
        }

        public Builder addInvisibleAction(Action action) {
            if (action != null) {
                this.mInvisibleActions.add(action);
            }
            return this;
        }

        public Builder addPerson(C2229851C9c c2229851C9c) {
            if (c2229851C9c != null) {
                this.mPersonList.add(c2229851C9c);
            }
            return this;
        }

        public Builder setAutoCancel(boolean z) {
            setFlag(16, z);
            return this;
        }

        public Builder setColorized(boolean z) {
            this.mColorized = z;
            this.mColorizedSet = true;
            return this;
        }

        public Builder setContent(RemoteViews remoteViews) {
            this.mNotification.contentView = remoteViews;
            return this;
        }

        public Builder setContentInfo(CharSequence charSequence) {
            this.mContentInfo = limitCharSequenceLength(charSequence);
            return this;
        }

        public Builder setContentText(CharSequence charSequence) {
            this.mContentText = limitCharSequenceLength(charSequence);
            return this;
        }

        public Builder setContentTitle(CharSequence charSequence) {
            this.mContentTitle = limitCharSequenceLength(charSequence);
            return this;
        }

        public Builder setDeleteIntent(PendingIntent pendingIntent) {
            this.mNotification.deleteIntent = pendingIntent;
            return this;
        }

        public Builder setOngoing(boolean z) {
            setFlag(2, z);
            return this;
        }

        public Builder setOnlyAlertOnce(boolean z) {
            setFlag(8, z);
            return this;
        }

        public Builder setSettingsText(CharSequence charSequence) {
            this.mSettingsText = limitCharSequenceLength(charSequence);
            return this;
        }

        public Builder setSmallIcon(int i) {
            this.mNotification.icon = i;
            return this;
        }

        public Builder setSubText(CharSequence charSequence) {
            this.mSubText = limitCharSequenceLength(charSequence);
            return this;
        }

        public Builder setVibrate(long[] jArr) {
            this.mNotification.vibrate = jArr;
            return this;
        }

        public Builder setWhen(long j) {
            this.mNotification.when = j;
            return this;
        }

        public Builder addPerson(String str) {
            if (str != null && !str.isEmpty()) {
                this.mPeople.add(str);
            }
            return this;
        }

        public Builder setChronometerCountDown(boolean z) {
            this.mChronometerCountDown = z;
            getExtras().putBoolean("android.chronometerCountDown", z);
            return this;
        }

        public Builder setDefaults(int i) {
            Notification notification = this.mNotification;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public Builder setLargeIcon(Icon icon) {
            IconCompat iconCompatCreateFromIcon;
            if (icon == null) {
                iconCompatCreateFromIcon = null;
            } else {
                iconCompatCreateFromIcon = IconCompat.createFromIcon(icon);
            }
            this.mLargeIcon = iconCompatCreateFromIcon;
            return this;
        }

        public Builder setTicker(CharSequence charSequence) {
            this.mNotification.tickerText = limitCharSequenceLength(charSequence);
            return this;
        }

        public static CharSequence limitCharSequenceLength(CharSequence charSequence) {
            if (charSequence != null && charSequence.length() > 5120) {
                return charSequence.subSequence(0, 5120);
            }
            return charSequence;
        }

        public Builder addExtras(Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.mExtras;
                if (bundle2 == null) {
                    this.mExtras = new Bundle(bundle);
                } else {
                    bundle2.putAll(bundle);
                    return this;
                }
            }
            return this;
        }

        public Builder setLargeIcon(Bitmap bitmap) {
            IconCompat iconCompatCreateWithBitmap;
            if (bitmap == null) {
                iconCompatCreateWithBitmap = null;
            } else {
                iconCompatCreateWithBitmap = IconCompat.createWithBitmap(NotificationCompat.reduceLargeIconSize(this.mContext, bitmap));
            }
            this.mLargeIcon = iconCompatCreateWithBitmap;
            return this;
        }

        public Builder setSmallIcon(IconCompat iconCompat) {
            this.mSmallIcon = iconCompat.toIcon(this.mContext);
            return this;
        }

        public Builder setStyle(Style style) {
            if (this.mStyle != style) {
                this.mStyle = style;
                if (style != null && style.LIZ != this) {
                    style.LIZ = this;
                    setStyle(style);
                }
            }
            return this;
        }

        public Builder setShortcutInfo(ShortcutInfoCompat shortcutInfoCompat) {
            if (shortcutInfoCompat == null) {
                return this;
            }
            this.mShortcutId = shortcutInfoCompat.getId();
            if (this.mLocusId == null) {
                if (shortcutInfoCompat.getLocusId() != null) {
                    this.mLocusId = shortcutInfoCompat.getLocusId();
                } else if (shortcutInfoCompat.getId() != null) {
                    this.mLocusId = new C443310HJu(shortcutInfoCompat.getId());
                }
            }
            if (this.mContentTitle == null) {
                setContentTitle(shortcutInfoCompat.getShortLabel());
            }
            return this;
        }

        public Builder setSound(Uri uri) {
            Notification notification = this.mNotification;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderLJ = C2215221BgD.LJ(C2215221BgD.LIZJ(C2215221BgD.LIZIZ(), 4), 5);
            this.mNotification.audioAttributes = C2215221BgD.LIZ(builderLJ);
            return this;
        }

        public Builder setFullScreenIntent(PendingIntent pendingIntent, boolean z) {
            this.mFullScreenIntent = pendingIntent;
            setFlag(128, z);
            return this;
        }

        public Builder setSmallIcon(int i, int i2) {
            Notification notification = this.mNotification;
            notification.icon = i;
            notification.iconLevel = i2;
            return this;
        }

        private void setFlag(int i, boolean z) {
            if (z) {
                Notification notification = this.mNotification;
                notification.flags = i | notification.flags;
            } else {
                Notification notification2 = this.mNotification;
                notification2.flags = (~i) & notification2.flags;
            }
        }

        public Builder setSound(Uri uri, int i) {
            Notification notification = this.mNotification;
            notification.sound = uri;
            notification.audioStreamType = i;
            AudioAttributes.Builder builderLIZLLL = C2215221BgD.LIZLLL(C2215221BgD.LIZJ(C2215221BgD.LIZIZ(), 4), i);
            this.mNotification.audioAttributes = C2215221BgD.LIZ(builderLIZLLL);
            return this;
        }

        public Builder setTicker(CharSequence charSequence, RemoteViews remoteViews) {
            this.mNotification.tickerText = limitCharSequenceLength(charSequence);
            this.mTickerView = remoteViews;
            return this;
        }

        public Builder(Context context, String str) {
            this.mActions = new ArrayList<>();
            this.mPersonList = new ArrayList<>();
            this.mInvisibleActions = new ArrayList<>();
            this.mShowWhen = true;
            this.mLocalOnly = false;
            this.mColor = 0;
            this.mVisibility = 0;
            this.mBadgeIcon = 0;
            this.mGroupAlertBehavior = 0;
            this.mFgsDeferBehavior = 0;
            Notification notification = new Notification();
            this.mNotification = notification;
            this.mContext = context;
            this.mChannelId = str;
            notification.when = System.currentTimeMillis();
            this.mNotification.audioStreamType = -1;
            this.mPriority = 0;
            this.mPeople = new ArrayList<>();
            this.mAllowSystemGeneratedContextualActions = true;
        }

        public static Bundle getExtrasWithoutDuplicateData(Notification notification, Style style) {
            if (notification.extras == null) {
                return null;
            }
            Bundle bundle = new Bundle(notification.extras);
            bundle.remove("android.title");
            bundle.remove("android.text");
            bundle.remove("android.infoText");
            bundle.remove("android.subText");
            bundle.remove("android.intent.extra.CHANNEL_ID");
            bundle.remove("android.intent.extra.CHANNEL_GROUP_ID");
            bundle.remove("android.showWhen");
            bundle.remove("android.progress");
            bundle.remove("android.progressMax");
            bundle.remove("android.progressIndeterminate");
            bundle.remove("android.chronometerCountDown");
            bundle.remove("android.colorized");
            bundle.remove("android.people.list");
            bundle.remove(NotificationCompat.EXTRA_PEOPLE);
            bundle.remove("android.support.sortKey");
            bundle.remove("android.support.groupKey");
            bundle.remove("android.support.isGroupSummary");
            bundle.remove("android.support.localOnly");
            bundle.remove("android.support.actionExtras");
            Bundle bundle2 = bundle.getBundle("android.car.EXTENSIONS");
            if (bundle2 != null) {
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.remove("invisible_actions");
                bundle.putBundle("android.car.EXTENSIONS", bundle3);
            }
            if (style != null) {
                style.LIZLLL(bundle);
            }
            return bundle;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Builder(android.content.Context r25, android.app.Notification r26) {
            /*
                Method dump skipped, instructions count: 1064
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.Builder.<init>(android.content.Context, android.app.Notification):void");
        }

        public Builder setProgress(int i, int i2, boolean z) {
            this.mProgressMax = i;
            this.mProgress = i2;
            this.mProgressIndeterminate = z;
            return this;
        }

        public Builder addAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.mActions.add(new Action(i, charSequence, pendingIntent));
            return this;
        }

        public Builder addInvisibleAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.mInvisibleActions.add(new Action(i, charSequence, pendingIntent));
            return this;
        }

        public Builder setLights(int i, int i2, int i3) {
            int i4;
            Notification notification = this.mNotification;
            notification.ledARGB = i;
            notification.ledOnMS = i2;
            notification.ledOffMS = i3;
            if (i2 != 0 && i3 != 0) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            notification.flags = i4 | (notification.flags & (-2));
            return this;
        }
    }

    public static class Action {
        public final Bundle LIZ;
        public IconCompat LIZIZ;
        public final RemoteInput[] LIZJ;
        public final boolean LIZLLL;
        public final boolean LJ;
        public final int LJFF;
        public final boolean LJI;
        public final int LJII;
        public final CharSequence LJIIIIZZ;
        public final PendingIntent LJIIIZ;
        public final boolean LJIIJ;

        public final IconCompat LIZ() {
            int i;
            if (this.LIZIZ == null && (i = this.LJII) != 0) {
                this.LIZIZ = IconCompat.createWithResource(null, "", i);
            }
            return this.LIZIZ;
        }

        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.createWithResource(null, "", i) : null, charSequence, pendingIntent, new Bundle(), (RemoteInput[]) null, (RemoteInput[]) null, true, 0, true, false, false);
        }

        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z, int i2, boolean z2, boolean z3, boolean z4) {
            this(i != 0 ? IconCompat.createWithResource(null, "", i) : null, charSequence, pendingIntent, bundle, remoteInputArr, remoteInputArr2, z, i2, z2, z3, z4);
        }

        public Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
            this.LJ = true;
            this.LIZIZ = iconCompat;
            if (iconCompat != null && iconCompat.getType() == 2) {
                this.LJII = iconCompat.getResId();
            }
            this.LJIIIIZZ = Builder.limitCharSequenceLength(charSequence);
            this.LJIIIZ = pendingIntent;
            this.LIZ = bundle == null ? new Bundle() : bundle;
            this.LIZJ = remoteInputArr;
            this.LIZLLL = z;
            this.LJFF = i;
            this.LJ = z2;
            this.LJI = z3;
            this.LJIIJ = z4;
        }
    }

    public static class DecoratedCustomViewStyle extends Style {
        @Override // androidx.core.app.NotificationCompat.Style
        public final boolean LJI() {
            return true;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public final String LJII() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public final RemoteViews LJIIIIZZ() {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews bigContentView = this.LIZ.getBigContentView();
            if (bigContentView == null && (bigContentView = this.LIZ.getContentView()) == null) {
                return null;
            }
            return LJIIL(bigContentView, true);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public final RemoteViews LJIIIZ() {
            if (Build.VERSION.SDK_INT >= 24 || this.LIZ.getContentView() == null) {
                return null;
            }
            return LJIIL(this.LIZ.getContentView(), false);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public final RemoteViews LJIIJ() {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews headsUpContentView = this.LIZ.getHeadsUpContentView();
            if (headsUpContentView != null) {
                return LJIIL(headsUpContentView, true);
            }
            this.LIZ.getContentView();
            return null;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public final void LIZIZ(InterfaceC460120HuJ interfaceC460120HuJ) {
            if (Build.VERSION.SDK_INT >= 24) {
                C2229991C9q.LIZ(((C1C9R) interfaceC460120HuJ).LIZIZ, C1CA4.LIZ());
            }
        }

        public final RemoteViews LJIIL(RemoteViews remoteViews, boolean z) throws Resources.NotFoundException {
            ArrayList arrayList;
            int i;
            int iMin;
            boolean z2;
            int i2;
            boolean z3 = true;
            RemoteViews remoteViewsLIZJ = LIZJ(R.layout.__res_0x7f0d2714, true, false);
            remoteViewsLIZJ.removeAllViews(R.id.u8);
            ArrayList<Action> arrayList2 = this.LIZ.mActions;
            if (arrayList2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                Iterator<Action> it = arrayList2.iterator();
                while (it.hasNext()) {
                    Action next = it.next();
                    if (!next.LJI) {
                        arrayList.add(next);
                    }
                }
            }
            if (z && arrayList != null && (iMin = Math.min(arrayList.size(), 3)) > 0) {
                int i3 = 0;
                do {
                    Action action = (Action) arrayList.get(i3);
                    if (action.LJIIIZ == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    String packageName = this.LIZ.mContext.getPackageName();
                    if (z2) {
                        i2 = R.layout.__res_0x7f0d0048;
                    } else {
                        i2 = R.layout.__res_0x7f0d0047;
                    }
                    RemoteViews remoteViews2 = new RemoteViews(packageName, i2);
                    IconCompat iconCompatLIZ = action.LIZ();
                    if (iconCompatLIZ != null) {
                        remoteViews2.setImageViewBitmap(R.id.b, LJ(iconCompatLIZ, R.color.__res_0x7f061518, 0));
                    }
                    remoteViews2.setTextViewText(R.id.d, action.LJIIIIZZ);
                    if (!z2) {
                        remoteViews2.setOnClickPendingIntent(R.id.ej, action.LJIIIZ);
                    }
                    C2230051C9w.LIZ(remoteViews2, R.id.ej, action.LJIIIIZZ);
                    remoteViewsLIZJ.addView(R.id.u8, remoteViews2);
                    i3++;
                } while (i3 < iMin);
            } else {
                z3 = false;
            }
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            remoteViewsLIZJ.setViewVisibility(R.id.u8, i);
            remoteViewsLIZJ.setViewVisibility(R.id.tl, i);
            remoteViewsLIZJ.setViewVisibility(R.id.title, 8);
            remoteViewsLIZJ.setViewVisibility(R.id.z_0_res_0x7f0aab62, 8);
            remoteViewsLIZJ.setViewVisibility(R.id.text, 8);
            remoteViewsLIZJ.removeAllViews(R.id.sd__res_0x7f0a799e);
            remoteViewsLIZJ.addView(R.id.sd__res_0x7f0a799e, remoteViews.clone());
            remoteViewsLIZJ.setViewVisibility(R.id.sd__res_0x7f0a799e, 0);
            Resources resources = this.LIZ.mContext.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f0708be);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f0708bf);
            float f = resources.getConfiguration().fontScale;
            if (f < 1.0f) {
                f = 1.0f;
            } else if (f > 1.3f) {
                f = 1.3f;
            }
            float f2 = (f - 1.0f) / 0.29999995f;
            C2230001C9r.LIZIZ(remoteViewsLIZJ, R.id.sd__res_0x7f0a799f, 0, Math.round(((1.0f - f2) * dimensionPixelSize) + (f2 * dimensionPixelSize2)), 0, 0);
            return remoteViewsLIZJ;
        }
    }

    public static String getCategory(Notification notification) {
        return notification.category;
    }

    public static int getColor(Notification notification) {
        return notification.color;
    }

    public static Bundle getExtras(Notification notification) {
        return notification.extras;
    }

    public static Notification getPublicVersion(Notification notification) {
        return notification.publicVersion;
    }

    public static int getVisibility(Notification notification) {
        return notification.visibility;
    }

    public static int getActionCount(Notification notification) {
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null) {
            return actionArr.length;
        }
        return 0;
    }

    public static String getGroup(Notification notification) {
        return C1C9U.LJ(notification);
    }

    public static String getSortKey(Notification notification) {
        return C1C9U.LJIIIIZZ(notification);
    }

    public static abstract class Style {
        public Builder LIZ;
        public CharSequence LIZIZ;
        public CharSequence LIZJ;
        public boolean LIZLLL;

        public void LIZIZ(InterfaceC460120HuJ interfaceC460120HuJ) {
        }

        public boolean LJI() {
            return this instanceof CallStyle;
        }

        public String LJII() {
            return null;
        }

        public RemoteViews LJIIIIZZ() {
            return null;
        }

        public RemoteViews LJIIIZ() {
            return null;
        }

        public RemoteViews LJIIJ() {
            return null;
        }

        public void LIZLLL(Bundle bundle) {
            bundle.remove("android.summaryText");
            bundle.remove("android.title.big");
            bundle.remove("androidx.core.app.extra.COMPAT_TEMPLATE");
        }

        public void LIZ(Bundle bundle) {
            if (this.LIZLLL) {
                bundle.putCharSequence("android.summaryText", this.LIZJ);
            }
            CharSequence charSequence = this.LIZIZ;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strLJII = LJII();
            if (strLJII != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strLJII);
            }
        }

        public void LJIIJJI(Bundle bundle) {
            if (bundle.containsKey("android.summaryText")) {
                this.LIZJ = bundle.getCharSequence("android.summaryText");
                this.LIZLLL = true;
            }
            this.LIZIZ = bundle.getCharSequence("android.title.big");
        }

        public final Bitmap LJ(IconCompat iconCompat, int i, int i2) {
            int intrinsicWidth;
            Drawable drawableLoadDrawable = iconCompat.loadDrawable(this.LIZ.mContext);
            if (i2 == 0) {
                intrinsicWidth = drawableLoadDrawable.getIntrinsicWidth();
                i2 = drawableLoadDrawable.getIntrinsicHeight();
            } else {
                intrinsicWidth = i2;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
            drawableLoadDrawable.setBounds(0, 0, intrinsicWidth, i2);
            if (i != 0) {
                drawableLoadDrawable.mutate().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            drawableLoadDrawable.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x012b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final android.widget.RemoteViews LIZJ(int r19, boolean r20, boolean r21) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 418
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.Style.LIZJ(int, boolean, boolean):android.widget.RemoteViews");
        }

        public final Bitmap LJFF(int i, int i2, int i3, int i4) {
            if (i4 == 0) {
                i4 = 0;
            }
            Bitmap bitmapLJ = LJ(IconCompat.createWithResource(this.LIZ.mContext, R.drawable.__res_0x7f084ab4), i4, i2);
            Canvas canvas = new Canvas(bitmapLJ);
            Drawable drawableMutate = this.LIZ.mContext.getResources().getDrawable(i).mutate();
            drawableMutate.setFilterBitmap(true);
            int i5 = (i2 - i3) / 2;
            int i6 = i3 + i5;
            drawableMutate.setBounds(i5, i5, i6, i6);
            drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            drawableMutate.draw(canvas);
            return bitmapLJ;
        }
    }

    public static boolean getAllowSystemGeneratedContextualActions(Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return C1C9Y.LIZ(notification);
        }
        return false;
    }

    public static boolean getAutoCancel(Notification notification) {
        if ((notification.flags & 16) != 0) {
            return true;
        }
        return false;
    }

    public static int getBadgeIconType(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1C9Z.LIZ(notification);
        }
        return 0;
    }

    public static String getChannelId(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1C9Z.LIZIZ(notification);
        }
        return null;
    }

    public static CharSequence getContentInfo(Notification notification) {
        return notification.extras.getCharSequence("android.infoText");
    }

    public static CharSequence getContentText(Notification notification) {
        return notification.extras.getCharSequence("android.text");
    }

    public static CharSequence getContentTitle(Notification notification) {
        return notification.extras.getCharSequence("android.title");
    }

    public static int getGroupAlertBehavior(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1C9Z.LIZJ(notification);
        }
        return 0;
    }

    public static boolean getHighPriority(Notification notification) {
        if ((notification.flags & 128) != 0) {
            return true;
        }
        return false;
    }

    public static boolean getLocalOnly(Notification notification) {
        if ((notification.flags & 256) != 0) {
            return true;
        }
        return false;
    }

    public static boolean getOngoing(Notification notification) {
        if ((notification.flags & 2) != 0) {
            return true;
        }
        return false;
    }

    public static boolean getOnlyAlertOnce(Notification notification) {
        if ((notification.flags & 8) != 0) {
            return true;
        }
        return false;
    }

    public static CharSequence getSettingsText(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1C9Z.LIZLLL(notification);
        }
        return null;
    }

    public static String getShortcutId(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1C9Z.LJ(notification);
        }
        return null;
    }

    public static boolean getShowWhen(Notification notification) {
        return notification.extras.getBoolean("android.showWhen");
    }

    public static CharSequence getSubText(Notification notification) {
        return notification.extras.getCharSequence("android.subText");
    }

    public static long getTimeoutAfter(Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1C9Z.LJFF(notification);
        }
        return 0L;
    }

    public static boolean getUsesChronometer(Notification notification) {
        return notification.extras.getBoolean("android.showChronometer");
    }

    public static boolean isGroupSummary(Notification notification) {
        if ((notification.flags & 512) != 0) {
            return true;
        }
        return false;
    }

    public static C2401271Isc getBubbleMetadata(Notification notification) {
        Notification.BubbleMetadata bubbleMetadataLIZIZ;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || (bubbleMetadataLIZIZ = C1C9Y.LIZIZ(notification)) == null) {
            return null;
        }
        if (i >= 30) {
            return C2401281Isd.LIZ(bubbleMetadataLIZIZ);
        }
        return C2401291Ise.LIZ(bubbleMetadataLIZIZ);
    }

    public static C443310HJu getLocusId(Notification notification) {
        LocusId locusIdLIZLLL;
        if (Build.VERSION.SDK_INT >= 29 && (locusIdLIZLLL = C1C9Y.LIZLLL(notification)) != null) {
            Preconditions.checkNotNull(locusIdLIZLLL, "locusId cannot be null");
            String id = locusIdLIZLLL.getId();
            if (!TextUtils.isEmpty(id)) {
                return new C443310HJu(id);
            }
            throw new IllegalArgumentException("id cannot be empty");
        }
        return null;
    }

    public static class CallStyle extends Style {
        public int LJ;
        public C2229851C9c LJFF;
        public PendingIntent LJI;
        public PendingIntent LJII;
        public PendingIntent LJIIIIZZ;
        public boolean LJIIIZ;
        public Integer LJIIJ;
        public Integer LJIIJJI;
        public IconCompat LJIIL;
        public CharSequence LJIILIIL;

        @Override // androidx.core.app.NotificationCompat.Style
        public final String LJII() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public final void LIZ(Bundle bundle) {
            super.LIZ(bundle);
            bundle.putInt("android.callType", this.LJ);
            bundle.putBoolean("android.callIsVideo", this.LJIIIZ);
            C2229851C9c c2229851C9c = this.LJFF;
            if (c2229851C9c != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    Person personLIZIZ = C2229871C9e.LIZIZ(c2229851C9c);
                    C2229901C9h.LIZIZ(personLIZIZ);
                    bundle.putParcelable("android.callPerson", personLIZIZ);
                } else {
                    bundle.putParcelable("android.callPersonCompat", c2229851C9c.LIZIZ());
                }
            }
            IconCompat iconCompat = this.LJIIL;
            if (iconCompat != null) {
                Icon icon = iconCompat.toIcon(this.LIZ.mContext);
                C1C9P.LIZ(icon);
                bundle.putParcelable("android.verificationIcon", icon);
            }
            bundle.putCharSequence("android.verificationText", this.LJIILIIL);
            bundle.putParcelable("android.answerIntent", this.LJI);
            bundle.putParcelable("android.declineIntent", this.LJII);
            bundle.putParcelable("android.hangUpIntent", this.LJIIIIZZ);
            Integer num = this.LJIIJ;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.LJIIJJI;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public final void LJIIJJI(Bundle bundle) {
            Integer numValueOf;
            super.LJIIJJI(bundle);
            this.LJ = bundle.getInt("android.callType");
            this.LJIIIZ = bundle.getBoolean("android.callIsVideo");
            if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
                this.LJFF = C2229871C9e.LIZ((Person) bundle.getParcelable("android.callPerson"));
            } else if (bundle.containsKey("android.callPersonCompat")) {
                this.LJFF = C2229851C9c.LIZ(bundle.getBundle("android.callPersonCompat"));
            }
            if (bundle.containsKey("android.verificationIcon")) {
                this.LJIIL = IconCompat.createFromIcon((Icon) bundle.getParcelable("android.verificationIcon"));
            } else if (bundle.containsKey("android.verificationIconCompat")) {
                this.LJIIL = IconCompat.createFromBundle(bundle.getBundle("android.verificationIconCompat"));
            }
            this.LJIILIIL = bundle.getCharSequence("android.verificationText");
            this.LJI = (PendingIntent) bundle.getParcelable("android.answerIntent");
            this.LJII = (PendingIntent) bundle.getParcelable("android.declineIntent");
            this.LJIIIIZZ = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
            Integer numValueOf2 = null;
            if (bundle.containsKey("android.answerColor")) {
                numValueOf = Integer.valueOf(bundle.getInt("android.answerColor"));
            } else {
                numValueOf = null;
            }
            this.LJIIJ = numValueOf;
            if (bundle.containsKey("android.declineColor")) {
                numValueOf2 = Integer.valueOf(bundle.getInt("android.declineColor"));
            }
            this.LJIIJJI = numValueOf2;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        public final void LIZIZ(InterfaceC460120HuJ interfaceC460120HuJ) throws Resources.NotFoundException {
            CharSequence charSequence;
            CharSequence charSequence2;
            Notification.CallStyle callStyleLIZ;
            int i = Build.VERSION.SDK_INT;
            String string = null;
            if (i >= 31) {
                int i2 = this.LJ;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            C2229851C9c c2229851C9c = this.LJFF;
                            c2229851C9c.getClass();
                            callStyleLIZ = C1C9X.LIZJ(C2229871C9e.LIZIZ(c2229851C9c), this.LJIIIIZZ, this.LJI);
                        } else {
                            return;
                        }
                    } else {
                        C2229851C9c c2229851C9c2 = this.LJFF;
                        c2229851C9c2.getClass();
                        callStyleLIZ = C1C9X.LIZIZ(C2229871C9e.LIZIZ(c2229851C9c2), this.LJIIIIZZ);
                    }
                } else {
                    C2229851C9c c2229851C9c3 = this.LJFF;
                    c2229851C9c3.getClass();
                    callStyleLIZ = C1C9X.LIZ(C2229871C9e.LIZIZ(c2229851C9c3), this.LJII, this.LJI);
                }
                if (callStyleLIZ != null) {
                    C2229981C9p.LIZ(callStyleLIZ, ((C1C9R) interfaceC460120HuJ).LIZIZ);
                    Integer num = this.LJIIJ;
                    if (num != null) {
                        C1C9X.LIZLLL(callStyleLIZ, num.intValue());
                    }
                    Integer num2 = this.LJIIJJI;
                    if (num2 != null) {
                        C1C9X.LJFF(callStyleLIZ, num2.intValue());
                    }
                    C1C9X.LJIIIIZZ(callStyleLIZ, this.LJIILIIL);
                    IconCompat iconCompat = this.LJIIL;
                    if (iconCompat != null) {
                        C1C9X.LJII(callStyleLIZ, iconCompat.toIcon(this.LIZ.mContext));
                    }
                    C1C9X.LJI(callStyleLIZ, this.LJIIIZ);
                    return;
                }
                return;
            }
            Notification.Builder builder = ((C1C9R) interfaceC460120HuJ).LIZIZ;
            C2229851C9c c2229851C9c4 = this.LJFF;
            if (c2229851C9c4 != null) {
                charSequence = c2229851C9c4.LIZ;
            } else {
                charSequence = null;
            }
            builder.setContentTitle(charSequence);
            Bundle bundle = this.LIZ.mExtras;
            if (bundle == null || !bundle.containsKey("android.text") || (charSequence2 = this.LIZ.mExtras.getCharSequence("android.text")) == null) {
                int i3 = this.LJ;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            string = this.LIZ.mContext.getResources().getString(R.string.__res_0x7f110f56);
                        }
                    } else {
                        string = this.LIZ.mContext.getResources().getString(R.string.__res_0x7f110f55);
                    }
                } else {
                    string = this.LIZ.mContext.getResources().getString(R.string.__res_0x7f110f54);
                }
                charSequence2 = string;
            }
            builder.setContentText(charSequence2);
            C2229851C9c c2229851C9c5 = this.LJFF;
            if (c2229851C9c5 != null) {
                IconCompat iconCompat2 = c2229851C9c5.LIZIZ;
                if (iconCompat2 != null) {
                    C1C9P.LIZJ(builder, iconCompat2.toIcon(this.LIZ.mContext));
                }
                if (i >= 28) {
                    C2229851C9c c2229851C9c6 = this.LJFF;
                    c2229851C9c6.getClass();
                    C2229901C9h.LIZ(builder, C2229871C9e.LIZIZ(c2229851C9c6));
                } else {
                    C1C9Q.LIZ(builder, this.LJFF.LIZJ);
                }
            }
            C1C9Q.LIZIZ(builder, "call");
        }

        public final Action LJIIL(int i, int i2, Integer num, int i3, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.mContext, i3));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.LIZ.mContext.getResources().getString(i2));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            Action actionLIZ = new C1C9S(IconCompat.createWithResource(this.LIZ.mContext, i), spannableStringBuilder, pendingIntent).LIZ();
            actionLIZ.LIZ.putBoolean("key_action_priority", true);
            return actionLIZ;
        }
    }

    public static List<C2229851C9c> getPeople(Notification notification) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 28) {
            ArrayList parcelableArrayList = notification.extras.getParcelableArrayList("android.people.list");
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    arrayList.add(C2229871C9e.LIZ((Person) it.next()));
                }
            }
        } else {
            String[] stringArray = notification.extras.getStringArray(EXTRA_PEOPLE);
            if (stringArray != null && stringArray.length != 0) {
                for (String str : stringArray) {
                    C2229881C9f c2229881C9f = new C2229881C9f();
                    c2229881C9f.LIZJ = str;
                    arrayList.add(new C2229851C9c(c2229881C9f));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.core.app.NotificationCompat.Action getActionCompatFromAction(android.app.Notification.Action r24) {
        /*
            r0 = r24
            android.app.RemoteInput[] r5 = X.C1C9U.LJI(r0)
            r2 = 29
            r7 = 0
            r12 = 0
            if (r5 != 0) goto L76
            r6 = r7
        Ld:
            int r4 = android.os.Build.VERSION.SDK_INT
            r1 = 24
            java.lang.String r3 = "android.support.allowGeneratedReplies"
            r5 = 1
            if (r4 < r1) goto L6d
            android.os.Bundle r1 = X.C1C9U.LIZJ(r0)
            boolean r1 = r1.getBoolean(r3)
            if (r1 != 0) goto L6b
            boolean r1 = X.C2230081C9z.LIZ(r0)
            if (r1 != 0) goto L6b
            r8 = 0
        L27:
            android.os.Bundle r3 = X.C1C9U.LIZJ(r0)
            java.lang.String r1 = "android.support.action.showsUserInterface"
            boolean r10 = r3.getBoolean(r1, r5)
            r1 = 28
            if (r4 < r1) goto L5f
            int r9 = X.C1CA1.LIZ(r0)
            if (r4 < r2) goto L69
            boolean r11 = X.C1C9Y.LJ(r0)
            r1 = 31
            if (r4 < r1) goto L47
            boolean r12 = X.C1CA3.LIZ(r0)
        L47:
            android.graphics.drawable.Icon r1 = X.C2230031C9u.LIZ(r0)
            if (r1 != 0) goto Laa
            int r2 = r0.icon
            if (r2 == 0) goto Laa
            androidx.core.app.NotificationCompat$Action r1 = new androidx.core.app.NotificationCompat$Action
            java.lang.CharSequence r3 = r0.title
            android.app.PendingIntent r4 = r0.actionIntent
            android.os.Bundle r5 = X.C1C9U.LIZJ(r0)
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r1
        L5f:
            android.os.Bundle r2 = X.C1C9U.LIZJ(r0)
            java.lang.String r1 = "android.support.action.semanticAction"
            int r9 = r2.getInt(r1, r12)
        L69:
            r11 = 0
            goto L47
        L6b:
            r8 = 1
            goto L27
        L6d:
            android.os.Bundle r1 = X.C1C9U.LIZJ(r0)
            boolean r8 = r1.getBoolean(r3)
            goto L27
        L76:
            int r1 = r5.length
            androidx.core.app.RemoteInput[] r6 = new androidx.core.app.RemoteInput[r1]
            r4 = 0
        L7a:
            int r1 = r5.length
            if (r4 >= r1) goto Ld
            r3 = r5[r4]
            androidx.core.app.RemoteInput r13 = new androidx.core.app.RemoteInput
            java.lang.String r14 = X.C1C9U.LJII(r3)
            java.lang.CharSequence r15 = X.C1C9U.LJFF(r3)
            java.lang.CharSequence[] r16 = X.C1C9U.LIZIZ(r3)
            boolean r17 = X.C1C9U.LIZ(r3)
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 < r2) goto La7
            int r18 = X.C1C9Y.LIZJ(r3)
        L99:
            android.os.Bundle r19 = X.C1C9U.LIZLLL(r3)
            r20 = r7
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            r6[r4] = r13
            int r4 = r4 + 1
            goto L7a
        La7:
            r18 = 0
            goto L99
        Laa:
            android.graphics.drawable.Icon r1 = X.C2230031C9u.LIZ(r0)
            if (r1 == 0) goto Lb8
            android.graphics.drawable.Icon r1 = X.C2230031C9u.LIZ(r0)
            androidx.core.graphics.drawable.IconCompat r7 = androidx.core.graphics.drawable.IconCompat.createFromIconOrNullIfZeroResId(r1)
        Lb8:
            androidx.core.app.NotificationCompat$Action r13 = new androidx.core.app.NotificationCompat$Action
            java.lang.CharSequence r15 = r0.title
            android.app.PendingIntent r1 = r0.actionIntent
            android.os.Bundle r17 = X.C1C9U.LIZJ(r0)
            r19 = 0
            r14 = r7
            r18 = r6
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r12
            r16 = r1
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NotificationCompat.getActionCompatFromAction(android.app.Notification$Action):androidx.core.app.NotificationCompat$Action");
    }

    public static List<Action> getInvisibleActions(Notification notification) {
        Bundle bundle;
        boolean z;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (bundle2 != null && (bundle = bundle2.getBundle("invisible_actions")) != null) {
            for (int i = 0; i < bundle.size(); i++) {
                Bundle bundle3 = bundle.getBundle(Integer.toString(i));
                Bundle bundle4 = bundle3.getBundle("extras");
                if (bundle4 != null) {
                    z = bundle4.getBoolean("android.support.allowGeneratedReplies", false);
                } else {
                    z = false;
                }
                arrayList.add(new Action(bundle3.getInt("icon"), bundle3.getCharSequence(MiPushMessage.KEY_TITLE), (PendingIntent) bundle3.getParcelable("actionIntent"), bundle3.getBundle("extras"), C1C9T.LIZ(C1C9T.LIZIZ(bundle3, "remoteInputs")), C1C9T.LIZ(C1C9T.LIZIZ(bundle3, "dataOnlyRemoteInputs")), z, bundle3.getInt("semanticAction"), bundle3.getBoolean("showsUserInterface"), false, false));
            }
        }
        return arrayList;
    }

    public static Action getAction(Notification notification, int i) {
        return getActionCompatFromAction(notification.actions[i]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Notification[] getNotificationArrayFromBundle(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if (!(parcelableArray instanceof Notification[]) && parcelableArray != null) {
            Notification[] notificationArr = new Notification[parcelableArray.length];
            for (int i = 0; i < parcelableArray.length; i++) {
                notificationArr[i] = parcelableArray[i];
            }
            bundle.putParcelableArray(str, notificationArr);
            return notificationArr;
        }
        return (Notification[]) parcelableArray;
    }

    public static Bitmap reduceLargeIconSize(Context context, Bitmap bitmap) throws Resources.NotFoundException {
        if (bitmap != null && Build.VERSION.SDK_INT < 27) {
            Resources resources = context.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070320);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f07031f);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double dMin = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * dMin), (int) Math.ceil(bitmap.getHeight() * dMin), true);
        }
        return bitmap;
    }
}
