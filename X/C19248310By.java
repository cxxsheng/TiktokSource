package X;

import android.content.Context;
import android.view.View;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10By, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19248310By extends C10BO {
    public final View f;
    public final PadChannelSectionType g;
    public DuxBanner h;
    public DuxCarouselIndicator i;
    public final C10C3 j;
    public final CopyOnWriteArrayList<C941850aVY> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList<C19244810Ap> f3885m;

    @Override // X.C10BO
    public final void j2() {
        this.l = false;
    }

    @Override // X.C10BO
    public final void k2() {
        int currentRealPos;
        C19244810Ap c19244810Ap;
        this.l = true;
        DuxBanner duxBanner = this.h;
        if (duxBanner != null && (currentRealPos = duxBanner.getCurrentRealPos()) >= 0 && this.k.size() > currentRealPos) {
            ArrayList<C19244810Ap> arrayList = this.f3885m;
            if (arrayList != null && arrayList.size() > currentRealPos) {
                c19244810Ap = arrayList.get(currentRealPos);
            } else {
                c19244810Ap = null;
            }
            C941850aVY c941850aVY = this.k.get(currentRealPos);
            if (c941850aVY != null && !c941850aVY.a && c19244810Ap != null && !c19244810Ap.LJIIIIZZ) {
                c19244810Ap.LJIIIIZZ = true;
                c941850aVY.a = true;
                this.j.LIZIZ(c941850aVY);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19248310By(Context context, View itemView, PadChannelSectionType sectionType) {
        super(itemView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        this.f = itemView;
        this.g = sectionType;
        this.j = new C10C3("homepage_pad_play_game");
        this.k = new CopyOnWriteArrayList<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[PHI: r7
      0x0056: PHI (r7v6 java.lang.String) = (r7v0 java.lang.String), (r7v7 java.lang.String) binds: [B:18:0x0054, B:16:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[PHI: r7
      0x005c: PHI (r7v5 java.lang.String) = (r7v0 java.lang.String), (r7v6 java.lang.String) binds: [B:18:0x0054, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f A[PHI: r7 r8
      0x005f: PHI (r7v1 java.lang.String) = (r7v5 java.lang.String), (r7v6 java.lang.String) binds: [B:22:0x005d, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x005f: PHI (r8v0 java.lang.String) = (r8v4 java.lang.String), (r8v5 java.lang.String) binds: [B:22:0x005d, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065 A[PHI: r7 r8
      0x0065: PHI (r7v4 java.lang.String) = (r7v1 java.lang.String), (r7v5 java.lang.String) binds: [B:24:0x0063, B:22:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:24:0x0063, B:22:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068 A[PHI: r7 r8 r9
      0x0068: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:24:0x0063, B:26:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:24:0x0063, B:26:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:24:0x0063, B:26:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C10BO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(androidx.recyclerview.widget.RecyclerView r12, X.C19244910Aq r13, int r14) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19248310By.h2(androidx.recyclerview.widget.RecyclerView, X.10Aq, int):void");
    }
}
