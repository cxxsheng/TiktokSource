package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.PublishFailedRecord;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748050TFw implements InterfaceC748040TFv {
    public static final C748050TFw LIZ = new C748050TFw();
    public static final Keva LIZIZ = Keva.getRepo("TOOLS_PUBLISH_REPO_NAME");

    @Override // X.InterfaceC748040TFv
    public final String[] LJI() {
        String[] stringArray = LIZIZ.getStringArray("recent_publish_error_code", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return stringArray;
    }

    @JvmStatic
    public static final String LJIIL() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AUTO_RETRY_CONTROL_INFO-");
        sb.append(currentUserID);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishKV getAutoRetryControlInfo:");
        sb2.append(string);
        C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb2));
        Intrinsics.checkNotNullExpressionValue(string, "also(...)");
        return string;
    }

    @JvmStatic
    public static final int LJIILJJIL() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PUBLISH_PERMISSION_DOT-");
        sb.append(currentUserID);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    @JvmStatic
    public static final int LJIILL() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PUBLISH_PERMISSION_FRIENDS_DAILY_DIALOG_PRIVATE-");
        sb.append(currentUserID);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    @Override // X.InterfaceC748040TFv
    public final String LIZ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DAILY_SHARE_PERMISSION_ON_SECRET_ACCOUNT-");
        sb.append(currentUserID);
        String string = keva.getString(StringBuilderCache.release(sb), ProfileManager.VERSION);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishKV getDailySharePermissionSecret:");
        sb2.append(string);
        C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb2));
        Intrinsics.checkNotNullExpressionValue(string, "also(...)");
        return string;
    }

    @Override // X.InterfaceC748040TFv
    public final boolean LIZIZ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SHOW_PAID_TO_WATCH_ENABLE_KEY-");
        sb.append(currentUserID);
        boolean z = keva.getBoolean(StringBuilderCache.release(sb), false);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishKV hasShowPaidToWatchEnabledGuide:");
        sb2.append(z);
        C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb2));
        return z;
    }

    @Override // X.InterfaceC748040TFv
    public final void LJ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        C1G59.LIZJ(C0GHI.LIZIZ, "PublishKV setShowPrivatePermissionDecoupledGuide");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRIVATE_PERMISSION_DECOUPLED_GUIDE-");
        sb.append(currentUserID);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    @Override // X.InterfaceC748040TFv
    public final String LJFF() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DUET_PERMISSION_ON_SECRET_ACCOUNT-");
        sb.append(currentUserID);
        String string = keva.getString(StringBuilderCache.release(sb), ProfileManager.VERSION);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishKV getDuetPermissionSecret:");
        sb2.append(string);
        C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb2));
        Intrinsics.checkNotNullExpressionValue(string, "also(...)");
        return string;
    }

    @Override // X.InterfaceC748040TFv
    public final boolean LJII() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRIVATE_PERMISSION_DECOUPLED_GUIDE-");
        sb.append(currentUserID);
        boolean z = keva.getBoolean(StringBuilderCache.release(sb), false);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishKV hasShowPrivatePermissionDecoupledGuide:");
        sb2.append(z);
        C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb2));
        return z;
    }

    @Override // X.InterfaceC748040TFv
    public final String LJIIIZ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("USER_ALLOW_SHARE_TO_DAILY_TYPE-");
        sb.append(currentUserID);
        String string = keva.getString(StringBuilderCache.release(sb), "0");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishKV getUserAllowShareToDailyType:");
        sb2.append(string);
        C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb2));
        Intrinsics.checkNotNullExpressionValue(string, "also(...)");
        return string;
    }

    @Override // X.InterfaceC748040TFv
    public final void LJIIJ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        C1G59.LIZJ(C0GHI.LIZIZ, "PublishKV setShowPaidToWatchEnabledGuide");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SHOW_PAID_TO_WATCH_ENABLE_KEY-");
        sb.append(currentUserID);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public static void LJJ() {
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null && currentUser.isSecret()) {
            String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
            Keva keva = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NEED_SHOW_DOT_AND_HINT_DIALOG-");
            sb.append(currentUserID);
            keva.storeBoolean(StringBuilderCache.release(sb), false);
            Unit unit = Unit.INSTANCE;
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PublishKV updateNeedShowDotAndHitDialog:");
            sb2.append(unit);
            C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb2));
        }
    }

    @JvmStatic
    public static final void LJIJJ(boolean z) {
        LIZIZ.storeBoolean("last_single_photo_publish_music_status_new", z);
    }

    @JvmStatic
    public static final void LJIL(int i) {
        LIZIZ.storeInt("LAST_PRIVATE_TYPE", i);
    }

    @JvmStatic
    public static final VideoCreation LJIILIIL(String str) {
        String string;
        if (TextUtils.isEmpty(str) || (string = LIZIZ.getString(str, null)) == null) {
            return null;
        }
        return (VideoCreation) C2325508x8.LIZ(string, VideoCreation.class);
    }

    public static void LJIIJJI(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CHOOSE_COVER_FORCE_DIALOG-");
        sb.append(creationId);
        String strRelease = StringBuilderCache.release(sb);
        Keva keva = LIZIZ;
        if (keva.contains(strRelease)) {
            keva.erase(strRelease);
        }
    }

    @JvmStatic
    public static final void LJIILLIIL(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AUTO_RETRY_CONTROL_INFO-");
        sb.append(currentUserID);
        keva.storeString(StringBuilderCache.release(sb), info);
    }

    @JvmStatic
    public static final void LJIJ(PublishFailedRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PUBLISH_FAILED_RECORD-");
        sb.append(currentUserID);
        keva.storeString(StringBuilderCache.release(sb), C2325508x8.LIZJ(record));
    }

    @JvmStatic
    public static final void LJIJJLI(int i) {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("COMMENT_PERMISSION-");
        sb.append(currentUserID);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    @Override // X.InterfaceC748040TFv
    public final void LIZJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        C1G59.LIZJ(C0GHI.LIZIZ, "PublishKV setDuetPermissionSecret");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DUET_PERMISSION_ON_SECRET_ACCOUNT-");
        sb.append(currentUserID);
        keva.storeString(StringBuilderCache.release(sb), type);
    }

    @Override // X.InterfaceC748040TFv
    public final void LIZLLL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        C1G59.LIZJ(C0GHI.LIZIZ, "PublishKV setDailySharePermissionSecret");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DAILY_SHARE_PERMISSION_ON_SECRET_ACCOUNT-");
        sb.append(currentUserID);
        keva.storeString(StringBuilderCache.release(sb), type);
    }

    @Override // X.InterfaceC748040TFv
    public final void LJIIIIZZ(String allowType) {
        Intrinsics.checkNotNullParameter(allowType, "allowType");
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        C1G59.LIZJ(C0GHI.LIZIZ, "PublishKV setUserAllowDownload");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("USER_ALLOW_DOWNLOAD-");
        sb.append(currentUserID);
        keva.storeString(StringBuilderCache.release(sb), allowType);
    }

    public final void LJIJI(String errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishKV saveRecentPublishResult,errorCode: ");
        sb.append(errorCode);
        C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb));
        List mutableList = ArraysKt___ArraysKt.toMutableList(LJI());
        if (mutableList.size() == 10) {
            CollectionsKt__MutableCollectionsKt.removeFirst(mutableList);
        }
        mutableList.add(errorCode);
        LIZIZ.storeStringArray("recent_publish_error_code", (String[]) mutableList.toArray(new String[0]));
    }

    public static void LJIIZILJ(String creationId, VideoCreation videoCreation) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (!TextUtils.isEmpty(creationId) && videoCreation != null) {
            LIZIZ.storeString(creationId, FormatExtensionKtKt.toJSONString(videoCreation));
        }
    }
}
