package X;

import X.C766240Tut;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverUpdateSource;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.views.CoverAlbumSelectorView;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.views.CoverFrameSelectorView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* renamed from: X.0Tuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766250Tuu extends UIScene<C766240Tut, C766200Tup> implements InterfaceC766300Tuz, InterfaceC1374805Jn {
    public CoverFrameSelectorView a;
    public CoverAlbumSelectorView b;
    public View c;
    public float d = -1.0f;

    @Override // X.InterfaceC1374805Jn
    public final void LLII() {
        getUiActions().LIZLLL.invoke();
    }

    @Override // X.InterfaceC1374805Jn
    public final void LJJLL() {
        CoverFrameSelectorView coverFrameSelectorView = this.a;
        if (coverFrameSelectorView != null) {
            coverFrameSelectorView.LJ(false);
        }
        getUiActions().LJ.invoke();
    }

    @Override // X.InterfaceC1374805Jn
    public final void LLI(boolean z) {
        getUiActions().LJFF.invoke(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC766300Tuz
    public final void LJII(float f) {
        this.d = f;
        getUiActions().LIZ.invoke(Float.valueOf(f), CoverUpdateSource.ON_TOUCH_DOWN);
    }

    @Override // X.InterfaceC766300Tuz
    public final void LJ(float f) {
        float f2 = this.d;
        if (f2 != -1.0f && Math.abs(f - f2) > 0.01f) {
            getUiActions().LIZ.invoke(Float.valueOf(f), CoverUpdateSource.ON_TOUCH_MOVE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverSelectorOperateScene onScroll >>> percent = ");
        sb.append(f);
        sb.append(" touchDownPercent = ");
        sb.append(this.d);
        sb.append(", abs(percent - touchDownPercent) = ");
        sb.append(Math.abs(f - this.d));
        C739860StR.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC766300Tuz
    public final void LLFF(float f, boolean z) {
        View view = this.c;
        if (view != null) {
            view.setX(f);
        }
        View view2 = this.c;
        if (view2 != null) {
            C0U20.LIZJ(view2, z);
        }
    }

    @Override // X.InterfaceC766300Tuz
    public final void LJJLJLI(float f, boolean z) {
        if (z) {
            getUiActions().LIZ.invoke(Float.valueOf(f), CoverUpdateSource.ON_TOUCH_CLICK_UP);
        } else {
            getUiActions().LIZ.invoke(Float.valueOf(f), CoverUpdateSource.ON_TOUCH_SCROLL_UP);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.a = (CoverFrameSelectorView) findViewById(R.id.fb4);
        this.b = (CoverAlbumSelectorView) findViewById(R.id.fag);
        this.c = findViewById(R.id.fc4);
        CoverFrameSelectorView coverFrameSelectorView = this.a;
        if (coverFrameSelectorView != null) {
            TimonTransmit.android_view_View_post(coverFrameSelectorView, new Runnable() { // from class: X.0Tuv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int itemCount;
                    int oneThumbWidth;
                    int oneThumbHeight;
                    C769480U0h videoCoverStrokeView;
                    CoverFrameSelectorView coverFrameSelectorView2 = this.a.a;
                    int width = 0;
                    if (coverFrameSelectorView2 != null && (videoCoverStrokeView = coverFrameSelectorView2.getVideoCoverStrokeView()) != null) {
                        itemCount = videoCoverStrokeView.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    CoverFrameSelectorView coverFrameSelectorView3 = this.a.a;
                    if (coverFrameSelectorView3 != null) {
                        oneThumbWidth = (int) coverFrameSelectorView3.getOneThumbWidth();
                    } else {
                        oneThumbWidth = 0;
                    }
                    CoverFrameSelectorView coverFrameSelectorView4 = this.a.a;
                    if (coverFrameSelectorView4 != null) {
                        oneThumbHeight = (int) coverFrameSelectorView4.getOneThumbHeight();
                    } else {
                        oneThumbHeight = 0;
                    }
                    CoverFrameSelectorView coverFrameSelectorView5 = this.a.a;
                    if (coverFrameSelectorView5 != null) {
                        width = coverFrameSelectorView5.getWidth();
                    }
                    this.a.getUiActions().LIZJ.invoke(Integer.valueOf(oneThumbWidth), Integer.valueOf(oneThumbHeight), Integer.valueOf(width), Integer.valueOf(itemCount));
                }
            });
        }
        CoverFrameSelectorView coverFrameSelectorView2 = this.a;
        if (coverFrameSelectorView2 != null) {
            coverFrameSelectorView2.setOnScrollListener(this);
        }
        CoverAlbumSelectorView coverAlbumSelectorView = this.b;
        if (coverAlbumSelectorView != null) {
            coverAlbumSelectorView.setListener(this);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateScene$initListener$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C766240Tut) obj).LIZIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateScene$initListener$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C766240Tut) obj).LIZJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 512), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateScene$initListener$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C766240Tut) obj).LIZLLL;
            }
        }, null, new ALambdaS902S0100000_18(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateScene$initListener$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C766240Tut) obj).LJFF);
            }
        }, null, new ALambdaS902S0100000_18(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateScene$initListener$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C766240Tut) obj).LJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 509), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateScene$initListener$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C766240Tut) obj).LJI;
            }
        }, null, new ALambdaS902S0100000_18(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 2, null);
    }

    @Override // X.InterfaceC766300Tuz
    public final void LLILLJJLI(float f, int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        getUiActions().LJI.invoke(Float.valueOf(f), path, Integer.valueOf(i));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d94, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        viewGroup.setBackgroundResource(R.color.__res_0x7f060260);
        return viewGroup;
    }
}
