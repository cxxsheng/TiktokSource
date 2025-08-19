package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.144h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202476144h extends AbstractC202471144c {
    public final View g;
    public final InterfaceC202478144j h;
    public final C202522146b i;
    public final C20167713ou j;
    public final KeepSurfaceTextureView k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f4134m;

    public final void l2() {
        Video video;
        Video video2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumePlayInternal ");
        Aweme aweme = this.b;
        String aid = null;
        if (aweme != null) {
            video = aweme.getVideo();
        } else {
            video = null;
        }
        sb.append(video);
        StringBuilderCache.release(sb);
        Aweme aweme2 = this.b;
        if (aweme2 != null && (video2 = aweme2.getVideo()) != null) {
            Aweme aweme3 = this.b;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            }
            video2.setRationAndSourceId(aid);
            this.j.a = this.k.getSurface();
            C20167713ou c20167713ou = this.j;
            if (c20167713ou.a != null && c20167713ou.LIZIZ() != null) {
                c20167713ou.LIZIZ().startSamplePlayProgress();
            }
            this.j.LJIIJ(video2);
            this.c.LIZ = 1;
        }
    }

    @Override // X.AbstractC202471144c, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        InterfaceC202478144j interfaceC202478144j = this.h;
        if (interfaceC202478144j != null) {
            interfaceC202478144j.onPlayCompleted(str);
        }
    }

    public static boolean j2(Aweme aweme) {
        boolean zIsDelete;
        if (aweme != null && aweme.getStatus() != null) {
            AwemeStatus status = aweme.getStatus();
            Intrinsics.checkNotNull(status);
            zIsDelete = status.isDelete();
        } else {
            zIsDelete = false;
        }
        boolean zLIZIZ = C2026907q4.LIZIZ(aweme);
        if (zIsDelete || zLIZIZ) {
            return false;
        }
        return true;
    }

    @Override // X.C146V
    public final void C0(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryResumePlay aweme.aid = ");
        sb.append(aweme.getAid());
        sb.append(", mAweme.aid = ");
        Aweme aweme2 = this.b;
        String aid2 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C147P.LIZ("floatWindowViewHolder", StringBuilderCache.release(sb));
        String aid3 = aweme.getAid();
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        if (!Intrinsics.areEqual(aid3, aid2) || this.c.LIZ == 1) {
            return;
        }
        i2();
        l2();
    }

    @Override // X.C146V
    public final void LLZLL(Aweme aweme) {
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPausePlay aweme.aid = ");
        sb.append(aweme.getAid());
        sb.append(", mAweme.aid = ");
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C147P.LIZ("floatWindowViewHolder", StringBuilderCache.release(sb));
        String aid3 = aweme.getAid();
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid3, aid2)) {
            C202473144e c202473144e = this.c;
            if (c202473144e.LIZ != 1) {
                return;
            }
            c202473144e.LIZ = 2;
            this.e = true;
            this.j.LJI();
            this.j.LJFF();
            C20167713ou c20167713ou = this.j;
            if (c20167713ou.a == this.k.getSurface()) {
                c20167713ou.a = null;
            }
            this.c.LIZ = 2;
        }
    }

    @Override // X.C146V
    public final void f2(boolean z) {
        this.d = false;
        this.j.LIZJ(this);
        Surface surface = this.k.getSurface();
        if (surface != null) {
            surface.release();
        }
        C20167713ou c20167713ou = this.j;
        if (c20167713ou.a == this.k.getSurface()) {
            c20167713ou.a = null;
        }
        if (!z) {
            this.j.LJ();
            C20167713ou c20167713ou2 = this.j;
            if (c20167713ou2.LIZIZ() != null) {
                c20167713ou2.LIZIZ().release();
            }
        }
        C20167713ou c20167713ou3 = this.j;
        List<OnUIPlayListener> list = c20167713ou3.b;
        if (list != null) {
            ((ArrayList) list).clear();
            c20167713ou3.d = 0;
        }
    }

    public final void k2(final int i) {
        String aid;
        String aid2;
        Video video;
        String aid3;
        String aid4;
        String aid5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playInternal ");
        Aweme aweme = this.b;
        Boolean boolValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", checkCanPlay = ");
        sb.append(j2(this.b));
        sb.append(", mStatusHelper.status =");
        sb.append(this.c.LIZ);
        sb.append(", viewHoldr = ");
        sb.append(this);
        StringBuilderCache.release(sb);
        if (!j2(this.b)) {
            C2193408bp.LIZIZ(this.l);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("playInternal ");
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        sb2.append(aid2);
        StringBuilderCache.release(sb2);
        Aweme aweme3 = this.b;
        if (aweme3 != null && (video = aweme3.getVideo()) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mTextureView.isTextureAvailable = ");
            sb3.append(this.k.c);
            sb3.append(", mAweme = ");
            Aweme aweme4 = this.b;
            if (aweme4 != null) {
                aid3 = aweme4.getAid();
            } else {
                aid3 = null;
            }
            sb3.append(aid3);
            StringBuilderCache.release(sb3);
            C2193408bp.LIZ(this.l);
            KeepSurfaceTextureView keepSurfaceTextureView = this.k;
            if (keepSurfaceTextureView.c) {
                this.d = false;
                this.j.LIZ(this);
                Aweme aweme5 = this.b;
                if (aweme5 != null) {
                    aid4 = aweme5.getAid();
                } else {
                    aid4 = null;
                }
                video.setRationAndSourceId(aid4);
                this.j.a = this.k.getSurface();
                C20167713ou c20167713ou = this.j;
                Aweme aweme6 = this.b;
                if (aweme6 != null) {
                    aid5 = aweme6.getAid();
                } else {
                    aid5 = null;
                }
                Aweme aweme7 = this.b;
                if (aweme7 != null) {
                    boolValueOf = Boolean.valueOf(aweme7.isMeteor());
                }
                c20167713ou.LJII(video, aid5, boolValueOf, i);
                this.c.LIZ = 1;
                return;
            }
            keepSurfaceTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.144i
                @Override // android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    C202476144h c202476144h = this.a;
                    int i4 = c202476144h.c.LIZ;
                    if (i4 == 0) {
                        c202476144h.k2(i);
                    } else {
                        if (i4 != 1) {
                            return;
                        }
                        c202476144h.l2();
                    }
                }
            });
        }
    }

    public final void m2(Aweme aweme) {
        String aid;
        String aid2;
        String aid3;
        String aid4;
        String aid5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStop, aweme.aid=");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", mAweme?.aid=");
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        StringBuilderCache.release(sb);
        if (aweme != null) {
            aid3 = aweme.getAid();
        } else {
            aid3 = null;
        }
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            aid4 = aweme3.getAid();
        } else {
            aid4 = null;
        }
        if (Intrinsics.areEqual(aid3, aid4)) {
            stop();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stopInternal, mAweme.id = ");
            Aweme aweme4 = this.b;
            if (aweme4 != null) {
                aid5 = aweme4.getAid();
            } else {
                aid5 = null;
            }
            sb2.append(aid5);
            sb2.append(", viewHoler = ");
            sb2.append(this);
            sb2.append(", mTextureView.surfaceTextureListener ");
            sb2.append(this.k.getSurfaceTextureListener());
            StringBuilderCache.release(sb2);
            this.j.LJI();
            this.j.LJ();
            this.e = true;
            this.d = false;
            this.j.LJFF();
            this.k.setSurfaceTextureListener(null);
            Surface surface = this.k.getSurface();
            if (surface != null) {
                surface.release();
            }
            C20167713ou c20167713ou = this.j;
            if (c20167713ou.a == this.k.getSurface()) {
                c20167713ou.a = null;
            }
            this.c.LIZ = 2;
        }
    }

    @Override // X.AbstractC202471144c, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame sourceId = ");
        sb.append(str);
        sb.append(", mAweme.aid = ");
        Aweme aweme = this.b;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C147P.LIZ("floatWindowViewHolder", StringBuilderCache.release(sb));
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (Intrinsics.areEqual(str, aid2) && !this.d) {
            C147P.LIZ("floatWindowViewHolder", "@@@ mCover.visibility");
            this.e = false;
            this.a.onRenderFirstFrame(str);
            this.d = true;
            this.f.setVisibility(4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C202476144h(View view, C146Q playStatusCallback, C202522146b videoViewManager) {
        super(view, playStatusCallback);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(playStatusCallback, "playStatusCallback");
        Intrinsics.checkNotNullParameter(videoViewManager, "videoViewManager");
        this.g = view;
        this.h = playStatusCallback;
        this.i = videoViewManager;
        C20167713ou c20167713ou = C20167913ow.LIZ;
        Intrinsics.checkNotNullExpressionValue(c20167713ou, "getInstance(...)");
        this.j = c20167713ou;
        this.k = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0fb_res_0x7f0aac3b);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tia);
        this.f4134m = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 158));
    }

    @Override // X.C146V
    public final void LLJJIJI(int i, int i2, Aweme aweme) {
        String aid;
        String aid2;
        Integer num;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPlay aweme.aid = ");
        sb.append(aweme.getAid());
        sb.append(", mAweme.aid = ");
        Aweme aweme2 = this.b;
        Integer numValueOf = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C147P.LIZ("floatWindowViewHolder", StringBuilderCache.release(sb));
        h2(aweme);
        String aid3 = aweme.getAid();
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid3, aid2)) {
            Aweme aweme4 = this.b;
            if (aweme4 != null) {
                numValueOf = Integer.valueOf(aweme4.getAwemeType());
            }
            if (C10LK.LJII(numValueOf)) {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                String aid4 = aweme.getAid();
                i = 0;
                if (aid4 != null && (num = AnonymousClass1477.G.get(aid4)) != null) {
                    i = num.intValue();
                }
            }
            k2(i);
        }
    }
}
