package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0jyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305620jyH implements ITeenAccountService {
    public static final C1305620jyH LIZIZ = new C1305620jyH();
    public final /* synthetic */ ITeenAccountService LIZ = (ITeenAccountService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ITeenAccountService.class));

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void addLoginLogoutListener(C1028703tS c1028703tS) {
        this.LIZ.addLoginLogoutListener(c1028703tS);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void addTeenAccountChangeListener(AbstractC1307960k23 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.addTeenAccountChangeListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final int getAge() {
        return this.LIZ.getAge();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final String getAgeFormat(Integer num, Integer num2) {
        return this.LIZ.getAgeFormat(num, num2);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final TeenUserSelf getCurUser() {
        return this.LIZ.getCurUser();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final String getCurUserId() {
        return this.LIZ.getCurUserId();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final Pair<Integer, String> getGenderAndBirthday() {
        return this.LIZ.getGenderAndBirthday();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final TeenUserSelf getTeenUserCopy() {
        return this.LIZ.getTeenUserCopy();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final boolean hasLogin() {
        return this.LIZ.hasLogin();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final boolean hasPulledUserInfo() {
        return this.LIZ.hasPulledUserInfo();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void queryUser(Integer num, InterfaceC1308090k2G interfaceC1308090k2G) {
        this.LIZ.queryUser(num, interfaceC1308090k2G);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void removeLoginLogoutListener(C1028703tS c1028703tS) {
        this.LIZ.removeLoginLogoutListener(c1028703tS);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void removeTeenAccountChangeListener(AbstractC1307960k23 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.removeTeenAccountChangeListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void showLogin(Context context, String enterFrom, String enterMethod, Bundle bundle, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.showLogin(context, enterFrom, enterMethod, bundle, function0);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.api.ITeenAccountService
    public final void updateCurrentUser(TeenUserSelf userSelf) {
        Intrinsics.checkNotNullParameter(userSelf, "userSelf");
        this.LIZ.updateCurrentUser(userSelf);
    }
}
