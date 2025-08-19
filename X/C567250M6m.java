package X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567250M6m implements C1EAD<Cursor>, InterfaceC567270M6o {
    public C1EA7 LIZ;
    public InterfaceC567260M6n LIZIZ;
    public final MediaChooseViewModel2 LIZJ;
    public final int LIZLLL;

    @Override // X.C1EAD
    public final void LIZ() {
        MediaChooseHelper.LIZIZ("AlbumMediaCollection onLoaderReset");
        InterfaceC567260M6n interfaceC567260M6n = this.LIZIZ;
        if (interfaceC567260M6n != null) {
            interfaceC567260M6n.LIZIZ();
        }
    }

    public final void LJI() {
        C1EA7 c1ea7 = this.LIZ;
        if (c1ea7 != null) {
            c1ea7.LIZJ(this.LIZLLL);
        }
        MediaChooseHelper.LIZIZ("AlbumMediaCollection onDestroy");
        this.LIZIZ = null;
    }

    @Override // X.C1EAD
    public final C1EAA LIZIZ(Bundle bundle) {
        String[] strArr;
        MediaAlbum2 mediaAlbum2 = (MediaAlbum2) bundle.getParcelable("args_album");
        if (mediaAlbum2 == null) {
            return null;
        }
        MediaChooseParameters mediaChooseParameters = (MediaChooseParameters) bundle.getSerializable("args_choose_param");
        Context contextLIZJ = C1740710vI2.LIZJ();
        Uri uri = C567290M6q.LJJII;
        String str = MediaAlbum2.h;
        String str2 = "media_type=? AND _size>0";
        if (Intrinsics.areEqual("-2", mediaAlbum2.b)) {
            strArr = new String[]{String.valueOf(3)};
        } else if (mediaAlbum2.LIZIZ()) {
            if (mediaChooseParameters.isImageVideoMix()) {
                strArr = C567290M6q.LJJIIZ;
                str2 = "(media_type=? OR media_type=?) AND mime_type<>? AND _size>0";
            } else if (mediaChooseParameters.isImageOrGif()) {
                strArr = new String[]{String.valueOf(1)};
            } else if (mediaChooseParameters.isImageOnly()) {
                strArr = C567290M6q.LJJIIZI;
                str2 = "media_type=? AND mime_type<>? AND _size>0";
            } else {
                strArr = C567290M6q.LJJIIJZLJL;
                str2 = "(media_type=? OR media_type=?) AND _size>0";
            }
        } else if (mediaChooseParameters.isImageVideoMix()) {
            strArr = new String[]{String.valueOf(1), String.valueOf(3), mediaAlbum2.b, "image/gif"};
            str2 = "(media_type=? OR media_type=?) AND bucket_id=? AND mime_type<>? AND _size>0";
        } else if (mediaChooseParameters.isImageOrGif()) {
            strArr = new String[]{String.valueOf(1), mediaAlbum2.b};
            str2 = "media_type=? AND bucket_id=? AND _size>0";
        } else if (mediaChooseParameters.isImageOnly()) {
            strArr = new String[]{String.valueOf(1), mediaAlbum2.b, "image/gif"};
            str2 = "media_type=? AND bucket_id=? AND mime_type<>? AND _size>0";
        } else {
            strArr = new String[]{String.valueOf(1), String.valueOf(3), mediaAlbum2.b};
            str2 = "(media_type=? OR media_type=?) AND bucket_id=? AND _size>0";
        }
        C567290M6q c567290M6q = new C567290M6q(contextLIZJ, str2, strArr, mediaAlbum2.b, mediaAlbum2.g);
        c567290M6q.LJIJJ = mediaAlbum2.a;
        c567290M6q.LJIJJLI = mediaChooseParameters.getChooseType();
        c567290M6q.LJJIFFI = this;
        return c567290M6q;
    }

    public final C567240M6l LIZLLL(Cursor cursor) {
        int count;
        C567240M6l c567240M6l = new C567240M6l(cursor);
        Cursor cursor2 = c567240M6l.a;
        if (cursor2 != null && !cursor2.isClosed() && c567240M6l.a.getCount() != 0) {
            int count2 = c567240M6l.getCount();
            int iLIZ = C567240M6l.LIZ(c567240M6l.a, "mime_type");
            int i = count2 - 1;
            Cursor cursor3 = c567240M6l.a;
            if (cursor3 != null) {
                count = cursor3.getCount();
            } else {
                count = 0;
            }
            int[] iArr = new int[count];
            for (int i2 = 0; i2 < count; i2++) {
                iArr[i2] = -1;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < count2; i4++) {
                c567240M6l.a.moveToPosition(i4);
                Cursor cursor4 = c567240M6l.a;
                if (C1900090zR6.LIZ(cursor4.getString(C567240M6l.LIZ(cursor4, "_data")))) {
                    int[] iArr2 = c567240M6l.c;
                    int i5 = c567240M6l.f;
                    c567240M6l.f = i5 + 1;
                    iArr2[i5] = i4;
                    if (C0M6X.LIZ(c567240M6l.a.getString(iLIZ))) {
                        c567240M6l.d++;
                        iArr[i3] = i4;
                        i3++;
                    } else {
                        iArr[i] = i4;
                        i--;
                    }
                }
            }
            c567240M6l.b = new int[c567240M6l.f];
            int i6 = 0;
            for (int i7 = 0; i7 < count; i7++) {
                if (iArr[i7] != -1 && i6 < c567240M6l.f) {
                    int[] iArr3 = c567240M6l.b;
                    Intrinsics.checkNotNull(iArr3);
                    iArr3[i6] = iArr[i7];
                    i6++;
                }
            }
        }
        return c567240M6l;
    }

    public C567250M6m(MediaChooseViewModel2 mediaChooseViewModel2, int i) {
        this.LIZJ = mediaChooseViewModel2;
        this.LIZLLL = i;
    }

    public final void LJFF(FragmentActivity fragmentActivity, InterfaceC567260M6n interfaceC567260M6n) {
        this.LIZ = AbstractC2280941E9p.LIZ(new C567280M6p(fragmentActivity, false));
        this.LIZIZ = interfaceC567260M6n;
    }

    public final void LJ(MediaAlbum2 mediaAlbum2, MediaChooseParameters mediaChooseParameters) {
        if (mediaAlbum2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumMediaCollection load album name = ");
        sb.append(mediaAlbum2.LIZ(C1740710vI2.LIZJ()));
        MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
        Bundle bundle = new Bundle();
        bundle.putParcelable("args_album", mediaAlbum2);
        bundle.putSerializable("args_choose_param", mediaChooseParameters);
        Cursor cursorOl1 = this.LIZJ.ol1(mediaAlbum2.a, mediaChooseParameters.getChooseType(), mediaAlbum2.b);
        if (cursorOl1 != null) {
            LIZJ(null, cursorOl1);
        } else {
            this.LIZ.LJ(this.LIZLLL, bundle, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    @Override // X.C1EAD
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1EAA<android.database.Cursor> r8, android.database.Cursor r9) {
        /*
            r7 = this;
            r2 = 1
            if (r9 == 0) goto Ldc
            int r0 = r9.getCount()
            if (r0 <= 0) goto Ldc
            boolean r0 = r8 instanceof X.C567290M6q
            if (r0 == 0) goto Laf
            boolean r0 = r9.isClosed()
            if (r0 != 0) goto Laf
            X.0M6q r8 = (X.C567290M6q) r8
            int r3 = r8.LJIJJ
            java.lang.String r4 = r8.LJIJI
            int r2 = r8.LJIJJLI
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2 r5 = r7.LIZJ
            r5.getClass()
            java.lang.String r0 = "albumId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r9.isClosed()
            if (r0 != 0) goto Laf
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r0 = 45
            r1.append(r0)
            r1.append(r2)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0vAC<java.lang.String, X.0M5b> r0 = r5.p
            java.lang.Object r6 = r0.get(r4)
            X.0M5b r6 = (X.C566880M5b) r6
            if (r6 == 0) goto L7d
            android.database.Cursor r0 = r6.LIZJ
            boolean r0 = r0.isClosed()
            if (r0 != 0) goto L7d
            java.util.Map<java.lang.Integer, java.lang.Integer> r2 = X.C0M5Z.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r2.get(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            int r0 = r6.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r2.get(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 < r0) goto Laf
        L7d:
            X.0vAC<java.lang.String, X.0M5b> r0 = r5.p
            java.util.Map r0 = r0.snapshot()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L8b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lce
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getKey()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r1.getValue()
            X.0M5b r0 = (X.C566880M5b) r0
            android.database.Cursor r0 = r0.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L8b
        Laf:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AlbumMediaCollection onLoadFinished success data = "
            r1.append(r0)
            int r0 = r9.getCount()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper.LIZIZ(r0)
            X.0M6n r0 = r7.LIZIZ
            if (r0 == 0) goto Lcd
            r0.LIZ(r9)
        Lcd:
            return
        Lce:
            X.0vAC<java.lang.String, X.0M5b> r1 = r5.p
            X.0M5b r0 = new X.0M5b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            r0.<init>(r3, r9)
            r1.put(r4, r0)
            goto Laf
        Ldc:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AlbumMediaCollection onLoadFinished error , data null="
            r1.append(r0)
            if (r9 == 0) goto Le8
            r2 = 0
        Le8:
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper.LIZIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C567250M6m.LIZJ(X.1EAA, android.database.Cursor):void");
    }
}
