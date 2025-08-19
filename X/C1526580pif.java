package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxLoadMeta;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.component.DynamicComponentFetcher;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526580pif {
    public C1527070pjS LIZ;
    public boolean LIZIZ;
    public LynxGroup LIZJ;
    public String LIZLLL;
    public String LJ;
    public Integer LJFF;
    public Integer LJI;
    public Integer LJII;
    public Integer LJIIIIZZ;
    public Integer LJIIIZ;
    public Integer LJIIJ;
    public Float LJIIJJI;
    public DynamicComponentFetcher LJIIL;
    public TemplateData LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public Function1<? super LynxViewBuilder, Unit> LJIJ;
    public InterfaceC1526590pig LJIJI;
    public String LJIJJ;
    public Boolean LJIJJLI;
    public C617220O2r LJIL;
    public int LJJ;
    public int LJJI;
    public TemplateBundle LJJII;
    public LynxLoadMeta.Builder LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZI;
    public Boolean LJJIJ;
    public boolean LJIIZILJ = true;
    public float LJJIFFI = 1.0f;
    public String LJJIIZ = "ttnet";
    public final List<LynxViewClient> LJJIJIIJI = new ArrayList();

    public final void LIZIZ(String groupName, boolean z, boolean z2, String[] strArr, boolean z3) {
        LynxGroup lynxGroupCreate;
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        if (IConditionCallKt.enableFixedLynxGroup()) {
            this.LIZJ = LIZ(groupName, z, z2, strArr, z3, false, Boolean.FALSE);
            return;
        }
        this.LJ = groupName;
        if (Intrinsics.areEqual(groupName, GeckoXAdapter.INVALID_BUCKET_ID)) {
            this.LIZJ = LynxGroup.Create(groupName, groupName, strArr, false, z2, z3);
            return;
        }
        if (z) {
            lynxGroupCreate = C595810NIi.LIZJ(groupName, z2, z3, strArr);
        } else {
            lynxGroupCreate = LynxGroup.Create(groupName, strArr, false, z2, z3);
        }
        this.LIZJ = lynxGroupCreate;
    }

    public final void LIZJ(String groupName, boolean z, boolean z2, String[] strArr, boolean z3, boolean z4, Boolean bool) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        LIZLLL(groupName, z, z2, strArr, z3, z4, false, bool);
    }

    public static LynxGroup LIZ(String str, boolean z, boolean z2, String[] strArr, boolean z3, boolean z4, Boolean bool) {
        boolean z5;
        boolean z6 = true;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LynxGroup.LynxGroupBuilder lynxGroupBuilder = new LynxGroup.LynxGroupBuilder();
            lynxGroupBuilder.setGroupName(str);
            lynxGroupBuilder.setID(str);
            lynxGroupBuilder.setPreloadJSPaths(strArr);
            lynxGroupBuilder.setUseProviderJsEnv(false);
            if (!z2 && !z4) {
                z6 = false;
            }
            lynxGroupBuilder.setEnableCanvas(z6);
            lynxGroupBuilder.setEnableDynamicV8(z3);
            lynxGroupBuilder.setEnableJSGroupThread(bool);
            return lynxGroupBuilder.build();
        }
        if (z) {
            if (!z2 && !z4) {
                z5 = false;
            } else {
                z5 = true;
            }
            return LynxGroup.Create(str, str, strArr, false, z5, z3);
        }
        if (!z2 && !z4) {
            z6 = false;
        }
        return LynxGroup.Create(str, strArr, false, z6, z3);
    }

    public final void LIZLLL(String groupName, boolean z, boolean z2, String[] strArr, boolean z3, boolean z4, boolean z5, Boolean bool) {
        LynxGroup lynxGroupCreate;
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        if (z5) {
            this.LIZJ = C595810NIi.LIZLLL(groupName, z2, z3, strArr, z4, true);
            return;
        }
        if (IConditionCallKt.enableFixedLynxGroup()) {
            this.LIZJ = LIZ(groupName, z, z2, strArr, z3, z4, bool);
            return;
        }
        this.LJ = groupName;
        if (Intrinsics.areEqual(groupName, GeckoXAdapter.INVALID_BUCKET_ID)) {
            this.LIZJ = LynxGroup.Create(groupName, groupName, strArr, false, z2, z3, z4);
            return;
        }
        if (z) {
            lynxGroupCreate = C595810NIi.LIZLLL(groupName, z2, z3, strArr, z4, false);
        } else {
            lynxGroupCreate = LynxGroup.Create(groupName, strArr, false, z2, z3, z4);
        }
        this.LIZJ = lynxGroupCreate;
    }
}
