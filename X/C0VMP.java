package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.experiment.UserCacheOptSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.experiment.UserCacheOpt;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.cache.BaseCache;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import java.lang.reflect.Type;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VMP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VMP {
    public static final C0VMP LJIIIIZZ = C0VMY.LIZ;
    public volatile String LIZIZ;
    public final ReentrantReadWriteLock.ReadLock LJFF;
    public final ReentrantReadWriteLock.WriteLock LJI;
    public final User LJII;
    public final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme_user", 4);
    public String LIZJ = "";
    public final C0VMU LIZLLL = new BaseCache<User>() { // from class: X.0VMU
        @Override // com.ss.android.ugc.aweme.user.cache.BaseCache
        public final String LJI() {
            return "aweme_user";
        }

        @Override // com.ss.android.ugc.aweme.user.cache.BaseCache
        public final Type LJ() {
            return User.class;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ss.android.ugc.aweme.user.cache.BaseCache
        public final synchronized void LIZJ() {
            super.LIZJ();
            UserCacheOpt userCacheOpt = UserCacheOpt.LIZ;
            User user = (User) this.LIZ;
            String strLIZLLL = LIZLLL(this.LIZIZ);
            userCacheOpt.getClass();
            UserCacheOpt.LIZIZ(user, strLIZLLL);
        }

        @Override // com.ss.android.ugc.aweme.user.cache.BaseCache
        public final String LIZLLL(String userId) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(userId);
            sb.append("_aweme_user_info");
            return StringBuilderCache.release(sb);
        }

        @Override // com.ss.android.ugc.aweme.user.cache.BaseCache
        public final synchronized void LIZIZ(String uid) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            super.LIZIZ(uid);
            UserCacheOpt userCacheOpt = UserCacheOpt.LIZ;
            String repoName = LIZLLL(uid);
            userCacheOpt.getClass();
            Intrinsics.checkNotNullParameter(repoName, "repoName");
            if (UserCacheOpt.LIZ() != 0 && ((Boolean) UserCacheOpt.LIZJ.getValue()).booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, 1).clear();
            }
        }

        @Override // com.ss.android.ugc.aweme.user.cache.BaseCache
        public final User LIZ(String jsonStr) {
            User user;
            Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
            long jCurrentTimeMillis = System.currentTimeMillis();
            UserCacheOpt userCacheOpt = UserCacheOpt.LIZ;
            String repoName = LIZLLL(this.LIZIZ);
            userCacheOpt.getClass();
            Intrinsics.checkNotNullParameter(repoName, "repoName");
            User user2 = null;
            if (UserCacheOpt.LIZ() != 0 && ((Boolean) UserCacheOpt.LIZJ.getValue()).booleanValue()) {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, 1);
                long j = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("aweme_version_key", -1L);
                if (j != AppContextManager.INSTANCE.getUpdateVersionCode()) {
                    if (j != -1) {
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.clear();
                    }
                } else {
                    byte[] bytes = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBytes("aweme_user_key", null);
                    if (bytes != null) {
                        try {
                            user2 = (User) AutoParcelManager.getInstance().unparcel(bytes, User.class);
                            if (user2 != null) {
                                user = user2;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.use49", "reaus", "java/lang/Throwable", ProfileManager.VERSION);
                            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.clear();
                        }
                    }
                }
                Object value = this.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                user = (User) GsonProtectorUtils.fromJson(C18QQ.LIZ((Gson) value), jsonStr, User.class);
            } else {
                Object value2 = this.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                user = (User) GsonProtectorUtils.fromJson(C18QQ.LIZ((Gson) value2), jsonStr, User.class);
            }
            System.currentTimeMillis();
            if (user != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load success: uid:");
                sb.append(user.getUid());
                sb.append(" is_phone_binded(");
                sb.append(user.isPhoneBinded());
                sb.append(')');
                AccountLog.LIZ(6, "AccountAlogHelper-UserStore", StringBuilderCache.release(sb));
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (user != null) {
                C997103oM.LIZ.LJ(jCurrentTimeMillis2, "get_local_user_duration");
            }
            if (user2 != null) {
                UserCacheOpt.LIZ.getClass();
                UserCacheOpt.LIZIZ = true;
            }
            return user;
        }
    };
    public final C0VMV LJ = new BaseCache<C0VVW>() { // from class: X.0VMV
        @Override // com.ss.android.ugc.aweme.user.cache.BaseCache
        public final String LJI() {
            return "local_user";
        }

        @Override // com.ss.android.ugc.aweme.user.cache.BaseCache
        public final Type LJ() {
            return C0VVW.class;
        }

        @Override // com.ss.android.ugc.aweme.user.cache.BaseCache
        public final String LIZLLL(String userId) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(userId);
            sb.append("_local_user_info");
            return StringBuilderCache.release(sb);
        }
    };

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0VMU] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0VMV] */
    public C0VMP() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.LJFF = reentrantReadWriteLock.readLock();
        this.LJI = reentrantReadWriteLock.writeLock();
        this.LJII = new User();
    }

    public final String LIZJ() {
        String str = "0";
        if (this.LIZIZ != null) {
            String str2 = this.LIZIZ;
            if (str2 == null) {
                return "0";
            }
            return str2;
        }
        this.LJFF.lock();
        try {
            if (this.LIZIZ == null) {
                this.LIZIZ = this.LIZ.getString("current_foreground_uid", "0");
            }
            String str3 = this.LIZIZ;
            if (str3 != null) {
                str = str3;
            }
            return str;
        } finally {
            this.LJFF.unlock();
        }
    }

    public final synchronized String LIZLLL() {
        boolean z;
        if (this.LIZJ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.LIZJ;
        }
        String string = this.LIZ.getString("latest_logged_in_uid_list", "0");
        if (string == null) {
            string = "0";
        }
        this.LIZJ = string;
        return string;
    }

    public final User LIZ(String uid) {
        User user;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (((Boolean) UserCacheOptSettings.LIZ.getValue()).booleanValue()) {
            user = this.LJII;
        } else {
            user = new User();
        }
        user.setUid(uid);
        user.setAllowStatus(1);
        user.setUserType(2);
        return user;
    }

    public final void LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LJI.lock();
        try {
            if (TextUtils.equals(uid, LIZJ())) {
                LJ("0");
            }
            LIZIZ(uid);
            LIZIZ(uid);
        } finally {
            this.LJI.unlock();
        }
    }

    public final void LJ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LJI.lock();
        try {
            this.LIZIZ = userId;
            this.LIZ.edit().putString("current_foreground_uid", userId).apply();
        } finally {
            this.LJI.unlock();
        }
    }
}
