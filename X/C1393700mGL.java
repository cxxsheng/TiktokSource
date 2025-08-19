package X;

import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryExtra;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mGL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393700mGL {
    public final Context LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final C1393430mFu LJFF;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0mFu] */
    public C1393700mGL(Context context, String beautyDir, String reshapeDir, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(beautyDir, "beautyDir");
        Intrinsics.checkNotNullParameter(reshapeDir, "reshapeDir");
        this.LIZ = context;
        this.LIZIZ = i;
        this.LIZJ = beautyDir;
        this.LIZLLL = reshapeDir;
        this.LJ = z;
        this.LJFF = new InterfaceC1393930mGi() { // from class: X.0mFu
            @Override // X.InterfaceC1393930mGi
            public final BeautyCategoryExtra LIZ() {
                String abGroup = String.valueOf(this.LIZ.LIZIZ);
                String panelType = BeautyCategoryGender.ALL.getFlag();
                Intrinsics.checkNotNullParameter(abGroup, "abGroup");
                Intrinsics.checkNotNullParameter(panelType, "panelType");
                return new BeautyCategoryExtra(abGroup, true, false, panelType, false, false, false, "", "", "", new ArrayList(), "", false);
            }

            @Override // X.InterfaceC1393930mGi
            public final EffectCategoryResponse LIZJ() throws Resources.NotFoundException {
                EffectCategoryResponse effectCategoryResponse = new EffectCategoryResponse("", "", "", null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), false, null);
                effectCategoryResponse.setId("-10000");
                String string = this.LIZ.LIZ.getResources().getString(R.string.__res_0x7f110cfc);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                effectCategoryResponse.setName(string);
                return effectCategoryResponse;
            }

            @Override // X.InterfaceC1393930mGi
            public final List<C1393490mG0> LIZIZ() throws Resources.NotFoundException {
                int i2;
                C1393700mGL c1393700mGL = this.LIZ;
                c1393700mGL.getClass();
                ArrayList arrayList = new ArrayList();
                if (!Intrinsics.areEqual(c1393700mGL.LIZJ, "") && !Intrinsics.areEqual(c1393700mGL.LIZLLL, "")) {
                    if (c1393700mGL.LJ) {
                        i2 = 35;
                    } else {
                        i2 = 60;
                    }
                    String string = c1393700mGL.LIZ.getResources().getString(R.string.__res_0x7f11078e);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    arrayList.add(new C1393490mG0(R.drawable.__res_0x7f0831ab, "-1000", "-1000", string, c1393700mGL.LIZJ, i2, "Smooth_ALL"));
                    if (!c1393700mGL.LJ) {
                        String string2 = c1393700mGL.LIZ.getResources().getString(R.string.__res_0x7f11078d);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        arrayList.add(new C1393490mG0(R.drawable.__res_0x7f0831ac, "-1001", "-1001", string2, c1393700mGL.LIZLLL, 40, "Face_ALL"));
                        String string3 = c1393700mGL.LIZ.getResources().getString(R.string.__res_0x7f110781);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        arrayList.add(new C1393490mG0(R.drawable.__res_0x7f0831a8, "-1002", "-1002", string3, c1393700mGL.LIZLLL, 30, "Eye_ALL"));
                    }
                }
                return arrayList;
            }
        };
    }
}
