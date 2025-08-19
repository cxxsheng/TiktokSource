package android.support.v4.media;

import X.C1CA9;
import X.C1CAA;
import X.C21756619yb;
import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Build;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public final class MediaBrowserCompat {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C1CAA LIZ;

    public static class CustomActionResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public final void LIZ(int i, Bundle bundle) {
        }
    }

    static {
        Log.isLoggable("MediaBrowserCompat", 3);
    }

    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new Parcelable.Creator<MediaItem>() { // from class: X.1CF0
            @Override // android.os.Parcelable.Creator
            public final MediaBrowserCompat.MediaItem[] newArray(int i) {
                return new MediaBrowserCompat.MediaItem[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MediaBrowserCompat.MediaItem createFromParcel(Parcel parcel) {
                return new MediaBrowserCompat.MediaItem(parcel);
            }
        };
        public final int a;
        public final MediaDescriptionCompat b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "MediaItem{mFlags=" + this.a + ", mDescription=" + this.b + '}';
        }

        public MediaItem(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }

        public static void LIZ(List list) {
            MediaItem mediaItem;
            if (list != null) {
                ArrayList arrayList = new ArrayList(list.size());
                for (Object obj : list) {
                    if (obj != null) {
                        MediaBrowser.MediaItem mediaItem2 = (MediaBrowser.MediaItem) obj;
                        mediaItem = new MediaItem(MediaDescriptionCompat.LIZ(mediaItem2.getDescription()), mediaItem2.getFlags());
                    } else {
                        mediaItem = null;
                    }
                    arrayList.add(mediaItem);
                }
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            this.b.writeToParcel(parcel, i);
        }

        public MediaItem(MediaDescriptionCompat mediaDescriptionCompat, int i) {
            if (mediaDescriptionCompat != null) {
                if (!TextUtils.isEmpty(mediaDescriptionCompat.a)) {
                    this.a = i;
                    this.b = mediaDescriptionCompat;
                    return;
                }
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            throw new IllegalArgumentException("description cannot be null");
        }
    }

    public final void LIZ() {
        Messenger messenger;
        C1CAA c1caa = this.LIZ;
        C21756619yb c21756619yb = c1caa.LJFF;
        if (c21756619yb != null && (messenger = c1caa.LJI) != null) {
            try {
                c21756619yb.LIZ(messenger, 7, null);
            } catch (RemoteException unused) {
            }
        }
        ((MediaBrowser) c1caa.LIZIZ).disconnect();
    }

    public static class ItemReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public final void LIZ(int i, Bundle bundle) {
            Parcelable parcelable;
            MediaSessionCompat.LIZ(bundle);
            if (i != 0 || bundle == null || !bundle.containsKey("media_item") || (parcelable = bundle.getParcelable("media_item")) == null || !(parcelable instanceof MediaItem)) {
                throw null;
            }
            throw null;
        }
    }

    public static class SearchResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public final void LIZ(int i, Bundle bundle) {
            Parcelable[] parcelableArray;
            MediaSessionCompat.LIZ(bundle);
            if (i == 0 && bundle != null && bundle.containsKey("search_results") && (parcelableArray = bundle.getParcelableArray("search_results")) != null) {
                ArrayList arrayList = new ArrayList();
                for (Parcelable parcelable : parcelableArray) {
                    arrayList.add(parcelable);
                }
                throw null;
            }
            throw null;
        }
    }

    public MediaBrowserCompat(final Context context, final ComponentName componentName, final C1CA9 c1ca9) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.LIZ = new C1CAA(context, componentName, c1ca9) { // from class: X.1CAB
            };
        } else {
            this.LIZ = new C1CAA(context, componentName, c1ca9);
        }
    }
}
