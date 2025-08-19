package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.audiencerecord.api.BacktrackState;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.07e5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1952607e5 {
    public static String LIZ;

    public static boolean LIZIZ(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            return false;
        }
        return file.mkdirs();
    }

    public static boolean LIZLLL(DataCenter dataCenter) {
        if (C1713006gX.LIZLLL().LJ().isRecording()) {
            return true;
        }
        if (dataCenter == null) {
            return false;
        }
        InterfaceC2294141EkD interfaceC2294141EkD = (InterfaceC2294141EkD) dataCenter.get("data_audience_backtrace_service");
        if (interfaceC2294141EkD != null) {
            if (interfaceC2294141EkD.LIZLLL().LIZ == BacktrackState.BACKTRACK_DOING) {
                return true;
            }
            return false;
        }
        IAnchorBacktrackService iAnchorBacktrackService = (IAnchorBacktrackService) dataCenter.get("data_backtrack_service", (String) null);
        if (iAnchorBacktrackService != null && iAnchorBacktrackService.getState() == IAnchorBacktrackService.State.BACKTRACK_DOING) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Room room) {
        if (room == null || LiveFlavorUtils.isDylite || room.getRoomAuthStatus() == null || !LiveFlavorUtils.isDouyin || new SSettingKey<Integer>() { // from class: X.07e6
        }.getValue().intValue() != 1 || room.getRoomAuthStatus() == null || !room.getRoomAuthStatus().isEnableRecordScreen()) {
            return false;
        }
        return true;
    }

    public static void LIZ(Bitmap bitmap, String str) throws IOException {
        File file = new File(str);
        if (file.createNewFile()) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 75, fileOutputStream);
            fileOutputStream.close();
            bitmap.recycle();
            return;
        }
        bitmap.recycle();
        throw new IOException("Can not create screenshot file");
    }

    public static String LIZJ(Context context, String str) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        String absolutePath;
        if (context == null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context)) == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("record");
        String strRelease = StringBuilderCache.release(sb);
        if (!LIZIZ(strRelease)) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str2);
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    public static boolean LJFF(IRoom iRoom, boolean z) {
        boolean z2;
        if (iRoom == null) {
            return false;
        }
        if (z) {
            LiveMode streamType = iRoom.getStreamType();
            if (!((IUserService) ServiceManager.getService(IUserService.class)).user().isLogin() || !LiveFlavorUtils.isDouyin) {
                return false;
            }
            if (streamType != LiveMode.AUDIO && streamType != LiveMode.VIDEO && streamType != LiveMode.THIRD_PARTY) {
                return false;
            }
            return true;
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && currentClient.extraRenderController().LJIJJ()) {
            return false;
        }
        LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
        if (LiveRoomPermission.Companion.LIZJ() && C07A6.LIZ.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!LiveFlavorUtils.isDouyin) {
            return false;
        }
        if (!new SSettingKey<Boolean>() { // from class: X.07e7
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && ((iRoom.getRoomAuthStatus() == null || !iRoom.getRoomAuthStatus().isEnableRecordScreen()) && !z2)) {
            return false;
        }
        return true;
    }
}
