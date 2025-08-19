package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.helper.ProfilePreloadHelper;
import com.ss.android.ugc.aweme.profile.presenter.RelationReasonPresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;

/* renamed from: X.10fq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19347110fq extends C2244551CmQ<C0G80<UserResponse>, C0W3G> {
    public String a;
    public String b;

    public C19347110fq() {
        final RelationReasonPresenter relationReasonPresenter = (RelationReasonPresenter) this;
        bindModel(new C0G80<UserResponse>() { // from class: X.10fr
            @Override // X.C0G80
            public final boolean checkParams(Object... objArr) {
                if (objArr == null || objArr.length != 1 || !(objArr[0] instanceof C19346110fg)) {
                    return false;
                }
                return true;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... objArr) {
                C19346110fg c19346110fg = (C19346110fg) objArr[0];
                C19347110fq c19347110fq = relationReasonPresenter;
                String str = c19346110fg.LIZ;
                c19347110fq.a = str;
                c19347110fq.b = c19346110fg.LIZIZ;
                if (!TextUtils.isEmpty(str)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("from_preload", Boolean.FALSE);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_user_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.presenter.UserProfilePresenter", "com.ss.android.ugc.aweme.profile.presenter.UserProfilePresenter$1", "sendRequest", "([Ljava/lang/Object;)Z", "0");
                }
                ALog.d("Net_Diag", "from presenter profile_user_request.");
                if (!TextUtils.isEmpty(relationReasonPresenter.b)) {
                    relationReasonPresenter.getClass();
                    if (C19347110fq.LJJJJLI(c19346110fg)) {
                        WeakHandler weakHandler = this.mHandler;
                        C19347110fq c19347110fq2 = relationReasonPresenter;
                        String str2 = c19347110fq2.b;
                        String str3 = c19347110fq2.a;
                        int iLJJJJL = c19347110fq2.LJJJJL();
                        int i = c19346110fg.LJFF;
                        String str4 = c19346110fg.LIZJ;
                        Integer num = c19346110fg.LJ;
                        c19346110fg.LJIILIIL.booleanValue();
                        C19385110ly.LJ(weakHandler, 2, str2, str3, iLJJJJL, i, str4, num);
                    } else {
                        WeakHandler weakHandler2 = this.mHandler;
                        C19347110fq c19347110fq3 = relationReasonPresenter;
                        C19385110ly.LIZJ(weakHandler2, c19347110fq3.b, c19347110fq3.LJJJJL(), c19346110fg.LJFF, c19346110fg.LIZJ, c19346110fg.LIZLLL, c19346110fg.LJ, c19346110fg);
                    }
                } else {
                    relationReasonPresenter.getClass();
                    if (C19347110fq.LJJJJLI(c19346110fg)) {
                        WeakHandler weakHandler3 = this.mHandler;
                        C19347110fq c19347110fq4 = relationReasonPresenter;
                        String str5 = c19347110fq4.b;
                        String str6 = c19347110fq4.a;
                        int iLJJJJL2 = c19347110fq4.LJJJJL();
                        int i2 = c19346110fg.LJFF;
                        String str7 = c19346110fg.LIZJ;
                        Integer num2 = c19346110fg.LJ;
                        c19346110fg.LJIILIIL.booleanValue();
                        C19385110ly.LJ(weakHandler3, 3, str5, str6, iLJJJJL2, i2, str7, num2);
                    } else {
                        WeakHandler weakHandler4 = this.mHandler;
                        C19347110fq c19347110fq5 = relationReasonPresenter;
                        C19385110ly.LIZIZ(weakHandler4, c19347110fq5.a, c19347110fq5.LJJJJL(), c19346110fg.LJFF, c19346110fg.LIZJ, c19346110fg.LIZLLL, c19346110fg.LJ, c19346110fg);
                    }
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                relationReasonPresenter.getClass();
                eventMapBuilder.appendParam("enter_from", (String) null);
                eventMapBuilder.appendParam("sec_uid", relationReasonPresenter.b);
                eventMapBuilder.appendParam("uid", relationReasonPresenter.a);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_request_request", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.presenter.UserProfilePresenter", "com.ss.android.ugc.aweme.profile.presenter.UserProfilePresenter$1", "sendRequest", "([Ljava/lang/Object;)Z", "0");
                return true;
            }
        });
    }

    public final int LJJJJL() {
        if (TextUtils.equals(null, "music_detail")) {
            return 1;
        }
        if (TextUtils.equals(null, "prop_page")) {
            return 3;
        }
        return 0;
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        return super.sendRequest(objArr);
    }

    public static boolean LJJJJLI(C19346110fg c19346110fg) {
        if (C1975507hm.LIZ()) {
            if (ProfilePreloadHelper.LJII(c19346110fg.LIZIZ, c19346110fg.LIZ) && TextUtils.equals("UserProfileFragment_initUserData", c19346110fg.LIZJ)) {
                return true;
            }
            ProfilePreloadHelper.LJIIIIZZ();
            return false;
        }
        return false;
    }
}
