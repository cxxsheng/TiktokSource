package X;

import android.database.Cursor;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567350M6w {
    @JvmStatic
    public static C567340M6v LIZ() {
        WeakReference<C567340M6v> weakReference;
        if (!ImAlbumRefactorExp.LIZ() && (weakReference = C567340M6v.f) != null) {
            return weakReference.get();
        }
        return null;
    }

    @JvmStatic
    public static MediaChooseViewModel2 LIZIZ() {
        C567340M6v c567340M6vLIZ;
        if (!ImAlbumRefactorExp.LIZ() && (c567340M6vLIZ = LIZ()) != null) {
            return c567340M6vLIZ.c;
        }
        return null;
    }

    public static void LIZJ(FragmentActivity activity, MediaChooseParameters chooseParameters) {
        C567340M6v c567340M6v;
        MediaAlbum2 value;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(chooseParameters, "chooseParameters");
        if (ImAlbumRefactorExp.LIZ()) {
            C566920M5f.LIZ("startLoad hit ImAlbumRefactorExp, no need startLoad");
            return;
        }
        if (ImEnterChatFragmentExp.LIZIZ()) {
            c567340M6v = (C567340M6v) C1727890uxM.LIZ(activity).get(C567340M6v.class);
        } else {
            c567340M6v = (C567340M6v) ViewModelProviders.of(activity).get(C567340M6v.class);
        }
        MediaChooseViewModel2 mediaChooseViewModel2 = c567340M6v.c;
        if (mediaChooseViewModel2 != null && (value = mediaChooseViewModel2.tl1().getValue()) != null && (str = value.b) != null) {
            String str2 = MediaAlbum2.h;
            if (mediaChooseViewModel2.ol1(0, chooseParameters.getChooseType(), str) != null) {
                MediaChooseHelper.LIZIZ("start load inner returned");
                return;
            }
        }
        c567340M6v.a = false;
        C567340M6v.f = new WeakReference<>(c567340M6v);
        if (c567340M6v.c == null) {
            int i = MediaChooseViewModel2.z;
            c567340M6v.c = C560550Lru.LIZIZ(activity);
        }
        C567340M6v.al1(c567340M6v.c, chooseParameters);
        C567130M6a.LIZ.getClass();
        C567130M6a.LIZIZ(c567340M6v);
        final C0M75 c0m75 = c567340M6v.d;
        c0m75.getClass();
        c0m75.LIZ = false;
        c0m75.LIZIZ = false;
        c0m75.LIZJ = null;
        final MediaChooseViewModel2 mediaChooseViewModel22 = c0m75.LIZLLL.c;
        Intrinsics.checkNotNull(mediaChooseViewModel22);
        C567340M6v c567340M6v2 = c0m75.LIZLLL;
        c567340M6v2.Yk1(c567340M6v2.b, activity);
        c0m75.LIZLLL.b.LJ();
        int i2 = MediaAlbum2.k;
        String str3 = MediaAlbum2.h;
        Cursor cursorOl1 = mediaChooseViewModel22.ol1(i2, chooseParameters.getChooseType(), str3);
        String str4 = MediaAlbum2.i;
        final MediaAlbum2 mediaAlbum2 = new MediaAlbum2(i2, str3, null, str4, 0L);
        mediaAlbum2.g = 150;
        if (cursorOl1 != null) {
            if (!c0m75.LIZ) {
                mediaChooseViewModel22.tl1().setValue(mediaAlbum2);
            }
        } else {
            c0m75.LIZLLL.Zk1(activity, mediaAlbum2, new C0M7A() { // from class: X.0M73
                @Override // X.C0M7A
                public final void LIZIZ() {
                }

                @Override // X.C0M7A
                public final void LIZ(Cursor cursor) {
                    if (!c0m75.LIZ) {
                        mediaChooseViewModel22.tl1().setValue(mediaAlbum2);
                    }
                }
            }, 5);
        }
        MediaAlbum2 mediaAlbum22 = new MediaAlbum2(0, str3, null, str4, 0L);
        final C567340M6v c567340M6v3 = c0m75.LIZLLL;
        c567340M6v3.Zk1(activity, mediaAlbum22, new C0M7A() { // from class: X.0M72
            @Override // X.C0M7A
            public final void LIZIZ() {
            }

            @Override // X.C0M7A
            public final void LIZ(Cursor cursor) {
                c567340M6v3.getClass();
                C0M75 c0m752 = c0m75;
                c0m752.LIZ = true;
                if (c0m752.LIZ && c0m752.LIZIZ) {
                    mediaChooseViewModel22.tl1().setValue(c0m75.LIZJ);
                }
            }
        }, 4);
    }
}
