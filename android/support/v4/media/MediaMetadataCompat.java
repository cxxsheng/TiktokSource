package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.collection.RenamedArrayMap;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes42.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    public static final RenamedArrayMap<String, Integer> c;
    public final Bundle a;
    public Object b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* loaded from: classes28.dex */
    public static final class Builder {
        public final Bundle LIZ = new Bundle();

        public MediaMetadataCompat build() {
            return new MediaMetadataCompat(this.LIZ);
        }

        public Builder putBitmap(String str, Bitmap bitmap) {
            RenamedArrayMap<String, Integer> renamedArrayMap = MediaMetadataCompat.c;
            if (renamedArrayMap.containsKey(str) && renamedArrayMap.get(str).intValue() != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The ");
                sb.append(str);
                sb.append(" key cannot be used to put a Bitmap");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            this.LIZ.putParcelable(str, bitmap);
            return this;
        }

        public Builder putLong(String str, long j) {
            RenamedArrayMap<String, Integer> renamedArrayMap = MediaMetadataCompat.c;
            if (renamedArrayMap.containsKey(str) && renamedArrayMap.get(str).intValue() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The ");
                sb.append(str);
                sb.append(" key cannot be used to put a long");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            this.LIZ.putLong(str, j);
            return this;
        }

        public Builder putString(String str, String str2) {
            RenamedArrayMap<String, Integer> renamedArrayMap = MediaMetadataCompat.c;
            if (renamedArrayMap.containsKey(str) && renamedArrayMap.get(str).intValue() != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The ");
                sb.append(str);
                sb.append(" key cannot be used to put a String");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            this.LIZ.putCharSequence(str, str2);
            return this;
        }
    }

    static {
        RenamedArrayMap<String, Integer> renamedArrayMap = new RenamedArrayMap<>();
        c = renamedArrayMap;
        renamedArrayMap.put("android.media.metadata.TITLE", 1);
        renamedArrayMap.put("android.media.metadata.ARTIST", 1);
        renamedArrayMap.put("android.media.metadata.DURATION", 0);
        renamedArrayMap.put("android.media.metadata.ALBUM", 1);
        renamedArrayMap.put("android.media.metadata.AUTHOR", 1);
        renamedArrayMap.put("android.media.metadata.WRITER", 1);
        renamedArrayMap.put("android.media.metadata.COMPOSER", 1);
        renamedArrayMap.put("android.media.metadata.COMPILATION", 1);
        renamedArrayMap.put("android.media.metadata.DATE", 1);
        renamedArrayMap.put("android.media.metadata.YEAR", 0);
        renamedArrayMap.put("android.media.metadata.GENRE", 1);
        renamedArrayMap.put("android.media.metadata.TRACK_NUMBER", 0);
        renamedArrayMap.put("android.media.metadata.NUM_TRACKS", 0);
        renamedArrayMap.put("android.media.metadata.DISC_NUMBER", 0);
        renamedArrayMap.put("android.media.metadata.ALBUM_ARTIST", 1);
        renamedArrayMap.put("android.media.metadata.ART", 2);
        renamedArrayMap.put("android.media.metadata.ART_URI", 1);
        renamedArrayMap.put("android.media.metadata.ALBUM_ART", 2);
        renamedArrayMap.put("android.media.metadata.ALBUM_ART_URI", 1);
        renamedArrayMap.put("android.media.metadata.USER_RATING", 3);
        renamedArrayMap.put("android.media.metadata.RATING", 3);
        renamedArrayMap.put("android.media.metadata.DISPLAY_TITLE", 1);
        renamedArrayMap.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        renamedArrayMap.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        renamedArrayMap.put("android.media.metadata.DISPLAY_ICON", 2);
        renamedArrayMap.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        renamedArrayMap.put("android.media.metadata.MEDIA_ID", 1);
        renamedArrayMap.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        renamedArrayMap.put("android.media.metadata.MEDIA_URI", 1);
        renamedArrayMap.put("android.media.metadata.ADVERTISEMENT", 0);
        renamedArrayMap.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = new Parcelable.Creator<MediaMetadataCompat>() { // from class: X.1AzO
            @Override // android.os.Parcelable.Creator
            public final MediaMetadataCompat[] newArray(int i) {
                return new MediaMetadataCompat[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MediaMetadataCompat createFromParcel(Parcel parcel) {
                return new MediaMetadataCompat(parcel);
            }
        };
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.a = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
    }

    public Bitmap getBitmap(String str) {
        try {
            return (Bitmap) this.a.getParcelable(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public String getString(String str) {
        CharSequence charSequence = this.a.getCharSequence(str);
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public MediaMetadataCompat(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.a = bundle2;
        MediaSessionCompat.LIZ(bundle2);
    }

    public static MediaMetadataCompat LIZ(Object obj) {
        if (obj != null) {
            Parcel parcelObtain = Parcel.obtain();
            ((MediaMetadata) obj).writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            MediaMetadataCompat mediaMetadataCompatCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            mediaMetadataCompatCreateFromParcel.b = obj;
            return mediaMetadataCompatCreateFromParcel;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }
}
