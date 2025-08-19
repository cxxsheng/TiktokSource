package X;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.entity.SpannableType;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0rJ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1587630rJ8 extends AbstractC1587520rIx<IMemberMessage> implements InterfaceC1587490rIu {
    @Override // X.AbstractC1587520rIx
    public final void LJJIIZI() {
    }

    @Override // X.AbstractC1587520rIx
    public int LJIIL() {
        return LJJIZ(SpannableType.DISPLAY_TEXT, false, false);
    }

    @Override // X.AbstractC1587520rIx
    public int LJIJI() {
        return LJJJ(false);
    }

    @Override // X.AbstractC1587520rIx
    public final IPublicAreaCommon LJJ() {
        T t2 = this.LIZIZ;
        if (t2 != 0) {
            return ((IPublicScreenMessage) t2).getOrInitPublicAreaCommon();
        }
        return super.LJJ();
    }

    @Override // X.AbstractC1587520rIx
    public final IBaseUser LJJIFFI() {
        return ((IMemberMessage) this.LIZIZ).getUser();
    }

    @Override // X.AbstractC1587520rIx
    public final void LJJIJIIJI() {
        if (LJJIFFI() == null) {
            return;
        }
        LIZ(LJJIFFI(), ReportObject.User, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0  */
    @Override // X.AbstractC1587520rIx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.text.Spannable LJ() {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1587630rJ8.LJ():android.text.Spannable");
    }

    @Override // X.AbstractC1587520rIx
    public Spannable LJFF() {
        switch ((int) ((IMemberMessage) this.LIZIZ).getAction()) {
            case 1:
                return C1587660rJB.LJ(((IMemberMessage) this.LIZIZ).getUser(), "  ", ((IMemberMessage) this.LIZIZ).getActionContent(), LJJJ(true), LJJIZ(SpannableType.NORMAL, true, false), null);
            case 2:
            case 7:
            default:
                return C1587660rJB.LJ(((IMemberMessage) this.LIZIZ).getUser(), "  ", ((IMemberMessage) this.LIZIZ).getActionContent(), LJJJ(false), LJJIZ(SpannableType.NORMAL, false, false), null);
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
                return C1587660rJB.LIZIZ(LJJIZ(SpannableType.NORMAL, false, true), ((IMemberMessage) this.LIZIZ).getActionContent());
            case 8:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Top");
                sb.append(((IMemberMessage) this.LIZIZ).getTopUserNo());
                String strRelease = StringBuilderCache.release(sb);
                String actionContent = ((IMemberMessage) this.LIZIZ).getActionContent();
                if (C1639130seC.LIZ(C1621630sBy.LJI())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(((IMemberMessage) this.LIZIZ).getTopUserNo());
                    sb2.append("Top");
                    strRelease = StringBuilderCache.release(sb2);
                    StringBuffer stringBuffer = new StringBuffer(actionContent);
                    stringBuffer.reverse();
                    actionContent = stringBuffer.toString();
                }
                String[] strArrSplit = actionContent.split(strRelease);
                if (strArrSplit[0].length() == ((IMemberMessage) this.LIZIZ).getActionContent().length()) {
                    return C1596160rWt.LIZ;
                }
                SpannableString spannableString = new SpannableString(((IMemberMessage) this.LIZIZ).getActionContent());
                int iLJJIZ = LJJIZ(SpannableType.NORMAL, false, true);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(iLJJIZ);
                ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(iLJJIZ);
                ForegroundColorSpan foregroundColorSpan3 = new ForegroundColorSpan(iLJJIZ);
                spannableString.setSpan(foregroundColorSpan2, 0, strArrSplit[0].length(), 18);
                spannableString.setSpan(foregroundColorSpan, strArrSplit[0].length(), strArrSplit[0].length() + strRelease.length(), 18);
                spannableString.setSpan(foregroundColorSpan3, strArrSplit[0].length() + strRelease.length(), ((IMemberMessage) this.LIZIZ).getActionContent().length(), 18);
                return spannableString;
        }
    }

    public final int LJJJ(boolean z) {
        if (z) {
            C1587460rIr.LIZ(this.LJIIIIZZ);
            return C1587660rJB.LIZ(R.color.__res_0x7f061ff4);
        }
        C1587460rIr.LIZ(this.LJIIIIZZ);
        return C1587660rJB.LIZ(R.color.__res_0x7f061ff4);
    }

    public C1587630rJ8(IMemberMessage iMemberMessage, MessageSceneType messageSceneType) {
        super(iMemberMessage, messageSceneType);
    }

    public static int LJJIZ(SpannableType spannableType, boolean z, boolean z2) {
        if (spannableType == SpannableType.MINI_CARD) {
            return C1587660rJB.LIZ(R.color.__res_0x7f0620e6);
        }
        if (z) {
            return C1587660rJB.LIZ(R.color.__res_0x7f061dc4);
        }
        if (z2) {
            return C1587660rJB.LIZ(R.color.__res_0x7f0620bf);
        }
        return C1587660rJB.LIZ(R.color.__res_0x7f061ff9);
    }

    @Override // X.InterfaceC1587490rIu
    public final void LIZ(IBaseUser iBaseUser, ReportObject reportObject, boolean z) {
        if (z) {
            LJJIL("text_user");
        } else {
            LJJIL("default_user");
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(iBaseUser);
        userProfileEvent.setClickUserPosition("personal_profile");
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
        if (((IMemberMessage) this.LIZIZ).getAction() == 1) {
            userProfileEvent.setReportType("data_card_incomeinfo");
        }
        RxBus.LIZJ().LIZ(userProfileEvent);
    }
}
