package X;

import android.view.ViewGroup;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.AnchorV4PlaybackArea;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ciw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325670Ciw extends AbstractC333690Cvs implements InterfaceC327380Clh {
    public final ViewGroup c;
    public AnchorV4PlaybackArea d;
    public final ViewGroup e;
    public final Function0<Boolean> f;
    public C322980Ceb g;
    public C329680CpP h;

    @Override // X.InterfaceC327380Clh
    public final InterfaceC329810Cpc LJFF() {
        return this.h;
    }

    @Override // X.InterfaceC327380Clh
    public final AnchorV4PlaybackArea LJIIIIZZ() {
        return this.d;
    }

    @Override // X.InterfaceC327380Clh
    public final void LIZIZ(float f) {
        AnchorV4PlaybackArea anchorV4PlaybackArea = this.d;
        if (anchorV4PlaybackArea != null) {
            anchorV4PlaybackArea.LJ(f);
        }
    }

    @Override // X.InterfaceC327380Clh
    public final void onScrolled(int i) {
        AnchorV4PlaybackArea anchorV4PlaybackArea = this.d;
        if (anchorV4PlaybackArea != null) {
            anchorV4PlaybackArea.LIZLLL(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0100  */
    @Override // X.InterfaceC327380Clh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO r11, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r12) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C325670Ciw.LJIIIZ(com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM):void");
    }

    public C325670Ciw(ViewGroup viewGroup, AnchorV4PlaybackArea anchorV4PlaybackArea, ViewGroup viewGroup2, Function0<Boolean> queryHasSmallWindow) {
        Intrinsics.checkNotNullParameter(queryHasSmallWindow, "queryHasSmallWindow");
        this.c = viewGroup;
        this.d = anchorV4PlaybackArea;
        this.e = viewGroup2;
        this.f = queryHasSmallWindow;
    }
}
