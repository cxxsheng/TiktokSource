package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new Parcelable.Creator<MediaDescriptionCompat>() { // from class: X.1CFA
        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat[] newArray(int i) {
            return new MediaDescriptionCompat[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.LIZ(MediaDescription.CREATOR.createFromParcel(parcel));
        }
    };
    public final String a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final Bitmap e;
    public final Uri f;
    public final Bundle g;
    public final Uri h;
    public Object i;

    public MediaDescriptionCompat() {
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) this.b);
        sb.append(", ");
        sb.append((Object) this.c);
        sb.append(", ");
        sb.append((Object) this.d);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.support.v4.media.MediaDescriptionCompat LIZ(java.lang.Object r17) {
        /*
            r9 = 0
            r4 = r17
            if (r4 == 0) goto L74
            X.1CFB r5 = new X.1CFB
            r5.<init>()
            r8 = r4
            android.media.MediaDescription r8 = (android.media.MediaDescription) r8
            java.lang.String r0 = r8.getMediaId()
            r5.LIZ = r0
            java.lang.CharSequence r0 = r8.getTitle()
            r5.LIZIZ = r0
            java.lang.CharSequence r0 = r8.getSubtitle()
            r5.LIZJ = r0
            java.lang.CharSequence r0 = r8.getDescription()
            r5.LIZLLL = r0
            android.graphics.Bitmap r0 = r8.getIconBitmap()
            r5.LJ = r0
            android.net.Uri r0 = r8.getIconUri()
            r5.LJFF = r0
            android.os.Bundle r7 = r8.getExtras()
            java.lang.String r6 = "android.support.v4.media.description.MEDIA_URI"
            if (r7 == 0) goto L83
            android.support.v4.media.session.MediaSessionCompat.LIZ(r7)
            android.os.Parcelable r3 = r7.getParcelable(r6)
            android.net.Uri r3 = (android.net.Uri) r3
            if (r3 == 0) goto L84
            java.lang.String r2 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r0 = r7.containsKey(r2)
            if (r0 == 0) goto L7c
            int r1 = r7.size()
            r0 = 2
            if (r1 != r0) goto L7c
        L53:
            r5.LJI = r9
            if (r3 == 0) goto L75
            r5.LJII = r3
        L59:
            android.support.v4.media.MediaDescriptionCompat r9 = new android.support.v4.media.MediaDescriptionCompat
            java.lang.String r10 = r5.LIZ
            java.lang.CharSequence r11 = r5.LIZIZ
            java.lang.CharSequence r12 = r5.LIZJ
            java.lang.CharSequence r13 = r5.LIZLLL
            android.graphics.Bitmap r14 = r5.LJ
            android.net.Uri r15 = r5.LJFF
            android.os.Bundle r1 = r5.LJI
            android.net.Uri r0 = r5.LJII
            r17 = r0
            r16 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r9.i = r4
        L74:
            return r9
        L75:
            android.net.Uri r0 = r8.getMediaUri()
            r5.LJII = r0
            goto L59
        L7c:
            r7.remove(r6)
            r7.remove(r2)
            goto L84
        L83:
            r3 = r9
        L84:
            r9 = r7
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.MediaDescriptionCompat.LIZ(java.lang.Object):android.support.v4.media.MediaDescriptionCompat");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Object objBuild = this.i;
        if (objBuild == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.a);
            builder.setTitle(this.b);
            builder.setSubtitle(this.c);
            builder.setDescription(this.d);
            builder.setIconBitmap(this.e);
            builder.setIconUri(this.f);
            builder.setExtras(this.g);
            builder.setMediaUri(this.h);
            objBuild = builder.build();
            this.i = objBuild;
        }
        ((MediaDescription) objBuild).writeToParcel(parcel, i);
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.a = str;
        this.b = charSequence;
        this.c = charSequence2;
        this.d = charSequence3;
        this.e = bitmap;
        this.f = uri;
        this.g = bundle;
        this.h = uri2;
    }
}
