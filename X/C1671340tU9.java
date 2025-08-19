package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tU9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671340tU9 {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final Fragment LIZJ;
    public final String LIZLLL;
    public final FeedParam LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final Aweme LJIIIZ;
    public boolean LJIIJ;
    public final float LJIIJJI;
    public final float LJIIL;
    public final InterfaceC1671370tUC LJIILIIL;

    public C1671340tU9() {
        this(null, null, null, null, null, null, 0, null, 0.0f, 0.0f, null, 16383);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1671340tU9)) {
            return false;
        }
        C1671340tU9 c1671340tU9 = (C1671340tU9) obj;
        return Intrinsics.areEqual(this.LIZ, c1671340tU9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1671340tU9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1671340tU9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1671340tU9.LIZLLL) && Intrinsics.areEqual(this.LJ, c1671340tU9.LJ) && Intrinsics.areEqual(this.LJFF, c1671340tU9.LJFF) && Intrinsics.areEqual(this.LJI, c1671340tU9.LJI) && Intrinsics.areEqual(this.LJII, c1671340tU9.LJII) && this.LJIIIIZZ == c1671340tU9.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1671340tU9.LJIIIZ) && this.LJIIJ == c1671340tU9.LJIIJ && Float.compare(this.LJIIJJI, c1671340tU9.LJIIJJI) == 0 && Float.compare(this.LJIIL, c1671340tU9.LJIIL) == 0 && Intrinsics.areEqual(this.LJIILIIL, c1671340tU9.LJIILIIL);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        Fragment fragment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        Fragment fragment2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (fragment2 == null ? 0 : fragment2.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        FeedParam feedParam = this.LJ;
        int iHashCode4 = (((((((((iHashCode3 + (feedParam == null ? 0 : feedParam.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31;
        Aweme aweme = this.LJIIIZ;
        int iHashCode5 = (((((((iHashCode4 + (aweme == null ? 0 : aweme.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJIIJJI)) * 31) + Float.floatToIntBits(this.LJIIL)) * 31;
        InterfaceC1671370tUC interfaceC1671370tUC = this.LJIILIIL;
        return iHashCode5 + (interfaceC1671370tUC != null ? interfaceC1671370tUC.hashCode() : 0);
    }

    public final String toString() {
        return "LongPressPanelLaunchParams(context=" + this.LIZ + ", fragment=" + this.LIZIZ + ", itemFragment=" + this.LIZJ + ", eventType=" + this.LIZLLL + ", feedParam=" + this.LJ + ", scene=" + this.LJFF + ", requestId=" + this.LJI + ", longPressArea=" + this.LJII + ", awemeFromPage=" + this.LJIIIIZZ + ", aweme=" + this.LJIIIZ + ", withoutUIChange=" + this.LJIIJ + ", lastX=" + this.LJIIJJI + ", lastY=" + this.LJIIL + ", longPressConsumeCallback=" + this.LJIILIIL + ')';
    }

    public C1671340tU9(Context context, Fragment fragment, C1025120cfr c1025120cfr, String eventType, FeedParam feedParam, String requestId, int i, Aweme aweme, float f, float f2, InterfaceC1671370tUC interfaceC1671370tUC, int i2) {
        String scene;
        context = (i2 & 1) != 0 ? null : context;
        fragment = (i2 & 2) != 0 ? null : fragment;
        c1025120cfr = (i2 & 4) != 0 ? null : c1025120cfr;
        eventType = (i2 & 8) != 0 ? "" : eventType;
        feedParam = (i2 & 16) != 0 ? null : feedParam;
        if ((i2 & 32) != 0) {
            scene = "";
        } else {
            scene = null;
        }
        requestId = (i2 & 64) != 0 ? "" : requestId;
        String longPressArea = (i2 & 128) == 0 ? null : "";
        i = (i2 & 256) != 0 ? -1 : i;
        aweme = (i2 & 512) != 0 ? null : aweme;
        f = (i2 & 2048) != 0 ? 0.0f : f;
        float f3 = (i2 & 4096) == 0 ? f2 : 0.0f;
        InterfaceC1671370tUC interfaceC1671370tUC2 = (i2 & 8192) == 0 ? interfaceC1671370tUC : null;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(longPressArea, "longPressArea");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = c1025120cfr;
        this.LIZLLL = eventType;
        this.LJ = feedParam;
        this.LJFF = scene;
        this.LJI = requestId;
        this.LJII = longPressArea;
        this.LJIIIIZZ = i;
        this.LJIIIZ = aweme;
        this.LJIIJ = false;
        this.LJIIJJI = f;
        this.LJIIL = f3;
        this.LJIILIIL = interfaceC1671370tUC2;
    }
}
