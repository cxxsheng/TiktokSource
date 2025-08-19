package X;

import android.database.Cursor;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567330M6u implements C0M79, C0M5U {
    public final FragmentActivity LIZ;
    public final boolean LIZIZ;
    public final MediaChooseViewModel2 LIZJ;
    public final TransmitHandler LIZLLL;
    public final C567320M6t LJ;
    public C567250M6m LJFF;
    public final C0M76 LJI;
    public boolean LJII;

    @Override // X.C0M79
    public final void LIZJ() {
    }

    @Override // X.C0M5U
    public final void LIZLLL() {
        C504780Jk9.LIZ("releaseMediaCacheLightly start", null);
        this.LIZJ.Al1();
    }

    @Override // X.C0M5U
    public final void onAnimEnd() {
        C0M76 c0m76 = this.LJI;
        c0m76.LIZ = true;
        Cursor cursor = c0m76.LIZIZ;
        if (cursor != null) {
            c0m76.LIZJ.LJIIIIZZ(cursor);
        }
    }

    @Override // X.C0M5U
    public final void onDestroy() {
        C504780Jk9.LIZ("onDestroy start", null);
        if (!this.LIZIZ) {
            this.LIZJ.zl1();
        }
    }

    @Override // X.C0M5U
    public final void LIZ() {
        if (!this.LIZIZ) {
            LIZLLL();
            C504780Jk9.LIZ("loadAlbums start", null);
            this.LJ.LJ();
        }
    }

    @Override // X.C0M5U
    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAlbumData start ");
        sb.append(this.LIZIZ);
        C504780Jk9.LIZ(StringBuilderCache.release(sb), null);
        if (!this.LIZIZ) {
            C567320M6t c567320M6t = this.LJ;
            MediaChooseViewModel2 mediaChooseViewModel2 = this.LIZJ;
            c567320M6t.LJII = mediaChooseViewModel2;
            FragmentActivity fragmentActivity = this.LIZ;
            c567320M6t.LJFF = mediaChooseViewModel2.f;
            c567320M6t.LIZ = new WeakReference<>(fragmentActivity);
            c567320M6t.LIZIZ = AbstractC2280941E9p.LIZ(fragmentActivity);
            c567320M6t.LIZLLL = this;
            C504780Jk9.LIZ("initAlbumData loadAlbums start", null);
            this.LJ.LJ();
        }
        this.LJII = true;
    }

    public final void LJIIIIZZ(Cursor cursor) {
        C504780Jk9.LIZ("swapCursor start", null);
        this.LIZJ.l.setValue(cursor);
        if (cursor != null) {
            this.LIZJ.getClass();
        }
    }

    @Override // X.C0M79
    public final void LJ(final Cursor cursor, boolean z) {
        C504780Jk9.LIZ("onAlbumLoad start", null);
        this.LIZJ.g.setValue(cursor);
        if (z) {
            this.LIZLLL.post(new Runnable() { // from class: X.0M5e
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Cursor cursor2 = cursor;
                        Intrinsics.checkNotNull(cursor2);
                        cursor2.moveToFirst();
                        String str = MediaAlbum2.h;
                        this.LIZJ.tl1().setValue(C439630H5q.LIZLLL(cursor));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.loa.CursorLoader$onAlbumLoad$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    final C567330M6u c567330M6u = this;
                    c567330M6u.getClass();
                    C504780Jk9.LIZ("checkPermissionIfRefresh start", null);
                    if (!PhotoPermissionChecker.LIZ) {
                        PhotoPermissionChecker.newInstance().LIZJ(c567330M6u.LIZ, "bpea-im_media_choose_check_permission_if_refresh", new Callback() { // from class: X.0M5d
                            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                            public final void run(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    PhotoPermissionChecker.LIZ = true;
                                    c567330M6u.LIZJ.u.setValue(Boolean.TRUE);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // X.C0M5U
    public final void LJFF(final MediaAlbum2 album, int i) {
        Intrinsics.checkNotNullParameter(album, "album");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMedia start album ");
        sb.append(album);
        C504780Jk9.LIZ(StringBuilderCache.release(sb), null);
        C567250M6m c567250M6m = this.LJFF;
        if (c567250M6m != null) {
            c567250M6m.LJI();
        }
        C567250M6m c567250M6m2 = new C567250M6m(this.LIZJ, i);
        c567250M6m2.LJFF(this.LIZ, new InterfaceC567260M6n() { // from class: X.0M71
            @Override // X.InterfaceC567260M6n
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC567260M6n
            public final void LIZ(Cursor cursor) {
                Integer numValueOf;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadMedia onAlbumMediaLoad cnt ");
                if (cursor != null) {
                    numValueOf = Integer.valueOf(cursor.getCount());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                C504780Jk9.LIZ(StringBuilderCache.release(sb2), null);
                this.LIZ.LJII(cursor, album);
                if (album.a == MediaAlbum2.k) {
                    this.LIZ.LJIIIIZZ(cursor);
                    return;
                }
                C0M76 c0m76 = this.LIZ.LJI;
                if (cursor == null) {
                    c0m76.getClass();
                    return;
                }
                c0m76.LIZIZ = cursor;
                if (!c0m76.LIZ) {
                    return;
                }
                c0m76.LIZJ.LJIIIIZZ(cursor);
            }
        });
        c567250M6m2.LJ(album, this.LIZJ.f);
        this.LJFF = c567250M6m2;
    }

    @Override // X.C0M5U
    public final void LJI(final MediaAlbum2 album, int i) {
        Intrinsics.checkNotNullParameter(album, "album");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAlbumSelected ");
        sb.append(album.LIZ(C1740710vI2.LIZJ()));
        sb.append(" hasInputVm ");
        sb.append(this.LIZIZ);
        C504780Jk9.LIZ(StringBuilderCache.release(sb), null);
        if (this.LIZIZ) {
            C567340M6v c567340M6vLIZ = C567350M6w.LIZ();
            if (c567340M6vLIZ != null) {
                c567340M6vLIZ.Zk1(this.LIZ, album, new C0M7A() { // from class: X.0M70
                    @Override // X.C0M7A
                    public final void LIZIZ() {
                    }

                    @Override // X.C0M7A
                    public final void LIZ(Cursor cursor) {
                        Integer numValueOf;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onAlbumSelected onAlbumMediaLoad cnt ");
                        if (cursor != null) {
                            numValueOf = Integer.valueOf(cursor.getCount());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(" hasInputVm ");
                        sb2.append(this.LIZ.LIZIZ);
                        C504780Jk9.LIZ(StringBuilderCache.release(sb2), null);
                        this.LIZ.LJII(cursor, album);
                        C567330M6u c567330M6u = this.LIZ;
                        if (c567330M6u.LJII) {
                            c567330M6u.LJII = false;
                            c567330M6u.LJIIIIZZ(cursor);
                            return;
                        }
                        C0M76 c0m76 = c567330M6u.LJI;
                        if (cursor == null) {
                            c0m76.getClass();
                            return;
                        }
                        c0m76.LIZIZ = cursor;
                        if (!c0m76.LIZ) {
                            return;
                        }
                        c0m76.LIZJ.LJIIIIZZ(cursor);
                    }
                }, i);
                return;
            }
            return;
        }
        C504780Jk9.LIZ("onAlbumSelected loadMedia start !hasInputVm", null);
        LJFF(album, i);
    }

    public final void LJII(Cursor cursor, MediaAlbum2 mediaAlbum2) {
        Cursor cursor2;
        C504780Jk9.LIZ("saveAllAlbumCursor start", null);
        if (mediaAlbum2.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveAllAlbumCursor ");
            sb.append(mediaAlbum2.LIZ(this.LIZ));
            MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveAllAlbumCursor cursor ");
            sb2.append(cursor);
            MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb2));
            if (cursor != null) {
                MediaChooseViewModel2 mediaChooseViewModel2 = this.LIZJ;
                mediaChooseViewModel2.getClass();
                if (!Intrinsics.areEqual(mediaChooseViewModel2.w, cursor) && (cursor2 = mediaChooseViewModel2.w) != null) {
                    Intrinsics.checkNotNull(cursor2);
                    if (cursor2.isClosed()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("saveAllAlbumCursor close before ");
                        sb3.append(mediaChooseViewModel2.w);
                        MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb3));
                        Cursor cursor3 = mediaChooseViewModel2.w;
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                    }
                }
                mediaChooseViewModel2.w = cursor;
            }
        }
    }

    public C567330M6u(FragmentActivity fragmentActivity, boolean z, MediaChooseViewModel2 viewModel) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = fragmentActivity;
        this.LIZIZ = z;
        this.LIZJ = viewModel;
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "CursorLoader_<init>_handler");
        this.LIZLLL = transmitHandler;
        this.LJ = new C567320M6t();
        this.LJI = new C0M76(this);
        this.LJII = true;
    }
}
