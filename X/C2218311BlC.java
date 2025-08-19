package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.discover.absettings.SearchTranscodeDialogSettings;
import com.ss.android.ugc.aweme.search.abtest.experiment.NovelTranscodeDefaultEnable;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BlC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218311BlC {
    public static final boolean LIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (NovelTranscodeDefaultEnable.LIZ()) {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_transcode", 1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_novel_transcode_enable");
            sb.append(userId);
            return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean(StringBuilderCache.release(sb), true);
        }
        return LIZIZ(userId);
    }

    public static final boolean LIZIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Keva repo = Keva.getRepo("keva_transcode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_transcode_enable");
        sb.append(userId);
        return repo.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static final Set<String> LIZJ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Keva repo = Keva.getRepo("keva_transcode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_transcode_user_close_urls");
        sb.append(userId);
        Set<String> stringSet = repo.getStringSet(StringBuilderCache.release(sb), SetsKt__SetsKt.emptySet());
        Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
        return stringSet;
    }

    public static final boolean LIZLLL(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_transcode", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_novel_auto_show_transcode_dialog");
        sb.append(userId);
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean(StringBuilderCache.release(sb), true);
    }

    public static final boolean LJIIIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_transcode", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_video_auto_show_transcode_dialog");
        sb.append(userId);
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean(StringBuilderCache.release(sb), true);
    }

    public static final void LJII(String userId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Keva repo = Keva.getRepo("keva_transcode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_transcode_enable");
        sb.append(userId);
        repo.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public static final void LJIIIIZZ(String userId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Keva repo = Keva.getRepo("keva_transcode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_transcode_has_show");
        sb.append(userId);
        repo.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public static final void LJ(String userId, String url) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() == 0) {
            return;
        }
        Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(LIZJ(userId));
        if (mutableSet.contains(url)) {
            mutableSet.remove(url);
            Keva repo = Keva.getRepo("keva_transcode");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_transcode_user_close_urls");
            sb.append(userId);
            repo.storeStringSet(StringBuilderCache.release(sb), mutableSet);
        }
    }

    public static final void LJI(String userId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (NovelTranscodeDefaultEnable.LIZ()) {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_transcode", 1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_novel_transcode_enable");
            sb.append(userId);
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean(StringBuilderCache.release(sb), z);
            return;
        }
        LJII(userId, z);
    }

    public static final boolean LJFF(IAccountUserService userService, boolean z) {
        int maxCountTranscodeDialog;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(userService, "userService");
        String userId = userService.getCurUserId();
        Intrinsics.checkNotNull(userId);
        Intrinsics.checkNotNullParameter(userId, "userId");
        Keva repo = Keva.getRepo("keva_transcode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_transcode_has_show");
        sb.append(userId);
        boolean z2 = false;
        if (!repo.getBoolean(StringBuilderCache.release(sb), false)) {
            Keva repo2 = Keva.getRepo("keva_transcode");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_transcode_dialog_last_shown");
            sb2.append(userId);
            long j = repo2.getLong(StringBuilderCache.release(sb2), 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - j >= 86400000) {
                if (z) {
                    Keva repo3 = Keva.getRepo("keva_transcode");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("key_transcode_dialog_last_shown");
                    sb3.append(userId);
                    repo3.storeLong(StringBuilderCache.release(sb3), jCurrentTimeMillis);
                }
                Keva repo4 = Keva.getRepo("keva_transcode");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("key_transcode_dialog_show_count");
                sb4.append(userId);
                int i = repo4.getInt(StringBuilderCache.release(sb4), 0);
                SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ = SearchTranscodeDialogSettings.LIZ();
                if (transcodeDialogConfigLIZ != null) {
                    maxCountTranscodeDialog = transcodeDialogConfigLIZ.getMaxCountTranscodeDialog();
                } else {
                    maxCountTranscodeDialog = 3;
                }
                if (i < maxCountTranscodeDialog) {
                    z2 = true;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("TranscodeStoreUtils.shouldShowTranscodeDialog: dialogShowCount=");
                sb5.append(i);
                sb5.append("  SearchTranscodeDialogSettings.value?.maxCountTranscodeDialog=");
                SearchTranscodeDialogSettings.TranscodeDialogConfig transcodeDialogConfigLIZ2 = SearchTranscodeDialogSettings.LIZ();
                if (transcodeDialogConfigLIZ2 != null) {
                    numValueOf = Integer.valueOf(transcodeDialogConfigLIZ2.getMaxCountTranscodeDialog());
                } else {
                    numValueOf = null;
                }
                sb5.append(numValueOf);
                sb5.append(' ');
                sb5.append(z2);
                StringBuilderCache.release(sb5);
                return z2;
            }
        }
        return false;
    }
}
