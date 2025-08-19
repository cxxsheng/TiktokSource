package X;

import android.app.Activity;
import android.database.Cursor;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567340M6v extends ViewModel implements C0M1J {
    public static WeakReference<C567340M6v> f;
    public boolean a;
    public MediaChooseViewModel2 c;
    public C567320M6t b = new C567320M6t();
    public final C0M75 d = new C0M75(this);
    public final C567380M6z e = new C0M79() { // from class: X.0M6z
        @Override // X.C0M79
        public final void LIZJ() {
        }

        @Override // X.C0M79
        public final void LJ(Cursor cursor, boolean z) {
            MediaChooseViewModel2 mediaChooseViewModel2 = this.LIZ.c;
            Intrinsics.checkNotNull(mediaChooseViewModel2);
            mediaChooseViewModel2.g.setValue(cursor);
            if (z) {
                try {
                    Intrinsics.checkNotNull(cursor);
                    cursor.moveToFirst();
                    String str = MediaAlbum2.h;
                    MediaAlbum2 album = C439630H5q.LIZLLL(cursor);
                    C0M75 c0m75 = this.LIZ.d;
                    c0m75.getClass();
                    Intrinsics.checkNotNullParameter(album, "album");
                    c0m75.LIZIZ = true;
                    c0m75.LIZJ = album;
                    if (c0m75.LIZ && c0m75.LIZIZ) {
                        MediaChooseViewModel2 mediaChooseViewModel22 = this.LIZ.c;
                        Intrinsics.checkNotNull(mediaChooseViewModel22);
                        mediaChooseViewModel22.tl1().setValue(album);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.mo.AlbumPreloadModel$albumCallback$1", "onAlbumLoad", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    };

    static {
        new C567350M6w();
    }

    @JvmStatic
    public static final boolean isAlive() {
        boolean z;
        C567340M6v c567340M6vLIZ = C567350M6w.LIZ();
        if (c567340M6vLIZ != null) {
            z = c567340M6vLIZ.a;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        if (activityStack != null) {
            for (Activity activity : activityStack) {
                if (activity.getClass().getName().equals(MediaChooseActivity.class.getName())) {
                    return;
                }
            }
        }
        this.a = true;
        MediaChooseViewModel2 mediaChooseViewModel2 = this.c;
        if (mediaChooseViewModel2 != null) {
            mediaChooseViewModel2.zl1();
        }
        C567130M6a.LIZ.getClass();
        C567130M6a.LIZJ(this);
    }

    @Override // X.C0M1J
    public final void sg(Uri uri) {
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && C459910Hty.LIZ()) {
            MediaChooseViewModel2 mediaChooseViewModel2 = this.c;
            if (mediaChooseViewModel2 != null) {
                mediaChooseViewModel2.Al1();
            }
            FragmentActivity activity = (FragmentActivity) topActivity;
            Intrinsics.checkNotNullParameter(activity, "activity");
            C567320M6t c567320M6t = this.b;
            C1EA7 c1ea7 = c567320M6t.LIZIZ;
            if (c1ea7 != null) {
                c1ea7.LIZJ(C567320M6t.LJIIIZ);
            }
            MediaChooseHelper.LIZIZ("album load onDestroy");
            c567320M6t.LIZLLL = null;
            C567250M6m c567250M6m = c567320M6t.LJI;
            if (c567250M6m != null) {
                c567250M6m.LJI();
            }
            C567320M6t c567320M6t2 = new C567320M6t();
            Yk1(c567320M6t2, activity);
            c567320M6t2.LJ();
            MediaChooseHelper.LIZIZ("reload albums");
            this.b = c567320M6t2;
        }
    }

    public static void al1(MediaChooseViewModel2 mediaChooseViewModel2, MediaChooseParameters param) {
        if (mediaChooseViewModel2 == null) {
            C559630LqQ.LJI(new NullPointerException("vm null"), false, false, 14);
            return;
        }
        Intrinsics.checkNotNullParameter(param, "param");
        mediaChooseViewModel2.f = param;
        mediaChooseViewModel2.h = param.getSendRaw();
        mediaChooseViewModel2.ul1().setValue(param.getSelectedList());
    }

    public final void Yk1(C567320M6t c567320M6t, FragmentActivity fragmentActivity) {
        MediaChooseViewModel2 mediaChooseViewModel2 = this.c;
        if (mediaChooseViewModel2 == null) {
            return;
        }
        c567320M6t.LJII = mediaChooseViewModel2;
        C567380M6z c567380M6z = this.e;
        c567320M6t.LJFF = mediaChooseViewModel2.f;
        c567320M6t.LIZ = new WeakReference<>(fragmentActivity);
        c567320M6t.LIZIZ = AbstractC2280941E9p.LIZ(new C567280M6p(fragmentActivity, true));
        c567320M6t.LIZLLL = c567380M6z;
    }

    public final void Zk1(FragmentActivity activity, MediaAlbum2 album, final C0M7A c0m7a, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        final C567250M6m c567250M6m = new C567250M6m(this.c, i);
        c567250M6m.LJFF(activity, new InterfaceC567260M6n() { // from class: X.0M78
            @Override // X.InterfaceC567260M6n
            public final void LIZIZ() {
                C0M7A c0m7a2 = c0m7a;
                if (c0m7a2 != null) {
                    c0m7a2.LIZIZ();
                }
            }

            @Override // X.InterfaceC567260M6n
            public final void LIZ(Cursor cursor) {
                C0M7A c0m7a2 = c0m7a;
                if (c0m7a2 != null) {
                    c0m7a2.LIZ(cursor);
                }
                c567250M6m.LJI();
            }
        });
        MediaChooseViewModel2 mediaChooseViewModel2 = this.c;
        Intrinsics.checkNotNull(mediaChooseViewModel2);
        c567250M6m.LJ(album, mediaChooseViewModel2.f);
    }
}
