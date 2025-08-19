package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eK3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088480eK3 extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.forward, SceneType.friendVisible, SceneType.privacyAwemeOrAuthor, SceneType.others});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082c6c);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.DUET.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082c6f);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1126b6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        IExternalService.Companion companion = IExternalService.Companion;
        if (!IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isFixVideoDuetEntrance() && !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isHtsStrengthenShootSameEntrance()) {
            return true;
        }
        return LJIILL();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        Bundle extras;
        String string;
        IExternalService.Companion companion = IExternalService.Companion;
        if ((IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isFixVideoDuetEntrance() || IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isHtsStrengthenShootSameEntrance()) && !LIZJ()) {
            DmtToast.makeNeutralToast(this.LIZ.LIZIZ, "该作品不支持合拍").show();
            return true;
        }
        SharePackage sharePackage = this.LIZ.LIZ;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        C1088100eJR c1088100eJR = this.LIZ;
        Context context = c1088100eJR.LIZIZ;
        SharePackage sharePackage2 = c1088100eJR.LIZ;
        if (context != null && sharePackage2 != null) {
            C1088560eKB c1088560eKBLJJJJL = ShareActionImpl.LJJJLIIL().LJJJJL(LJIILJJIL(this.LIZ.LIZ()), str);
            if (c1088560eKBLJJJJL != null) {
                c1088560eKBLJJJJL.execute(context, sharePackage2);
            }
            return true;
        }
        C559630LqQ.LJFF("DuetFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }

    public final boolean LJIILL() {
        boolean z = false;
        if (!C1085300eEv.LIZ(LJII, this.LIZ.LIZIZ()) || C21629519e6.LJIILIIL(this.LIZ.LIZ())) {
            return false;
        }
        Aweme awemeLJIILJJIL = LJIILJJIL(this.LIZ.LIZ());
        C20722815wF c20722815wF = C20722815wF.LIZIZ;
        C1088580eKD c1088580eKD = new C1088580eKD(awemeLJIILJJIL);
        if (this.LIZ.LIZIZ() == SceneType.longVideo) {
            z = true;
        }
        c1088580eKD.LIZJ = z;
        return c20722815wF.LJI(new C1088590eKE(c1088580eKD));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[PHI: r12
      0x0045: PHI (r12v2 java.lang.String) = (r12v0 java.lang.String), (r12v3 java.lang.String) binds: [B:15:0x0043, B:13:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            r20 = this;
            com.ss.android.ugc.aweme.services.IExternalService$Companion r3 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r13 = 0
            r2 = 1
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r3, r13, r2, r13)
            com.ss.android.ugc.aweme.services.external.IABTestService r0 = r0.abTestService()
            boolean r0 = r0.isFixVideoDuetEntrance()
            if (r0 != 0) goto L84
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r3, r13, r2, r13)
            com.ss.android.ugc.aweme.services.external.IABTestService r0 = r0.abTestService()
            boolean r0 = r0.isHtsStrengthenShootSameEntrance()
            if (r0 != 0) goto L84
            r1 = r20
            X.0eJR r0 = r1.LIZ
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r6 = r0.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.LIZ()
            boolean r5 = r1.LJIILL()
            if (r5 == 0) goto L83
            java.lang.String r11 = ""
            if (r6 == 0) goto L42
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto L42
            java.lang.String r0 = "enter_from"
            java.lang.String r12 = r1.getString(r0, r11)
            if (r12 != 0) goto L45
        L42:
            r12 = r11
            if (r6 == 0) goto L54
        L45:
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto L54
            java.lang.String r0 = "enter_method"
            java.lang.String r0 = r1.getString(r0, r11)
            if (r0 == 0) goto L54
            r11 = r0
        L54:
            com.ss.android.ugc.aweme.services.external.DuetMobEventConfig r6 = new com.ss.android.ugc.aweme.services.external.DuetMobEventConfig
            java.lang.String r7 = "duet_entrance_show"
            java.lang.String r8 = r4.duetOriginItemId
            if (r8 != 0) goto L60
            java.lang.String r8 = r4.getAid()
        L60:
            java.lang.String r9 = r4.getAid()
            r10 = 0
            int r0 = X.C21629519e6.LIZJ(r4)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r0)
            java.lang.String r17 = "duet"
            r14 = r13
            r15 = r13
            r16 = r13
            r18 = r13
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r3, r13, r2, r13)
            com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService r0 = r0.duetAndDuetSingService()
            r0.mobEvent(r6)
        L83:
            return r5
        L84:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1088480eK3.LIZ():boolean");
    }

    public final Aweme LJIILJJIL(Aweme aweme) {
        Aweme forwardItem;
        if (aweme.isForwardAweme() && aweme.isReversionForwardAweme() && aweme.getForwardItem() != null) {
            Aweme forwardItem2 = aweme.getForwardItem();
            Intrinsics.checkNotNull(forwardItem2);
            if (forwardItem2.isDelete() || (forwardItem = aweme.getForwardItem()) == null) {
                return aweme;
            }
            forwardItem.setInnerForwardAweme(true);
            forwardItem.setRepostUserId(aweme.getAuthorUid());
            forwardItem.setRepostGroupId(aweme.getAid());
            return forwardItem;
        }
        return aweme;
    }
}
