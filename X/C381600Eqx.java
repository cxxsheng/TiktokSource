package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381600Eqx implements InterfaceC378900Emb {
    public static final C381600Eqx LIZ = new C381600Eqx();

    public final void LIZIZ(InterfaceC381580Eqv model) {
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            LIZ(model);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.aw.i.pla.hos.bu.rel1.con29.ContactExportBridgeServiceImpl", "updatePinyin", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(InterfaceC381580Eqv interfaceC381580Eqv) {
        LocalizeUserEntity localizeUserEntity;
        String nicknameValue;
        if ((interfaceC381580Eqv instanceof LocalizeUserEntity) && (localizeUserEntity = (LocalizeUserEntity) interfaceC381580Eqv) != null) {
            String remarkNameSafely = localizeUserEntity.getRemarkNameSafely();
            if (remarkNameSafely.length() > 0) {
                nicknameValue = remarkNameSafely;
            } else {
                nicknameValue = localizeUserEntity.getNicknameValue();
            }
            String strLJ = C194978119x.LJ(nicknameValue);
            localizeUserEntity.setSortWeight(C194980119z.LIZ().LIZ.LIZ(strLJ));
            localizeUserEntity.setInitialLetter(C194980119z.LIZ().LIZ.LIZIZ(strLJ));
            String strLJ2 = C194978119x.LJ(remarkNameSafely);
            Intrinsics.checkNotNullExpressionValue(strLJ2, "hanziToPinyin(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strLJ2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            localizeUserEntity.setRemarkPinyin(lowerCase);
            String strLJFF = C194978119x.LJFF(remarkNameSafely);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "hanziToPinyinInitial(...)");
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String lowerCase2 = strLJFF.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            localizeUserEntity.setRemarkInitial(lowerCase2);
            String strLJ3 = C194978119x.LJ(localizeUserEntity.getNicknameValue());
            Intrinsics.checkNotNullExpressionValue(strLJ3, "hanziToPinyin(...)");
            Locale locale3 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
            String lowerCase3 = strLJ3.toLowerCase(locale3);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            localizeUserEntity.setNickNamePinyin(lowerCase3);
            String strLJFF2 = C194978119x.LJFF(localizeUserEntity.getNicknameValue());
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "hanziToPinyinInitial(...)");
            Locale locale4 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
            String lowerCase4 = strLJFF2.toLowerCase(locale4);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            localizeUserEntity.setNickNameInitial(lowerCase4);
        }
    }
}
