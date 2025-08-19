package X;

import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.model.ActionStatus;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eK2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088470eK2 extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.forward, SceneType.longVideo, SceneType.xiGua, SceneType.timerAweme, SceneType.others, SceneType.isprivate, SceneType.knowledge, SceneType.friendVisible, SceneType.privacyAwemeOrAuthor});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082b48);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.DOWNLOAD.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082b4a);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        if (C20722815wF.LIZIZ.LJ(this.LIZ.LIZ()).LIZ == ActionStatus.NORMAL) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        boolean z;
        Aweme awemeLIZ = this.LIZ.LIZ();
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        if (!C1085300eEv.LIZ(LJII, interfaceC1082590eAYLIZIZ)) {
            return false;
        }
        C20722815wF c20722815wF = C20722815wF.LIZIZ;
        C1088580eKD c1088580eKD = new C1088580eKD(awemeLIZ);
        if (interfaceC1082590eAYLIZIZ == SceneType.longVideo) {
            z = true;
        } else {
            z = false;
        }
        c1088580eKD.LIZJ = z;
        if (c20722815wF.LJII(new C1088590eKE(c1088580eKD)).LIZ == ActionStatus.HIDDEN) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        List<ImageUrlStruct> list;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            Aweme awemeLIZ = this.LIZ.LIZ();
            boolean z = false;
            if (awemeLIZ.getAwemeType() == 68 && (list = awemeLIZ.images) != null && list.size() == 1) {
                z = true;
            }
            if (z) {
                String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a5d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f117776);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI() {
        /*
            r14 = this;
            X.0eJR r1 = r14.LIZ
            android.content.Context r5 = r1.LIZIZ
            boolean r0 = r5 instanceof android.app.Activity
            if (r0 == 0) goto Lb2
            android.app.Activity r5 = (android.app.Activity) r5
        La:
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r2 = r1.LIZ
            if (r5 == 0) goto Lb5
            if (r2 == 0) goto Lb5
            android.os.Bundle r1 = r2.getExtras()
            com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey r0 = com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey.enterFrom
            java.lang.String r0 = r0.getValue()
            java.lang.String r7 = ""
            java.lang.String r0 = r1.getString(r0, r7)
            if (r0 == 0) goto L23
            r7 = r0
        L23:
            X.0LvQ r0 = X.C1994307ko.b
            r0.getClass()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = X.C562730LvQ.LIZ(r5)
            java.lang.String r1 = r0.getEventType()
            java.lang.String r0 = "offline_mode"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r1 = 1
            if (r0 == 0) goto L55
            X.0eJR r0 = r14.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ()
            java.lang.String r4 = r0.getAid()
            if (r4 == 0) goto L55
            int r0 = com.ss.android.ugc.aweme.experiment.OfflineABConfig.LIZ()
            if (r0 == r1) goto L52
            int r3 = com.ss.android.ugc.aweme.experiment.OfflineABConfig.LIZ()
            r0 = 2
            if (r3 != r0) goto L55
        L52:
            X.C20187213s3.LJIIJJI(r4)
        L55:
            X.0eJR r0 = r14.LIZ
            int r11 = r0.LIZJ()
            X.0eJR r0 = r14.LIZ
            X.0eAY r12 = r0.LIZIZ()
            com.ss.android.ugc.aweme.share.ShareActionService r4 = com.ss.android.ugc.aweme.share.ShareActionImpl.LJJJLIIL()
            X.0eJR r0 = r14.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.LIZ()
            boolean r0 = r3.isForwardAweme()
            if (r0 == 0) goto Lb0
            boolean r0 = r3.isReversionForwardAweme()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getForwardItem()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getForwardItem()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isDelete()
            if (r0 != 0) goto Lb0
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r3.getForwardItem()
            if (r6 == 0) goto Lb0
            r6.setInnerForwardAweme(r1)
            java.lang.String r0 = r3.getAuthorUid()
            r6.setRepostUserId(r0)
            java.lang.String r0 = r3.getAid()
            r6.setRepostGroupId(r0)
        La1:
            r9 = 0
            r8 = 1
            java.lang.String r10 = "click_download_icon"
            r13 = r9
            com.ss.android.ugc.aweme.share.improve.action.DownloadAction r0 = r4.LJJJ(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r0 == 0) goto Laf
            r0.execute(r5, r2)
        Laf:
            return r1
        Lb0:
            r6 = r3
            goto La1
        Lb2:
            r5 = 0
            goto La
        Lb5:
            java.lang.String r2 = "DownloadFunction context or sharePackage is null"
            r1 = 14
            r0 = 0
            X.C559630LqQ.LJFF(r2, r0, r0, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1088470eK2.LJIIJJI():boolean");
    }
}
