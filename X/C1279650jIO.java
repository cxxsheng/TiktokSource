package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jIO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279650jIO {
    public final int LIZ = 1;
    public final InterfaceC1279640jIN LIZIZ;
    public final Keva LIZJ;
    public final String LIZLLL;
    public final C1279600jIJ LJ;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.friends.model.RecentFriendModel LIZ() {
        /*
            r7 = this;
            com.bytedance.keva.Keva r2 = r7.LIZJ
            java.lang.String r1 = "key_cached_uid_set"
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
            java.util.Set r1 = r2.getStringSet(r1, r0)
            java.lang.String r0 = r7.LIZLLL
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L57
            X.0jIJ r0 = r7.LJ
            bytedance.io.BdFile r0 = r0.LIZIZ
            boolean r0 = r0.exists()
            if (r0 == 0) goto L57
            com.bytedance.keva.Keva r3 = r7.LIZJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "key_cached_uid_prefix_"
            r1.append(r0)
            java.lang.String r0 = r7.LIZLLL
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            long r4 = r3.getLong(r2, r0)
            com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r2 = "mention_list_expiration"
            r0 = 144000(0x23280, double:7.11455E-319)
            long r2 = r3.getLongValue(r2, r0)
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            long r4 = r4 + r2
            long r1 = java.lang.System.currentTimeMillis()
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto L57
            r0 = 1
        L53:
            r6 = 0
            if (r0 != 0) goto L59
            return r6
        L57:
            r0 = 0
            goto L53
        L59:
            X.0jIJ r1 = r7.LJ
            java.lang.String r5 = "1"
            java.lang.String r4 = "gsum1fri"
            java.lang.String r3 = "c.s.a.u.aw.fri.sum.ca.sum1"
            bytedance.io.BdFile r0 = r1.LIZIZ
            boolean r0 = r0.exists()
            if (r0 == 0) goto Lad
            bytedance.io.BdFile r1 = r1.LIZIZ
            java.lang.String r0 = "UTF-8"
            java.lang.String r2 = com.ss.android.ugc.aweme.utils.FileUtils.LJ(r1, r0)
            if (r2 == 0) goto Lad
            int r0 = r2.length()
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonProvider.CC.get()     // Catch: java.lang.UnsupportedOperationException -> L93 com.google.gson.JsonParseException -> L9d
            com.google.gson.Gson r1 = r0.getGson()     // Catch: java.lang.UnsupportedOperationException -> L93 com.google.gson.JsonParseException -> L9d
            X.0jIR r0 = new X.0jIR     // Catch: java.lang.UnsupportedOperationException -> L93 com.google.gson.JsonParseException -> L9d
            r0.<init>()     // Catch: java.lang.UnsupportedOperationException -> L93 com.google.gson.JsonParseException -> L9d
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.UnsupportedOperationException -> L93 com.google.gson.JsonParseException -> L9d
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r2, r0)     // Catch: java.lang.UnsupportedOperationException -> L93 com.google.gson.JsonParseException -> L9d
            com.ss.android.ugc.aweme.friends.model.RecentFriendModel r0 = (com.ss.android.ugc.aweme.friends.model.RecentFriendModel) r0     // Catch: java.lang.UnsupportedOperationException -> L93 com.google.gson.JsonParseException -> L9d
            if (r0 == 0) goto Lad
            return r0
        L93:
            r1 = move-exception
            java.lang.String r0 = "java/lang/UnsupportedOperationException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            return r6
        L9d:
            r1 = move-exception
            java.lang.String r0 = "com/google/gson/JsonParseException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            java.lang.String r0 = r1.toString()
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
        Lad:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1279650jIO.LIZ():com.ss.android.ugc.aweme.friends.model.RecentFriendModel");
    }

    public C1279650jIO(C1279620jIL c1279620jIL) {
        this.LIZIZ = c1279620jIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("summon_cache_repo");
        sb.append(1);
        this.LIZJ = Keva.getRepo(StringBuilderCache.release(sb));
        String uid = AccountProxyService.userService().getCurUserId();
        this.LIZLLL = uid;
        Intrinsics.checkNotNullExpressionValue(uid, "uid");
        this.LJ = new C1279600jIJ(uid, 1);
    }

    public final void LIZIZ(final RecentFriendModel recentFriendModel) {
        List<User> listTake;
        Intrinsics.checkNotNullParameter(recentFriendModel, "recentFriendModel");
        if (recentFriendModel.getUsers() == null) {
            return;
        }
        List<User> users = recentFriendModel.getUsers();
        int size = 0;
        if (users != null && users.isEmpty()) {
            return;
        }
        List<User> users2 = recentFriendModel.getUsers();
        if (users2 != null) {
            size = users2.size();
        }
        if (size > SettingsManager.getInstance().getIntValue("mention_list_max_num", 100)) {
            List<User> users3 = recentFriendModel.getUsers();
            if (users3 != null) {
                listTake = CollectionsKt___CollectionsKt.take(users3, SettingsManager.getInstance().getIntValue("mention_list_max_num", 100));
            } else {
                listTake = null;
            }
            recentFriendModel.setUsers(listTake);
        }
        final ALambdaS858S0100000_27 aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(this, 151);
        final C1279600jIJ c1279600jIJ = this.LJ;
        final AFLambdaS325S0000000_27 onFail = AFLambdaS325S0000000_27.get$arr$(923);
        c1279600jIJ.getClass();
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Observable.create(new ObservableOnSubscribe() { // from class: X.0jII
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Object> it) throws IOException {
                Intrinsics.checkNotNullParameter(it, "it");
                if (!c1279600jIJ.LIZ.exists()) {
                    it.onComplete();
                    return;
                }
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(c1279600jIJ.LIZIZ));
                try {
                    outputStreamWriter.write(GsonProvider.CC.get().getGson().toJson(recentFriendModel));
                    outputStreamWriter.close();
                    it.onComplete();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.sum.ca.SummonCacheFileManager$dumpSummonFriends$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(e.toString());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    it.onError(e);
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Object>() { // from class: X.02NW
            @Override // io.reactivex.Observer
            public final void onNext(Object p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                aLambdaS858S0100000_27.invoke();
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                onFail.invoke();
            }
        });
        InterfaceC1279640jIN interfaceC1279640jIN = this.LIZIZ;
        if (interfaceC1279640jIN != null) {
            interfaceC1279640jIN.LIZ(this.LIZ);
        }
    }
}
