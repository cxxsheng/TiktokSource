package X;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.defaults.image.AlbumMode;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback;
import com.bytedance.minigame.merge.appbase.media.BdpChooseMediaCallback;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0wMO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781850wMO extends BdpMediaServiceImpl {
    public final List<BdpMediaEntity> LIZIZ(List<Bundle> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new BdpMediaEntity(it.next().getString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ""), "", 0L, 0, 0L, 0, ""));
        }
        return arrayList;
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl, com.bytedance.minigame.merge.appbase.media.BdpMediaService
    public final void startMediaPickActivity(Activity activity, BdpAlbumConfig bdpAlbumConfig, final BdpChooseMediaCallback bdpChooseMediaCallback) {
        int selectMaxCount = bdpAlbumConfig.getSelectMaxCount();
        int maxDuration = bdpAlbumConfig.getMaxDuration();
        int pickMediaType = bdpAlbumConfig.getPickMediaType();
        AlbumMode mode = bdpAlbumConfig.getMode();
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        Objects.requireNonNull(baseLibDepend);
        Intent chooseMediaIntent = baseLibDepend.getChooseMediaIntent(activity);
        chooseMediaIntent.putExtra("key_choose_num", selectMaxCount);
        chooseMediaIntent.putExtra("key_choose_max_duration", maxDuration);
        chooseMediaIntent.putExtra("key_choose_media_type", pickMediaType);
        chooseMediaIntent.putExtra("album_mode", mode.getValue());
        chooseMediaIntent.putExtra("key_choose_type", 2);
        ActivityUtil.startActivityWithResultCallback(activity, chooseMediaIntent, new BdpActivityResultRequest.Callback() { // from class: X.0wMM
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent) {
                ArrayList parcelableArrayListExtra;
                if (intent != null) {
                    parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_media_list");
                } else {
                    parcelableArrayListExtra = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityResult, requestCode = ");
                sb.append(i);
                sb.append(", resultCode = ");
                sb.append(i2);
                sb.append(", data = ");
                sb.append(intent);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(", mediaList = ");
                sb2.append(parcelableArrayListExtra);
                BdpLogger.d("BdpCustomMediaServiceImpl", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
                BdpChooseMediaCallback bdpChooseMediaCallback2 = bdpChooseMediaCallback;
                if (bdpChooseMediaCallback2 != null) {
                    if (parcelableArrayListExtra != null) {
                        bdpChooseMediaCallback2.onSuccess(this.LIZIZ.LIZIZ(parcelableArrayListExtra));
                    } else {
                        bdpChooseMediaCallback2.onFail(3, "data is null");
                    }
                }
            }
        });
    }

    public final void LIZ(final Activity activity, BdpAppContext bdpAppContext, final int i, final int i2, String str, final BdpChooseImageCallback bdpChooseImageCallback) {
        ArrayList arrayList = new ArrayList(2);
        if (i == 1) {
            arrayList.add(MiniGamePermissions.CAMERA);
        } else if (i == 2) {
            arrayList.add(MiniGamePermissions.ALBUM);
        }
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setAutoSystemAuth(true);
        new AppPermissionSerialRequester(bdpAppContext, new AppPermissionRequest(arrayList, builder.build()), true, str).request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: X.0wMR
            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onDenied(AppPermissionResult appPermissionResult) {
                bdpChooseImageCallback.onDenied(appPermissionResult);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                bdpChooseImageCallback.onFail(extendDataFetchResult.getErrMsg());
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public final void onGranted(AppPermissionResult appPermissionResult) {
                final C1781850wMO c1781850wMO = this.LJ;
                Activity activity2 = activity;
                int i3 = i;
                int i4 = i2;
                final BdpChooseImageCallback bdpChooseImageCallback2 = bdpChooseImageCallback;
                c1781850wMO.getClass();
                Intent chooseMediaIntent = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend().getChooseMediaIntent(activity2);
                chooseMediaIntent.putExtra("key_choose_num", i4);
                if (i3 != 1) {
                    if (i3 == 2) {
                        chooseMediaIntent.putExtra("key_choose_type", 2);
                    }
                } else {
                    chooseMediaIntent.putExtra("key_choose_type", 1);
                }
                ActivityUtil.startActivityWithResultCallback(activity2, chooseMediaIntent, new BdpActivityResultRequest.Callback() { // from class: X.0wMN
                    @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                    public final void onActivityResult(int i5, int i6, Intent intent) {
                        ArrayList parcelableArrayListExtra;
                        if (intent != null) {
                            parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_media_list");
                        } else {
                            parcelableArrayListExtra = null;
                        }
                        BdpChooseImageCallback bdpChooseImageCallback3 = bdpChooseImageCallback2;
                        if (bdpChooseImageCallback3 != null) {
                            if (parcelableArrayListExtra != null) {
                                bdpChooseImageCallback3.onSuccess(c1781850wMO.LIZIZ(parcelableArrayListExtra));
                            } else {
                                bdpChooseImageCallback3.onFail("data is null");
                            }
                        }
                    }
                });
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpMediaServiceImpl, com.bytedance.minigame.merge.appbase.media.BdpMediaService
    public final void chooseImage(final Activity activity, final BdpAppContext bdpAppContext, final int i, boolean z, boolean z2, final String str, final BdpChooseImageCallback bdpChooseImageCallback) throws Resources.NotFoundException {
        if (z) {
            if (z2) {
                final String string = activity.getResources().getString(R.string.__res_0x7f1160d0);
                final String string2 = activity.getResources().getString(R.string.__res_0x7f114c13);
                final String[] strArr = {string, string2};
                ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showActionSheet(activity, null, strArr, new BdpShowActionSheetCallback() { // from class: X.0wMQ
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback
                    public final void onItemClick(int i2) {
                        C1781850wMO c1781850wMO = this.LIZ;
                        String[] strArr2 = strArr;
                        String str2 = string;
                        Activity activity2 = activity;
                        BdpAppContext bdpAppContext2 = bdpAppContext;
                        String str3 = str;
                        BdpChooseImageCallback bdpChooseImageCallback2 = bdpChooseImageCallback;
                        String str4 = string2;
                        int i3 = i;
                        c1781850wMO.getClass();
                        if (i2 >= 0 && i2 < 2) {
                            String str5 = strArr2[i2];
                            if (str2.equals(str5)) {
                                c1781850wMO.LIZ(activity2, bdpAppContext2, 1, 1, str3, bdpChooseImageCallback2);
                                return;
                            } else {
                                if (!str4.equals(str5)) {
                                    return;
                                }
                                c1781850wMO.LIZ(activity2, bdpAppContext2, 2, i3, str3, bdpChooseImageCallback2);
                                return;
                            }
                        }
                        if (bdpChooseImageCallback2 == null) {
                            return;
                        }
                        bdpChooseImageCallback2.onCancel();
                    }
                });
                return;
            }
        } else if (z2) {
            LIZ(activity, bdpAppContext, 1, 1, str, bdpChooseImageCallback);
            return;
        } else if (!z) {
            return;
        }
        LIZ(activity, bdpAppContext, 2, i, str, bdpChooseImageCallback);
    }
}
