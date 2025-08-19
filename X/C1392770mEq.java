package X;

import android.content.Context;
import androidx.collection.RenamedArrayMap;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryExtra;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392770mEq {
    public final InterfaceC687550QrG LIZ;
    public final InterfaceC690940Qwj LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;
    public boolean LIZLLL;
    public final RenamedArrayMap<String, Boolean> LJ;
    public long LJFF;
    public final C1392760mEp LJI;

    public final void LIZ() {
        boolean z;
        Iterator<Map.Entry<String, Boolean>> it = this.LJ.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().getValue().booleanValue()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (this.LIZLLL != z) {
            this.LIZLLL = z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0mEp] */
    public C1392770mEq(InterfaceC687550QrG cameraApiComponent, InterfaceC690940Qwj beautyApi, Function1<? super Boolean, Unit> onTipShow) {
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        Intrinsics.checkNotNullParameter(onTipShow, "onTipShow");
        this.LIZ = cameraApiComponent;
        this.LIZIZ = beautyApi;
        this.LIZJ = onTipShow;
        this.LJ = new RenamedArrayMap<>();
        this.LJI = new InterfaceC1393520mG3() { // from class: X.0mEp
            @Override // X.InterfaceC1393520mG3
            public final void LJ(ComposerBeauty beauty) {
                Intrinsics.checkNotNullParameter(beauty, "beauty");
            }

            @Override // X.InterfaceC1393520mG3
            public final void LJFF() {
            }

            @Override // X.InterfaceC1393520mG3
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1393520mG3
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC1393520mG3
            public final void LJIIJJI(ComposerBeauty beauty, List<String> tags) {
                Intrinsics.checkNotNullParameter(beauty, "beauty");
                Intrinsics.checkNotNullParameter(tags, "tags");
            }

            @Override // X.InterfaceC1393520mG3
            public final void LJIILJJIL() {
            }

            @Override // X.InterfaceC1393520mG3
            public final void LJIILL(ComposerBeauty beauty, int i, List<String> tags) {
                Intrinsics.checkNotNullParameter(beauty, "beauty");
                Intrinsics.checkNotNullParameter(tags, "tags");
            }

            @Override // X.InterfaceC1393520mG3
            public final void LJIILIIL(ComposerBeauty beauty) {
                Intrinsics.checkNotNullParameter(beauty, "beauty");
                if (C1393170mFU.LJIIJ(beauty)) {
                    C1392770mEq c1392770mEq = this.LIZ;
                    c1392770mEq.LJ.clear();
                    c1392770mEq.LIZ();
                }
            }

            @Override // X.InterfaceC1393520mG3
            public final void LIZIZ(BeautyCategory category) {
                boolean z;
                Intrinsics.checkNotNullParameter(category, "category");
                C1392770mEq c1392770mEq = this.LIZ;
                category.getBeautyCategoryExtra().getShowTips();
                c1392770mEq.getClass();
                C1392770mEq c1392770mEq2 = this.LIZ;
                Intrinsics.checkNotNullParameter(c1392770mEq2, "<this>");
                Context context = BeautyContext.INSTANCE.getContext();
                if (context != null) {
                    String strMZ = c1392770mEq2.LIZIZ.MZ();
                    if (strMZ.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && c1392770mEq2.LIZIZ.Ye1() && Intrinsics.areEqual(category.getCategoryResponse().getName(), context.getString(R.string.__res_0x7f110d05)) && Math.abs(Keva.getRepo("tools_record_beauty_strategy").getLong("primary_tip_time", 0L) - System.currentTimeMillis()) >= 86400000) {
                        Keva.getRepo("tools_record_beauty_strategy").storeLong("primary_tip_time", System.currentTimeMillis());
                        Function2<Context, String, Unit> function2An = c1392770mEq2.LIZIZ.an();
                        if (function2An != null) {
                            function2An.invoke(context, strMZ);
                        }
                    }
                }
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC1393520mG3
            public final void LJIIL(ComposerBeauty beauty, int i, List<String> tags) {
                boolean z;
                Intrinsics.checkNotNullParameter(beauty, "beauty");
                Intrinsics.checkNotNullParameter(tags, "tags");
                BeautyCategoryExtra categoryExtra = beauty.getCategoryExtra();
                if (categoryExtra != null) {
                    C1392770mEq c1392770mEq = this.LIZ;
                    if (categoryExtra.getShowTips()) {
                        RenamedArrayMap<String, Boolean> renamedArrayMap = c1392770mEq.LJ;
                        String resourceId = beauty.getEffect().getResourceId();
                        if (i != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        renamedArrayMap.put(resourceId, Boolean.valueOf(z));
                        c1392770mEq.LIZ();
                    }
                }
            }
        };
    }
}
