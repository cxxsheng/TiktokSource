package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832620xgH extends CommonSettingSwitchBlock implements InterfaceC1832650xgK {
    public final C1832810xga y;
    public final MutableLiveData<Boolean> z;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1832650xgK
    public final MutableLiveData<Boolean> LJFF() {
        return this.z;
    }

    @Override // X.InterfaceC390600FDb
    public final Pair<Class<?>, Object> LJIIIZ() {
        return new Pair<>(InterfaceC1832650xgK.class, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r9 = this;
            super.onCreate()
            android.view.View r6 = r9.LJIILJJIL()
            X.0xfd r0 = r9.LJIILLIIL()
            java.lang.String r8 = r0.LIZLLL()
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0xgL[] r4 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZIZ()
            int r3 = r4.length
            r7 = 0
            r2 = 0
        L1d:
            r5 = 0
            if (r2 >= r3) goto Lce
            r1 = r4[r2]
            java.lang.String r0 = r1.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto Lca
            X.0xgJ r0 = r1.LJ()
            if (r0 == 0) goto Lce
            X.0xgI r3 = r0.LJFF()
            if (r3 == 0) goto Lce
        L38:
            com.bytedance.dux.text.DuxTextView r1 = r9.LJJIL()
            java.lang.String r0 = r3.LIZIZ()
            r1.setText(r0)
            androidx.appcompat.widget.SwitchCompat r2 = r9.LJJIJL()
            java.lang.Boolean r1 = r3.LIZ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2.setChecked(r0)
        L54:
            com.bytedance.dux.text.DuxTextView r1 = r9.LJJIL()
            r0 = 1097859072(0x41700000, float:15.0)
            r2 = 2
            r1.setTextSize(r2, r0)
            com.bytedance.dux.text.DuxTextView r1 = r9.LJJIJLIJ()
            r0 = 1095761920(0x41500000, float:13.0)
            r1.setTextSize(r2, r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r9.z
            androidx.appcompat.widget.SwitchCompat r0 = r9.LJJIJL()
            boolean r0 = r0.isChecked()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.setValue(r0)
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            r1 = 1098907648(0x41800000, float:16.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r0, r1)
            int r0 = (int) r0
            com.bytedance.im.sugar.input.IMViewExtKt.LJIIIIZZ(r6, r0)
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r0, r1)
            int r0 = (int) r0
            com.bytedance.im.sugar.input.IMViewExtKt.LIZJ(r6, r0)
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 1101004800(0x41a00000, float:20.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            com.bytedance.im.sugar.input.IMViewExtKt.setTopMargin(r6, r0)
            r0 = 2131244780(0x7f0836ec, float:1.8106018E38)
            r6.setBackgroundResource(r0)
            X.0xga r0 = r9.y
            X.0FSp r1 = r0.d
            if (r1 == 0) goto Lb2
            java.lang.Class<com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ServiceGroupCreateChooseMemberLimitBlock> r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ServiceGroupCreateChooseMemberLimitBlock.class
            java.lang.Object r5 = r1.LIZ(r0)
        Lb2:
            com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ServiceGroupCreateChooseMemberLimitBlock r5 = (com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ServiceGroupCreateChooseMemberLimitBlock) r5
            if (r5 == 0) goto Lc9
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r5.G
            if (r2 == 0) goto Lc9
            kotlin.jvm.internal.ALambdaS920S0100000_36 r1 = new kotlin.jvm.internal.ALambdaS920S0100000_36
            r0 = 172(0xac, float:2.41E-43)
            r1.<init>(r9, r0)
            X.03KF r0 = new X.03KF
            r0.<init>(r1)
            r2.observe(r9, r0)
        Lc9:
            return
        Lca:
            int r2 = r2 + 1
            goto L1d
        Lce:
            X.0xgL[] r4 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZIZ()
            int r3 = r4.length
        Ld3:
            if (r7 >= r3) goto Lef
            r2 = r4[r7]
            java.lang.String r1 = r2.LJI()
            java.lang.String r0 = "base"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lff
            X.0xgJ r0 = r2.LJ()
            if (r0 == 0) goto Lef
            X.0xgI r3 = r0.LJFF()
            if (r3 != 0) goto L38
        Lef:
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            X.0xgJ r0 = r0.LJ()
            if (r0 == 0) goto L54
            X.0xgI r3 = r0.LJFF()
            if (r3 == 0) goto L54
            goto L38
        Lff:
            int r7 = r7 + 1
            goto Ld3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1832620xgH.onCreate():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(boolean z) {
        this.z.postValue(Boolean.valueOf(z));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1832620xgH(C1832810xga rootBlock) {
        super(new C0FQ7(null, null, 0, 63));
        Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
        this.y = rootBlock;
        this.z = new MutableLiveData<>();
    }
}
