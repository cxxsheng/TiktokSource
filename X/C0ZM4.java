package X;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZM4, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZM4 implements ILivePlayerPosition {
    public final IRenderView LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public C903150ZOk LJIILJJIL;

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final int getBottom() {
        return this.LJI;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final C903150ZOk getDisplayRatio() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final int getGravity() {
        return this.LJIIL;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final int getHeight() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final int getLeft() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final int getRight() {
        return this.LJII;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final int getScaleType() {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final float getScaleX() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final float getScaleY() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final int getTop() {
        return this.LJ;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final float getTranslationX() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final float getTranslationY() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final int getWidth() {
        return this.LIZJ;
    }

    public final String toString() {
        return "LivePlayerPosition(width=" + this.LIZJ + ", height=" + this.LIZLLL + ", top=" + this.LJ + ", left=" + this.LJFF + ", bottom=" + this.LJI + ", right=" + this.LJII + ", translationX=" + this.LJIIIIZZ + ", translationY=" + this.LJIIIZ + ", scaleX=" + this.LJIIJ + ", scaleY=" + this.LJIIJJI + ", gravity=" + this.LJIIL + ", scaleType=" + this.LJIILIIL + ')';
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setBottom(int i) {
        this.LJI = i;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setDisplayRatio(C903150ZOk c903150ZOk) {
        this.LJIILJJIL = c903150ZOk;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setGravity(int i) {
        this.LJIIL = i;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setHeight(int i) {
        this.LIZLLL = i;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setLeft(int i) {
        this.LJFF = i;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setRight(int i) {
        this.LJII = i;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setScaleType(int i) {
        this.LJIILIIL = i;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setScaleX(float f) {
        this.LJIIJ = f;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setScaleY(float f) {
        this.LJIIJJI = f;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setTop(int i) {
        this.LJ = i;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setTranslationX(float f) {
        this.LJIIIIZZ = f;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setTranslationY(float f) {
        this.LJIIIZ = f;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void setWidth(int i) {
        this.LIZJ = i;
    }

    public C0ZM4(IRenderView renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        this.LIZ = renderView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_player_layout_position:(");
        sb.append(hashCode());
        sb.append(')');
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LJIIJ = 1.0f;
        this.LJIIJJI = 1.0f;
        this.LJIIL = 17;
        this.LJIILIIL = 2;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
    public final void requestLayout(String from) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(from, "from");
        ViewGroup.LayoutParams layoutParams = this.LIZ.getSelfView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i = this.LIZJ;
        boolean z3 = true;
        if (i != layoutParams2.width) {
            layoutParams2.width = i;
            z = true;
        } else {
            z = false;
        }
        int i2 = this.LIZLLL;
        if (i2 != layoutParams2.height) {
            layoutParams2.height = i2;
            z = true;
        }
        int i3 = this.LJI;
        if (i3 != layoutParams2.bottomMargin) {
            layoutParams2.bottomMargin = i3;
            z = true;
        }
        int i4 = this.LJII;
        if (i4 != layoutParams2.rightMargin) {
            layoutParams2.rightMargin = i4;
            z = true;
        }
        int i5 = this.LJ;
        if (i5 != layoutParams2.topMargin) {
            layoutParams2.topMargin = i5;
            z = true;
        }
        int i6 = this.LJFF;
        if (i6 != layoutParams2.leftMargin) {
            layoutParams2.leftMargin = i6;
            z = true;
        }
        if (this.LJIILIIL != this.LIZ.getScaleType()) {
            this.LIZ.setScaleType(this.LJIILIIL);
            z = true;
        }
        if (this.LJIIJ == this.LIZ.getSelfView().getScaleX()) {
            z2 = false;
        } else {
            this.LIZ.getSelfView().setScaleX(this.LJIIJ);
            z2 = true;
        }
        if (this.LJIIJJI != this.LIZ.getSelfView().getScaleY()) {
            this.LIZ.getSelfView().setScaleY(this.LJIIJJI);
            z2 = true;
        }
        if (this.LJIIIIZZ != this.LIZ.getSelfView().getTranslationX()) {
            this.LIZ.getSelfView().setTranslationX(this.LJIIIIZZ);
            z2 = true;
        }
        if (this.LJIIIZ != this.LIZ.getSelfView().getTranslationY()) {
            this.LIZ.getSelfView().setTranslationY(this.LJIIIZ);
            z2 = true;
        }
        int i7 = this.LJIIL;
        if (i7 != layoutParams2.gravity) {
            layoutParams2.gravity = i7;
            z = true;
        }
        if (!Intrinsics.areEqual(this.LJIILJJIL, this.LIZ.getDisplayRatio())) {
            this.LIZ.setDisplayRatio(this.LJIILJJIL);
        } else {
            z3 = z;
        }
        if (z3) {
            ALogger.i(this.LIZIZ, "requestLayout from:" + from + ",render view hash:" + this.LIZ.hashCode() + "new width:" + layoutParams2.width + ", new height:" + layoutParams2.height + ", new top:" + layoutParams2.topMargin + ", new left:" + layoutParams2.leftMargin + ", new bottom:" + layoutParams2.bottomMargin + ", new right:" + layoutParams2.rightMargin + ", new scaleType = " + this.LJIILIIL + " , new scaleX = " + this.LJIIJ + " , new scaleY = " + this.LJIIJJI + " , new translationX = " + this.LJIIIIZZ + " , new translationY = " + this.LJIIIZ + " , new gravity:" + layoutParams2.gravity + ", new displayRatio = " + this.LJIILJJIL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.getSelfView(), layoutParams2);
            this.LIZ.getSelfView().requestLayout();
            return;
        }
        if (!z2) {
            return;
        }
        ALogger.i(this.LIZIZ, "invalidate from:" + from + ",new width:" + layoutParams2.width + ", new height:" + layoutParams2.height + ", new top:" + layoutParams2.topMargin + ", new left:" + layoutParams2.leftMargin + ", new bottom:" + layoutParams2.bottomMargin + ", new right:" + layoutParams2.rightMargin + ", new scaleType = " + this.LJIILIIL + " , new scaleX = " + this.LJIIJ + " , new scaleY = " + this.LJIIJJI + " , new translationX = " + this.LJIIIIZZ + " , new translationY = " + this.LJIIIZ + " , new gravity:" + layoutParams2.gravity + ", new displayRatio = " + this.LJIILJJIL);
        this.LIZ.getSelfView().invalidate();
    }
}
